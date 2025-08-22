package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;

@SuppressLint({"ParcelCreator"})
public class RadarEntry extends Entry {
    public RadarEntry(float f10) {
        super(0.0f, f10);
    }

    public RadarEntry(float f10, Object obj) {
        super(0.0f, f10, obj);
    }

    @Deprecated
    public float o() {
        return super.o();
    }

    @Deprecated
    public void p(float f10) {
        super.p(f10);
    }

    /* renamed from: s */
    public RadarEntry m() {
        return new RadarEntry(d(), b());
    }

    public float t() {
        return d();
    }
}
