package org.bouncycastle.pqc.crypto.xmss;

final class k {

    /* renamed from: a  reason: collision with root package name */
    private final byte[][] f102031a;

    protected k(j jVar, byte[][] bArr) {
        if (jVar == null) {
            throw new NullPointerException("params == null");
        } else if (bArr == null) {
            throw new NullPointerException("privateKey == null");
        } else if (k0.m(bArr)) {
            throw new NullPointerException("privateKey byte array == null");
        } else if (bArr.length == jVar.a()) {
            int i10 = 0;
            while (i10 < bArr.length) {
                if (bArr[i10].length == jVar.f()) {
                    i10++;
                } else {
                    throw new IllegalArgumentException("wrong privateKey format");
                }
            }
            this.f102031a = k0.e(bArr);
        } else {
            throw new IllegalArgumentException("wrong privateKey format");
        }
    }

    /* access modifiers changed from: protected */
    public byte[][] a() {
        return k0.e(this.f102031a);
    }
}
