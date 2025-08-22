package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.s;

class b0 {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f101449a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f101450b;

    /* renamed from: c  reason: collision with root package name */
    private final s f101451c;

    /* renamed from: d  reason: collision with root package name */
    private int f101452d;

    /* renamed from: e  reason: collision with root package name */
    private int f101453e;

    public b0(byte[] bArr, byte[] bArr2, s sVar) {
        this.f101449a = bArr;
        this.f101450b = bArr2;
        this.f101451c = sVar;
    }

    public void a(byte[] bArr, boolean z10) {
        b(bArr, z10, 0);
    }

    public void b(byte[] bArr, boolean z10, int i10) {
        c(bArr, i10);
        if (z10) {
            this.f101453e++;
        }
    }

    public byte[] c(byte[] bArr, int i10) {
        if (bArr.length >= this.f101451c.e()) {
            s sVar = this.f101451c;
            byte[] bArr2 = this.f101449a;
            sVar.update(bArr2, 0, bArr2.length);
            this.f101451c.update((byte) (this.f101452d >>> 24));
            this.f101451c.update((byte) (this.f101452d >>> 16));
            this.f101451c.update((byte) (this.f101452d >>> 8));
            this.f101451c.update((byte) this.f101452d);
            this.f101451c.update((byte) (this.f101453e >>> 8));
            this.f101451c.update((byte) this.f101453e);
            this.f101451c.update((byte) -1);
            s sVar2 = this.f101451c;
            byte[] bArr3 = this.f101450b;
            sVar2.update(bArr3, 0, bArr3.length);
            this.f101451c.doFinal(bArr, i10);
            return bArr;
        }
        throw new IllegalArgumentException("target length is less than digest size.");
    }

    public byte[] d() {
        return this.f101449a;
    }

    public int e() {
        return this.f101453e;
    }

    public byte[] f() {
        return this.f101450b;
    }

    public int g() {
        return this.f101452d;
    }

    public void h(int i10) {
        this.f101453e = i10;
    }

    public void i(int i10) {
        this.f101452d = i10;
    }
}
