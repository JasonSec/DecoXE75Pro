package org.bouncycastle.pqc.crypto.rainbow;

public class f extends d {

    /* renamed from: c  reason: collision with root package name */
    private short[][] f101761c;

    /* renamed from: d  reason: collision with root package name */
    private short[] f101762d;

    /* renamed from: e  reason: collision with root package name */
    private short[][] f101763e;

    /* renamed from: f  reason: collision with root package name */
    private short[] f101764f;

    /* renamed from: g  reason: collision with root package name */
    private int[] f101765g;

    /* renamed from: h  reason: collision with root package name */
    private a[] f101766h;

    public f(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        super(true, iArr[iArr.length - 1] - iArr[0]);
        this.f101761c = sArr;
        this.f101762d = sArr2;
        this.f101763e = sArr3;
        this.f101764f = sArr4;
        this.f101765g = iArr;
        this.f101766h = aVarArr;
    }

    public short[] g() {
        return this.f101762d;
    }

    public short[] h() {
        return this.f101764f;
    }

    public short[][] i() {
        return this.f101761c;
    }

    public short[][] j() {
        return this.f101763e;
    }

    public a[] k() {
        return this.f101766h;
    }

    public int[] l() {
        return this.f101765g;
    }
}
