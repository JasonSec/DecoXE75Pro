package com.github.mikephil.charting.data;

import java.util.List;

public class a extends c<m2.a> {

    /* renamed from: j  reason: collision with root package name */
    private float f20572j = 0.85f;

    public a() {
    }

    public a(List<m2.a> list) {
        super(list);
    }

    public a(m2.a... aVarArr) {
        super((T[]) aVarArr);
    }

    public float Q() {
        return this.f20572j;
    }

    public float R(float f10, float f11) {
        return (((float) this.f20614i.size()) * (this.f20572j + f11)) + f10;
    }

    public void S(float f10, float f11, float f12) {
        BarEntry barEntry;
        if (this.f20614i.size() > 1) {
            int f13 = ((m2.a) w()).f1();
            float f14 = f11 / 2.0f;
            float f15 = f12 / 2.0f;
            float f16 = this.f20572j / 2.0f;
            float R = R(f11, f12);
            for (int i10 = 0; i10 < f13; i10++) {
                float f17 = f10 + f14;
                for (T t10 : this.f20614i) {
                    float f18 = f17 + f15 + f16;
                    if (i10 < t10.f1() && (barEntry = (BarEntry) t10.w(i10)) != null) {
                        barEntry.p(f18);
                    }
                    f17 = f18 + f16 + f15;
                }
                float f19 = f17 + f14;
                float f20 = R - (f19 - f10);
                if (f20 > 0.0f || f20 < 0.0f) {
                    f19 += f20;
                }
                f10 = f19;
            }
            E();
            return;
        }
        throw new RuntimeException("BarData needs to hold at least 2 BarDataSets to allow grouping.");
    }

    public void T(float f10) {
        this.f20572j = f10;
    }
}
