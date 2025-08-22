package jcifs.util;

import tl.m;

public class a implements m {

    /* renamed from: j0  reason: collision with root package name */
    private byte[] f92126j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f92127k0;

    /* renamed from: l0  reason: collision with root package name */
    private int f92128l0;

    public a(byte[] bArr, int i10, int i11) {
        this.f92126j0 = bArr;
        this.f92127k0 = i10;
        this.f92128l0 = i11;
    }

    public int p(byte[] bArr, int i10) {
        System.arraycopy(this.f92126j0, this.f92127k0, bArr, i10, this.f92128l0);
        return this.f92128l0;
    }

    public int size() {
        return this.f92128l0;
    }
}
