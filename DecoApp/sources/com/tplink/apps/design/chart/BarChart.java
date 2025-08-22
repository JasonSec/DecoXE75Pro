package com.tplink.apps.design.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.a;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.renderer.b;

public class BarChart extends TPBarLineChartBase<a> implements l2.a {

    /* renamed from: ad  reason: collision with root package name */
    protected boolean f29465ad = false;

    /* renamed from: ed  reason: collision with root package name */
    private boolean f29466ed = true;

    /* renamed from: fd  reason: collision with root package name */
    private boolean f29467fd = false;

    /* renamed from: gd  reason: collision with root package name */
    private boolean f29468gd = false;

    /* renamed from: hd  reason: collision with root package name */
    private c f29469hd = null;

    public BarChart(Context context) {
        super(context);
    }

    public BarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BarChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* access modifiers changed from: protected */
    public void H() {
        super.H();
        this.f20438r = new b(this, this.f20441u, this.f20440t);
        setHighlighter(new com.github.mikephil.charting.highlight.a(this));
        getXAxis().t0(0.5f);
        getXAxis().s0(0.5f);
    }

    public RectF P0(BarEntry barEntry) {
        RectF rectF = new RectF();
        Q0(barEntry, rectF);
        return rectF;
    }

    public void Q0(BarEntry barEntry, RectF rectF) {
        m2.a aVar = (m2.a) ((a) this.f20422b).n(barEntry);
        if (aVar == null) {
            rectF.set(Float.MIN_VALUE, Float.MIN_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
            return;
        }
        float d10 = barEntry.d();
        float o10 = barEntry.o();
        float Q = ((a) this.f20422b).Q() / 2.0f;
        float f10 = o10 - Q;
        float f11 = o10 + Q;
        float f12 = d10 >= 0.0f ? d10 : 0.0f;
        if (d10 > 0.0f) {
            d10 = 0.0f;
        }
        rectF.set(f10, f12, f11, d10);
        a(aVar.U()).t(rectF);
    }

    public void R0(float f10, float f11, float f12) {
        if (getBarData() != null) {
            getBarData().S(f10, f11, f12);
            O();
            return;
        }
        throw new RuntimeException("You need to set data for the chart before grouping bars.");
    }

    public void S0(float f10, int i10, int i11) {
        F(new d(f10, i10, i11), false);
    }

    public boolean b() {
        return this.f29466ed;
    }

    public boolean c() {
        return this.f29465ad;
    }

    public boolean e() {
        return this.f29467fd;
    }

    public a getBarData() {
        return (a) this.f20422b;
    }

    /* access modifiers changed from: protected */
    public void o() {
        float f10;
        float f11;
        XAxis xAxis;
        if (this.f29468gd) {
            xAxis = this.f20429i;
            f11 = ((a) this.f20422b).y() - (((a) this.f20422b).Q() / 2.0f);
            f10 = ((a) this.f20422b).x() + (((a) this.f20422b).Q() / 2.0f);
        } else {
            xAxis = this.f20429i;
            f11 = ((a) this.f20422b).y();
            f10 = ((a) this.f20422b).x();
        }
        xAxis.n(f11, f10);
        YAxis yAxis = this.V2;
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        yAxis.n(((a) this.f20422b).C(axisDependency), ((a) this.f20422b).A(axisDependency));
        YAxis yAxis2 = this.f29481w3;
        YAxis.AxisDependency axisDependency2 = YAxis.AxisDependency.RIGHT;
        yAxis2.n(((a) this.f20422b).C(axisDependency2), ((a) this.f20422b).A(axisDependency2));
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c cVar = this.f29469hd;
        if (cVar != null) {
            cVar.H0();
        }
    }

    public void setAccessibilityHelper(c cVar) {
        this.f29469hd = cVar;
    }

    public void setDrawBarShadow(boolean z10) {
        this.f29467fd = z10;
    }

    public void setDrawValueAboveBar(boolean z10) {
        this.f29466ed = z10;
    }

    public void setFitBars(boolean z10) {
        this.f29468gd = z10;
    }

    public void setHighlightFullBarEnabled(boolean z10) {
        this.f29465ad = z10;
    }

    public d x(float f10, float f11) {
        if (this.f20422b == null) {
            Log.e(Chart.G, "Can't select by touch. No data set.");
            return null;
        }
        d a10 = getHighlighter().a(f10, f11);
        return (a10 == null || !c()) ? a10 : new d(a10.h(), a10.j(), a10.i(), a10.k(), a10.d(), -1, a10.b());
    }
}
