package com.example.bytequiz;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/**
 * Haqiqiy 3D ByteQuiz logotipi: Android Camera proyeksiyasi yordamida
 * qalinlashtirilgan krem plita va uning ustidagi brend belgisi fazoda
 * asta-sekin burilib turadi.
 */
public class Logo3DView extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
    private final Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
    private final Paint shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Camera camera = new Camera();
    private final Matrix matrix = new Matrix();
    private final RectF faceRect = new RectF();
    private final RectF highlightRect = new RectF();
    private final RectF shadowRect = new RectF();
    private final float[] hsv = new float[3];

    private final Path[] bluePaths;
    private final Path[] orangePaths;

    private ValueAnimator animator;
    private float phase = 0.5f;
    private boolean animate = false;

    public Logo3DView(Context context) {
        super(context);
        bluePaths = LogoArt.bluePaths();
        orangePaths = LogoArt.orangePaths();
        init();
    }

    public Logo3DView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        bluePaths = LogoArt.bluePaths();
        orangePaths = LogoArt.orangePaths();
        init();
    }

    public Logo3DView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        bluePaths = LogoArt.bluePaths();
        orangePaths = LogoArt.orangePaths();
        init();
    }

    private void init() {
        paint.setStyle(Paint.Style.FILL);
        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setStrokeCap(Paint.Cap.ROUND);
        strokePaint.setStrokeJoin(Paint.Join.ROUND);
        shadowPaint.setStyle(Paint.Style.FILL);
        camera.setLocation(0f, 0f, -8f);
    }

    public void setAnimated(boolean animated) {
        this.animate = animated;
        if (animated) {
            startAnimator();
        } else if (animator != null) {
            animator.cancel();
            animator = null;
        }
    }

    private void startAnimator() {
        if (!animate || animator != null) {
            return;
        }
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(3600L);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);
        animator.setInterpolator(new AccelerateDecelerateInterpolator());
        animator.addUpdateListener(a -> {
            phase = (float) a.getAnimatedValue();
            invalidate();
        });
        animator.start();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (animate && !isInEditMode()) {
            startAnimator();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (animator != null) {
            animator.cancel();
            animator = null;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) {
            return;
        }

        float cx = w / 2f;
        float cy = h / 2f;
        float s = Math.min(w, h) * 0.62f;
        float half = s / 2f;
        float radius = s * (LogoArt.TILE_RADIUS / LogoArt.VIEW);

        int back = ContextCompat.getColor(getContext(), R.color.logo3d_back);
        int side = ContextCompat.getColor(getContext(), R.color.logo3d_side);
        int front = ContextCompat.getColor(getContext(), R.color.logo3d_front);
        int top = ContextCompat.getColor(getContext(), R.color.logo3d_top);
        int highlight = ContextCompat.getColor(getContext(), R.color.logo3d_highlight);
        int shadow = ContextCompat.getColor(getContext(), R.color.logo3d_shadow);
        int blue = ContextCompat.getColor(getContext(), R.color.logo_blue);
        int orange = ContextCompat.getColor(getContext(), R.color.logo_orange);

        // Yumshoq zamin soyasi
        shadowRect.set(cx - s * 0.56f, cy + s * 0.40f, cx + s * 0.56f, cy + s * 0.66f);
        shadowPaint.setShader(new RadialGradient(
                cx, cy + s * 0.53f, s * 0.58f,
                new int[]{shadow, Color.TRANSPARENT},
                new float[]{0f, 1f}, Shader.TileMode.CLAMP));
        canvas.drawOval(shadowRect, shadowPaint);
        shadowPaint.setShader(null);

        float wobble = phase * 2f - 1f; // -1..1
        float rotY = wobble * 17f;
        float rotX = 8f - wobble * 5f;
        float rotZ = wobble * 2f;

        // Plitaning qalinligi: orqa qatlamlardan old qatlamga
        final int layers = 22;
        for (int i = layers; i >= 0; i--) {
            float t = i / (float) layers; // 1 = orqa, 0 = old
            float z = -1.75f * t;

            camera.save();
            camera.translate(0f, 0f, z);
            camera.rotateX(rotX);
            camera.rotateY(rotY);
            camera.rotateZ(rotZ);
            camera.getMatrix(matrix);
            camera.restore();

            matrix.preTranslate(-cx, -cy);
            matrix.postTranslate(cx, cy);

            canvas.save();
            canvas.concat(matrix);

            faceRect.set(cx - half, cy - half, cx + half, cy + half);

            if (i == 0) {
                paint.setShader(new LinearGradient(
                        cx - half, cy - half, cx + half, cy + half,
                        new int[]{top, front},
                        new float[]{0f, 1f}, Shader.TileMode.CLAMP));
                canvas.drawRoundRect(faceRect, radius, radius, paint);
                paint.setShader(null);

                // Brend belgisi plita yuzasida
                canvas.save();
                canvas.translate(cx - half, cy - half);
                canvas.scale(s / LogoArt.VIEW, s / LogoArt.VIEW);
                paint.setColor(blue);
                for (Path path : bluePaths) {
                    canvas.drawPath(path, paint);
                }
                paint.setColor(orange);
                for (Path path : orangePaths) {
                    canvas.drawPath(path, paint);
                }
                canvas.restore();

                // Yaltiroq qirra
                float inset = s * 0.020f;
                highlightRect.set(faceRect.left + inset, faceRect.top + inset,
                        faceRect.right - inset, faceRect.bottom - inset);
                strokePaint.setColor(highlight);
                strokePaint.setStrokeWidth(s * 0.014f);
                canvas.drawRoundRect(highlightRect, radius - inset, radius - inset, strokePaint);
            } else {
                float blend = 1f - t;
                paint.setShader(null);
                paint.setColor(blendColor(back, side, blend));
                canvas.drawRoundRect(faceRect, radius, radius, paint);
            }

            canvas.restore();
        }
    }

    private int blendColor(int from, int to, float fraction) {
        float f = Math.max(0f, Math.min(1f, fraction));
        Color.colorToHSV(from, hsv);
        float h1 = hsv[0];
        float s1 = hsv[1];
        float v1 = hsv[2];
        Color.colorToHSV(to, hsv);
        float h2 = hsv[0];
        float s2 = hsv[1];
        float v2 = hsv[2];
        float h = Math.abs(h1 - h2) > 180f
                ? (h1 + (h2 > h1 ? -360f : 360f) + (h2 - h1) * f) % 360f
                : h1 + (h2 - h1) * f;
        if (h < 0f) {
            h += 360f;
        }
        return Color.HSVToColor(new float[]{h, s1 + (s2 - s1) * f, v1 + (v2 - v1) * f});
    }
}
