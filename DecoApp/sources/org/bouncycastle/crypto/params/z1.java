package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class z1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51194a;

    /* renamed from: b  reason: collision with root package name */
    private k f51195b;

    public z1(k kVar, byte[] bArr) {
        this(kVar, bArr, 0, bArr.length);
    }

    public z1(k kVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f51194a = bArr2;
        this.f51195b = kVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public k a() {
        return this.f51195b;
    }

    public byte[] b() {
        return this.f51194a;
    }
}
