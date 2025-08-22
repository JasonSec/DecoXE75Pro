package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.y;
import org.bouncycastle.pqc.crypto.xmss.e0;
import org.bouncycastle.pqc.crypto.xmss.f0;
import org.bouncycastle.pqc.crypto.xmss.g;

public final class q implements d {

    /* renamed from: g  reason: collision with root package name */
    private d0 f102051g;

    /* renamed from: h  reason: collision with root package name */
    private SecureRandom f102052h;

    private e0 c(d0 d0Var, SecureRandom secureRandom) {
        int h10 = d0Var.h();
        byte[] bArr = new byte[h10];
        secureRandom.nextBytes(bArr);
        byte[] bArr2 = new byte[h10];
        secureRandom.nextBytes(bArr2);
        byte[] bArr3 = new byte[h10];
        secureRandom.nextBytes(bArr3);
        return new e0.b(d0Var).r(bArr).q(bArr2).o(bArr3).k(new BDS(d0Var, bArr3, bArr, (g) new g.b().e())).j();
    }

    public void a(y yVar) {
        p pVar = (p) yVar;
        this.f102052h = pVar.a();
        this.f102051g = pVar.c();
    }

    public c b() {
        e0 c10 = c(this.f102051g, this.f102052h);
        XMSSNode root = c10.h().getRoot();
        e0 j10 = new e0.b(this.f102051g).r(c10.o()).q(c10.n()).o(c10.l()).p(root.getValue()).k(c10.h()).j();
        return new c((org.bouncycastle.crypto.params.c) new f0.b(this.f102051g).h(root.getValue()).g(j10.l()).e(), (org.bouncycastle.crypto.params.c) j10);
    }
}
