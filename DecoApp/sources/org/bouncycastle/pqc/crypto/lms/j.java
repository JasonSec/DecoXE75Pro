package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.s;

class j {

    /* renamed from: a  reason: collision with root package name */
    private final LMOtsParameters f101470a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f101471b;

    /* renamed from: c  reason: collision with root package name */
    private final int f101472c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f101473d;

    public j(LMOtsParameters lMOtsParameters, byte[] bArr, int i10, byte[] bArr2) {
        this.f101470a = lMOtsParameters;
        this.f101471b = bArr;
        this.f101472c = i10;
        this.f101473d = bArr2;
    }

    /* access modifiers changed from: package-private */
    public b0 a() {
        b0 b0Var = new b0(this.f101471b, this.f101473d, b.a(this.f101470a.b()));
        b0Var.i(this.f101472c);
        return b0Var;
    }

    public byte[] b() {
        return this.f101471b;
    }

    public byte[] c() {
        return this.f101473d;
    }

    public LMOtsParameters d() {
        return this.f101470a;
    }

    public int e() {
        return this.f101472c;
    }

    /* access modifiers changed from: package-private */
    public n f(LMSigParameters lMSigParameters, byte[][] bArr) {
        byte[] bArr2 = new byte[32];
        b0 a10 = a();
        a10.h(-3);
        a10.a(bArr2, false);
        s a11 = b.a(this.f101470a.b());
        a0.b(b(), a11);
        a0.e(e(), a11);
        a0.d(-32383, a11);
        a0.b(bArr2, a11);
        return new n(this, lMSigParameters, a11, bArr2, bArr);
    }
}
