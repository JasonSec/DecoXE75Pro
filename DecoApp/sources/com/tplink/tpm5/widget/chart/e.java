package com.tplink.tpm5.widget.chart;

import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.utils.k;
import o2.a;

public class e extends LimitLine {

    /* renamed from: n  reason: collision with root package name */
    private float f79869n = 2.0f;

    /* renamed from: o  reason: collision with root package name */
    private a f79870o = null;

    public e(float f10, String str) {
        super(f10, str);
    }

    public a B() {
        return this.f79870o;
    }

    public void C(int i10, int i11) {
        this.f79870o = new a(i10, i11);
    }

    public float t() {
        return this.f79869n;
    }

    public void z(float f10) {
        if (f10 < 0.2f) {
            f10 = 0.2f;
        }
        this.f79869n = k.e(f10);
    }
}
