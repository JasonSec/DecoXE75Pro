package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.d;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class DrawerArrowDrawable extends Drawable {

    /* renamed from: m  reason: collision with root package name */
    public static final int f513m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f514n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f515o = 2;

    /* renamed from: p  reason: collision with root package name */
    public static final int f516p = 3;

    /* renamed from: q  reason: collision with root package name */
    private static final float f517q = ((float) Math.toRadians(45.0d));

    /* renamed from: a  reason: collision with root package name */
    private final Paint f518a;

    /* renamed from: b  reason: collision with root package name */
    private float f519b;

    /* renamed from: c  reason: collision with root package name */
    private float f520c;

    /* renamed from: d  reason: collision with root package name */
    private float f521d;

    /* renamed from: e  reason: collision with root package name */
    private float f522e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f523f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f524g = new Path();

    /* renamed from: h  reason: collision with root package name */
    private final int f525h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f526i = false;

    /* renamed from: j  reason: collision with root package name */
    private float f527j;

    /* renamed from: k  reason: collision with root package name */
    private float f528k;

    /* renamed from: l  reason: collision with root package name */
    private int f529l = 2;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ArrowDirection {
    }

    public DrawerArrowDrawable(Context context) {
        Paint paint = new Paint();
        this.f518a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, a.m.DrawerArrowToggle, a.b.drawerArrowStyle, a.l.Base_Widget_AppCompat_DrawerArrowToggle);
        p(obtainStyledAttributes.getColor(a.m.DrawerArrowToggle_color, 0));
        o(obtainStyledAttributes.getDimension(a.m.DrawerArrowToggle_thickness, 0.0f));
        s(obtainStyledAttributes.getBoolean(a.m.DrawerArrowToggle_spinBars, true));
        r((float) Math.round(obtainStyledAttributes.getDimension(a.m.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.f525h = obtainStyledAttributes.getDimensionPixelSize(a.m.DrawerArrowToggle_drawableSize, 0);
        this.f520c = (float) Math.round(obtainStyledAttributes.getDimension(a.m.DrawerArrowToggle_barLength, 0.0f));
        this.f519b = (float) Math.round(obtainStyledAttributes.getDimension(a.m.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f521d = obtainStyledAttributes.getDimension(a.m.DrawerArrowToggle_arrowShaftLength, 0.0f);
        obtainStyledAttributes.recycle();
    }

    private static float k(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public float a() {
        return this.f519b;
    }

    public float b() {
        return this.f521d;
    }

    public float c() {
        return this.f520c;
    }

    public float d() {
        return this.f518a.getStrokeWidth();
    }

    public void draw(Canvas canvas) {
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        int i10 = this.f529l;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? d.f(this) == 0 : d.f(this) == 1))) {
            z10 = true;
        }
        float f10 = this.f519b;
        float k10 = k(this.f520c, (float) Math.sqrt((double) (f10 * f10 * 2.0f)), this.f527j);
        float k11 = k(this.f520c, this.f521d, this.f527j);
        float round = (float) Math.round(k(0.0f, this.f528k, this.f527j));
        float k12 = k(0.0f, f517q, this.f527j);
        double d10 = (double) k10;
        float k13 = k(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f527j);
        double d11 = (double) k12;
        boolean z11 = z10;
        float round2 = (float) Math.round(Math.cos(d11) * d10);
        float round3 = (float) Math.round(d10 * Math.sin(d11));
        this.f524g.rewind();
        float k14 = k(this.f522e + this.f518a.getStrokeWidth(), -this.f528k, this.f527j);
        float f11 = (-k11) / 2.0f;
        this.f524g.moveTo(f11 + round, 0.0f);
        this.f524g.rLineTo(k11 - (round * 2.0f), 0.0f);
        this.f524g.moveTo(f11, k14);
        this.f524g.rLineTo(round2, round3);
        this.f524g.moveTo(f11, -k14);
        this.f524g.rLineTo(round2, -round3);
        this.f524g.close();
        canvas.save();
        float strokeWidth = this.f518a.getStrokeWidth();
        float height = ((float) bounds.height()) - (3.0f * strokeWidth);
        float f12 = this.f522e;
        canvas2.translate((float) bounds.centerX(), ((float) ((((int) (height - (2.0f * f12))) / 4) * 2)) + (strokeWidth * 1.5f) + f12);
        if (this.f523f) {
            canvas2.rotate(k13 * ((float) (this.f526i ^ z11 ? -1 : 1)));
        } else if (z11) {
            canvas2.rotate(180.0f);
        }
        canvas2.drawPath(this.f524g, this.f518a);
        canvas.restore();
    }

    @ColorInt
    public int e() {
        return this.f518a.getColor();
    }

    public int f() {
        return this.f529l;
    }

    public float g() {
        return this.f522e;
    }

    public int getIntrinsicHeight() {
        return this.f525h;
    }

    public int getIntrinsicWidth() {
        return this.f525h;
    }

    public int getOpacity() {
        return -3;
    }

    public final Paint h() {
        return this.f518a;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float i() {
        return this.f527j;
    }

    public boolean j() {
        return this.f523f;
    }

    public void l(float f10) {
        if (this.f519b != f10) {
            this.f519b = f10;
            invalidateSelf();
        }
    }

    public void m(float f10) {
        if (this.f521d != f10) {
            this.f521d = f10;
            invalidateSelf();
        }
    }

    public void n(float f10) {
        if (this.f520c != f10) {
            this.f520c = f10;
            invalidateSelf();
        }
    }

    public void o(float f10) {
        if (this.f518a.getStrokeWidth() != f10) {
            this.f518a.setStrokeWidth(f10);
            this.f528k = (float) (((double) (f10 / 2.0f)) * Math.cos((double) f517q));
            invalidateSelf();
        }
    }

    public void p(@ColorInt int i10) {
        if (i10 != this.f518a.getColor()) {
            this.f518a.setColor(i10);
            invalidateSelf();
        }
    }

    public void q(int i10) {
        if (i10 != this.f529l) {
            this.f529l = i10;
            invalidateSelf();
        }
    }

    public void r(float f10) {
        if (f10 != this.f522e) {
            this.f522e = f10;
            invalidateSelf();
        }
    }

    public void s(boolean z10) {
        if (this.f523f != z10) {
            this.f523f = z10;
            invalidateSelf();
        }
    }

    public void setAlpha(int i10) {
        if (i10 != this.f518a.getAlpha()) {
            this.f518a.setAlpha(i10);
            invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f518a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.f527j != f10) {
            this.f527j = f10;
            invalidateSelf();
        }
    }

    public void t(boolean z10) {
        if (this.f526i != z10) {
            this.f526i = z10;
            invalidateSelf();
        }
    }
}
