package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.p;
import m2.i;

public class g extends h<PieChart> {
    public g(PieChart pieChart) {
        super(pieChart);
    }

    /* access modifiers changed from: protected */
    public d b(int i10, float f10, float f11) {
        i Q = ((p) ((PieChart) this.f20652a).getData()).Q();
        return new d((float) i10, Q.w(i10).d(), f10, f11, 0, Q.U());
    }
}
