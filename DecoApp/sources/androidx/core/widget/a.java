package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

public abstract class a implements View.OnTouchListener {
    private static final int A = 315;
    private static final int B = 1575;
    private static final float C = Float.MAX_VALUE;
    private static final float D = 0.2f;
    private static final float E = 1.0f;
    private static final int F = ViewConfiguration.getTapTimeout();
    private static final int G = 500;
    private static final int H = 500;

    /* renamed from: r  reason: collision with root package name */
    public static final float f10074r = 0.0f;

    /* renamed from: s  reason: collision with root package name */
    public static final float f10075s = Float.MAX_VALUE;

    /* renamed from: t  reason: collision with root package name */
    public static final float f10076t = 0.0f;

    /* renamed from: u  reason: collision with root package name */
    public static final int f10077u = 0;

    /* renamed from: v  reason: collision with root package name */
    public static final int f10078v = 1;

    /* renamed from: w  reason: collision with root package name */
    public static final int f10079w = 2;

    /* renamed from: x  reason: collision with root package name */
    private static final int f10080x = 0;

    /* renamed from: y  reason: collision with root package name */
    private static final int f10081y = 1;

    /* renamed from: z  reason: collision with root package name */
    private static final int f10082z = 1;

    /* renamed from: a  reason: collision with root package name */
    final C0080a f10083a = new C0080a();

    /* renamed from: b  reason: collision with root package name */
    private final Interpolator f10084b = new AccelerateInterpolator();

    /* renamed from: c  reason: collision with root package name */
    final View f10085c;

    /* renamed from: d  reason: collision with root package name */
    private Runnable f10086d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f10087e = {0.0f, 0.0f};

    /* renamed from: f  reason: collision with root package name */
    private float[] f10088f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: g  reason: collision with root package name */
    private int f10089g;

    /* renamed from: h  reason: collision with root package name */
    private int f10090h;

    /* renamed from: i  reason: collision with root package name */
    private float[] f10091i = {0.0f, 0.0f};

    /* renamed from: j  reason: collision with root package name */
    private float[] f10092j = {0.0f, 0.0f};

    /* renamed from: k  reason: collision with root package name */
    private float[] f10093k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: l  reason: collision with root package name */
    private boolean f10094l;

    /* renamed from: m  reason: collision with root package name */
    boolean f10095m;

    /* renamed from: n  reason: collision with root package name */
    boolean f10096n;

    /* renamed from: o  reason: collision with root package name */
    boolean f10097o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f10098p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f10099q;

    /* renamed from: androidx.core.widget.a$a  reason: collision with other inner class name */
    private static class C0080a {

        /* renamed from: a  reason: collision with root package name */
        private int f10100a;

        /* renamed from: b  reason: collision with root package name */
        private int f10101b;

        /* renamed from: c  reason: collision with root package name */
        private float f10102c;

        /* renamed from: d  reason: collision with root package name */
        private float f10103d;

        /* renamed from: e  reason: collision with root package name */
        private long f10104e = Long.MIN_VALUE;

        /* renamed from: f  reason: collision with root package name */
        private long f10105f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f10106g = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f10107h = 0;

        /* renamed from: i  reason: collision with root package name */
        private long f10108i = -1;

        /* renamed from: j  reason: collision with root package name */
        private float f10109j;

        /* renamed from: k  reason: collision with root package name */
        private int f10110k;

        C0080a() {
        }

        private float e(long j10) {
            long j11 = this.f10104e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f10108i;
            if (j12 < 0 || j10 < j12) {
                return a.e(((float) (j10 - j11)) / ((float) this.f10100a), 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f10109j;
            return (1.0f - f10) + (f10 * a.e(((float) (j10 - j12)) / ((float) this.f10110k), 0.0f, 1.0f));
        }

        private float g(float f10) {
            return (-4.0f * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f10105f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float g10 = g(e(currentAnimationTimeMillis));
                this.f10105f = currentAnimationTimeMillis;
                float f10 = ((float) (currentAnimationTimeMillis - this.f10105f)) * g10;
                this.f10106g = (int) (this.f10102c * f10);
                this.f10107h = (int) (f10 * this.f10103d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int b() {
            return this.f10106g;
        }

        public int c() {
            return this.f10107h;
        }

        public int d() {
            float f10 = this.f10102c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f10103d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f10108i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f10108i + ((long) this.f10110k);
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f10110k = a.f((int) (currentAnimationTimeMillis - this.f10104e), 0, this.f10101b);
            this.f10109j = e(currentAnimationTimeMillis);
            this.f10108i = currentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f10101b = i10;
        }

        public void k(int i10) {
            this.f10100a = i10;
        }

        public void l(float f10, float f11) {
            this.f10102c = f10;
            this.f10103d = f11;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f10104e = currentAnimationTimeMillis;
            this.f10108i = -1;
            this.f10105f = currentAnimationTimeMillis;
            this.f10109j = 0.5f;
            this.f10106g = 0;
            this.f10107h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        public void run() {
            a aVar = a.this;
            if (aVar.f10097o) {
                if (aVar.f10095m) {
                    aVar.f10095m = false;
                    aVar.f10083a.m();
                }
                C0080a aVar2 = a.this.f10083a;
                if (aVar2.h() || !a.this.x()) {
                    a.this.f10097o = false;
                    return;
                }
                a aVar3 = a.this;
                if (aVar3.f10096n) {
                    aVar3.f10096n = false;
                    aVar3.c();
                }
                aVar2.a();
                a.this.l(aVar2.b(), aVar2.c());
                ViewCompat.p1(a.this.f10085c, this);
            }
        }
    }

    public a(@NonNull View view) {
        this.f10085c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (float) ((int) ((1575.0f * f10) + 0.5f));
        r(f11, f11);
        float f12 = (float) ((int) ((f10 * 315.0f) + 0.5f));
        s(f12, f12);
        n(1);
        q(Float.MAX_VALUE, Float.MAX_VALUE);
        v(0.2f, 0.2f);
        w(1.0f, 1.0f);
        m(F);
        u(500);
        t(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float h10 = h(this.f10087e[i10], f11, this.f10088f[i10], f10);
        int i11 = (h10 > 0.0f ? 1 : (h10 == 0.0f ? 0 : -1));
        if (i11 == 0) {
            return 0.0f;
        }
        float f13 = this.f10091i[i10];
        float f14 = this.f10092j[i10];
        float f15 = this.f10093k[i10];
        float f16 = f13 * f12;
        return i11 > 0 ? e(h10 * f16, f14, f15) : -e((-h10) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        return f10 > f12 ? f12 : f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        return i10 > i12 ? i12 : i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f10089g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                return f10 >= 0.0f ? 1.0f - (f10 / f11) : (!this.f10097o || i10 != 1) ? 0.0f : 1.0f;
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
    }

    private float h(float f10, float f11, float f12, float f13) {
        float f14;
        float e10 = e(f10 * f11, 0.0f, f12);
        float g10 = g(f11 - f13, e10) - g(f13, e10);
        if (g10 < 0.0f) {
            f14 = -this.f10084b.getInterpolation(-g10);
        } else if (g10 <= 0.0f) {
            return 0.0f;
        } else {
            f14 = this.f10084b.getInterpolation(g10);
        }
        return e(f14, -1.0f, 1.0f);
    }

    private void k() {
        if (this.f10095m) {
            this.f10097o = false;
        } else {
            this.f10083a.i();
        }
    }

    private void y() {
        int i10;
        if (this.f10086d == null) {
            this.f10086d = new b();
        }
        this.f10097o = true;
        this.f10095m = true;
        if (this.f10094l || (i10 = this.f10090h) <= 0) {
            this.f10086d.run();
        } else {
            ViewCompat.q1(this.f10085c, this.f10086d, (long) i10);
        }
        this.f10094l = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    /* access modifiers changed from: package-private */
    public void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f10085c.onTouchEvent(obtain);
        obtain.recycle();
    }

    public boolean i() {
        return this.f10098p;
    }

    public boolean j() {
        return this.f10099q;
    }

    public abstract void l(int i10, int i11);

    @NonNull
    public a m(int i10) {
        this.f10090h = i10;
        return this;
    }

    @NonNull
    public a n(int i10) {
        this.f10089g = i10;
        return this;
    }

    public a o(boolean z10) {
        if (this.f10098p && !z10) {
            k();
        }
        this.f10098p = z10;
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r0 != 3) goto L_0x0058;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f10098p
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L_0x001a
            if (r0 == r2) goto L_0x0016
            r3 = 2
            if (r0 == r3) goto L_0x001e
            r6 = 3
            if (r0 == r6) goto L_0x0016
            goto L_0x0058
        L_0x0016:
            r5.k()
            goto L_0x0058
        L_0x001a:
            r5.f10096n = r2
            r5.f10094l = r1
        L_0x001e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f10085c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f10085c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f10083a
            r7.l(r0, r6)
            boolean r6 = r5.f10097o
            if (r6 != 0) goto L_0x0058
            boolean r6 = r5.x()
            if (r6 == 0) goto L_0x0058
            r5.y()
        L_0x0058:
            boolean r6 = r5.f10099q
            if (r6 == 0) goto L_0x0061
            boolean r6 = r5.f10097o
            if (r6 == 0) goto L_0x0061
            r1 = r2
        L_0x0061:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(boolean z10) {
        this.f10099q = z10;
        return this;
    }

    @NonNull
    public a q(float f10, float f11) {
        float[] fArr = this.f10088f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    @NonNull
    public a r(float f10, float f11) {
        float[] fArr = this.f10093k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    @NonNull
    public a s(float f10, float f11) {
        float[] fArr = this.f10092j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    @NonNull
    public a t(int i10) {
        this.f10083a.j(i10);
        return this;
    }

    @NonNull
    public a u(int i10) {
        this.f10083a.k(i10);
        return this;
    }

    @NonNull
    public a v(float f10, float f11) {
        float[] fArr = this.f10087e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    @NonNull
    public a w(float f10, float f11) {
        float[] fArr = this.f10091i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        C0080a aVar = this.f10083a;
        int f10 = aVar.f();
        int d10 = aVar.d();
        return (f10 != 0 && b(f10)) || (d10 != 0 && a(d10));
    }
}
