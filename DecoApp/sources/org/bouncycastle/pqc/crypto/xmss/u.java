package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.y;
import org.bouncycastle.pqc.crypto.xmss.g;
import org.bouncycastle.pqc.crypto.xmss.x;
import org.bouncycastle.pqc.crypto.xmss.y;

public final class u implements d {

    /* renamed from: g  reason: collision with root package name */
    private w f102064g;

    /* renamed from: h  reason: collision with root package name */
    private d0 f102065h;

    /* renamed from: i  reason: collision with root package name */
    private SecureRandom f102066i;

    private x c(BDSStateMap bDSStateMap) {
        int g10 = this.f102064g.g();
        byte[] bArr = new byte[g10];
        this.f102066i.nextBytes(bArr);
        byte[] bArr2 = new byte[g10];
        this.f102066i.nextBytes(bArr2);
        byte[] bArr3 = new byte[g10];
        this.f102066i.nextBytes(bArr3);
        return new x.b(this.f102064g).s(bArr).r(bArr2).p(bArr3).l(bDSStateMap).k();
    }

    public void a(y yVar) {
        t tVar = (t) yVar;
        this.f102066i = tVar.a();
        w c10 = tVar.c();
        this.f102064g = c10;
        this.f102065h = c10.j();
    }

    public c b() {
        x c10 = c(new x.b(this.f102064g).k().h());
        this.f102065h.i().l(new byte[this.f102064g.g()], c10.l());
        int b10 = this.f102064g.b() - 1;
        BDS bds = new BDS(this.f102065h, c10.l(), c10.o(), (g) ((g.b) new g.b().h(b10)).e());
        XMSSNode root = bds.getRoot();
        c10.h().put(b10, bds);
        x k10 = new x.b(this.f102064g).s(c10.o()).r(c10.n()).p(c10.l()).q(root.getValue()).l(c10.h()).k();
        return new c((org.bouncycastle.crypto.params.c) new y.b(this.f102064g).h(root.getValue()).g(k10.l()).e(), (org.bouncycastle.crypto.params.c) k10);
    }
}
