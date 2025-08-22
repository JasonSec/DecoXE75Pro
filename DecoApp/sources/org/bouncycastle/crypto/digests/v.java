package org.bouncycastle.crypto.digests;

public class v implements org.bouncycastle.crypto.v {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.v f34577a;

    public v(org.bouncycastle.crypto.v vVar) {
        if (vVar != null) {
            this.f34577a = vVar;
            return;
        }
        throw new IllegalArgumentException("baseDigest must not be null");
    }

    public String b() {
        return this.f34577a.b();
    }

    public int doFinal(byte[] bArr, int i10) {
        return this.f34577a.doFinal(bArr, i10);
    }

    public int e() {
        return this.f34577a.e();
    }

    public int h() {
        return this.f34577a.h();
    }

    public void reset() {
        this.f34577a.reset();
    }

    public void update(byte b10) {
        this.f34577a.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f34577a.update(bArr, i10, i11);
    }
}
