package org.bouncycastle.pqc.crypto.sphincsplus;

import org.bouncycastle.util.a;

public class q extends n {

    /* renamed from: c  reason: collision with root package name */
    private final f f101911c;

    q(o oVar, f fVar) {
        super(false, oVar);
        this.f101911c = fVar;
    }

    public q(o oVar, byte[] bArr) {
        super(false, oVar);
        int i10 = oVar.a().f101860b;
        int i11 = i10 * 2;
        if (bArr.length == i11) {
            this.f101911c = new f(a.W(bArr, 0, i10), a.W(bArr, i10, i11));
            return;
        }
        throw new IllegalArgumentException("public key encoding does not match parameters");
    }

    public byte[] g() {
        return a.p(this.f101911c.f101849b);
    }

    public byte[] getEncoded() {
        f fVar = this.f101911c;
        return a.B(fVar.f101848a, fVar.f101849b);
    }

    public byte[] h() {
        return a.p(this.f101911c.f101848a);
    }
}
