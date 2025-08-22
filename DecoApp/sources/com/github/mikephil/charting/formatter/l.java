package com.github.mikephil.charting.formatter;

import com.github.mikephil.charting.components.a;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.BubbleEntry;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.RadarEntry;

public abstract class l implements e, g {
    @Deprecated
    public String a(float f10, a aVar) {
        return h(f10);
    }

    @Deprecated
    public String b(float f10, Entry entry, int i10, com.github.mikephil.charting.utils.l lVar) {
        return h(f10);
    }

    public String c(float f10, a aVar) {
        return h(f10);
    }

    public String d(BarEntry barEntry) {
        return h(barEntry.d());
    }

    public String e(float f10, BarEntry barEntry) {
        return h(f10);
    }

    public String f(BubbleEntry bubbleEntry) {
        return h(bubbleEntry.t());
    }

    public String g(CandleEntry candleEntry) {
        return h(candleEntry.v());
    }

    public String h(float f10) {
        return String.valueOf(f10);
    }

    public String i(float f10, PieEntry pieEntry) {
        return h(f10);
    }

    public String j(Entry entry) {
        return h(entry.d());
    }

    public String k(RadarEntry radarEntry) {
        return h(radarEntry.d());
    }
}
