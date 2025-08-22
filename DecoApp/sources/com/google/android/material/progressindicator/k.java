package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.color.n;
import java.util.Arrays;

final class k extends h<ObjectAnimator> {

    /* renamed from: j  reason: collision with root package name */
    private static final int f24423j = 667;

    /* renamed from: k  reason: collision with root package name */
    private static final int f24424k = 333;

    /* renamed from: l  reason: collision with root package name */
    private static final Property<k, Float> f24425l = new b(Float.class, "animationFraction");

    /* renamed from: d  reason: collision with root package name */
    private ObjectAnimator f24426d;

    /* renamed from: e  reason: collision with root package name */
    private androidx.interpolator.view.animation.b f24427e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b f24428f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f24429g = 1;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f24430h;

    /* renamed from: i  reason: collision with root package name */
    private float f24431i;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            k kVar = k.this;
            int unused = kVar.f24429g = (kVar.f24429g + 1) % k.this.f24428f.f24353c.length;
            boolean unused2 = k.this.f24430h = true;
        }
    }

    class b extends Property<k, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(k kVar) {
            return Float.valueOf(kVar.n());
        }

        /* renamed from: b */
        public void set(k kVar, Float f10) {
            kVar.r(f10.floatValue());
        }
    }

    public k(@NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f24428f = linearProgressIndicatorSpec;
        this.f24427e = new androidx.interpolator.view.animation.b();
    }

    /* access modifiers changed from: private */
    public float n() {
        return this.f24431i;
    }

    private void o() {
        if (this.f24426d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f24425l, new float[]{0.0f, 1.0f});
            this.f24426d = ofFloat;
            ofFloat.setDuration(333);
            this.f24426d.setInterpolator((TimeInterpolator) null);
            this.f24426d.setRepeatCount(-1);
            this.f24426d.addListener(new a());
        }
    }

    private void p() {
        if (this.f24430h && this.f24415b[3] < 1.0f) {
            int[] iArr = this.f24416c;
            iArr[2] = iArr[1];
            iArr[1] = iArr[0];
            iArr[0] = n.a(this.f24428f.f24353c[this.f24429g], this.f24414a.getAlpha());
            this.f24430h = false;
        }
    }

    private void s(int i10) {
        this.f24415b[0] = 0.0f;
        float b10 = b(i10, 0, f24423j);
        float[] fArr = this.f24415b;
        float interpolation = this.f24427e.getInterpolation(b10);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f24415b;
        float interpolation2 = this.f24427e.getInterpolation(b10 + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f24415b[5] = 1.0f;
    }

    public void a() {
        ObjectAnimator objectAnimator = this.f24426d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public void c() {
        q();
    }

    public void d(@Nullable b.a aVar) {
    }

    public void f() {
    }

    public void g() {
        o();
        q();
        this.f24426d.start();
    }

    public void h() {
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void q() {
        this.f24430h = true;
        this.f24429g = 1;
        Arrays.fill(this.f24416c, n.a(this.f24428f.f24353c[0], this.f24414a.getAlpha()));
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void r(float f10) {
        this.f24431i = f10;
        s((int) (f10 * 333.0f));
        p();
        this.f24414a.invalidateSelf();
    }
}
