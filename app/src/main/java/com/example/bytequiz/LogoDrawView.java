package com.example.bytequiz;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/**
 * Splash ekranidagi chiziluvchi ByteQuiz logotipi: krem plita yumshoq nur bilan
 * paydo bo‘lib, ko‘k qavs, ">_" belgisi va to‘q sariq shakl chizma usulida
 * jonlanadi, so‘ng plita bo‘ylab yengil yaltirash o‘tadi. Hech qanday qattiq
 * to‘rtburchak soya yo‘q — faqat radial nur.
 */
public class LogoDrawView extends View {

    private static final float VIEW_SIZE = LogoArt.VIEW;

    private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
    private final Paint borderPaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
    private final Paint glowPaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
    private final Paint sheenPaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
    private final Paint outlinePaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
    private final Path partialPath = new Path();
    private final Path tilePath = new Path();
    private final RectF tileRect = new RectF();
    private final PathMeasure measure = new PathMeasure();

    private final Path[] bluePaths;
    private final Path[] orangePaths;

    private static final float[][] BLUE_TIMES = {
            {0.06f, 0.42f}, {0.22f, 0.58f}, {0.36f, 0.56f}, {0.48f, 0.62f}
    };
    private static final float[][] ORANGE_TIMES = {
            {0.38f, 0.72f}, {0.66f, 0.82f}
    };

    private float progress = 1f;
    private ValueAnimator animator;

    public LogoDrawView(Context context) {
        super(context);
        bluePaths = LogoArt.bluePaths();
        orangePaths = LogoArt.orangePaths();
        init();
    }

    public LogoDrawView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        bluePaths = LogoArt.bluePaths();
        orangePaths = LogoArt.orangePaths();
        init();
    }

    public LogoDrawView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        bluePaths = LogoArt.bluePaths();
        orangePaths = LogoArt.orangePaths();
        init();
    }

    private void init() {
        fillPaint.setStyle(Paint.Style.FILL);
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(2.0f);
        glowPaint.setStyle(Paint.Style.FILL);
        sheenPaint.setStyle(Paint.Style.FILL);
        outlinePaint.setStyle(Paint.Style.STROKE);
        outlinePaint.setStrokeCap(Paint.Cap.ROUND);
        outlinePaint.setStrokeJoin(Paint.Join.ROUND);
        outlinePaint.setStrokeWidth(2.2f);
        tileRect.set(0f, 0f, VIEW_SIZE, VIEW_SIZE);
        tilePath.addRoundRect(tileRect, LogoArt.TILE_RADIUS, LogoArt.TILE_RADIUS, Path.Direction.CW);
    }

    /** Chizish animatsiyasini qaytadan boshlaydi. */
    public void startDraw() {
        if (animator != null) {
            animator.cancel();
        }
        progress = 0f;
        invalidate();
        animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(2050L);
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(a -> {
            progress = (float) a.getAnimatedValue();
            invalidate();
        });
        animator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                progress = 1f;
                invalidate();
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
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float size = Math.min(getWidth(), getHeight());
        if (size <= 0f) {
            return;
        }
        float scale = size / VIEW_SIZE;
        float tx = (getWidth() - size) / 2f;
        float ty = (getHeight() - size) / 2f;

        int creamTop = ContextCompat.getColor(getContext(), R.color.logo_tile_top);
        int creamBottom = ContextCompat.getColor(getContext(), R.color.logo_tile_bottom);
        int creamBorder = ContextCompat.getColor(getContext(), R.color.logo_tile_stroke);
        int blue = ContextCompat.getColor(getContext(), R.color.logo_blue);
        int orange = ContextCompat.getColor(getContext(), R.color.logo_orange);

        canvas.save();
        canvas.translate(tx, ty);
        canvas.scale(scale, scale);

        float tileT = clamp(progress / 0.24f);
        float tileScale = 0.86f + 0.14f * easeOutBack(tileT);
        int tileAlpha = (int) (255f * clamp(tileT * 1.15f) + 0.5f);

        // 1) Plita orqasidagi yumshoq radial nur — hech qanday qattiq soya yo‘q.
        float glowT = easeOut(clamp(progress / 0.34f));
        if (glowT > 0f) {
            int glowCore = Color.argb((int) (54f * glowT), Color.red(blue), Color.green(blue), Color.blue(blue));
            int glowWarm = Color.argb((int) (30f * glowT), Color.red(orange), Color.green(orange), Color.blue(orange));
            glowPaint.setShader(new RadialGradient(VIEW_SIZE * 0.34f, VIEW_SIZE * 0.30f, VIEW_SIZE * 0.82f,
                    new int[]{glowCore, glowWarm, Color.TRANSPARENT},
                    new float[]{0f, 0.45f, 1f}, Shader.TileMode.CLAMP));
            canvas.drawCircle(VIEW_SIZE / 2f, VIEW_SIZE / 2f, VIEW_SIZE * 0.72f, glowPaint);
            glowPaint.setShader(null);
        }

        canvas.save();
        canvas.scale(tileScale, tileScale, VIEW_SIZE / 2f, VIEW_SIZE / 2f);

        // 2) Krem plita: diagonal gradient va nozik hoshiya.
        fillPaint.setShader(new LinearGradient(0f, 0f, VIEW_SIZE, VIEW_SIZE,
                creamTop, creamBottom, Shader.TileMode.CLAMP));
        fillPaint.setAlpha(tileAlpha);
        LogoArt.drawTile(canvas, fillPaint, 0f);
        fillPaint.setShader(null);

        borderPaint.setColor(creamBorder);
        borderPaint.setAlpha(tileAlpha);
        LogoArt.drawTile(canvas, borderPaint, 1.2f);

        // 3) Brend belgisi: har bir bo‘lak navbat bilan chizilib, so‘ng to‘lib boradi.
        for (int i = 0; i < bluePaths.length; i++) {
            float t = segmentProgress(progress, BLUE_TIMES[i][0], BLUE_TIMES[i][1]);
            drawAnimatedPart(canvas, bluePaths[i], t, blue);
        }
        for (int i = 0; i < orangePaths.length; i++) {
            float t = segmentProgress(progress, ORANGE_TIMES[i][0], ORANGE_TIMES[i][1]);
            drawAnimatedPart(canvas, orangePaths[i], t, orange);
        }

        // 4) Yakunda plita ustidan diagonal yaltirash o‘tadi.
        float sweepT = clamp((progress - 0.76f) / 0.24f);
        if (sweepT > 0f && sweepT < 1f && tileAlpha > 0) {
            float band = VIEW_SIZE * 0.34f;
            float cx = -band + sweepT * (VIEW_SIZE + band * 2.4f);
            canvas.save();
            canvas.clipPath(tilePath);
            canvas.translate(cx, 0f);
            sheenPaint.setShader(new LinearGradient(-band, 0f, band, 0f,
                    new int[]{0x00FFFFFF, 0x47FFFFFF, 0x00FFFFFF},
                    new float[]{0f, 0.5f, 1f}, Shader.TileMode.CLAMP));
            Path bandPath = new Path();
            bandPath.moveTo(-band, -10f);
            bandPath.lineTo(band * 0.25f, -10f);
            bandPath.lineTo(-band * 0.25f, VIEW_SIZE + 10f);
            bandPath.lineTo(-band, VIEW_SIZE + 10f);
            bandPath.close();
            canvas.drawPath(bandPath, sheenPaint);
            sheenPaint.setShader(null);
            canvas.restore();
        }

        canvas.restore();
        canvas.restore();
    }

    private void drawAnimatedPart(Canvas canvas, Path path, float t, int color) {
        if (t <= 0f) {
            return;
        }
        float fillT = clamp((t - 0.56f) / 0.44f);
        if (fillT > 0f) {
            fillPaint.setShader(null);
            fillPaint.setStyle(Paint.Style.FILL);
            fillPaint.setColor(color);
            fillPaint.setAlpha((int) (fillT * 255f + 0.5f));
            canvas.drawPath(path, fillPaint);
        }
        if (t < 1f) {
            outlinePaint.setColor(color);
            outlinePaint.setAlpha(240);
            partialPath.reset();
            measure.setPath(path, false);
            float length = measure.getLength();
            if (length > 0f) {
                float fraction = clamp(t / 0.80f);
                measure.getSegment(0f, length * fraction, partialPath, true);
                partialPath.rLineTo(0.01f, 0f);
                canvas.drawPath(partialPath, outlinePaint);
            }
        }
    }

    private float segmentProgress(float p, float start, float end) {
        return clamp((p - start) / (end - start));
    }

    private float easeOut(float value) {
        return 1f - (1f - value) * (1f - value);
    }

    private float easeOutBack(float value) {
        float c1 = 1.32f;
        float c3 = c1 + 1f;
        float x = value - 1f;
        return 1f + c3 * x * x * x + c1 * x * x;
    }

    private float clamp(float value) {
        return Math.max(0f, Math.min(1f, value));
    }
}
