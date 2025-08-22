package org.bouncycastle.pqc.crypto.sphincsplus;

import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;
import zo.f;

public class r implements f {

    /* renamed from: a  reason: collision with root package name */
    private p f101912a;

    /* renamed from: b  reason: collision with root package name */
    private q f101913b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f101914c;

    public void a(boolean z10, k kVar) {
        if (!z10) {
            this.f101913b = (q) kVar;
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f101912a = (p) w1Var.a();
            this.f101914c = w1Var.b();
        } else {
            this.f101912a = (p) kVar;
        }
    }

    public byte[] b(byte[] bArr) {
        k a10 = this.f101912a.f().a();
        byte[] bArr2 = new byte[a10.f101860b];
        SecureRandom secureRandom = this.f101914c;
        if (secureRandom != null) {
            secureRandom.nextBytes(bArr2);
        }
        b bVar = new b(a10);
        byte[] e10 = a10.e(this.f101912a.f101909c.f101858b, bArr2, bArr);
        f fVar = this.f101912a.f101910d;
        d c10 = a10.c(e10, fVar.f101848a, fVar.f101849b, bArr);
        byte[] bArr3 = c10.f101845c;
        long j10 = c10.f101843a;
        int i10 = c10.f101844b;
        a aVar = new a();
        aVar.n(3);
        aVar.k(j10);
        aVar.i(i10);
        p pVar = this.f101912a;
        h[] d10 = bVar.d(bArr3, pVar.f101909c.f101857a, pVar.f101910d.f101848a, aVar);
        byte[] b10 = bVar.b(d10, bArr3, this.f101912a.f101910d.f101848a, aVar);
        new a().n(2);
        byte[] a11 = new c(a10, this.f101912a.j(), this.f101912a.i()).a(b10, j10, i10);
        int length = d10.length + 2;
        byte[][] bArr4 = new byte[length][];
        int i11 = 0;
        bArr4[0] = e10;
        while (i11 != d10.length) {
            int i12 = i11 + 1;
            h hVar = d10[i11];
            bArr4[i12] = a.B(hVar.f101854b, a.E(hVar.f101853a));
            i11 = i12;
        }
        bArr4[length - 1] = a11;
        return a.E(bArr4);
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        k a10 = this.f101913b.f().a();
        a aVar = new a();
        g gVar = new g(a10.f101860b, a10.f101868j, a10.f101867i, a10.f101866h, a10.f101870l, a10.f101863e, bArr2);
        byte[] a11 = gVar.a();
        h[] b10 = gVar.b();
        i[] c10 = gVar.c();
        d c11 = a10.c(a11, this.f101913b.h(), this.f101913b.g(), bArr);
        byte[] bArr3 = c11.f101845c;
        long j10 = c11.f101843a;
        int i10 = c11.f101844b;
        aVar.j(0);
        aVar.k(j10);
        aVar.n(3);
        aVar.i(i10);
        byte[] b11 = new b(a10).b(b10, bArr3, this.f101913b.h(), aVar);
        aVar.n(2);
        return new c(a10, (byte[]) null, this.f101913b.h()).c(b11, c10, this.f101913b.h(), j10, i10, this.f101913b.g());
    }
}
