package com.github.mikephil.charting.formatter;

import com.github.mikephil.charting.data.m;
import l2.g;
import m2.f;

public class c implements f {
    public float a(f fVar, g gVar) {
        float yChartMax = gVar.getYChartMax();
        float yChartMin = gVar.getYChartMin();
        m lineData = gVar.getLineData();
        if (fVar.f() > 0.0f && fVar.p() < 0.0f) {
            return 0.0f;
        }
        if (lineData.z() > 0.0f) {
            yChartMax = 0.0f;
        }
        if (lineData.B() < 0.0f) {
            yChartMin = 0.0f;
        }
        return fVar.p() >= 0.0f ? yChartMin : yChartMax;
    }
}
