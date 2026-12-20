package com.example.bytequiz;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/**
 * iOS/Telegram uslubidagi gorizontal tablar konteyneri: barmoq bilan chapga/o‘ngga
 * surish, qo‘shni sahifani jonli ko‘rsatish, chekkada qarshilik va API 31+ da
 * RenderEffect orqali haqiqiy blur o‘tishlari (eski APIlarda parda bilan).
 */
public class SwipeTabHost extends FrameLayout {

    public interface Listener {
        void onTabPositionChanged(float position);

        void onTabDragStarted();

        void onTabSettled(int tab);
    }

    private static final float MAX_OVERSCROLL = 0.30f;
    private static final float OVERSCROLL_RESISTANCE = 0.34f;
    private static final long SETTLE_BASE_MS = 310L;
    private static final long SETTLE_EXTRA_PER_TAB_MS = 70L;
    private static final long SETTLE_MAX_MS = 520L;
    private static final float FLING_VELOCITY_DP = 360f;
    private static final float MAX_BLUR_DP = 15f;

    private View[] pages = new View[0];
    private Listener listener;
    private View excludedHorizontalChild;

    private final Paint scrimPaint = new Paint();
    private final PathInterpolator settleInterpolator =
            new PathInterpolator(0.22f, 1f, 0.36f, 1f);

    private int scrimColor;
    private float maxBlurPx;
    private boolean renderBlurSupported;
    private int touchSlop;
    private float minFlingVelocity;
    private float maxFlingVelocity;

    private float position = 0f;
    private int lastSettledTab = 0;
    private ValueAnimator settleAnimator;

    private boolean dragging = false;
    private boolean externalDrag = false;
    private boolean intercepting = false;
    private boolean touchBlocked = false;
    private int activePointerId = -1;
    private float downX;
    private float downY;
    private float dragStartPosition;
    private int lastTickSlot = -1;
    private VelocityTracker velocityTracker;

    public SwipeTabHost(@NonNull Context context) {
        super(context);
        init();
    }

    public SwipeTabHost(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public SwipeTabHost(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setClipChildren(true);
        setClipToPadding(true);
        setMotionEventSplittingEnabled(false);
        scrimColor = ContextCompat.getColor(getContext(), R.color.blur_scrim);
        renderBlurSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S;
        float density = getResources().getDisplayMetrics().density;
        maxBlurPx = MAX_BLUR_DP * density;
        ViewConfiguration vc = ViewConfiguration.get(getContext());
        touchSlop = vc.getScaledTouchSlop();
        minFlingVelocity = FLING_VELOCITY_DP * density;
        maxFlingVelocity = vc.getScaledMaximumFlingVelocity();
        scrimPaint.setStyle(Paint.Style.FILL);
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public void setExcludedHorizontalChild(View child) {
        this.excludedHorizontalChild = child;
    }

    public int getPageCount() {
        return pages.length;
    }

    public float getTabPosition() {
        return position;
    }

    public int getSettledTab() {
        return lastSettledTab;
    }

    /** Sahifalarni o‘rnatadi va dastlabki tabni tanlaydi. */
    public void setPages(View[] pages, int initialTab) {
        cancelSettle();
        this.pages = pages != null ? pages : new View[0];
        lastSettledTab = clampTab(initialTab);
        position = lastSettledTab;
        for (View page : this.pages) {
            page.setVisibility(INVISIBLE);
            page.setTranslationX(0f);
            page.setAlpha(1f);
            clearBlur(page);
        }
        applyPosition(position);
        if (listener != null) {
            listener.onTabPositionChanged(position);
        }
    }

    /** Tashqi chaqiruv (nav item bosilganda, Back, tugmalar): tabni tanlaydi. */
    public void selectTab(int tab, boolean animate) {
        if (pages.length == 0) {
            return;
        }
        int target = clampTab(tab);
        if (!animate || Math.abs(position - target) < 0.0005f) {
            cancelSettle();
            dragging = false;
            externalDrag = false;
            finishAt(target);
            return;
        }
        settleTo(target);
    }

    // ------------------------------------------------------------------
    //  Nav paneldan boshqariladigan "tashqi" sudrash (pastki menyu)
    // ------------------------------------------------------------------

    /** Pastki menyu bandini bosib ushlab surish boshlanganda chaqiriladi. */
    public float beginExternalDrag() {
        cancelSettle();
        if (pages.length == 0) {
            return 0f;
        }
        dragging = true;
        externalDrag = true;
        intercepting = false;
        position = clamp(position, 0f, pages.length - 1f);
        lastTickSlot = Math.round(position);
        if (listener != null) {
            listener.onTabDragStarted();
        }
        applyPosition(position);
        performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
        return position;
    }

    public void dragExternalTo(float rawPosition) {
        if (!dragging || !externalDrag) {
            return;
        }
        applyResisted(rawPosition);
    }

    public void endExternalDrag(float velocityX) {
        if (!dragging || !externalDrag) {
            return;
        }
        int target = chooseTarget(velocityX);
        dragging = false;
        externalDrag = false;
        settleTo(target);
    }

    // ------------------------------------------------------------------
    //  Ichki animatsiya va joylashuv
    // ------------------------------------------------------------------

    private void settleTo(int target) {
        final int safeTarget = clampTab(target);
        cancelSettle();
        dragging = false;
        externalDrag = false;
        if (pages.length == 0) {
            return;
        }
        final float start = position;
        if (Math.abs(start - safeTarget) < 0.0005f) {
            finishAt(safeTarget);
            return;
        }
        float distance = Math.abs(safeTarget - start);
        long duration = Math.min(SETTLE_MAX_MS,
                SETTLE_BASE_MS + (long) (SETTLE_EXTRA_PER_TAB_MS * Math.max(0f, distance - 1f)));
        final ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(Math.max(160L, duration));
        animator.setInterpolator(settleInterpolator);
        animator.addUpdateListener(a -> {
            float fraction = (float) a.getAnimatedValue();
            applyPosition(start + (safeTarget - start) * fraction);
        });
        animator.addListener(new AnimatorListenerAdapter() {
            private boolean cancelled = false;

            @Override
            public void onAnimationCancel(Animator animation) {
                cancelled = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                if (settleAnimator == animation) {
                    settleAnimator = null;
                }
                if (!cancelled) {
                    finishAt(safeTarget);
                }
            }
        });
        settleAnimator = animator;
        animator.start();
    }

    private void finishAt(int tab) {
        int safeTab = clampTab(tab);
        position = safeTab;
        lastSettledTab = safeTab;
        lastTickSlot = -1;
        applyPosition(position);
        if (listener != null) {
            listener.onTabPositionChanged(position);
            listener.onTabSettled(safeTab);
        }
    }

    private void cancelSettle() {
        if (settleAnimator != null) {
            ValueAnimator animator = settleAnimator;
            settleAnimator = null;
            animator.cancel();
        }
    }

    private void applyPosition(float rawPosition) {
        int count = pages.length;
        if (count == 0) {
            return;
        }
        float max = count - 1f;
        float p = Math.max(-MAX_OVERSCROLL, Math.min(max + MAX_OVERSCROLL, rawPosition));
        position = p;

        int width = getWidth();
        if (width > 0) {
            for (int i = 0; i < count; i++) {
                View page = pages[i];
                float offset = i - p;
                float absOffset = Math.abs(offset);
                boolean visible = absOffset < 0.9995f;
                page.setTranslationX(offset * width);
                page.setAlpha(1f);
                page.setVisibility(visible ? VISIBLE : INVISIBLE);
                if (!visible) {
                    clearBlur(page);
                } else if (renderBlurSupported) {
                    float blur = Math.min(1f, absOffset) * maxBlurPx;
                    if (blur > 0.35f) {
                        applyBlur(page, blur);
                    } else {
                        clearBlur(page);
                    }
                } else {
                    clearBlur(page);
                }
            }
        }

        float clamped = Math.max(0f, Math.min(max, p));
        if (listener != null) {
            listener.onTabPositionChanged(clamped);
        }
        if (dragging) {
            int slot = Math.round(p);
            if (lastTickSlot == -1) {
                lastTickSlot = slot;
            } else if (slot != lastTickSlot) {
                lastTickSlot = slot;
                performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
            }
        }
        invalidate();
    }

    private void applyResisted(float raw) {
        int count = pages.length;
        if (count == 0) {
            return;
        }
        float max = count - 1f;
        float p;
        if (raw < 0f) {
            p = -overscroll(-raw);
        } else if (raw > max) {
            p = max + overscroll(raw - max);
        } else {
            p = raw;
        }
        applyPosition(p);
    }

    private float overscroll(float amount) {
        float a = Math.max(0f, amount);
        return Math.min(MAX_OVERSCROLL, a * OVERSCROLL_RESISTANCE / (1f + a));
    }

    private int chooseTarget(float velocityX) {
        int count = pages.length;
        if (count <= 1) {
            return 0;
        }
        int target;
        if (velocityX < -minFlingVelocity) {
            target = (int) Math.floor(position) + 1;
        } else if (velocityX > minFlingVelocity) {
            target = (int) Math.ceil(position) - 1;
        } else {
            target = Math.round(position);
        }
        return Math.max(0, Math.min(count - 1, target));
    }

    private int clampTab(int tab) {
        if (pages.length == 0) {
            return 0;
        }
        return Math.max(0, Math.min(pages.length - 1, tab));
    }

    private float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    // ------------------------------------------------------------------
    //  Blur (API 31+ RenderEffect, API 24-30 uchun parda)
    // ------------------------------------------------------------------

    private void applyBlur(View page, float radius) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            page.setRenderEffect(RenderEffect.createBlurEffect(
                    radius, radius, Shader.TileMode.CLAMP));
        }
    }

    private void clearBlur(View page) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            page.setRenderEffect(null);
        }
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (pages.length == 0) {
            return;
        }
        float fraction = Math.abs(position - Math.round(position));
        if (fraction <= 0.001f) {
            return;
        }
        float peak = Math.min(1f, fraction * 2f);
        float strength = renderBlurSupported ? 0.05f : 0.30f;
        scrimPaint.setColor(scrimColor);
        scrimPaint.setAlpha(Math.round(255f * peak * strength));
        canvas.drawRect(0f, 0f, getWidth(), getHeight(), scrimPaint);
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (pages.length > 0) {
            applyPosition(position);
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        cancelSettle();
        recycleVelocityTracker();
        for (View page : pages) {
            clearBlur(page);
        }
        super.onDetachedFromWindow();
    }

    // ------------------------------------------------------------------
    //  Kontent ustida gorizontal surish
    // ------------------------------------------------------------------

    private boolean isInsideExcluded(float rawX, float rawY) {
        if (excludedHorizontalChild != null
                && containsRawPoint(excludedHorizontalChild, rawX, rawY)) {
            return true;
        }
        return isTouchBlockedIn(this, rawX, rawY);
    }

    /** Vertikal aylanadigan ro‘yxatlar, matn maydonlari va gorizontal pagerlar surishni bloklaydi. */
    private boolean isTouchBlockedIn(View view, float rawX, float rawY) {
        if (!view.isShown()) {
            return false;
        }
        if (view != this && (view instanceof EditText || view instanceof HorizontalScrollView)) {
            return containsRawPoint(view, rawX, rawY);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = group.getChildCount() - 1; i >= 0; i--) {
                View child = group.getChildAt(i);
                if (child.getVisibility() != VISIBLE) {
                    continue;
                }
                if (isTouchBlockedIn(child, rawX, rawY)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean containsRawPoint(View view, float rawX, float rawY) {
        if (!view.isShown() || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return false;
        }
        return rect.contains((int) rawX, (int) rawY);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (pages.length < 2) {
            return false;
        }
        int action = ev.getActionMasked();
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                endContentTouch();
                downX = ev.getX();
                downY = ev.getY();
                activePointerId = ev.getPointerId(0);
                touchBlocked = isInsideExcluded(ev.getRawX(), ev.getRawY());
                velocityTracker = VelocityTracker.obtain();
                velocityTracker.addMovement(ev);
                return false;

            case MotionEvent.ACTION_MOVE:
                if (touchBlocked || activePointerId == -1) {
                    return false;
                }
                int index = ev.findPointerIndex(activePointerId);
                if (index < 0) {
                    return false;
                }
                float x = ev.getX(index);
                float y = ev.getY(index);
                float dx = x - downX;
                float dy = y - downY;
                if (!intercepting && Math.abs(dx) > touchSlop
                        && Math.abs(dx) > Math.abs(dy) * 1.15f) {
                    beginContentDrag(ev, x, y);
                    return true;
                }
                return intercepting;

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (!dragging) {
                    endContentTouch();
                }
                return false;

            default:
                return intercepting;
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        if (pages.length < 2) {
            return super.onTouchEvent(ev);
        }
        int action = ev.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN) {
            endContentTouch();
            cancelSettle();
            downX = ev.getX();
            downY = ev.getY();
            activePointerId = ev.getPointerId(0);
            touchBlocked = isInsideExcluded(ev.getRawX(), ev.getRawY());
            velocityTracker = VelocityTracker.obtain();
            velocityTracker.addMovement(ev);
            return true;
        }

        if (velocityTracker != null) {
            velocityTracker.addMovement(ev);
        }

        switch (action) {
            case MotionEvent.ACTION_MOVE:
                if (activePointerId == -1 || externalDrag || touchBlocked) {
                    return true;
                }
                int index = ev.findPointerIndex(activePointerId);
                if (index < 0) {
                    return true;
                }
                float x = ev.getX(index);
                float y = ev.getY(index);
                if (!dragging) {
                    float dx = x - downX;
                    float dy = y - downY;
                    if (Math.abs(dx) > touchSlop && Math.abs(dx) > Math.abs(dy) * 1.15f) {
                        beginContentDrag(ev, x, y);
                    }
                    return true;
                }
                float raw = dragStartPosition - (x - downX) / Math.max(1f, getWidth());
                applyResisted(raw);
                return true;

            case MotionEvent.ACTION_POINTER_UP:
                int pointerIndex = ev.getActionIndex();
                if (ev.getPointerId(pointerIndex) == activePointerId) {
                    int newIndex = pointerIndex == 0 ? 1 : 0;
                    if (newIndex < ev.getPointerCount()) {
                        activePointerId = ev.getPointerId(newIndex);
                        downX = ev.getX(newIndex);
                        downY = ev.getY(newIndex);
                        dragStartPosition = clamp(position, 0f, pages.length - 1f);
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                            velocityTracker.addMovement(ev);
                        }
                    }
                }
                return true;

            case MotionEvent.ACTION_UP:
                if (dragging && !externalDrag) {
                    int target;
                    if (velocityTracker != null) {
                        velocityTracker.computeCurrentVelocity(1000, maxFlingVelocity);
                        float vx = velocityTracker.getXVelocity(activePointerId);
                        target = chooseTarget(vx);
                    } else {
                        target = Math.round(position);
                    }
                    endContentTouch();
                    settleTo(target);
                } else {
                    endContentTouch();
                }
                return true;

            case MotionEvent.ACTION_CANCEL:
                if (dragging && !externalDrag) {
                    int target = clampTab(Math.round(position));
                    endContentTouch();
                    settleTo(target);
                } else {
                    endContentTouch();
                }
                return true;

            default:
                return true;
        }
    }

    private void beginContentDrag(MotionEvent ev, float x, float y) {
        cancelSettle();
        dragging = true;
        externalDrag = false;
        intercepting = true;
        dragStartPosition = clamp(position, 0f, pages.length - 1f);
        position = dragStartPosition;
        downX = x;
        downY = y;
        lastTickSlot = Math.round(dragStartPosition);
        if (velocityTracker != null) {
            velocityTracker.clear();
            velocityTracker.addMovement(ev);
        }
        if (listener != null) {
            listener.onTabDragStarted();
        }
        applyPosition(dragStartPosition);
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
    }

    private void endContentTouch() {
        recycleVelocityTracker();
        activePointerId = -1;
        intercepting = false;
        touchBlocked = false;
    }

    private void recycleVelocityTracker() {
        if (velocityTracker != null) {
            velocityTracker.recycle();
            velocityTracker = null;
        }
    }
}
