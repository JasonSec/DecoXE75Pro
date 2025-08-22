package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.b;
import androidx.vectordrawable.graphics.drawable.d;
import com.google.android.material.color.n;
import java.util.Arrays;
import v2.a;
import yf.e;

final class l extends h<ObjectAnimator> {

    /* renamed from: l  reason: collision with root package name */
    private static final int f24433l = 1800;

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f24434m = {org.apache.commons.net.ftp.l.U, 567, e.f68395o0, 750};

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f24435n = {1267, 1000, 333, 0};

    /* renamed from: o  reason: collision with root package name */
    private static final Property<l, Float> f24436o = new c(Float.class, "animationFraction");

    /* renamed from: d  reason: collision with root package name */
    private ObjectAnimator f24437d;

    /* renamed from: e  reason: collision with root package name */
    private ObjectAnimator f24438e;

    /* renamed from: f  reason: collision with root package name */
    private final Interpolator[] f24439f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final b f24440g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f24441h = 0;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f24442i;

    /* renamed from: j  reason: collision with root package name */
    private float f24443j;

    /* renamed from: k  reason: collision with root package name */
    b.a f24444k = null;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            l lVar = l.this;
            int unused = lVar.f24441h = (lVar.f24441h + 1) % l.this.f24440g.f24353c.length;
            boolean unused2 = l.this.f24442i = true;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            l.this.a();
            l lVar = l.this;
            b.a aVar = lVar.f24444k;
            if (aVar != null) {
                aVar.b(lVar.f24414a);
            }
        }
    }

    class c extends Property<l, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(l lVar) {
            return Float.valueOf(lVar.n());
        }

        /* renamed from: b */
        public void set(l lVar, Float f10) {
            lVar.r(f10.floatValue());
        }
    }

    public l(@NonNull Context context, @NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.f24440g = linearProgressIndicatorSpec;
        this.f24439f = new Interpolator[]{d.b(context, a.C0319a.linear_indeterminate_line1_head_interpolator), d.b(context, a.C0319a.linear_indeterminate_line1_tail_interpolator), d.b(context, a.C0319a.linear_indeterminate_line2_head_interpolator), d.b(context, a.C0319a.linear_indeterminate_line2_tail_interpolator)};
    }

    /* access modifiers changed from: private */
    public float n() {
        return this.f24443j;
    }

    private void o() {
        if (this.f24437d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f24436o, new float[]{0.0f, 1.0f});
            this.f24437d = ofFloat;
            ofFloat.setDuration(1800);
            this.f24437d.setInterpolator((TimeInterpolator) null);
            this.f24437d.setRepeatCount(-1);
            this.f24437d.addListener(new a());
        }
        if (this.f24438e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f24436o, new float[]{1.0f});
            this.f24438e = ofFloat2;
            ofFloat2.setDuration(1800);
            this.f24438e.setInterpolator((TimeInterpolator) null);
            this.f24438e.addListener(new b());
        }
    }

    private void p() {
        if (this.f24442i) {
            Arrays.fill(this.f24416c, n.a(this.f24440g.f24353c[this.f24441h], this.f24414a.getAlpha()));
            this.f24442i = false;
        }
    }

    private void s(int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            this.f24415b[i11] = Math.max(0.0f, Math.min(1.0f, this.f24439f[i11].getInterpolation(b(i10, f24435n[i11], f24434m[i11]))));
        }
    }

    public void a() {
        ObjectAnimator objectAnimator = this.f24437d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public void c() {
        q();
    }

    public void d(@NonNull b.a aVar) {
        this.f24444k = aVar;
    }

    public void f() {
        ObjectAnimator objectAnimator = this.f24438e;
        if (objectAnimator != null && !objectAnimator.isRunning()) {
            a();
            if (this.f24414a.isVisible()) {
                this.f24438e.setFloatValues(new float[]{this.f24443j, 1.0f});
                this.f24438e.setDuration((long) ((1.0f - this.f24443j) * 1800.0f));
                this.f24438e.start();
            }
        }
    }

    public void g() {
        o();
        q();
        this.f24437d.start();
    }

    public void h() {
        this.f24444k = null;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void q() {
        this.f24441h = 0;
        int a10 = n.a(this.f24440g.f24353c[0], this.f24414a.getAlpha());
        int[] iArr = this.f24416c;
        iArr[0] = a10;
        iArr[1] = a10;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void r(float f10) {
        this.f24443j = f10;
        s((int) (f10 * 1800.0f));
        p();
        this.f24414a.invalidateSelf();
    }
}
