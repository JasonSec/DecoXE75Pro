package com.github.mikephil.charting.highlight;

import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.q;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;
import java.util.List;
import m2.e;

public class i extends h<RadarChart> {
    public i(RadarChart radarChart) {
        super(radarChart);
    }

    /* access modifiers changed from: protected */
    public d b(int i10, float f10, float f11) {
        List<d> c10 = c(i10);
        float X = ((RadarChart) this.f20652a).X(f10, f11) / ((RadarChart) this.f20652a).getFactor();
        d dVar = null;
        float f12 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < c10.size(); i11++) {
            d dVar2 = c10.get(i11);
            float abs = Math.abs(dVar2.j() - X);
            if (abs < f12) {
                dVar = dVar2;
                f12 = abs;
            }
        }
        return dVar;
    }

    /* access modifiers changed from: protected */
    public List<d> c(int i10) {
        int i11 = i10;
        this.f20653b.clear();
        float h10 = ((RadarChart) this.f20652a).getAnimator().h();
        float i12 = ((RadarChart) this.f20652a).getAnimator().i();
        float sliceAngle = ((RadarChart) this.f20652a).getSliceAngle();
        float factor = ((RadarChart) this.f20652a).getFactor();
        g c10 = g.c(0.0f, 0.0f);
        int i13 = 0;
        while (i13 < ((q) ((RadarChart) this.f20652a).getData()).m()) {
            e k10 = ((q) ((RadarChart) this.f20652a).getData()).k(i13);
            Entry w10 = k10.w(i11);
            float f10 = (float) i11;
            k.B(((RadarChart) this.f20652a).getCenterOffsets(), (w10.d() - ((RadarChart) this.f20652a).getYChartMin()) * factor * i12, (sliceAngle * f10 * h10) + ((RadarChart) this.f20652a).getRotationAngle(), c10);
            List<d> list = this.f20653b;
            d dVar = r8;
            d dVar2 = new d(f10, w10.d(), c10.f20847c, c10.f20848d, i13, k10.U());
            list.add(dVar);
            i13++;
            i11 = i10;
        }
        return this.f20653b;
    }
}
