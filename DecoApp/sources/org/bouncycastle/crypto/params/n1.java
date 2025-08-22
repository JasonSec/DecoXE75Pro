package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class n1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f51096a;

    public n1(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public n1(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f51096a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public byte[] a() {
        return this.f51096a;
    }
}
