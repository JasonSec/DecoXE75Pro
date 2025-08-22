package org.bouncycastle.pqc.crypto.sphincsplus;

import org.bouncycastle.util.a;

public class p extends n {

    /* renamed from: c  reason: collision with root package name */
    final j f101909c;

    /* renamed from: d  reason: collision with root package name */
    final f f101910d;

    p(o oVar, j jVar, f fVar) {
        super(true, oVar);
        this.f101909c = jVar;
        this.f101910d = fVar;
    }

    public p(o oVar, byte[] bArr) {
        super(true, oVar);
        int i10 = oVar.a().f101860b;
        int i11 = i10 * 4;
        if (bArr.length == i11) {
            int i12 = i10 * 2;
            this.f101909c = new j(a.W(bArr, 0, i10), a.W(bArr, i10, i12));
            int i13 = i10 * 3;
            this.f101910d = new f(a.W(bArr, i12, i13), a.W(bArr, i13, i11));
            return;
        }
        throw new IllegalArgumentException("private key encoding does not match parameters");
    }

    public byte[] g() {
        return a.p(this.f101909c.f101858b);
    }

    public byte[] getEncoded() {
        j jVar = this.f101909c;
        byte[] bArr = jVar.f101857a;
        byte[] bArr2 = jVar.f101858b;
        f fVar = this.f101910d;
        return a.D(bArr, bArr2, fVar.f101848a, fVar.f101849b);
    }

    public byte[] h() {
        f fVar = this.f101910d;
        return a.B(fVar.f101848a, fVar.f101849b);
    }

    public byte[] i() {
        return a.p(this.f101910d.f101848a);
    }

    public byte[] j() {
        return a.p(this.f101909c.f101857a);
    }
}
