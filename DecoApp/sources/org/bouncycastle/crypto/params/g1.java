package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;
import org.bouncycastle.util.a;

public class g1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51023a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51024b;

    /* renamed from: c  reason: collision with root package name */
    private int f51025c;

    public g1(byte[] bArr, byte[] bArr2, int i10) {
        this.f51023a = a.p(bArr);
        this.f51024b = a.p(bArr2);
        this.f51025c = i10;
    }

    public byte[] a() {
        return a.p(this.f51023a);
    }

    public byte[] b() {
        return a.p(this.f51024b);
    }

    public int c() {
        return this.f51025c;
    }
}
