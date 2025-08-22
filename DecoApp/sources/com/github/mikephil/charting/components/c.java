package com.github.mikephil.charting.components;

import android.graphics.Paint;
import com.github.mikephil.charting.utils.g;
import com.github.mikephil.charting.utils.k;

public class c extends b {

    /* renamed from: g  reason: collision with root package name */
    private String f20537g = "Description Label";

    /* renamed from: h  reason: collision with root package name */
    private g f20538h;

    /* renamed from: i  reason: collision with root package name */
    private Paint.Align f20539i = Paint.Align.RIGHT;

    public c() {
        this.f20535e = k.e(8.0f);
    }

    public g m() {
        return this.f20538h;
    }

    public String n() {
        return this.f20537g;
    }

    public Paint.Align o() {
        return this.f20539i;
    }

    public void p(float f10, float f11) {
        g gVar = this.f20538h;
        if (gVar == null) {
            this.f20538h = g.c(f10, f11);
            return;
        }
        gVar.f20847c = f10;
        gVar.f20848d = f11;
    }

    public void q(String str) {
        this.f20537g = str;
    }

    public void r(Paint.Align align) {
        this.f20539i = align;
    }
}
