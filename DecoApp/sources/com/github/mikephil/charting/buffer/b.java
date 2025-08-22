package com.github.mikephil.charting.buffer;

import com.github.mikephil.charting.data.BarEntry;
import m2.a;

public class b extends a<a> {

    /* renamed from: g  reason: collision with root package name */
    protected int f20388g = 0;

    /* renamed from: h  reason: collision with root package name */
    protected int f20389h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f20390i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f20391j = false;

    /* renamed from: k  reason: collision with root package name */
    protected float f20392k = 1.0f;

    public b(int i10, int i11, boolean z10) {
        super(i10);
        this.f20389h = i11;
        this.f20390i = z10;
    }

    /* access modifiers changed from: protected */
    public void g(float f10, float f11, float f12, float f13) {
        float[] fArr = this.f20383b;
        int i10 = this.f20382a;
        int i11 = i10 + 1;
        fArr[i10] = f10;
        int i12 = i11 + 1;
        fArr[i11] = f11;
        int i13 = i12 + 1;
        fArr[i12] = f12;
        this.f20382a = i13 + 1;
        fArr[i13] = f13;
    }

    /* renamed from: h */
    public void a(a aVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14 = ((float) aVar.f1()) * this.f20384c;
        float f15 = this.f20392k / 2.0f;
        for (int i10 = 0; ((float) i10) < f14; i10++) {
            BarEntry barEntry = (BarEntry) aVar.w(i10);
            if (barEntry != null) {
                float o10 = barEntry.o();
                float d10 = barEntry.d();
                float[] K = barEntry.K();
                if (!this.f20390i || K == null) {
                    float f16 = o10 - f15;
                    float f17 = o10 + f15;
                    if (this.f20391j) {
                        f10 = d10 >= 0.0f ? d10 : 0.0f;
                        if (d10 > 0.0f) {
                            d10 = 0.0f;
                        }
                    } else {
                        float f18 = d10 >= 0.0f ? d10 : 0.0f;
                        if (d10 > 0.0f) {
                            d10 = 0.0f;
                        }
                        float f19 = d10;
                        d10 = f18;
                        f10 = f19;
                    }
                    if (d10 > 0.0f) {
                        d10 *= this.f20385d;
                    } else {
                        f10 *= this.f20385d;
                    }
                    g(f16, d10, f17, f10);
                } else {
                    float f20 = -barEntry.E();
                    float f21 = 0.0f;
                    int i11 = 0;
                    while (i11 < K.length) {
                        float f22 = K[i11];
                        int i12 = (f22 > 0.0f ? 1 : (f22 == 0.0f ? 0 : -1));
                        if (i12 == 0 && (f21 == 0.0f || f20 == 0.0f)) {
                            f11 = f22;
                            f12 = f20;
                            f20 = f11;
                        } else if (i12 >= 0) {
                            f11 = f22 + f21;
                            f12 = f20;
                            f20 = f21;
                            f21 = f11;
                        } else {
                            f11 = Math.abs(f22) + f20;
                            f12 = Math.abs(f22) + f20;
                        }
                        float f23 = o10 - f15;
                        float f24 = o10 + f15;
                        if (this.f20391j) {
                            f13 = f20 >= f11 ? f20 : f11;
                            if (f20 > f11) {
                                f20 = f11;
                            }
                        } else {
                            float f25 = f20 >= f11 ? f20 : f11;
                            if (f20 > f11) {
                                f20 = f11;
                            }
                            float f26 = f20;
                            f20 = f25;
                            f13 = f26;
                        }
                        float f27 = this.f20385d;
                        g(f23, f20 * f27, f24, f13 * f27);
                        i11++;
                        f20 = f12;
                    }
                }
            }
        }
        d();
    }

    public void i(float f10) {
        this.f20392k = f10;
    }

    public void j(int i10) {
        this.f20388g = i10;
    }

    public void k(boolean z10) {
        this.f20391j = z10;
    }
}
