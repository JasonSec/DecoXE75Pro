package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.pqc.crypto.xmss.g;
import org.bouncycastle.pqc.crypto.xmss.g0;
import org.bouncycastle.pqc.crypto.xmss.z;
import org.bouncycastle.util.a;
import zo.g;

public class a0 implements g {

    /* renamed from: a  reason: collision with root package name */
    private x f101931a;

    /* renamed from: b  reason: collision with root package name */
    private y f101932b;

    /* renamed from: c  reason: collision with root package name */
    private w f101933c;

    /* renamed from: d  reason: collision with root package name */
    private d0 f101934d;

    /* renamed from: e  reason: collision with root package name */
    private h f101935e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f101936f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f101937g;

    private m f(byte[] bArr, g gVar) {
        if (bArr.length != this.f101933c.g()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        } else if (gVar != null) {
            h hVar = this.f101935e;
            hVar.l(hVar.k(this.f101931a.o(), gVar), this.f101931a.l());
            return this.f101935e.m(bArr, gVar);
        } else {
            throw new NullPointerException("otsHashAddress == null");
        }
    }

    public void a(boolean z10, k kVar) {
        w wVar;
        if (z10) {
            this.f101937g = true;
            this.f101936f = false;
            x xVar = (x) kVar;
            this.f101931a = xVar;
            wVar = xVar.k();
        } else {
            this.f101937g = false;
            y yVar = (y) kVar;
            this.f101932b = yVar;
            wVar = yVar.g();
        }
        this.f101933c = wVar;
        this.f101934d = wVar.j();
        this.f101935e = this.f101933c.h();
    }

    public byte[] b(byte[] bArr) {
        byte[] r10;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            throw new NullPointerException("message == null");
        } else if (this.f101937g) {
            x xVar = this.f101931a;
            if (xVar != null) {
                synchronized (xVar) {
                    if (this.f101931a.getUsagesRemaining() <= 0) {
                        throw new IllegalStateException("no usages of private key remaining");
                    } else if (!this.f101931a.h().isEmpty()) {
                        try {
                            BDSStateMap h10 = this.f101931a.h();
                            long i10 = this.f101931a.i();
                            this.f101933c.a();
                            int b10 = this.f101934d.b();
                            if (this.f101931a.getUsagesRemaining() > 0) {
                                byte[] d10 = this.f101935e.d().d(this.f101931a.n(), k0.t(i10, 32));
                                byte[] c10 = this.f101935e.d().c(a.C(d10, this.f101931a.m(), k0.t(i10, this.f101933c.g())), bArr2);
                                this.f101936f = true;
                                z f10 = new z.b(this.f101933c).g(i10).h(d10).f();
                                long l10 = k0.l(i10, b10);
                                int k10 = k0.k(i10, b10);
                                this.f101935e.l(new byte[this.f101933c.g()], this.f101931a.l());
                                g gVar = (g) ((g.b) new g.b().i(l10)).p(k10).e();
                                if (h10.get(0) == null || k10 == 0) {
                                    h10.put(0, new BDS(this.f101934d, this.f101931a.l(), this.f101931a.o(), gVar));
                                }
                                f10.c().add(new g0.a(this.f101934d).h(f(c10, gVar)).f(h10.get(0).getAuthenticationPath()).e());
                                for (int i11 = 1; i11 < this.f101933c.b(); i11++) {
                                    XMSSNode root = h10.get(i11 - 1).getRoot();
                                    int k11 = k0.k(l10, b10);
                                    l10 = k0.l(l10, b10);
                                    g gVar2 = (g) ((g.b) ((g.b) new g.b().h(i11)).i(l10)).p(k11).e();
                                    m f11 = f(root.getValue(), gVar2);
                                    if (h10.get(i11) == null || k0.p(i10, b10, i11)) {
                                        h10.put(i11, new BDS(this.f101934d, this.f101931a.l(), this.f101931a.o(), gVar2));
                                    }
                                    f10.c().add(new g0.a(this.f101934d).h(f11).f(h10.get(i11).getAuthenticationPath()).e());
                                }
                                r10 = f10.r();
                            } else {
                                throw new IllegalStateException("index out of bounds");
                            }
                        } finally {
                            this.f101931a.p();
                        }
                    } else {
                        throw new IllegalStateException("not initialized");
                    }
                }
                return r10;
            }
            throw new IllegalStateException("signing key no longer usable");
        } else {
            throw new IllegalStateException("signer not initialized for signature generation");
        }
    }

    public c c() {
        if (this.f101936f) {
            x xVar = this.f101931a;
            this.f101931a = null;
            return xVar;
        }
        x xVar2 = this.f101931a;
        if (xVar2 != null) {
            this.f101931a = xVar2.j();
        }
        return xVar2;
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("message == null");
        } else if (bArr2 == null) {
            throw new NullPointerException("signature == null");
        } else if (this.f101932b != null) {
            z f10 = new z.b(this.f101933c).j(bArr2).f();
            byte[] c10 = this.f101935e.d().c(a.C(f10.b(), this.f101932b.i(), k0.t(f10.a(), this.f101933c.g())), bArr);
            long a10 = f10.a();
            int b10 = this.f101934d.b();
            long l10 = k0.l(a10, b10);
            int k10 = k0.k(a10, b10);
            this.f101935e.l(new byte[this.f101933c.g()], this.f101932b.h());
            g0 g0Var = f10.c().get(0);
            XMSSNode a11 = l0.a(this.f101935e, b10, c10, g0Var, (g) ((g.b) new g.b().i(l10)).p(k10).e(), k10);
            int i10 = 1;
            while (i10 < this.f101933c.b()) {
                int k11 = k0.k(l10, b10);
                long l11 = k0.l(l10, b10);
                int i11 = b10;
                a11 = l0.a(this.f101935e, i11, a11.getValue(), f10.c().get(i10), (g) ((g.b) ((g.b) new g.b().h(i10)).i(l11)).p(k11).e(), k11);
                i10++;
                l10 = l11;
            }
            return a.I(a11.getValue(), this.f101932b.i());
        } else {
            throw new NullPointerException("publicKey == null");
        }
    }

    public long e() {
        return this.f101931a.getUsagesRemaining();
    }
}
