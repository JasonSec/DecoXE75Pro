package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;

@SuppressLint({"ParcelCreator"})
public class CandleEntry extends Entry {

    /* renamed from: e  reason: collision with root package name */
    private float f20558e;

    /* renamed from: f  reason: collision with root package name */
    private float f20559f;

    /* renamed from: g  reason: collision with root package name */
    private float f20560g;

    /* renamed from: h  reason: collision with root package name */
    private float f20561h;

    public CandleEntry(float f10, float f11, float f12, float f13, float f14) {
        super(f10, (f11 + f12) / 2.0f);
        this.f20558e = f11;
        this.f20559f = f12;
        this.f20561h = f13;
        this.f20560g = f14;
    }

    public CandleEntry(float f10, float f11, float f12, float f13, float f14, Drawable drawable) {
        super(f10, (f11 + f12) / 2.0f, drawable);
        this.f20558e = f11;
        this.f20559f = f12;
        this.f20561h = f13;
        this.f20560g = f14;
    }

    public CandleEntry(float f10, float f11, float f12, float f13, float f14, Drawable drawable, Object obj) {
        super(f10, (f11 + f12) / 2.0f, drawable, obj);
        this.f20558e = f11;
        this.f20559f = f12;
        this.f20561h = f13;
        this.f20560g = f14;
    }

    public CandleEntry(float f10, float f11, float f12, float f13, float f14, Object obj) {
        super(f10, (f11 + f12) / 2.0f, obj);
        this.f20558e = f11;
        this.f20559f = f12;
        this.f20561h = f13;
        this.f20560g = f14;
    }

    public float E() {
        return this.f20561h;
    }

    public float G() {
        return Math.abs(this.f20558e - this.f20559f);
    }

    public void H(float f10) {
        this.f20560g = f10;
    }

    public void J(float f10) {
        this.f20558e = f10;
    }

    public void K(float f10) {
        this.f20559f = f10;
    }

    public void L(float f10) {
        this.f20561h = f10;
    }

    public float d() {
        return super.d();
    }

    /* renamed from: s */
    public CandleEntry m() {
        return new CandleEntry(o(), this.f20558e, this.f20559f, this.f20561h, this.f20560g, b());
    }

    public float t() {
        return Math.abs(this.f20561h - this.f20560g);
    }

    public float u() {
        return this.f20560g;
    }

    public float v() {
        return this.f20558e;
    }

    public float w() {
        return this.f20559f;
    }
}
