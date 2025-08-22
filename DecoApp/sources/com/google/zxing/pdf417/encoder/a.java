package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b[] f27459a;

    /* renamed from: b  reason: collision with root package name */
    private int f27460b;

    /* renamed from: c  reason: collision with root package name */
    private final int f27461c;

    /* renamed from: d  reason: collision with root package name */
    private final int f27462d;

    a(int i10, int i11) {
        b[] bVarArr = new b[i10];
        this.f27459a = bVarArr;
        int length = bVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f27459a[i12] = new b(((i11 + 4) * 17) + 1);
        }
        this.f27462d = i11 * 17;
        this.f27461c = i10;
        this.f27460b = -1;
    }

    /* access modifiers changed from: package-private */
    public b a() {
        return this.f27459a[this.f27460b];
    }

    public byte[][] b() {
        return c(1, 1);
    }

    public byte[][] c(int i10, int i11) {
        int[] iArr = new int[2];
        iArr[1] = this.f27462d * i10;
        iArr[0] = this.f27461c * i11;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        int i12 = this.f27461c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f27459a[i13 / i11].b(i10);
        }
        return bArr;
    }

    /* access modifiers changed from: package-private */
    public void d(int i10, int i11, byte b10) {
        this.f27459a[i11].c(i10, b10);
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f27460b++;
    }
}
