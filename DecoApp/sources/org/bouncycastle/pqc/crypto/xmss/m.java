package org.bouncycastle.pqc.crypto.xmss;

final class m {

    /* renamed from: a  reason: collision with root package name */
    private byte[][] f102036a;

    protected m(j jVar, byte[][] bArr) {
        if (jVar == null) {
            throw new NullPointerException("params == null");
        } else if (bArr == null) {
            throw new NullPointerException("signature == null");
        } else if (k0.m(bArr)) {
            throw new NullPointerException("signature byte array == null");
        } else if (bArr.length == jVar.a()) {
            int i10 = 0;
            while (i10 < bArr.length) {
                if (bArr[i10].length == jVar.f()) {
                    i10++;
                } else {
                    throw new IllegalArgumentException("wrong signature format");
                }
            }
            this.f102036a = k0.e(bArr);
        } else {
            throw new IllegalArgumentException("wrong signature size");
        }
    }

    public byte[][] a() {
        return k0.e(this.f102036a);
    }
}
