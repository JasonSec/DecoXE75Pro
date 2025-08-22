package com.tplink.tpm5.widget.chart;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.components.a;
import com.github.mikephil.charting.data.LineDataSet;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.tpm5.d;

public class b {
    private b() {
    }

    public static void a(Context context, a aVar, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, d.t.Axis);
        int color = obtainStyledAttributes.getColor(0, -7829368);
        int color2 = obtainStyledAttributes.getColor(1, -7829368);
        aVar.n0(color);
        aVar.Y(color2);
        obtainStyledAttributes.recycle();
    }

    public static void b(Context context, BarChart barChart, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, d.t.BarChart);
        barChart.setNoDataTextColor(obtainStyledAttributes.getColor(0, -7829368));
        obtainStyledAttributes.recycle();
    }

    public static void c(Context context, com.github.mikephil.charting.data.b bVar, int i10) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(i10, d.t.BarDataSet);
        int resourceId = obtainStyledAttributes.getResourceId(3, 0);
        bVar.R1(resourceId == 0 ? bVar.d1() : ik.b.c(context, resourceId));
        int resourceId2 = obtainStyledAttributes.getResourceId(0, 0);
        bVar.w1(resourceId2 == 0 ? bVar.getColor() : ik.b.c(context, resourceId2));
        if (obtainStyledAttributes.hasValue(2) && obtainStyledAttributes.hasValue(1)) {
            int resourceId3 = obtainStyledAttributes.getResourceId(2, 0);
            int resourceId4 = obtainStyledAttributes.getResourceId(1, 0);
            if (resourceId3 == 0 || resourceId4 == 0) {
                bVar.G1(-16776961, -16711681);
            } else {
                bVar.G1(ik.b.c(context, resourceId3), ik.b.c(context, resourceId4));
            }
        }
        obtainStyledAttributes.recycle();
    }

    public static void d(Context context, com.github.mikephil.charting.data.a aVar, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, d.t.BarData);
        int color = obtainStyledAttributes.getColor(0, -16777216);
        float f10 = obtainStyledAttributes.getFloat(1, 12.0f);
        aVar.M(color);
        aVar.O(f10);
        obtainStyledAttributes.recycle();
    }

    public static void e(Context context, HorizontalBarChart horizontalBarChart, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, d.t.BarChart);
        horizontalBarChart.setNoDataTextColor(obtainStyledAttributes.getColor(0, -7829368));
        obtainStyledAttributes.recycle();
    }

    public static void f(Context context, e eVar, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, d.t.LimitLine);
        if (obtainStyledAttributes.hasValue(1) && obtainStyledAttributes.hasValue(0)) {
            eVar.C(obtainStyledAttributes.getColor(1, -1), obtainStyledAttributes.getColor(0, -1));
        }
        obtainStyledAttributes.recycle();
    }

    public static void g(Context context, LineDataSet lineDataSet, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, d.t.LineDataSet);
        lineDataSet.w1(obtainStyledAttributes.getColor(1, lineDataSet.getColor()));
        if (obtainStyledAttributes.hasValue(0)) {
            lineDataSet.l2(obtainStyledAttributes.getColor(0, -1));
        }
        Drawable drawable = obtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            lineDataSet.d2(drawable);
        }
        obtainStyledAttributes.recycle();
    }
}
