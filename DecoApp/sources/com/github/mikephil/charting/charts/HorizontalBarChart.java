package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.renderer.h;
import com.github.mikephil.charting.renderer.r;
import com.github.mikephil.charting.renderer.u;
import com.github.mikephil.charting.utils.e;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.j;
import com.github.mikephil.charting.utils.k;
import m2.a;

public class HorizontalBarChart extends BarChart {

    /* renamed from: hd  reason: collision with root package name */
    private RectF f20453hd = new RectF();

    /* renamed from: id  reason: collision with root package name */
    protected float[] f20454id = new float[2];

    public HorizontalBarChart(Context context) {
        super(context);
    }

    public HorizontalBarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HorizontalBarChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* access modifiers changed from: protected */
    public void E0() {
        i iVar = this.M4;
        YAxis yAxis = this.f20408w3;
        float f10 = yAxis.H;
        float f11 = yAxis.I;
        XAxis xAxis = this.f20429i;
        iVar.q(f10, f11, xAxis.I, xAxis.H);
        i iVar2 = this.E4;
        YAxis yAxis2 = this.V2;
        float f12 = yAxis2.H;
        float f13 = yAxis2.I;
        XAxis xAxis2 = this.f20429i;
        iVar2.q(f12, f13, xAxis2.I, xAxis2.H);
    }

    /* access modifiers changed from: protected */
    public void H() {
        this.f20440t = new e();
        super.H();
        this.E4 = new j(this.f20440t);
        this.M4 = new j(this.f20440t);
        this.f20438r = new h(this, this.f20441u, this.f20440t);
        setHighlighter(new com.github.mikephil.charting.highlight.e(this));
        this.E3 = new u(this.f20440t, this.V2, this.E4);
        this.M3 = new u(this.f20440t, this.f20408w3, this.M4);
        this.S4 = new r(this.f20440t, this.f20429i, this.E4, this);
    }

    public void P0(BarEntry barEntry, RectF rectF) {
        a aVar = (a) ((com.github.mikephil.charting.data.a) this.f20422b).n(barEntry);
        if (aVar == null) {
            rectF.set(Float.MIN_VALUE, Float.MIN_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
            return;
        }
        float d10 = barEntry.d();
        float o10 = barEntry.o();
        float Q = ((com.github.mikephil.charting.data.a) this.f20422b).Q() / 2.0f;
        float f10 = o10 - Q;
        float f11 = o10 + Q;
        float f12 = d10 >= 0.0f ? d10 : 0.0f;
        if (d10 > 0.0f) {
            d10 = 0.0f;
        }
        rectF.set(f12, f10, d10, f11);
        a(aVar.U()).t(rectF);
    }

    public float getHighestVisibleX() {
        a(YAxis.AxisDependency.LEFT).k(this.f20440t.h(), this.f20440t.j(), this.f20400dc);
        return (float) Math.min((double) this.f20429i.G, this.f20400dc.f20844d);
    }

    public float getLowestVisibleX() {
        a(YAxis.AxisDependency.LEFT).k(this.f20440t.h(), this.f20440t.f(), this.f20399cc);
        return (float) Math.max((double) this.f20429i.H, this.f20399cc.f20844d);
    }

    public g i0(Entry entry, YAxis.AxisDependency axisDependency) {
        if (entry == null) {
            return null;
        }
        float[] fArr = this.f20454id;
        fArr[0] = entry.d();
        fArr[1] = entry.o();
        a(axisDependency).o(fArr);
        return g.c(fArr[0], fArr[1]);
    }

    public void p() {
        Y(this.f20453hd);
        RectF rectF = this.f20453hd;
        float f10 = rectF.left + 0.0f;
        float f11 = rectF.top + 0.0f;
        float f12 = rectF.right + 0.0f;
        float f13 = rectF.bottom + 0.0f;
        if (this.V2.L0()) {
            f11 += this.V2.z0(this.E3.c());
        }
        if (this.f20408w3.L0()) {
            f13 += this.f20408w3.z0(this.M3.c());
        }
        XAxis xAxis = this.f20429i;
        float f14 = (float) xAxis.L;
        if (xAxis.f()) {
            if (this.f20429i.w0() == XAxis.XAxisPosition.BOTTOM) {
                f10 += f14;
            } else {
                if (this.f20429i.w0() != XAxis.XAxisPosition.TOP) {
                    if (this.f20429i.w0() == XAxis.XAxisPosition.BOTH_SIDED) {
                        f10 += f14;
                    }
                }
                f12 += f14;
            }
        }
        float extraTopOffset = f11 + getExtraTopOffset();
        float extraRightOffset = f12 + getExtraRightOffset();
        float extraBottomOffset = f13 + getExtraBottomOffset();
        float extraLeftOffset = f10 + getExtraLeftOffset();
        float e10 = k.e(this.f20410x2);
        this.f20440t.U(Math.max(e10, extraLeftOffset), Math.max(e10, extraTopOffset), Math.max(e10, extraRightOffset), Math.max(e10, extraBottomOffset));
        if (this.f20421a) {
            Log.i(Chart.G, "offsetLeft: " + extraLeftOffset + ", offsetTop: " + extraTopOffset + ", offsetRight: " + extraRightOffset + ", offsetBottom: " + extraBottomOffset);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Content: ");
            sb2.append(this.f20440t.q().toString());
            Log.i(Chart.G, sb2.toString());
        }
        D0();
        E0();
    }

    public void setVisibleXRange(float f10, float f11) {
        float f12 = this.f20429i.I;
        this.f20440t.b0(f12 / f10, f12 / f11);
    }

    public void setVisibleXRangeMaximum(float f10) {
        this.f20440t.d0(this.f20429i.I / f10);
    }

    public void setVisibleXRangeMinimum(float f10) {
        this.f20440t.Z(this.f20429i.I / f10);
    }

    public void setVisibleYRange(float f10, float f11, YAxis.AxisDependency axisDependency) {
        this.f20440t.a0(e0(axisDependency) / f10, e0(axisDependency) / f11);
    }

    public void setVisibleYRangeMaximum(float f10, YAxis.AxisDependency axisDependency) {
        this.f20440t.c0(e0(axisDependency) / f10);
    }

    public void setVisibleYRangeMinimum(float f10, YAxis.AxisDependency axisDependency) {
        this.f20440t.Y(e0(axisDependency) / f10);
    }

    public d x(float f10, float f11) {
        if (this.f20422b != null) {
            return getHighlighter().a(f11, f10);
        }
        if (!this.f20421a) {
            return null;
        }
        Log.e(Chart.G, "Can't select by touch. No data set.");
        return null;
    }

    /* access modifiers changed from: protected */
    public float[] y(d dVar) {
        return new float[]{dVar.f(), dVar.e()};
    }
}
