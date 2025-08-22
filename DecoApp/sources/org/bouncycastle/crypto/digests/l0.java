package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.v;

public class l0 implements v {

    /* renamed from: a  reason: collision with root package name */
    private v f34395a;

    /* renamed from: b  reason: collision with root package name */
    private int f34396b;

    public l0(v vVar, int i10) {
        if (vVar == null) {
            throw new IllegalArgumentException("baseDigest must not be null");
        } else if (i10 <= vVar.e()) {
            this.f34395a = vVar;
            this.f34396b = i10;
        } else {
            throw new IllegalArgumentException("baseDigest output not large enough to support length");
        }
    }

    public String b() {
        return this.f34395a.b() + "(" + (this.f34396b * 8) + ")";
    }

    public int doFinal(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[this.f34395a.e()];
        this.f34395a.doFinal(bArr2, 0);
        System.arraycopy(bArr2, 0, bArr, i10, this.f34396b);
        return this.f34396b;
    }

    public int e() {
        return this.f34396b;
    }

    public int h() {
        return this.f34395a.h();
    }

    public void reset() {
        this.f34395a.reset();
    }

    public void update(byte b10) {
        this.f34395a.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f34395a.update(bArr, i10, i11);
    }
}
