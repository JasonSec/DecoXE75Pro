package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class b2 implements k {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50976a;

    /* renamed from: b  reason: collision with root package name */
    private int f50977b;

    public b2(byte[] bArr, int i10) {
        if (bArr.length <= 255) {
            byte[] bArr2 = new byte[bArr.length];
            this.f50976a = bArr2;
            this.f50977b = i10;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return;
        }
        throw new IllegalArgumentException("RC5 key length can be no greater than 255");
    }

    public byte[] a() {
        return this.f50976a;
    }

    public int b() {
        return this.f50977b;
    }
}
