package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;

@SuppressLint({"ParcelCreator"})
public class BubbleEntry extends Entry {

    /* renamed from: e  reason: collision with root package name */
    private float f20557e;

    public BubbleEntry(float f10, float f11, float f12) {
        super(f10, f11);
        this.f20557e = f12;
    }

    public BubbleEntry(float f10, float f11, float f12, Drawable drawable) {
        super(f10, f11, drawable);
        this.f20557e = f12;
    }

    public BubbleEntry(float f10, float f11, float f12, Drawable drawable, Object obj) {
        super(f10, f11, drawable, obj);
        this.f20557e = f12;
    }

    public BubbleEntry(float f10, float f11, float f12, Object obj) {
        super(f10, f11, obj);
        this.f20557e = f12;
    }

    /* renamed from: s */
    public BubbleEntry m() {
        return new BubbleEntry(o(), d(), this.f20557e, b());
    }

    public float t() {
        return this.f20557e;
    }

    public void u(float f10) {
        this.f20557e = f10;
    }
}
