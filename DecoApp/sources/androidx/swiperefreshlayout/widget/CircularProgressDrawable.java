package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: g  reason: collision with root package name */
    private static final Interpolator f14315g = new LinearInterpolator();

    /* renamed from: h  reason: collision with root package name */
    private static final Interpolator f14316h = new androidx.interpolator.view.animation.b();

    /* renamed from: i  reason: collision with root package name */
    public static final int f14317i = 0;

    /* renamed from: j  reason: collision with root package name */
    private static final float f14318j = 11.0f;

    /* renamed from: k  reason: collision with root package name */
    private static final float f14319k = 3.0f;

    /* renamed from: l  reason: collision with root package name */
    private static final int f14320l = 12;

    /* renamed from: m  reason: collision with root package name */
    private static final int f14321m = 6;

    /* renamed from: n  reason: collision with root package name */
    public static final int f14322n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final float f14323o = 7.5f;

    /* renamed from: p  reason: collision with root package name */
    private static final float f14324p = 2.5f;

    /* renamed from: q  reason: collision with root package name */
    private static final int f14325q = 10;

    /* renamed from: r  reason: collision with root package name */
    private static final int f14326r = 5;

    /* renamed from: s  reason: collision with root package name */
    private static final int[] f14327s = {-16777216};

    /* renamed from: t  reason: collision with root package name */
    private static final float f14328t = 0.75f;

    /* renamed from: u  reason: collision with root package name */
    private static final float f14329u = 0.5f;

    /* renamed from: v  reason: collision with root package name */
    private static final int f14330v = 1332;

    /* renamed from: w  reason: collision with root package name */
    private static final float f14331w = 216.0f;

    /* renamed from: x  reason: collision with root package name */
    private static final float f14332x = 0.8f;

    /* renamed from: y  reason: collision with root package name */
    private static final float f14333y = 0.01f;

    /* renamed from: z  reason: collision with root package name */
    private static final float f14334z = 0.20999998f;

    /* renamed from: a  reason: collision with root package name */
    private final c f14335a;

    /* renamed from: b  reason: collision with root package name */
    private float f14336b;

    /* renamed from: c  reason: collision with root package name */
    private Resources f14337c;

    /* renamed from: d  reason: collision with root package name */
    private Animator f14338d;

    /* renamed from: e  reason: collision with root package name */
    float f14339e;

    /* renamed from: f  reason: collision with root package name */
    boolean f14340f;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ProgressDrawableSize {
    }

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f14341a;

        a(c cVar) {
            this.f14341a = cVar;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressDrawable.this.H(floatValue, this.f14341a);
            CircularProgressDrawable.this.e(floatValue, this.f14341a, false);
            CircularProgressDrawable.this.invalidateSelf();
        }
    }

    class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f14343a;

        b(c cVar) {
            this.f14343a = cVar;
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
            CircularProgressDrawable.this.e(1.0f, this.f14343a, true);
            this.f14343a.M();
            this.f14343a.v();
            CircularProgressDrawable circularProgressDrawable = CircularProgressDrawable.this;
            if (circularProgressDrawable.f14340f) {
                circularProgressDrawable.f14340f = false;
                animator.cancel();
                animator.setDuration(1332);
                animator.start();
                this.f14343a.I(false);
                return;
            }
            circularProgressDrawable.f14339e += 1.0f;
        }

        public void onAnimationStart(Animator animator) {
            CircularProgressDrawable.this.f14339e = 0.0f;
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        final RectF f14345a = new RectF();

        /* renamed from: b  reason: collision with root package name */
        final Paint f14346b;

        /* renamed from: c  reason: collision with root package name */
        final Paint f14347c;

        /* renamed from: d  reason: collision with root package name */
        final Paint f14348d;

        /* renamed from: e  reason: collision with root package name */
        float f14349e;

        /* renamed from: f  reason: collision with root package name */
        float f14350f;

        /* renamed from: g  reason: collision with root package name */
        float f14351g;

        /* renamed from: h  reason: collision with root package name */
        float f14352h;

        /* renamed from: i  reason: collision with root package name */
        int[] f14353i;

        /* renamed from: j  reason: collision with root package name */
        int f14354j;

        /* renamed from: k  reason: collision with root package name */
        float f14355k;

        /* renamed from: l  reason: collision with root package name */
        float f14356l;

        /* renamed from: m  reason: collision with root package name */
        float f14357m;

        /* renamed from: n  reason: collision with root package name */
        boolean f14358n;

        /* renamed from: o  reason: collision with root package name */
        Path f14359o;

        /* renamed from: p  reason: collision with root package name */
        float f14360p;

        /* renamed from: q  reason: collision with root package name */
        float f14361q;

        /* renamed from: r  reason: collision with root package name */
        int f14362r;

        /* renamed from: s  reason: collision with root package name */
        int f14363s;

        /* renamed from: t  reason: collision with root package name */
        int f14364t;

        /* renamed from: u  reason: collision with root package name */
        int f14365u;

        c() {
            Paint paint = new Paint();
            this.f14346b = paint;
            Paint paint2 = new Paint();
            this.f14347c = paint2;
            Paint paint3 = new Paint();
            this.f14348d = paint3;
            this.f14349e = 0.0f;
            this.f14350f = 0.0f;
            this.f14351g = 0.0f;
            this.f14352h = 5.0f;
            this.f14360p = 1.0f;
            this.f14364t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* access modifiers changed from: package-private */
        public void A(int i10) {
            this.f14348d.setColor(i10);
        }

        /* access modifiers changed from: package-private */
        public void B(float f10) {
            this.f14361q = f10;
        }

        /* access modifiers changed from: package-private */
        public void C(int i10) {
            this.f14365u = i10;
        }

        /* access modifiers changed from: package-private */
        public void D(ColorFilter colorFilter) {
            this.f14346b.setColorFilter(colorFilter);
        }

        /* access modifiers changed from: package-private */
        public void E(int i10) {
            this.f14354j = i10;
            this.f14365u = this.f14353i[i10];
        }

        /* access modifiers changed from: package-private */
        public void F(@NonNull int[] iArr) {
            this.f14353i = iArr;
            E(0);
        }

        /* access modifiers changed from: package-private */
        public void G(float f10) {
            this.f14350f = f10;
        }

        /* access modifiers changed from: package-private */
        public void H(float f10) {
            this.f14351g = f10;
        }

        /* access modifiers changed from: package-private */
        public void I(boolean z10) {
            if (this.f14358n != z10) {
                this.f14358n = z10;
            }
        }

        /* access modifiers changed from: package-private */
        public void J(float f10) {
            this.f14349e = f10;
        }

        /* access modifiers changed from: package-private */
        public void K(Paint.Cap cap) {
            this.f14346b.setStrokeCap(cap);
        }

        /* access modifiers changed from: package-private */
        public void L(float f10) {
            this.f14352h = f10;
            this.f14346b.setStrokeWidth(f10);
        }

        /* access modifiers changed from: package-private */
        public void M() {
            this.f14355k = this.f14349e;
            this.f14356l = this.f14350f;
            this.f14357m = this.f14351g;
        }

        /* access modifiers changed from: package-private */
        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f14345a;
            float f10 = this.f14361q;
            float f11 = (this.f14352h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                f11 = (((float) Math.min(rect.width(), rect.height())) / 2.0f) - Math.max((((float) this.f14362r) * this.f14360p) / 2.0f, this.f14352h / 2.0f);
            }
            rectF.set(((float) rect.centerX()) - f11, ((float) rect.centerY()) - f11, ((float) rect.centerX()) + f11, ((float) rect.centerY()) + f11);
            float f12 = this.f14349e;
            float f13 = this.f14351g;
            float f14 = (f12 + f13) * 360.0f;
            float f15 = ((this.f14350f + f13) * 360.0f) - f14;
            this.f14346b.setColor(this.f14365u);
            this.f14346b.setAlpha(this.f14364t);
            float f16 = this.f14352h / 2.0f;
            rectF.inset(f16, f16);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f14348d);
            float f17 = -f16;
            rectF.inset(f17, f17);
            canvas.drawArc(rectF, f14, f15, false, this.f14346b);
            b(canvas, f14, f15, rectF);
        }

        /* access modifiers changed from: package-private */
        public void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f14358n) {
                Path path = this.f14359o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f14359o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f14359o.moveTo(0.0f, 0.0f);
                this.f14359o.lineTo(((float) this.f14362r) * this.f14360p, 0.0f);
                Path path3 = this.f14359o;
                float f12 = this.f14360p;
                path3.lineTo((((float) this.f14362r) * f12) / 2.0f, ((float) this.f14363s) * f12);
                this.f14359o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((((float) this.f14362r) * this.f14360p) / 2.0f), rectF.centerY() + (this.f14352h / 2.0f));
                this.f14359o.close();
                this.f14347c.setColor(this.f14365u);
                this.f14347c.setAlpha(this.f14364t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f14359o, this.f14347c);
                canvas.restore();
            }
        }

        /* access modifiers changed from: package-private */
        public int c() {
            return this.f14364t;
        }

        /* access modifiers changed from: package-private */
        public float d() {
            return (float) this.f14363s;
        }

        /* access modifiers changed from: package-private */
        public float e() {
            return this.f14360p;
        }

        /* access modifiers changed from: package-private */
        public float f() {
            return (float) this.f14362r;
        }

        /* access modifiers changed from: package-private */
        public int g() {
            return this.f14348d.getColor();
        }

        /* access modifiers changed from: package-private */
        public float h() {
            return this.f14361q;
        }

        /* access modifiers changed from: package-private */
        public int[] i() {
            return this.f14353i;
        }

        /* access modifiers changed from: package-private */
        public float j() {
            return this.f14350f;
        }

        /* access modifiers changed from: package-private */
        public int k() {
            return this.f14353i[l()];
        }

        /* access modifiers changed from: package-private */
        public int l() {
            return (this.f14354j + 1) % this.f14353i.length;
        }

        /* access modifiers changed from: package-private */
        public float m() {
            return this.f14351g;
        }

        /* access modifiers changed from: package-private */
        public boolean n() {
            return this.f14358n;
        }

        /* access modifiers changed from: package-private */
        public float o() {
            return this.f14349e;
        }

        /* access modifiers changed from: package-private */
        public int p() {
            return this.f14353i[this.f14354j];
        }

        /* access modifiers changed from: package-private */
        public float q() {
            return this.f14356l;
        }

        /* access modifiers changed from: package-private */
        public float r() {
            return this.f14357m;
        }

        /* access modifiers changed from: package-private */
        public float s() {
            return this.f14355k;
        }

        /* access modifiers changed from: package-private */
        public Paint.Cap t() {
            return this.f14346b.getStrokeCap();
        }

        /* access modifiers changed from: package-private */
        public float u() {
            return this.f14352h;
        }

        /* access modifiers changed from: package-private */
        public void v() {
            E(l());
        }

        /* access modifiers changed from: package-private */
        public void w() {
            this.f14355k = 0.0f;
            this.f14356l = 0.0f;
            this.f14357m = 0.0f;
            J(0.0f);
            G(0.0f);
            H(0.0f);
        }

        /* access modifiers changed from: package-private */
        public void x(int i10) {
            this.f14364t = i10;
        }

        /* access modifiers changed from: package-private */
        public void y(float f10, float f11) {
            this.f14362r = (int) f10;
            this.f14363s = (int) f11;
        }

        /* access modifiers changed from: package-private */
        public void z(float f10) {
            if (f10 != this.f14360p) {
                this.f14360p = f10;
            }
        }
    }

    public CircularProgressDrawable(@NonNull Context context) {
        this.f14337c = ((Context) r.l(context)).getResources();
        c cVar = new c();
        this.f14335a = cVar;
        cVar.F(f14327s);
        E(f14324p);
        G();
    }

    private void A(float f10) {
        this.f14336b = f10;
    }

    private void B(float f10, float f11, float f12, float f13) {
        c cVar = this.f14335a;
        float f14 = this.f14337c.getDisplayMetrics().density;
        cVar.L(f11 * f14);
        cVar.B(f10 * f14);
        cVar.E(0);
        cVar.y(f12 * f14, f13 * f14);
    }

    private void G() {
        c cVar = this.f14335a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f14315g);
        ofFloat.addListener(new b(cVar));
        this.f14338d = ofFloat;
    }

    private void a(float f10, c cVar) {
        H(f10, cVar);
        cVar.J(cVar.s() + (((cVar.q() - f14333y) - cVar.s()) * f10));
        cVar.G(cVar.q());
        cVar.H(cVar.r() + ((((float) (Math.floor((double) (cVar.r() / 0.8f)) + 1.0d)) - cVar.r()) * f10));
    }

    private int f(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) (((float) (((i11 >> 24) & 255) - i12)) * f10))) << 24) | ((i13 + ((int) (((float) (((i11 >> 16) & 255) - i13)) * f10))) << 16) | ((i14 + ((int) (((float) (((i11 >> 8) & 255) - i14)) * f10))) << 8) | (i15 + ((int) (f10 * ((float) ((i11 & 255) - i15)))));
    }

    private float p() {
        return this.f14336b;
    }

    public void C(float f10, float f11) {
        this.f14335a.J(f10);
        this.f14335a.G(f11);
        invalidateSelf();
    }

    public void D(@NonNull Paint.Cap cap) {
        this.f14335a.K(cap);
        invalidateSelf();
    }

    public void E(float f10) {
        this.f14335a.L(f10);
        invalidateSelf();
    }

    public void F(int i10) {
        float f10;
        float f11;
        float f12;
        float f13;
        if (i10 == 0) {
            f10 = 12.0f;
            f13 = 6.0f;
            f12 = f14318j;
            f11 = 3.0f;
        } else {
            f10 = 10.0f;
            f13 = 5.0f;
            f12 = f14323o;
            f11 = f14324p;
        }
        B(f12, f11, f10, f13);
        invalidateSelf();
    }

    /* access modifiers changed from: package-private */
    public void H(float f10, c cVar) {
        cVar.C(f10 > 0.75f ? f((f10 - 0.75f) / 0.25f, cVar.p(), cVar.k()) : cVar.p());
    }

    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f14336b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f14335a.a(canvas, bounds);
        canvas.restore();
    }

    /* access modifiers changed from: package-private */
    public void e(float f10, c cVar, boolean z10) {
        float f11;
        float f12;
        if (this.f14340f) {
            a(f10, cVar);
        } else if (f10 != 1.0f || z10) {
            float r10 = cVar.r();
            if (f10 < 0.5f) {
                f11 = cVar.s();
                f12 = (f14316h.getInterpolation(f10 / 0.5f) * 0.79f) + f14333y + f11;
            } else {
                float s10 = cVar.s() + 0.79f;
                float f13 = s10;
                f11 = s10 - (((1.0f - f14316h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + f14333y);
                f12 = f13;
            }
            float f14 = r10 + (f14334z * f10);
            float f15 = (f10 + this.f14339e) * f14331w;
            cVar.J(f11);
            cVar.G(f12);
            cVar.H(f14);
            A(f15);
        }
    }

    public boolean g() {
        return this.f14335a.n();
    }

    public int getAlpha() {
        return this.f14335a.c();
    }

    public int getOpacity() {
        return -3;
    }

    public float h() {
        return this.f14335a.d();
    }

    public float i() {
        return this.f14335a.e();
    }

    public boolean isRunning() {
        return this.f14338d.isRunning();
    }

    public float j() {
        return this.f14335a.f();
    }

    public int k() {
        return this.f14335a.g();
    }

    public float l() {
        return this.f14335a.h();
    }

    @NonNull
    public int[] m() {
        return this.f14335a.i();
    }

    public float n() {
        return this.f14335a.j();
    }

    public float o() {
        return this.f14335a.m();
    }

    public float q() {
        return this.f14335a.o();
    }

    @NonNull
    public Paint.Cap r() {
        return this.f14335a.t();
    }

    public float s() {
        return this.f14335a.u();
    }

    public void setAlpha(int i10) {
        this.f14335a.x(i10);
        invalidateSelf();
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f14335a.D(colorFilter);
        invalidateSelf();
    }

    public void start() {
        long j10;
        Animator animator;
        this.f14338d.cancel();
        this.f14335a.M();
        if (this.f14335a.j() != this.f14335a.o()) {
            this.f14340f = true;
            animator = this.f14338d;
            j10 = 666;
        } else {
            this.f14335a.E(0);
            this.f14335a.w();
            animator = this.f14338d;
            j10 = 1332;
        }
        animator.setDuration(j10);
        this.f14338d.start();
    }

    public void stop() {
        this.f14338d.cancel();
        A(0.0f);
        this.f14335a.I(false);
        this.f14335a.E(0);
        this.f14335a.w();
        invalidateSelf();
    }

    public void t(float f10, float f11) {
        this.f14335a.y(f10, f11);
        invalidateSelf();
    }

    public void u(boolean z10) {
        this.f14335a.I(z10);
        invalidateSelf();
    }

    public void v(float f10) {
        this.f14335a.z(f10);
        invalidateSelf();
    }

    public void w(int i10) {
        this.f14335a.A(i10);
        invalidateSelf();
    }

    public void x(float f10) {
        this.f14335a.B(f10);
        invalidateSelf();
    }

    public void y(@NonNull int... iArr) {
        this.f14335a.F(iArr);
        this.f14335a.E(0);
        invalidateSelf();
    }

    public void z(float f10) {
        this.f14335a.H(f10);
        invalidateSelf();
    }
}
