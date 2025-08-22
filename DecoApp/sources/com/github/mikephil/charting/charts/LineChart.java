package com.github.mikephil.charting.charts;

import android.content.Context;
import android.util.AttributeSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.renderer.j;
import l2.g;

public class LineChart extends BarLineChartBase<m> implements g {
    public LineChart(Context context) {
        super(context);
    }

    public LineChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LineChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* access modifiers changed from: protected */
    public void H() {
        super.H();
        this.f20438r = new j(this, this.f20441u, this.f20440t);
    }

    public m getLineData() {
        return (m) this.f20422b;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        com.github.mikephil.charting.renderer.g gVar = this.f20438r;
        if (gVar != null && (gVar instanceof j)) {
            ((j) gVar).A();
        }
        super.onDetachedFromWindow();
    }
}
