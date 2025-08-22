package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.util.Log;

@SuppressLint({"ParcelCreator"})
public class PieEntry extends Entry {

    /* renamed from: e  reason: collision with root package name */
    private String f20571e;

    public PieEntry(float f10) {
        super(0.0f, f10);
    }

    public PieEntry(float f10, Drawable drawable) {
        super(0.0f, f10, drawable);
    }

    public PieEntry(float f10, Drawable drawable, Object obj) {
        super(0.0f, f10, drawable, obj);
    }

    public PieEntry(float f10, Object obj) {
        super(0.0f, f10, obj);
    }

    public PieEntry(float f10, String str) {
        super(0.0f, f10);
        this.f20571e = str;
    }

    public PieEntry(float f10, String str, Drawable drawable) {
        super(0.0f, f10, drawable);
        this.f20571e = str;
    }

    public PieEntry(float f10, String str, Drawable drawable, Object obj) {
        super(0.0f, f10, drawable, obj);
        this.f20571e = str;
    }

    public PieEntry(float f10, String str, Object obj) {
        super(0.0f, f10, obj);
        this.f20571e = str;
    }

    @Deprecated
    public float o() {
        Log.i("DEPRECATED", "Pie entries do not have x values");
        return super.o();
    }

    @Deprecated
    public void p(float f10) {
        super.p(f10);
        Log.i("DEPRECATED", "Pie entries do not have x values");
    }

    /* renamed from: s */
    public PieEntry m() {
        return new PieEntry(d(), this.f20571e, b());
    }

    public String t() {
        return this.f20571e;
    }

    public float u() {
        return d();
    }

    public void v(String str) {
        this.f20571e = str;
    }
}
