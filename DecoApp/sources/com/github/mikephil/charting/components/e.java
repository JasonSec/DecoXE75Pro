package com.github.mikephil.charting.components;

import android.graphics.DashPathEffect;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.utils.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public String f20540a;

    /* renamed from: b  reason: collision with root package name */
    public Legend.LegendForm f20541b;

    /* renamed from: c  reason: collision with root package name */
    public float f20542c;

    /* renamed from: d  reason: collision with root package name */
    public float f20543d;

    /* renamed from: e  reason: collision with root package name */
    public DashPathEffect f20544e;

    /* renamed from: f  reason: collision with root package name */
    public int f20545f;

    public e() {
        this.f20541b = Legend.LegendForm.DEFAULT;
        this.f20542c = Float.NaN;
        this.f20543d = Float.NaN;
        this.f20544e = null;
        this.f20545f = a.f20830a;
    }

    public e(String str, Legend.LegendForm legendForm, float f10, float f11, DashPathEffect dashPathEffect, int i10) {
        Legend.LegendForm legendForm2 = Legend.LegendForm.DEFAULT;
        this.f20540a = str;
        this.f20541b = legendForm;
        this.f20542c = f10;
        this.f20543d = f11;
        this.f20544e = dashPathEffect;
        this.f20545f = i10;
    }
}
