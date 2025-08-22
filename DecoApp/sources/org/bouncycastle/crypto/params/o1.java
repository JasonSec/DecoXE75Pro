package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.r;

public class o1 implements r {

    /* renamed from: a  reason: collision with root package name */
    byte[] f51106a;

    public o1(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public o1(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f51106a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }

    public byte[] a() {
        return this.f51106a;
    }
}
