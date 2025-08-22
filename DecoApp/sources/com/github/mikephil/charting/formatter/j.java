package com.github.mikephil.charting.formatter;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieEntry;
import java.text.DecimalFormat;

public class j extends l {

    /* renamed from: a  reason: collision with root package name */
    public DecimalFormat f20634a;

    /* renamed from: b  reason: collision with root package name */
    private PieChart f20635b;

    public j() {
        this.f20634a = new DecimalFormat("###,###,##0.0");
    }

    public j(PieChart pieChart) {
        this();
        this.f20635b = pieChart;
    }

    public String h(float f10) {
        return this.f20634a.format((double) f10) + " %";
    }

    public String i(float f10, PieEntry pieEntry) {
        PieChart pieChart = this.f20635b;
        return (pieChart == null || !pieChart.n0()) ? this.f20634a.format((double) f10) : h(f10);
    }
}
