package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.q;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import m2.j;

public class s extends q {

    /* renamed from: p  reason: collision with root package name */
    private RadarChart f20813p;

    public s(l lVar, XAxis xAxis, RadarChart radarChart) {
        super(lVar, xAxis, (i) null);
        this.f20813p = radarChart;
    }

    public void g(Canvas canvas) {
        if (this.f20803h.f() && this.f20803h.P()) {
            float v02 = this.f20803h.v0();
            g c10 = g.c(0.5f, 0.25f);
            this.f20718e.setTypeface(this.f20803h.c());
            this.f20718e.setTextSize(this.f20803h.b());
            this.f20718e.setColor(this.f20803h.a());
            float sliceAngle = this.f20813p.getSliceAngle();
            float factor = this.f20813p.getFactor();
            g centerOffsets = this.f20813p.getCenterOffsets();
            g c11 = g.c(0.0f, 0.0f);
            for (int i10 = 0; i10 < ((j) ((q) this.f20813p.getData()).w()).f1(); i10++) {
                float f10 = (float) i10;
                String c12 = this.f20803h.H().c(f10, this.f20803h);
                k.B(centerOffsets, (this.f20813p.getYRange() * factor) + (((float) this.f20803h.L) / 2.0f), ((f10 * sliceAngle) + this.f20813p.getRotationAngle()) % 360.0f, c11);
                m(canvas, c12, c11.f20847c, c11.f20848d - (((float) this.f20803h.M) / 2.0f), c10, v02);
            }
            g.h(centerOffsets);
            g.h(c11);
            g.h(c10);
        }
    }

    public void j(Canvas canvas) {
    }
}
