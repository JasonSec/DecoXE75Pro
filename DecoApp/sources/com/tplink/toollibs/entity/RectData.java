package com.tplink.toollibs.entity;

public class RectData {
    public int height;
    public int imageHeight;
    public int imageWidth;
    public int width;

    /* renamed from: x  reason: collision with root package name */
    public int f58117x;

    /* renamed from: y  reason: collision with root package name */
    public int f58118y;

    public RectData(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.imageWidth = i10;
        this.imageHeight = i11;
        this.width = i12;
        this.height = i13;
        this.f58117x = i14;
        this.f58118y = i15;
    }

    public int getCenterX(int i10) {
        int i11 = this.imageHeight;
        return ((i11 - (this.f58118y + (this.height / 2))) * i10) / i11;
    }

    public int getCenterY(int i10, double d10, double d11) {
        int i11 = this.imageHeight;
        return (int) ((((((double) this.f58117x) + (((double) this.width) / 2.0d)) * ((double) i10)) / ((double) i11)) * (d10 / ((((double) this.imageWidth) * d11) / ((double) i11))));
    }

    public String toString() {
        return "RectData{imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ", width=" + this.width + ", height=" + this.height + ", x=" + this.f58117x + ", y=" + this.f58118y + '}';
    }
}
