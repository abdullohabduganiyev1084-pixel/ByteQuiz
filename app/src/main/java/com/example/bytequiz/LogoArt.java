package com.example.bytequiz;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

import androidx.core.graphics.PathParser;

/**
 * ByteQuiz brend belgisi: krem plitadagi ko‘k jingalak qavs, ">_" belgisi va
 * to‘q sariq savol-shakli. Barcha koordinatalar 256x256 maydonga nisbatan.
 */
final class LogoArt {
    static final float VIEW = 256f;
    static final float TILE_RADIUS = 56f;

    private static final String BLUE_BRACE = "M96.6,35.9 L88.5,37.2 L79.9,41 L73,46.8 L68.2,53.8 L66,59.5 L64.5,67.6 L64.4,95.1 L63.6,104 L61.6,108.9 L58,113 L54.9,114.8 L49.1,115.9 L48.4,116.5 L48.2,135.4 L48.9,136.2 L54.4,137.4 L58.1,139.4 L60.9,142.2 L63.1,146.9 L64.2,153.2 L64.2,181.2 L64.9,187.5 L67.1,196 L70.5,202.2 L76.8,209 L84.6,213.6 L93.6,216 L104.2,216.4 L105.8,215.2 L105.6,195.2 L104.8,194.5 L98.5,194.5 L93.9,193.5 L90.9,191.8 L87.9,188 L86.2,181.4 L86.2,154.1 L84.8,143.5 L80.6,134.5 L76,129.2 L72.2,126.2 L77.8,121.2 L80.4,118 L82.8,113.9 L85,107.4 L86.2,96.1 L86.2,70.8 L87.6,64.6 L89.5,61.8 L92.9,59.1 L97,57.9 L104.4,57.8 L105.6,56.9 L105.6,36.4 L104.9,35.9 Z";
    private static final String BLUE_LOOP = "M117.8,36.1 L117.5,56.8 L118,57.5 L147.5,57.8 L151.4,58.2 L157.2,60.1 L161.1,62.2 L168,68.6 L171.8,75 L173.8,81.5 L173.9,92.5 L172.8,97.1 L170,103.4 L161,115.4 L171.2,117 L177,119 L182.5,121.9 L183.5,121.8 L188.8,114.4 L192.6,106.2 L194.8,99.4 L196,90.4 L195.8,80.9 L193.9,71.6 L189.8,61.8 L185,54.6 L179.1,48.4 L173.8,44.2 L168.1,41 L161,38.1 L148.1,35.9 Z";
    private static final String BLUE_CHEVRON = "M105.6,73.8 L104.6,74 L100.4,78.2 L100,79.4 L114.8,94.8 L100,109.9 L100.1,110.9 L105.2,115.6 L126,94.6 Z";
    private static final String BLUE_UNDERSCORE = "M121.2,109.6 L121.2,115.4 L122.2,116 L146.1,116 L146.9,115.4 L146.9,109.6 L146.4,109 L122.6,108.9 Z";
    private static final String ORANGE_HOOK = "M168.4,117.1 L159.4,116.4 L131.8,140.5 L126,146.9 L122.9,151.6 L119.4,159.6 L118.1,164.5 L117.2,172.1 L117.6,182.1 L138.4,182.4 L139,181.4 L139.1,169.9 L142,161.8 L147.8,155.1 L165.8,139.6 L167.4,139.2 L173.1,142 L178.9,146.9 L181.9,150.9 L185,157.8 L186.1,164.6 L185.8,170.9 L183,179 L180.9,182.5 L176.9,187 L169.8,191.9 L161.8,194.2 L149.2,194.9 L149,215.4 L149.6,216.2 L161.9,216.1 L170.5,214.6 L178.5,211.8 L187.4,206.5 L194.6,200 L200.8,191.9 L204.5,184.2 L207.1,175.1 L207.9,162.5 L206.8,155 L203.8,145.6 L198.6,136.6 L191.4,128.6 L184.2,123.2 L175.2,119.1 Z";
    private static final String ORANGE_DOT = "M127.4,194 L122.8,195.4 L119.5,198.1 L117.2,202.5 L117.1,207.1 L118.8,211.4 L121.8,214.4 L124.6,215.9 L129.6,216.4 L134.1,214.8 L136.8,212.2 L138.9,208.5 L139.2,204.1 L137.6,199.4 L134.8,196.1 L131.2,194.5 Z";

    private LogoArt() {
    }

    static Path blueBrace() { return parse(BLUE_BRACE); }
    static Path blueLoop() { return parse(BLUE_LOOP); }
    static Path blueChevron() { return parse(BLUE_CHEVRON); }
    static Path blueUnderscore() { return parse(BLUE_UNDERSCORE); }
    static Path orangeHook() { return parse(ORANGE_HOOK); }
    static Path orangeDot() { return parse(ORANGE_DOT); }

    static Path[] bluePaths() {
        return new Path[]{blueBrace(), blueLoop(), blueChevron(), blueUnderscore()};
    }

    static Path[] orangePaths() {
        return new Path[]{orangeHook(), orangeDot()};
    }

    static void drawBlue(Canvas canvas, Paint paint) {
        paint.setStyle(Paint.Style.FILL);
        for (Path p : bluePaths()) {
            canvas.drawPath(p, paint);
        }
    }

    static void drawOrange(Canvas canvas, Paint paint) {
        paint.setStyle(Paint.Style.FILL);
        for (Path p : orangePaths()) {
            canvas.drawPath(p, paint);
        }
    }

    static void drawTile(Canvas canvas, Paint paint, float inset) {
        RectF rect = new RectF(inset, inset, VIEW - inset, VIEW - inset);
        float radius = Math.max(0f, TILE_RADIUS - inset);
        canvas.drawRoundRect(rect, radius, radius, paint);
    }

    private static Path parse(String data) {
        Path path = PathParser.createPathFromPathData(data);
        return path != null ? path : new Path();
    }
}
