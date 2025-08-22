package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class y1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51187a;

    /* renamed from: b  reason: collision with root package name */
    private k f51188b;

    public y1(k kVar, byte[] bArr) {
        this(kVar, bArr, 0, bArr.length);
    }

    public y1(k kVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f51187a = bArr2;
        this.f51188b = kVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public k a() {
        return this.f51188b;
    }

    public byte[] b() {
        return this.f51187a;
    }
}
