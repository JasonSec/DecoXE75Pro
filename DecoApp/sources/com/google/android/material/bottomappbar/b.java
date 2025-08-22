package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.material.shape.g;
import com.google.android.material.shape.p;

public class b extends g implements Cloneable {

    /* renamed from: g  reason: collision with root package name */
    private static final int f22855g = 90;

    /* renamed from: h  reason: collision with root package name */
    private static final int f22856h = 180;

    /* renamed from: i  reason: collision with root package name */
    private static final int f22857i = 270;

    /* renamed from: j  reason: collision with root package name */
    private static final int f22858j = 180;

    /* renamed from: k  reason: collision with root package name */
    private static final float f22859k = 1.75f;

    /* renamed from: a  reason: collision with root package name */
    private float f22860a;

    /* renamed from: b  reason: collision with root package name */
    private float f22861b;

    /* renamed from: c  reason: collision with root package name */
    private float f22862c;

    /* renamed from: d  reason: collision with root package name */
    private float f22863d;

    /* renamed from: e  reason: collision with root package name */
    private float f22864e;

    /* renamed from: f  reason: collision with root package name */
    private float f22865f = -1.0f;

    public b(float f10, float f11, float f12) {
        this.f22861b = f10;
        this.f22860a = f11;
        k(f12);
        this.f22864e = 0.0f;
    }

    public void b(float f10, float f11, float f12, @NonNull p pVar) {
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21 = f10;
        p pVar2 = pVar;
        float f22 = this.f22862c;
        if (f22 == 0.0f) {
            pVar2.n(f21, 0.0f);
            return;
        }
        float f23 = ((this.f22861b * 2.0f) + f22) / 2.0f;
        float f24 = f12 * this.f22860a;
        float f25 = f11 + this.f22864e;
        float f26 = (this.f22863d * f12) + ((1.0f - f12) * f23);
        if (f26 / f23 >= 1.0f) {
            pVar2.n(f21, 0.0f);
            return;
        }
        float f27 = this.f22865f;
        float f28 = f27 * f12;
        boolean z10 = f27 == -1.0f || Math.abs((f27 * 2.0f) - f22) < 0.1f;
        if (!z10) {
            f14 = f22859k;
            f13 = 0.0f;
        } else {
            f13 = f26;
            f14 = 0.0f;
        }
        float f29 = f23 + f24;
        float f30 = f13 + f24;
        float sqrt = (float) Math.sqrt((double) ((f29 * f29) - (f30 * f30)));
        float f31 = f25 - sqrt;
        float f32 = f25 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan((double) (sqrt / f30)));
        float f33 = (90.0f - degrees) + f14;
        pVar2.n(f31, 0.0f);
        float f34 = f24 * 2.0f;
        float f35 = degrees;
        pVar.a(f31 - f24, 0.0f, f31 + f24, f34, 270.0f, degrees);
        if (z10) {
            f20 = f25 - f23;
            f19 = (-f23) - f13;
            f18 = f25 + f23;
            f17 = f23 - f13;
            f16 = 180.0f - f33;
            f15 = (f33 * 2.0f) - 180.0f;
        } else {
            float f36 = this.f22861b;
            float f37 = f28 * 2.0f;
            float f38 = f25 - f23;
            pVar.a(f38, -(f28 + f36), f38 + f36 + f37, f36 + f28, 180.0f - f33, ((f33 * 2.0f) - 180.0f) / 2.0f);
            f18 = f25 + f23;
            float f39 = this.f22861b;
            pVar2.n(f18 - ((f39 / 2.0f) + f28), f39 + f28);
            float f40 = this.f22861b;
            f20 = f18 - (f37 + f40);
            f19 = -(f28 + f40);
            f17 = f40 + f28;
            f16 = 90.0f;
            f15 = f33 - 0.049804688f;
        }
        pVar.a(f20, f19, f18, f17, f16, f15);
        pVar.a(f32 - f24, 0.0f, f32 + f24, f34, 270.0f - f35, f35);
        pVar2.n(f21, 0.0f);
    }

    /* access modifiers changed from: package-private */
    public float e() {
        return this.f22863d;
    }

    public float f() {
        return this.f22865f;
    }

    /* access modifiers changed from: package-private */
    public float g() {
        return this.f22861b;
    }

    /* access modifiers changed from: package-private */
    public float h() {
        return this.f22860a;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float i() {
        return this.f22862c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float j() {
        return this.f22864e;
    }

    /* access modifiers changed from: package-private */
    public void k(@FloatRange(from = 0.0d) float f10) {
        if (f10 >= 0.0f) {
            this.f22863d = f10;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    public void l(float f10) {
        this.f22865f = f10;
    }

    /* access modifiers changed from: package-private */
    public void n(float f10) {
        this.f22861b = f10;
    }

    /* access modifiers changed from: package-private */
    public void o(float f10) {
        this.f22860a = f10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void p(float f10) {
        this.f22862c = f10;
    }

    /* access modifiers changed from: package-private */
    public void q(float f10) {
        this.f22864e = f10;
    }
}
