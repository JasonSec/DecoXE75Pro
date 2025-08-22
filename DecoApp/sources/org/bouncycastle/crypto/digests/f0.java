package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class f0 extends r {

    /* renamed from: q  reason: collision with root package name */
    private static final int f34339q = 48;

    public f0() {
    }

    public f0(f0 f0Var) {
        super(f0Var);
    }

    public f0(byte[] bArr) {
        w(bArr);
    }

    public byte[] a() {
        byte[] bArr = new byte[r()];
        super.s(bArr);
        return bArr;
    }

    public String b() {
        return "SHA-384";
    }

    public m copy() {
        return new f0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        q();
        o.z(this.f34518e, bArr, i10);
        o.z(this.f34519f, bArr, i10 + 8);
        o.z(this.f34520g, bArr, i10 + 16);
        o.z(this.f34521h, bArr, i10 + 24);
        o.z(this.f34522i, bArr, i10 + 32);
        o.z(this.f34523j, bArr, i10 + 40);
        reset();
        return 48;
    }

    public int e() {
        return 48;
    }

    public void i(m mVar) {
        super.p((f0) mVar);
    }

    public void reset() {
        super.reset();
        this.f34518e = -3766243637369397544L;
        this.f34519f = 7105036623409894663L;
        this.f34520g = -7973340178411365097L;
        this.f34521h = 1526699215303891257L;
        this.f34522i = 7436329637833083697L;
        this.f34523j = -8163818279084223215L;
        this.f34524k = -2662702644619276377L;
        this.f34525l = 5167115440072839076L;
    }
}
