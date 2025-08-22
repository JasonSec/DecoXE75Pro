package com.tplink.apps.design.chart;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.components.a;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.b;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.design.c;
import java.util.ArrayList;
import java.util.List;

public class f {
    private f() {
    }

    public static void a(Context context, a aVar, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, c.m.Axis);
        int color = obtainStyledAttributes.getColor(c.m.Axis_axisGridColor, -7829368);
        int color2 = obtainStyledAttributes.getColor(c.m.Axis_axisLineColor, -7829368);
        aVar.n0(color);
        aVar.Y(color2);
        obtainStyledAttributes.recycle();
    }

    public static void b(Context context, BarChart barChart, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, c.m.BarChart);
        barChart.setNoDataTextColor(obtainStyledAttributes.getColor(c.m.BarChart_chartNoDataTextColor, -7829368));
        obtainStyledAttributes.recycle();
    }

    public static void c(Context context, b bVar, int i10, a.e eVar) {
        int intValue;
        int intValue2;
        int i11;
        int i12;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(i10, c.m.BarDataSet);
        int resourceId = obtainStyledAttributes.getResourceId(c.m.BarDataSet_barDtaSetHighLightColor, 0);
        if (resourceId == 0) {
            intValue = bVar.d1();
        } else {
            Integer valueOf = Integer.valueOf(eVar.b(context, resourceId));
            if (valueOf == null) {
                valueOf = Integer.valueOf(ContextCompat.getColor(context, resourceId));
            }
            intValue = valueOf.intValue();
        }
        bVar.R1(intValue);
        int resourceId2 = obtainStyledAttributes.getResourceId(c.m.BarDataSet_barDataSetColor, 0);
        if (resourceId2 == 0) {
            intValue2 = bVar.getColor();
        } else {
            Integer valueOf2 = Integer.valueOf(eVar.b(context, resourceId2));
            if (valueOf2 == null) {
                valueOf2 = Integer.valueOf(ContextCompat.getColor(context, resourceId2));
            }
            intValue2 = valueOf2.intValue();
        }
        bVar.w1(intValue2);
        int i13 = c.m.BarDataSet_barDataSetGradientStartColor;
        if (obtainStyledAttributes.hasValue(i13)) {
            int i14 = c.m.BarDataSet_barDataSetGradientEndColor;
            if (obtainStyledAttributes.hasValue(i14)) {
                int resourceId3 = obtainStyledAttributes.getResourceId(i13, 0);
                int resourceId4 = obtainStyledAttributes.getResourceId(i14, 0);
                if (resourceId3 == 0 || resourceId4 == 0) {
                    i12 = -16776961;
                    i11 = -16711681;
                } else {
                    Integer valueOf3 = Integer.valueOf(eVar.b(context, resourceId3));
                    if (valueOf3 == null) {
                        valueOf3 = Integer.valueOf(ContextCompat.getColor(context, resourceId3));
                    }
                    Integer valueOf4 = Integer.valueOf(eVar.b(context, resourceId4));
                    if (valueOf4 == null) {
                        valueOf4 = Integer.valueOf(ContextCompat.getColor(context, resourceId4));
                    }
                    i12 = valueOf3.intValue();
                    i11 = valueOf4.intValue();
                }
                bVar.G1(i12, i11);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public static void d(Context context, b bVar, List<BarEntry> list, int i10, int i11, int i12, a.e eVar) {
        int intValue;
        o2.a aVar;
        int resourceId = context.getTheme().obtainStyledAttributes(i10, c.m.BarDataSet).getResourceId(c.m.BarDataSet_barDtaSetHighLightColor, 0);
        if (resourceId == 0) {
            intValue = bVar.d1();
        } else {
            Integer valueOf = Integer.valueOf(eVar.b(context, resourceId));
            if (valueOf == null) {
                valueOf = Integer.valueOf(ContextCompat.getColor(context, resourceId));
            }
            intValue = valueOf.intValue();
        }
        bVar.R1(intValue);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (list.get(i13).d() >= ((float) i12)) {
                arrayList.add(h(context, bVar, i11, eVar));
                aVar = i(context, i11, eVar);
            } else {
                arrayList.add(h(context, bVar, i10, eVar));
                aVar = i(context, i10, eVar);
            }
            arrayList2.add(aVar);
        }
        bVar.y1(arrayList);
        bVar.H1(arrayList2);
    }

    public static void e(Context context, com.github.mikephil.charting.data.a aVar, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, c.m.BarData);
        int color = obtainStyledAttributes.getColor(c.m.BarData_barDataValueTextColor, -16777216);
        float f10 = obtainStyledAttributes.getFloat(c.m.BarData_barDataValueTextSize, 12.0f);
        aVar.M(color);
        aVar.O(f10);
        obtainStyledAttributes.recycle();
    }

    public static void f(Context context, HorizontalBarChart horizontalBarChart, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, c.m.BarChart);
        horizontalBarChart.setNoDataTextColor(obtainStyledAttributes.getColor(c.m.BarChart_chartNoDataTextColor, -7829368));
        obtainStyledAttributes.recycle();
    }

    public static void g(Context context, LineDataSet lineDataSet, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, c.m.LineDataSet);
        lineDataSet.w1(obtainStyledAttributes.getColor(c.m.LineDataSet_lineDataSetColor, lineDataSet.getColor()));
        int i11 = c.m.LineDataSet_lineDataSetCircleColor;
        if (obtainStyledAttributes.hasValue(i11)) {
            lineDataSet.l2(obtainStyledAttributes.getColor(i11, -1));
        }
        Drawable drawable = obtainStyledAttributes.getDrawable(c.m.LineDataSet_lineDataSetFillDrawable);
        if (drawable != null) {
            lineDataSet.d2(drawable);
        }
        obtainStyledAttributes.recycle();
    }

    private static Integer h(Context context, b bVar, int i10, a.e eVar) {
        int resourceId = context.getTheme().obtainStyledAttributes(i10, c.m.BarDataSet).getResourceId(c.m.BarDataSet_barDataSetColor, 0);
        if (resourceId == 0) {
            return Integer.valueOf(bVar.getColor());
        }
        Integer valueOf = Integer.valueOf(eVar.b(context, resourceId));
        return valueOf == null ? Integer.valueOf(ContextCompat.getColor(context, resourceId)) : valueOf;
    }

    private static o2.a i(Context context, int i10, a.e eVar) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(i10, c.m.BarDataSet);
        int i11 = c.m.BarDataSet_barDataSetGradientStartColor;
        if (!obtainStyledAttributes.hasValue(i11)) {
            return null;
        }
        int i12 = c.m.BarDataSet_barDataSetGradientEndColor;
        if (!obtainStyledAttributes.hasValue(i12)) {
            return null;
        }
        int resourceId = obtainStyledAttributes.getResourceId(i11, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(i12, 0);
        if (resourceId == 0 || resourceId2 == 0) {
            return new o2.a(-16776961, -16711681);
        }
        Integer valueOf = Integer.valueOf(eVar.b(context, resourceId));
        if (valueOf == null) {
            valueOf = Integer.valueOf(ContextCompat.getColor(context, resourceId));
        }
        Integer valueOf2 = Integer.valueOf(eVar.b(context, resourceId2));
        if (valueOf2 == null) {
            valueOf2 = Integer.valueOf(ContextCompat.getColor(context, resourceId2));
        }
        return new o2.a(valueOf.intValue(), valueOf2.intValue());
    }
}
