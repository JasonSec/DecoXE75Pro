package com.bumptech.glide.load.engine.bitmap_recycle;

public final class g implements a<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f18775a = "ByteArrayPool";

    public int a() {
        return 1;
    }

    /* renamed from: c */
    public int b(byte[] bArr) {
        return bArr.length;
    }

    /* renamed from: d */
    public byte[] newArray(int i10) {
        return new byte[i10];
    }

    public String getTag() {
        return f18775a;
    }
}
