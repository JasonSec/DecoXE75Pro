package org.bouncycastle.pqc.crypto.rainbow;

public class g extends d {

    /* renamed from: c  reason: collision with root package name */
    private short[][] f101767c;

    /* renamed from: d  reason: collision with root package name */
    private short[][] f101768d;

    /* renamed from: e  reason: collision with root package name */
    private short[] f101769e;

    public g(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        super(false, i10);
        this.f101767c = sArr;
        this.f101768d = sArr2;
        this.f101769e = sArr3;
    }

    public short[][] g() {
        return this.f101767c;
    }

    public short[] h() {
        return this.f101769e;
    }

    public short[][] i() {
        return this.f101768d;
    }
}
