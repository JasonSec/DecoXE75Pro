package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.color.n;

final class d extends h<ObjectAnimator> {

    /* renamed from: l  reason: collision with root package name */
    private static final int f24361l = 4;

    /* renamed from: m  reason: collision with root package name */
    private static final int f24362m = 5400;

    /* renamed from: n  reason: collision with root package name */
    private static final int f24363n = 667;

    /* renamed from: o  reason: collision with root package name */
    private static final int f24364o = 667;

    /* renamed from: p  reason: collision with root package name */
    private static final int f24365p = 333;

    /* renamed from: q  reason: collision with root package name */
    private static final int f24366q = 333;

    /* renamed from: r  reason: collision with root package name */
    private static final int[] f24367r = {0, 1350, 2700, 4050};

    /* renamed from: s  reason: collision with root package name */
    private static final int[] f24368s = {667, 2017, 3367, 4717};

    /* renamed from: t  reason: collision with root package name */
    private static final int[] f24369t = {1000, 2350, 3700, 5050};

    /* renamed from: u  reason: collision with root package name */
    private static final int f24370u = -20;

    /* renamed from: v  reason: collision with root package name */
    private static final int f24371v = 250;

    /* renamed from: w  reason: collision with root package name */
    private static final int f24372w = 1520;

    /* renamed from: x  reason: collision with root package name */
    private static final Property<d, Float> f24373x;

    /* renamed from: y  reason: collision with root package name */
    private static final Property<d, Float> f24374y;

    /* renamed from: d  reason: collision with root package name */
    private ObjectAnimator f24375d;

    /* renamed from: e  reason: collision with root package name */
    private ObjectAnimator f24376e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.interpolator.view.animation.b f24377f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final b f24378g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f24379h = 0;

    /* renamed from: i  reason: collision with root package name */
    private float f24380i;

    /* renamed from: j  reason: collision with root package name */
    private float f24381j;

    /* renamed from: k  reason: collision with root package name */
    b.a f24382k = null;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            d dVar = d.this;
            int unused = dVar.f24379h = (dVar.f24379h + 4) % d.this.f24378g.f24353c.length;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            d.this.a();
            d dVar = d.this;
            b.a aVar = dVar.f24382k;
            if (aVar != null) {
                aVar.b(dVar.f24414a);
            }
        }
    }

    class c extends Property<d, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(d dVar) {
            return Float.valueOf(dVar.o());
        }

        /* renamed from: b */
        public void set(d dVar, Float f10) {
            dVar.t(f10.floatValue());
        }
    }

    /* renamed from: com.google.android.material.progressindicator.d$d  reason: collision with other inner class name */
    class C0264d extends Property<d, Float> {
        C0264d(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(d dVar) {
            return Float.valueOf(dVar.p());
        }

        /* renamed from: b */
        public void set(d dVar, Float f10) {
            dVar.u(f10.floatValue());
        }
    }

    static {
        Class<Float> cls = Float.class;
        f24373x = new c(cls, "animationFraction");
        f24374y = new C0264d(cls, "completeEndFraction");
    }

    public d(@NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.f24378g = circularProgressIndicatorSpec;
        this.f24377f = new androidx.interpolator.view.animation.b();
    }

    /* access modifiers changed from: private */
    public float o() {
        return this.f24380i;
    }

    /* access modifiers changed from: private */
    public float p() {
        return this.f24381j;
    }

    private void q() {
        if (this.f24375d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f24373x, new float[]{0.0f, 1.0f});
            this.f24375d = ofFloat;
            ofFloat.setDuration(5400);
            this.f24375d.setInterpolator((TimeInterpolator) null);
            this.f24375d.setRepeatCount(-1);
            this.f24375d.addListener(new a());
        }
        if (this.f24376e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f24374y, new float[]{0.0f, 1.0f});
            this.f24376e = ofFloat2;
            ofFloat2.setDuration(333);
            this.f24376e.setInterpolator(this.f24377f);
            this.f24376e.addListener(new b());
        }
    }

    private void r(int i10) {
        int i11 = 0;
        while (i11 < 4) {
            float b10 = b(i10, f24369t[i11], 333);
            if (b10 < 0.0f || b10 > 1.0f) {
                i11++;
            } else {
                int i12 = i11 + this.f24379h;
                int[] iArr = this.f24378g.f24353c;
                int length = i12 % iArr.length;
                this.f24416c[0] = com.google.android.material.animation.d.b().evaluate(this.f24377f.getInterpolation(b10), Integer.valueOf(n.a(iArr[length], this.f24414a.getAlpha())), Integer.valueOf(n.a(this.f24378g.f24353c[(length + 1) % iArr.length], this.f24414a.getAlpha()))).intValue();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public void u(float f10) {
        this.f24381j = f10;
    }

    private void v(int i10) {
        float[] fArr = this.f24415b;
        float f10 = this.f24380i;
        fArr[0] = (f10 * 1520.0f) - 0.21875f;
        fArr[1] = f10 * 1520.0f;
        for (int i11 = 0; i11 < 4; i11++) {
            float b10 = b(i10, f24367r[i11], 667);
            float[] fArr2 = this.f24415b;
            fArr2[1] = fArr2[1] + (this.f24377f.getInterpolation(b10) * 250.0f);
            float b11 = b(i10, f24368s[i11], 667);
            float[] fArr3 = this.f24415b;
            fArr3[0] = fArr3[0] + (this.f24377f.getInterpolation(b11) * 250.0f);
        }
        float[] fArr4 = this.f24415b;
        float f11 = fArr4[0];
        float f12 = fArr4[1];
        float f13 = f11 + ((f12 - f11) * this.f24381j);
        fArr4[0] = f13;
        fArr4[0] = f13 / 360.0f;
        fArr4[1] = f12 / 360.0f;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        ObjectAnimator objectAnimator = this.f24375d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public void c() {
        s();
    }

    public void d(@NonNull b.a aVar) {
        this.f24382k = aVar;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        ObjectAnimator objectAnimator = this.f24376e;
        if (objectAnimator != null && !objectAnimator.isRunning()) {
            if (this.f24414a.isVisible()) {
                this.f24376e.start();
            } else {
                a();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g() {
        q();
        s();
        this.f24375d.start();
    }

    public void h() {
        this.f24382k = null;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void s() {
        this.f24379h = 0;
        this.f24416c[0] = n.a(this.f24378g.f24353c[0], this.f24414a.getAlpha());
        this.f24381j = 0.0f;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void t(float f10) {
        this.f24380i = f10;
        int i10 = (int) (f10 * 5400.0f);
        v(i10);
        r(i10);
        this.f24414a.invalidateSelf();
    }
}
