package com.bumptech.glide.load.engine.bitmap_recycle;

public final class i implements a<int[]> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f18782a = "IntegerArrayPool";

    public int a() {
        return 4;
    }

    /* renamed from: c */
    public int b(int[] iArr) {
        return iArr.length;
    }

    /* renamed from: d */
    public int[] newArray(int i10) {
        return new int[i10];
    }

    public String getTag() {
        return f18782a;
    }
}
