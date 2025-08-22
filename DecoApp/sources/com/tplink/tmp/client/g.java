package com.tplink.tmp.client;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private short f57899a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f57900b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f57901c;

    public g(short s10) {
        this.f57901c = true;
        this.f57899a = s10;
    }

    public g(short s10, byte[] bArr) {
        this.f57901c = true;
        this.f57899a = s10;
        this.f57900b = bArr;
    }

    public g(short s10, byte[] bArr, boolean z10) {
        this.f57899a = s10;
        this.f57900b = bArr;
        this.f57901c = z10;
    }

    public short a() {
        return this.f57899a;
    }

    public byte[] b() {
        return this.f57900b;
    }

    public boolean c() {
        return this.f57901c;
    }

    public void d(boolean z10) {
        this.f57901c = z10;
    }

    public void e(short s10) {
        this.f57899a = s10;
    }

    public void f(byte[] bArr) {
        this.f57900b = bArr;
    }
}
