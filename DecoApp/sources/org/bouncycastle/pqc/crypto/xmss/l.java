package org.bouncycastle.pqc.crypto.xmss;

final class l {

    /* renamed from: a  reason: collision with root package name */
    private final byte[][] f102035a;

    protected l(j jVar, byte[][] bArr) {
        if (jVar == null) {
            throw new NullPointerException("params == null");
        } else if (bArr == null) {
            throw new NullPointerException("publicKey == null");
        } else if (k0.m(bArr)) {
            throw new NullPointerException("publicKey byte array == null");
        } else if (bArr.length == jVar.a()) {
            int i10 = 0;
            while (i10 < bArr.length) {
                if (bArr[i10].length == jVar.f()) {
                    i10++;
                } else {
                    throw new IllegalArgumentException("wrong publicKey format");
                }
            }
            this.f102035a = k0.e(bArr);
        } else {
            throw new IllegalArgumentException("wrong publicKey size");
        }
    }

    /* access modifiers changed from: protected */
    public byte[][] a() {
        return k0.e(this.f102035a);
    }
}
