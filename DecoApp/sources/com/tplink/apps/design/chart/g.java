package com.tplink.apps.design.chart;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.airbnb.lottie.utils.j;
import com.github.mikephil.charting.formatter.d;
import com.github.mikephil.charting.formatter.l;
import com.tplink.base.lib.c;
import io.netty.util.internal.StringUtil;
import java.util.List;
import kotlin.time.f;
import net.posick.mdns.net.b;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    private static DisplayMetrics f29532a = null;

    /* renamed from: b  reason: collision with root package name */
    private static int f29533b = 50;

    /* renamed from: c  reason: collision with root package name */
    private static int f29534c = 8000;

    /* renamed from: d  reason: collision with root package name */
    public static final double f29535d = 0.017453292519943295d;

    /* renamed from: e  reason: collision with root package name */
    public static final float f29536e = 0.017453292f;

    /* renamed from: f  reason: collision with root package name */
    public static final double f29537f = Double.longBitsToDouble(1);

    /* renamed from: g  reason: collision with root package name */
    public static final float f29538g = Float.intBitsToFloat(1);

    /* renamed from: h  reason: collision with root package name */
    private static Rect f29539h = new Rect();

    /* renamed from: i  reason: collision with root package name */
    private static Paint.FontMetrics f29540i = new Paint.FontMetrics();

    /* renamed from: j  reason: collision with root package name */
    private static Rect f29541j = new Rect();

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f29542k = {1, 10, 100, 1000, 10000, b.f93173o, f.f92937a, c.f45056b, 100000000, j.f17219a};

    /* renamed from: l  reason: collision with root package name */
    private static l f29543l = q();

    /* renamed from: m  reason: collision with root package name */
    private static Rect f29544m = new Rect();

    /* renamed from: n  reason: collision with root package name */
    private static Rect f29545n = new Rect();

    /* renamed from: o  reason: collision with root package name */
    private static Paint.FontMetrics f29546o = new Paint.FontMetrics();

    public static com.github.mikephil.charting.utils.g A(com.github.mikephil.charting.utils.g gVar, float f10, float f11) {
        com.github.mikephil.charting.utils.g c10 = com.github.mikephil.charting.utils.g.c(0.0f, 0.0f);
        B(gVar, f10, f11, c10);
        return c10;
    }

    public static void B(com.github.mikephil.charting.utils.g gVar, float f10, float f11, com.github.mikephil.charting.utils.g gVar2) {
        double d10 = (double) f10;
        double d11 = (double) f11;
        gVar2.f20847c = (float) (((double) gVar.f20847c) + (Math.cos(Math.toRadians(d11)) * d10));
        gVar2.f20848d = (float) (((double) gVar.f20848d) + (d10 * Math.sin(Math.toRadians(d11))));
    }

    public static int C() {
        return Build.VERSION.SDK_INT;
    }

    public static com.github.mikephil.charting.utils.c D(float f10, float f11, float f12) {
        return F(f10, f11, f12 * 0.017453292f);
    }

    public static com.github.mikephil.charting.utils.c E(com.github.mikephil.charting.utils.c cVar, float f10) {
        return F(cVar.f20839c, cVar.f20840d, f10 * 0.017453292f);
    }

    public static com.github.mikephil.charting.utils.c F(float f10, float f11, float f12) {
        double d10 = (double) f12;
        return com.github.mikephil.charting.utils.c.b(Math.abs(((float) Math.cos(d10)) * f10) + Math.abs(((float) Math.sin(d10)) * f11), Math.abs(f10 * ((float) Math.sin(d10))) + Math.abs(f11 * ((float) Math.cos(d10))));
    }

    public static com.github.mikephil.charting.utils.c G(com.github.mikephil.charting.utils.c cVar, float f10) {
        return F(cVar.f20839c, cVar.f20840d, f10);
    }

    public static void H(Context context) {
        if (context == null) {
            f29533b = ViewConfiguration.getMinimumFlingVelocity();
            f29534c = ViewConfiguration.getMaximumFlingVelocity();
            Log.e("MPChartLib-Utils", "Utils.init(...) PROVIDED CONTEXT OBJECT IS NULL");
            return;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        f29533b = viewConfiguration.getScaledMinimumFlingVelocity();
        f29534c = viewConfiguration.getScaledMaximumFlingVelocity();
        f29532a = context.getResources().getDisplayMetrics();
    }

    @Deprecated
    public static void I(Resources resources) {
        f29532a = resources.getDisplayMetrics();
        f29533b = ViewConfiguration.getMinimumFlingVelocity();
        f29534c = ViewConfiguration.getMaximumFlingVelocity();
    }

    public static double J(double d10) {
        if (d10 == Double.POSITIVE_INFINITY) {
            return d10;
        }
        double d11 = d10 + 0.0d;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d11) + (d11 >= 0.0d ? 1 : -1));
    }

    @SuppressLint({"NewApi"})
    public static void K(View view) {
        view.postInvalidateOnAnimation();
    }

    public static float L(double d10) {
        if (Double.isInfinite(d10) || Double.isNaN(d10) || d10 == 0.0d) {
            return 0.0f;
        }
        float pow = (float) Math.pow(10.0d, (double) (1 - ((int) ((float) Math.ceil((double) ((float) Math.log10(d10 < 0.0d ? -d10 : d10)))))));
        return ((float) Math.round(d10 * ((double) pow))) / pow;
    }

    public static void M(MotionEvent motionEvent, VelocityTracker velocityTracker) {
        velocityTracker.computeCurrentVelocity(1000, (float) f29534c);
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float xVelocity = velocityTracker.getXVelocity(pointerId);
        float yVelocity = velocityTracker.getYVelocity(pointerId);
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            if (i10 != actionIndex) {
                int pointerId2 = motionEvent.getPointerId(i10);
                if ((velocityTracker.getXVelocity(pointerId2) * xVelocity) + (velocityTracker.getYVelocity(pointerId2) * yVelocity) < 0.0f) {
                    velocityTracker.clear();
                    return;
                }
            }
        }
    }

    public static int a(Paint paint, String str) {
        Rect rect = f29539h;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public static com.github.mikephil.charting.utils.c b(Paint paint, String str) {
        com.github.mikephil.charting.utils.c b10 = com.github.mikephil.charting.utils.c.b(0.0f, 0.0f);
        c(paint, str, b10);
        return b10;
    }

    public static void c(Paint paint, String str, com.github.mikephil.charting.utils.c cVar) {
        Rect rect = f29541j;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        cVar.f20839c = (float) rect.width();
        cVar.f20840d = (float) rect.height();
    }

    public static int d(Paint paint, String str) {
        return (int) paint.measureText(str);
    }

    public static float e(float f10) {
        DisplayMetrics displayMetrics = f29532a;
        if (displayMetrics != null) {
            return f10 * displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertDpToPixel(...). Otherwise conversion does not take place.");
        return f10;
    }

    public static int[] f(List<Integer> list) {
        int[] iArr = new int[list.size()];
        i(list, iArr);
        return iArr;
    }

    public static float g(float f10) {
        DisplayMetrics displayMetrics = f29532a;
        if (displayMetrics != null) {
            return f10 / displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertPixelsToDp(...). Otherwise conversion does not take place.");
        return f10;
    }

    public static String[] h(List<String> list) {
        int size = list.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = list.get(i10);
        }
        return strArr;
    }

    public static void i(List<Integer> list, int[] iArr) {
        int length = iArr.length < list.size() ? iArr.length : list.size();
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = list.get(i10).intValue();
        }
    }

    public static void j(List<String> list, String[] strArr) {
        int length = strArr.length < list.size() ? strArr.length : list.size();
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = list.get(i10);
        }
    }

    public static void k(Canvas canvas, Drawable drawable, int i10, int i11, int i12, int i13) {
        com.github.mikephil.charting.utils.g b10 = com.github.mikephil.charting.utils.g.b();
        b10.f20847c = (float) (i10 - (i12 / 2));
        b10.f20848d = (float) (i11 - (i13 / 2));
        drawable.copyBounds(f29544m);
        Rect rect = f29544m;
        int i14 = rect.left;
        int i15 = rect.top;
        drawable.setBounds(i14, i15, i14 + i12, i12 + i15);
        int save = canvas.save();
        canvas.translate(b10.f20847c, b10.f20848d);
        drawable.draw(canvas);
        canvas.restoreToCount(save);
    }

    public static void l(Canvas canvas, StaticLayout staticLayout, float f10, float f11, TextPaint textPaint, com.github.mikephil.charting.utils.g gVar, float f12) {
        float f13;
        float f14;
        float fontMetrics = textPaint.getFontMetrics(f29546o);
        float width = (float) staticLayout.getWidth();
        float lineCount = ((float) staticLayout.getLineCount()) * fontMetrics;
        float f15 = 0.0f - ((float) f29545n.left);
        float f16 = lineCount + 0.0f;
        Paint.Align textAlign = textPaint.getTextAlign();
        textPaint.setTextAlign(Paint.Align.LEFT);
        if (f12 != 0.0f) {
            f14 = f15 - (width * 0.5f);
            f13 = f16 - (lineCount * 0.5f);
            if (!(gVar.f20847c == 0.5f && gVar.f20848d == 0.5f)) {
                com.github.mikephil.charting.utils.c D = D(width, lineCount, f12);
                f10 -= D.f20839c * (gVar.f20847c - 0.5f);
                f11 -= D.f20840d * (gVar.f20848d - 0.5f);
                com.github.mikephil.charting.utils.c.c(D);
            }
            canvas.save();
            canvas.translate(f10, f11);
            canvas.rotate(f12);
        } else {
            float f17 = gVar.f20847c;
            if (!(f17 == 0.0f && gVar.f20848d == 0.0f)) {
                f15 -= width * f17;
                f16 -= lineCount * gVar.f20848d;
            }
            f14 = f15 + f10;
            f13 = f16 + f11;
            canvas.save();
        }
        canvas.translate(f14, f13);
        staticLayout.draw(canvas);
        canvas.restore();
        textPaint.setTextAlign(textAlign);
    }

    public static void m(Canvas canvas, String str, float f10, float f11, TextPaint textPaint, com.github.mikephil.charting.utils.c cVar, com.github.mikephil.charting.utils.g gVar, float f12) {
        TextPaint textPaint2 = textPaint;
        l(canvas, new StaticLayout(str, 0, str.length(), textPaint2, (int) Math.max(Math.ceil((double) cVar.f20839c), 1.0d), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), f10, f11, textPaint2, gVar, f12);
    }

    public static void n(Canvas canvas, String str, float f10, float f11, Paint paint, com.github.mikephil.charting.utils.g gVar, float f12) {
        float fontMetrics = paint.getFontMetrics(f29546o);
        paint.getTextBounds(str, 0, str.length(), f29545n);
        float f13 = 0.0f - ((float) f29545n.left);
        float f14 = (-f29546o.ascent) + 0.0f;
        Paint.Align textAlign = paint.getTextAlign();
        paint.setTextAlign(Paint.Align.LEFT);
        if (f12 != 0.0f) {
            float width = f13 - (((float) f29545n.width()) * 0.5f);
            float f15 = f14 - (fontMetrics * 0.5f);
            if (!(gVar.f20847c == 0.5f && gVar.f20848d == 0.5f)) {
                com.github.mikephil.charting.utils.c D = D((float) f29545n.width(), fontMetrics, f12);
                f10 -= D.f20839c * (gVar.f20847c - 0.5f);
                f11 -= D.f20840d * (gVar.f20848d - 0.5f);
                com.github.mikephil.charting.utils.c.c(D);
            }
            canvas.save();
            canvas.translate(f10, f11);
            canvas.rotate(f12);
            canvas.drawText(str, width, f15, paint);
            canvas.restore();
        } else {
            if (!(gVar.f20847c == 0.0f && gVar.f20848d == 0.0f)) {
                f13 -= ((float) f29545n.width()) * gVar.f20847c;
                f14 -= fontMetrics * gVar.f20848d;
            }
            canvas.drawText(str, f13 + f10, f14 + f11, paint);
        }
        paint.setTextAlign(textAlign);
    }

    public static String o(float f10, int i10, boolean z10) {
        return p(f10, i10, z10, '.');
    }

    public static String p(float f10, int i10, boolean z10, char c10) {
        boolean z11;
        float f11 = f10;
        char[] cArr = new char[35];
        if (f11 == 0.0f) {
            return "0";
        }
        int i11 = 0;
        boolean z12 = f11 < 1.0f && f11 > -1.0f;
        if (f11 < 0.0f) {
            f11 = -f11;
            z11 = true;
        } else {
            z11 = false;
        }
        int[] iArr = f29542k;
        int i12 = i10;
        int length = i12 > iArr.length ? iArr.length - 1 : i12;
        long round = (long) Math.round(f11 * ((float) iArr[length]));
        int i13 = 34;
        boolean z13 = false;
        while (true) {
            if (round == 0 && i11 >= length + 1) {
                break;
            }
            round /= 10;
            int i14 = i13 - 1;
            cArr[i13] = (char) (((int) (round % 10)) + 48);
            i11++;
            if (i11 == length) {
                i13 = i14 - 1;
                cArr[i14] = StringUtil.COMMA;
                i11++;
                z13 = true;
            } else {
                if (z10 && round != 0 && i11 > length) {
                    int i15 = (i11 - length) % 4;
                    if (z13) {
                        if (i15 == 0) {
                            i13 = i14 - 1;
                            cArr[i14] = c10;
                        }
                    } else if (i15 == 3) {
                        i13 = i14 - 1;
                        cArr[i14] = c10;
                    }
                    i11++;
                }
                i13 = i14;
            }
        }
        if (z12) {
            cArr[i13] = '0';
            i11++;
            i13--;
        }
        if (z11) {
            cArr[i13] = org.apache.commons.codec.language.l.f94698d;
            i11++;
        }
        int i16 = 35 - i11;
        return String.valueOf(cArr, i16, 35 - i16);
    }

    private static l q() {
        return new d(1);
    }

    public static int r(float f10) {
        float L = L((double) f10);
        if (Float.isInfinite(L)) {
            return 0;
        }
        return ((int) Math.ceil(-Math.log10((double) L))) + 2;
    }

    public static l s() {
        return f29543l;
    }

    public static float t(Paint paint) {
        return u(paint, f29540i);
    }

    public static float u(Paint paint, Paint.FontMetrics fontMetrics) {
        paint.getFontMetrics(fontMetrics);
        return fontMetrics.descent - fontMetrics.ascent;
    }

    public static float v(Paint paint) {
        return w(paint, f29540i);
    }

    public static float w(Paint paint, Paint.FontMetrics fontMetrics) {
        paint.getFontMetrics(fontMetrics);
        return (fontMetrics.ascent - fontMetrics.top) + fontMetrics.bottom;
    }

    public static int x() {
        return f29534c;
    }

    public static int y() {
        return f29533b;
    }

    public static float z(float f10) {
        while (f10 < 0.0f) {
            f10 += 360.0f;
        }
        return f10 % 360.0f;
    }
}
