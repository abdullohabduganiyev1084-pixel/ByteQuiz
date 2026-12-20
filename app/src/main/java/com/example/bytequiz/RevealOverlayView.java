package com.example.bytequiz;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import androidx.annotation.NonNull;

/**
 * Tema almashganda eski ekranning suratini yangi ekran ustida ushlab turadi va
 * bosilgan tugma nuqtasidan aylana shaklida "teshib" yangi rejimni ochadi.
 * Shu sababli ekran bir zumga ham qorayib qolmaydi.
 */
public class RevealOverlayView extends View {

    private Bitmap snapshot;
    private final RectF dst = new RectF();
    private final Paint snapshotPaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Paint holePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private float pivotX;
    private float pivotY;
    private float progress;
    private float maxRadius = 1f;
    private ValueAnimator animator;

    public RevealOverlayView(@NonNull Context context) {
        super(context);
        holePaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setWillNotDraw(false);
        setClickable(true);
        setFocusable(false);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
    }

    public void setSnapshot(@NonNull Bitmap bitmap, float centerX, float centerY) {
        snapshot = bitmap;
        pivotX = centerX;
        pivotY = centerY;
        progress = 0f;
        recomputeRadius();
        invalidate();
    }

    private void recomputeRadius() {
        float w = Math.max(1f, getWidth());
        float h = Math.max(1f, getHeight());
        float fx = pivotX < 0f || pivotX > w ? w * 0.5f : pivotX;
        float fy = pivotY < 0f || pivotY > h ? h * 0.5f : pivotY;
        float dx = Math.max(fx, w - fx);
        float dy = Math.max(fy, h - fy);
        float corner = (float) Math.sqrt(dx * dx + dy * dy);
        // Yumshoq qirra 0.80*radius dan boshlanadi; progress=1 da butun ekran
        // (eng uzoq burchak ham) to‘liq ochilishi uchun radiusni yetarli kattalashtiramiz.
        maxRadius = Math.max(1f, corner * 1.35f);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        dst.set(0f, 0f, w, h);
        recomputeRadius();
    }

    public void startReveal(Runnable onFinished) {
        if (animator != null) {
            animator.cancel();
        }
        progress = 0f;
        invalidate();
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(620L);
        animator.setInterpolator(new DecelerateInterpolator(1.55f));
        animator.addUpdateListener(a -> {
            progress = (float) a.getAnimatedValue();
            invalidate();
        });
        animator.addListener(new AnimatorListenerAdapter() {
            private boolean cancelled = false;

            @Override
            public void onAnimationCancel(Animator animation) {
                cancelled = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                if (!cancelled && onFinished != null) {
                    onFinished.run();
                }
            }
        });
        animator.start();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (animator != null) {
            animator.cancel();
            animator = null;
        }
        if (snapshot != null && !snapshot.isRecycled()) {
            snapshot.recycle();
        }
        snapshot = null;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (snapshot == null || snapshot.isRecycled() || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        int save = canvas.saveLayer(0f, 0f, getWidth(), getHeight(), null);
        // Oxirida eski surat biroz so‘nadi — yangi rejim ravon ko‘rinadi.
        float fade = progress > 0.72f ? 1f - (progress - 0.72f) / 0.28f * 0.35f : 1f;
        snapshotPaint.setAlpha(Math.round(255f * Math.max(0f, Math.min(1f, fade))));
        canvas.drawBitmap(snapshot, null, dst, snapshotPaint);

        float radius = maxRadius * progress;
        if (radius > 0.5f) {
            int solid = Color.BLACK;
            holePaint.setShader(new RadialGradient(pivotX, pivotY, radius,
                    new int[]{solid, solid, 0x00000000},
                    new float[]{0f, 0.80f, 1f}, Shader.TileMode.CLAMP));
            canvas.drawCircle(pivotX, pivotY, radius, holePaint);
            holePaint.setShader(null);
        }
        canvas.restoreToCount(save);
    }
}
