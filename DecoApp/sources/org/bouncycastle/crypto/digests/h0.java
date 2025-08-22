package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class h0 extends r {

    /* renamed from: q  reason: collision with root package name */
    private static final int f34360q = 64;

    public h0() {
    }

    public h0(h0 h0Var) {
        super(h0Var);
    }

    public h0(byte[] bArr) {
        w(bArr);
    }

    public byte[] a() {
        byte[] bArr = new byte[r()];
        super.s(bArr);
        return bArr;
    }

    public String b() {
        return "SHA-512";
    }

    public m copy() {
        return new h0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        q();
        o.z(this.f34518e, bArr, i10);
        o.z(this.f34519f, bArr, i10 + 8);
        o.z(this.f34520g, bArr, i10 + 16);
        o.z(this.f34521h, bArr, i10 + 24);
        o.z(this.f34522i, bArr, i10 + 32);
        o.z(this.f34523j, bArr, i10 + 40);
        o.z(this.f34524k, bArr, i10 + 48);
        o.z(this.f34525l, bArr, i10 + 56);
        reset();
        return 64;
    }

    public int e() {
        return 64;
    }

    public void i(m mVar) {
        p((h0) mVar);
    }

    public void reset() {
        super.reset();
        this.f34518e = 7640891576956012808L;
        this.f34519f = -4942790177534073029L;
        this.f34520g = 4354685564936845355L;
        this.f34521h = -6534734903238641935L;
        this.f34522i = 5840696475078001361L;
        this.f34523j = -7276294671716946913L;
        this.f34524k = 2270897969802886507L;
        this.f34525l = 6620516959819538809L;
    }
}
