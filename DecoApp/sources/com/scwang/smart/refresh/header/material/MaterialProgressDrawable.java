package com.scwang.smart.refresh.header.material;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class MaterialProgressDrawable extends Drawable implements Animatable {
    private static final byte A = 10;
    private static final byte B = 5;
    private static final float C = 5.0f;
    private static final byte D = 12;
    private static final byte E = 6;
    private static final float F = 0.8f;

    /* renamed from: j  reason: collision with root package name */
    private static final Interpolator f27843j = new LinearInterpolator();

    /* renamed from: k  reason: collision with root package name */
    static final Interpolator f27844k = new androidx.interpolator.view.animation.b();

    /* renamed from: l  reason: collision with root package name */
    private static final float f27845l = 1080.0f;

    /* renamed from: m  reason: collision with root package name */
    public static final byte f27846m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final byte f27847n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final byte f27848o = 40;

    /* renamed from: p  reason: collision with root package name */
    private static final float f27849p = 8.75f;

    /* renamed from: q  reason: collision with root package name */
    private static final float f27850q = 2.5f;

    /* renamed from: r  reason: collision with root package name */
    private static final byte f27851r = 56;

    /* renamed from: s  reason: collision with root package name */
    private static final float f27852s = 12.5f;

    /* renamed from: t  reason: collision with root package name */
    private static final float f27853t = 3.0f;

    /* renamed from: u  reason: collision with root package name */
    private static final int[] f27854u = {-16777216};

    /* renamed from: v  reason: collision with root package name */
    private static final float f27855v = 0.75f;

    /* renamed from: w  reason: collision with root package name */
    private static final float f27856w = 0.5f;

    /* renamed from: x  reason: collision with root package name */
    private static final float f27857x = 0.5f;

    /* renamed from: y  reason: collision with root package name */
    private static final int f27858y = 1332;

    /* renamed from: z  reason: collision with root package name */
    private static final byte f27859z = 5;

    /* renamed from: a  reason: collision with root package name */
    private final List<Animation> f27860a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final c f27861b = new c();

    /* renamed from: c  reason: collision with root package name */
    private float f27862c;

    /* renamed from: d  reason: collision with root package name */
    private View f27863d;

    /* renamed from: e  reason: collision with root package name */
    private Animation f27864e;

    /* renamed from: f  reason: collision with root package name */
    float f27865f;

    /* renamed from: g  reason: collision with root package name */
    private float f27866g;

    /* renamed from: h  reason: collision with root package name */
    private float f27867h;

    /* renamed from: i  reason: collision with root package name */
    boolean f27868i;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProgressDrawableSize {
    }

    class a extends Animation {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f27869a;

        a(c cVar) {
            this.f27869a = cVar;
        }

        public void applyTransformation(float f10, Transformation transformation) {
            MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
            if (materialProgressDrawable.f27868i) {
                materialProgressDrawable.a(f10, this.f27869a);
                return;
            }
            float f11 = materialProgressDrawable.f(this.f27869a);
            c cVar = this.f27869a;
            float f12 = cVar.f27884l;
            float f13 = cVar.f27883k;
            float f14 = cVar.f27885m;
            MaterialProgressDrawable.this.o(f10, cVar);
            if (f10 <= 0.5f) {
                this.f27869a.f27876d = f13 + ((0.8f - f11) * MaterialProgressDrawable.f27844k.getInterpolation(f10 / 0.5f));
            }
            if (f10 > 0.5f) {
                this.f27869a.f27877e = f12 + ((0.8f - f11) * MaterialProgressDrawable.f27844k.getInterpolation((f10 - 0.5f) / 0.5f));
            }
            MaterialProgressDrawable.this.i(f14 + (0.25f * f10));
            MaterialProgressDrawable materialProgressDrawable2 = MaterialProgressDrawable.this;
            materialProgressDrawable2.j((f10 * 216.0f) + ((materialProgressDrawable2.f27865f / 5.0f) * MaterialProgressDrawable.f27845l));
        }
    }

    class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f27871a;

        b(c cVar) {
            this.f27871a = cVar;
        }

        public void onAnimationEnd(Animation animation) {
        }

        public void onAnimationRepeat(Animation animation) {
            this.f27871a.j();
            this.f27871a.f();
            c cVar = this.f27871a;
            cVar.f27876d = cVar.f27877e;
            MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
            if (materialProgressDrawable.f27868i) {
                materialProgressDrawable.f27868i = false;
                animation.setDuration(1332);
                MaterialProgressDrawable.this.n(false);
                return;
            }
            materialProgressDrawable.f27865f = (materialProgressDrawable.f27865f + 1.0f) % 5.0f;
        }

        public void onAnimationStart(Animation animation) {
            MaterialProgressDrawable.this.f27865f = 0.0f;
        }
    }

    private class c {

        /* renamed from: a  reason: collision with root package name */
        final RectF f27873a = new RectF();

        /* renamed from: b  reason: collision with root package name */
        final Paint f27874b;

        /* renamed from: c  reason: collision with root package name */
        final Paint f27875c;

        /* renamed from: d  reason: collision with root package name */
        float f27876d;

        /* renamed from: e  reason: collision with root package name */
        float f27877e;

        /* renamed from: f  reason: collision with root package name */
        float f27878f;

        /* renamed from: g  reason: collision with root package name */
        float f27879g;

        /* renamed from: h  reason: collision with root package name */
        float f27880h;

        /* renamed from: i  reason: collision with root package name */
        int[] f27881i;

        /* renamed from: j  reason: collision with root package name */
        int f27882j;

        /* renamed from: k  reason: collision with root package name */
        float f27883k;

        /* renamed from: l  reason: collision with root package name */
        float f27884l;

        /* renamed from: m  reason: collision with root package name */
        float f27885m;

        /* renamed from: n  reason: collision with root package name */
        boolean f27886n;

        /* renamed from: o  reason: collision with root package name */
        Path f27887o;

        /* renamed from: p  reason: collision with root package name */
        float f27888p;

        /* renamed from: q  reason: collision with root package name */
        double f27889q;

        /* renamed from: r  reason: collision with root package name */
        int f27890r;

        /* renamed from: s  reason: collision with root package name */
        int f27891s;

        /* renamed from: t  reason: collision with root package name */
        int f27892t;

        c() {
            Paint paint = new Paint();
            this.f27874b = paint;
            Paint paint2 = new Paint();
            this.f27875c = paint2;
            this.f27876d = 0.0f;
            this.f27877e = 0.0f;
            this.f27878f = 0.0f;
            this.f27879g = 5.0f;
            this.f27880h = MaterialProgressDrawable.f27850q;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        private void b(Canvas canvas, float f10, float f11, Rect rect) {
            if (this.f27886n) {
                Path path = this.f27887o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f27887o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f12 = ((float) (((int) this.f27880h) / 2)) * this.f27888p;
                float sin = (float) ((this.f27889q * Math.sin(0.0d)) + ((double) rect.exactCenterY()));
                this.f27887o.moveTo(0.0f, 0.0f);
                this.f27887o.lineTo(((float) this.f27890r) * this.f27888p, 0.0f);
                Path path3 = this.f27887o;
                float f13 = this.f27888p;
                path3.lineTo((((float) this.f27890r) * f13) / 2.0f, ((float) this.f27891s) * f13);
                this.f27887o.offset(((float) ((this.f27889q * Math.cos(0.0d)) + ((double) rect.exactCenterX()))) - f12, sin);
                this.f27887o.close();
                this.f27875c.setColor(this.f27892t);
                canvas.rotate((f10 + f11) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.f27887o, this.f27875c);
            }
        }

        private int d() {
            return (this.f27882j + 1) % this.f27881i.length;
        }

        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f27873a;
            rectF.set(rect);
            float f10 = this.f27880h;
            rectF.inset(f10, f10);
            float f11 = this.f27876d;
            float f12 = this.f27878f;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f27877e + f12) * 360.0f) - f13;
            if (f14 != 0.0f) {
                this.f27874b.setColor(this.f27892t);
                canvas.drawArc(rectF, f13, f14, false, this.f27874b);
            }
            b(canvas, f13, f14, rect);
        }

        public int c() {
            return this.f27881i[d()];
        }

        public int e() {
            return this.f27881i[this.f27882j];
        }

        public void f() {
            h(d());
        }

        public void g() {
            this.f27883k = 0.0f;
            this.f27884l = 0.0f;
            this.f27885m = 0.0f;
            this.f27876d = 0.0f;
            this.f27877e = 0.0f;
            this.f27878f = 0.0f;
        }

        public void h(int i10) {
            this.f27882j = i10;
            this.f27892t = this.f27881i[i10];
        }

        public void i(int i10, int i11) {
            float min = (float) Math.min(i10, i11);
            double d10 = this.f27889q;
            this.f27880h = (float) ((d10 <= 0.0d || min < 0.0f) ? Math.ceil((double) (this.f27879g / 2.0f)) : ((double) (min / 2.0f)) - d10);
        }

        public void j() {
            this.f27883k = this.f27876d;
            this.f27884l = this.f27877e;
            this.f27885m = this.f27878f;
        }
    }

    public MaterialProgressDrawable(View view) {
        this.f27863d = view;
        h(f27854u);
        p(1);
        m();
    }

    private int e(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) (((float) (((i11 >> 24) & 255) - i12)) * f10))) << 24) | ((i13 + ((int) (((float) (((i11 >> 16) & 255) - i13)) * f10))) << 16) | ((i14 + ((int) (((float) (((i11 >> 8) & 255) - i14)) * f10))) << 8) | (i15 + ((int) (f10 * ((float) ((i11 & 255) - i15)))));
    }

    private void k(int i10, int i11, float f10, float f11, float f12, float f13) {
        float f14 = Resources.getSystem().getDisplayMetrics().density;
        this.f27866g = ((float) i10) * f14;
        this.f27867h = ((float) i11) * f14;
        this.f27861b.h(0);
        float f15 = f11 * f14;
        this.f27861b.f27874b.setStrokeWidth(f15);
        c cVar = this.f27861b;
        cVar.f27879g = f15;
        cVar.f27889q = (double) (f10 * f14);
        cVar.f27890r = (int) (f12 * f14);
        cVar.f27891s = (int) (f13 * f14);
        cVar.i((int) this.f27866g, (int) this.f27867h);
        invalidateSelf();
    }

    private void m() {
        c cVar = this.f27861b;
        a aVar = new a(cVar);
        aVar.setRepeatCount(-1);
        aVar.setRepeatMode(1);
        aVar.setInterpolator(f27843j);
        aVar.setAnimationListener(new b(cVar));
        this.f27864e = aVar;
    }

    /* access modifiers changed from: package-private */
    public void a(float f10, c cVar) {
        o(f10, cVar);
        float f11 = f(cVar);
        float f12 = cVar.f27883k;
        float f13 = cVar.f27884l;
        l(f12 + (((f13 - f11) - f12) * f10), f13);
        float f14 = cVar.f27885m;
        i(f14 + ((((float) (Math.floor((double) (cVar.f27885m / 0.8f)) + 1.0d)) - f14) * f10));
    }

    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.rotate(this.f27862c, bounds.exactCenterX(), bounds.exactCenterY());
        this.f27861b.a(canvas, bounds);
        canvas.restoreToCount(save);
    }

    /* access modifiers changed from: package-private */
    public float f(c cVar) {
        return (float) Math.toRadians(((double) cVar.f27879g) / (cVar.f27889q * 6.283185307179586d));
    }

    public void g(float f10) {
        c cVar = this.f27861b;
        if (cVar.f27888p != f10) {
            cVar.f27888p = f10;
            invalidateSelf();
        }
    }

    public int getIntrinsicHeight() {
        return (int) this.f27867h;
    }

    public int getIntrinsicWidth() {
        return (int) this.f27866g;
    }

    public int getOpacity() {
        return -3;
    }

    public void h(@ColorInt int... iArr) {
        c cVar = this.f27861b;
        cVar.f27881i = iArr;
        cVar.h(0);
    }

    public void i(float f10) {
        this.f27861b.f27878f = f10;
        invalidateSelf();
    }

    public boolean isRunning() {
        List<Animation> list = this.f27860a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Animation animation = list.get(i10);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void j(float f10) {
        this.f27862c = f10;
        invalidateSelf();
    }

    public void l(float f10, float f11) {
        c cVar = this.f27861b;
        cVar.f27876d = f10;
        cVar.f27877e = f11;
        invalidateSelf();
    }

    public void n(boolean z10) {
        c cVar = this.f27861b;
        if (cVar.f27886n != z10) {
            cVar.f27886n = z10;
            invalidateSelf();
        }
    }

    /* access modifiers changed from: package-private */
    public void o(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.f27892t = e((f10 - 0.75f) / 0.25f, cVar.e(), cVar.c());
        }
    }

    public void p(int i10) {
        if (i10 == 0) {
            k(56, 56, f27852s, 3.0f, 12.0f, 6.0f);
        } else {
            k(40, 40, f27849p, f27850q, 10.0f, 5.0f);
        }
    }

    public void setAlpha(int i10) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f27861b.f27874b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void start() {
        long j10;
        Animation animation;
        this.f27864e.reset();
        this.f27861b.j();
        c cVar = this.f27861b;
        if (cVar.f27877e != cVar.f27876d) {
            this.f27868i = true;
            animation = this.f27864e;
            j10 = 666;
        } else {
            cVar.h(0);
            this.f27861b.g();
            animation = this.f27864e;
            j10 = 1332;
        }
        animation.setDuration(j10);
        this.f27863d.startAnimation(this.f27864e);
    }

    public void stop() {
        this.f27863d.clearAnimation();
        this.f27861b.h(0);
        this.f27861b.g();
        n(false);
        j(0.0f);
    }
}
