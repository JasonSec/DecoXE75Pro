package org.bouncycastle.cert.crmf;

import gn.a;
import gn.e;
import gn.g;
import gn.h;
import gn.n;
import gn.q;
import gn.r;
import gn.w;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.j1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.CertIOException;
import org.bouncycastle.operator.f;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f97845a;

    /* renamed from: b  reason: collision with root package name */
    private a0 f97846b;

    /* renamed from: c  reason: collision with root package name */
    private h f97847c;

    /* renamed from: d  reason: collision with root package name */
    private List f97848d;

    /* renamed from: e  reason: collision with root package name */
    private f f97849e;

    /* renamed from: f  reason: collision with root package name */
    private k f97850f;

    /* renamed from: g  reason: collision with root package name */
    private char[] f97851g;

    /* renamed from: h  reason: collision with root package name */
    private b0 f97852h;

    /* renamed from: i  reason: collision with root package name */
    private int f97853i = 2;

    /* renamed from: j  reason: collision with root package name */
    private r f97854j;

    /* renamed from: k  reason: collision with root package name */
    private u f97855k;

    /* renamed from: l  reason: collision with root package name */
    private q f97856l;

    public d(BigInteger bigInteger) {
        this.f97845a = bigInteger;
        this.f97846b = new a0();
        this.f97847c = new h();
        this.f97848d = new ArrayList();
    }

    private j1 e(Date date) {
        if (date != null) {
            return new j1(date);
        }
        return null;
    }

    public d a(e eVar) {
        this.f97848d.add(eVar);
        return this;
    }

    public d b(y yVar, boolean z10, org.bouncycastle.asn1.h hVar) throws CertIOException {
        b.a(this.f97846b, yVar, z10, hVar);
        return this;
    }

    public d c(y yVar, boolean z10, byte[] bArr) {
        this.f97846b.b(yVar, z10, bArr);
        return this;
    }

    public c d() throws CRMFException {
        gn.u uVar;
        gn.u uVar2;
        i iVar = new i();
        iVar.a(new t(this.f97845a));
        if (!this.f97846b.h()) {
            this.f97847c.c(this.f97846b.e());
        }
        iVar.a(this.f97847c.b());
        if (!this.f97848d.isEmpty()) {
            i iVar2 = new i();
            for (e eVar : this.f97848d) {
                iVar2.a(new a(eVar.getType(), eVar.getValue()));
            }
            iVar.a(new j2(iVar2));
        }
        gn.f Q = gn.f.Q(new j2(iVar));
        i iVar3 = new i();
        iVar3.a(Q);
        if (this.f97849e != null) {
            g K = Q.K();
            if (K.W() == null || K.S() == null) {
                o oVar = new o(Q.K().S());
                b0 b0Var = this.f97852h;
                if (b0Var != null) {
                    oVar.c(b0Var);
                } else {
                    oVar.b(new l(this.f97850f), this.f97851g);
                }
                uVar = new gn.u(oVar.a(this.f97849e));
            } else {
                uVar = new gn.u(new o(Q).a(this.f97849e));
            }
        } else {
            r rVar = this.f97854j;
            if (rVar != null) {
                uVar2 = new gn.u(this.f97853i, rVar);
            } else {
                q qVar = this.f97856l;
                if (qVar != null) {
                    uVar2 = new gn.u(3, r.J(new n2(false, 3, (org.bouncycastle.asn1.h) qVar)));
                } else {
                    if (this.f97855k != null) {
                        uVar = new gn.u();
                    }
                    return new c(e.L(new j2(iVar3)));
                }
            }
            iVar3.a(uVar2);
            return new c(e.L(new j2(iVar3)));
        }
        iVar3.a(uVar);
        return new c(e.L(new j2(iVar3)));
    }

    public d f(k kVar, char[] cArr) {
        this.f97850f = kVar;
        this.f97851g = cArr;
        return this;
    }

    public d g(org.bouncycastle.asn1.x500.d dVar) {
        return h(new b0(dVar));
    }

    public d h(b0 b0Var) {
        this.f97852h = b0Var;
        return this;
    }

    public d i(org.bouncycastle.asn1.x500.d dVar) {
        if (dVar != null) {
            this.f97847c.e(dVar);
        }
        return this;
    }

    public d j(q qVar) {
        if (this.f97849e == null && this.f97855k == null && this.f97854j == null) {
            this.f97856l = qVar;
            return this;
        }
        throw new IllegalStateException("only one proof of possession allowed");
    }

    public d k() {
        if (this.f97849e == null && this.f97854j == null) {
            this.f97855k = d2.f96091b;
            return this;
        }
        throw new IllegalStateException("only one proof of possession allowed");
    }

    public d l(f fVar) {
        if (this.f97854j == null && this.f97855k == null && this.f97856l == null) {
            this.f97849e = fVar;
            return this;
        }
        throw new IllegalStateException("only one proof of possession allowed");
    }

    public d m(int i10, w wVar) {
        if (this.f97849e != null || this.f97855k != null || this.f97856l != null) {
            throw new IllegalStateException("only one proof of possession allowed");
        } else if (i10 == 2 || i10 == 3) {
            this.f97853i = i10;
            this.f97854j = new r(wVar);
            return this;
        } else {
            throw new IllegalArgumentException("type must be ProofOfPossession.TYPE_KEY_ENCIPHERMENT || ProofOfPossession.TYPE_KEY_AGREEMENT");
        }
    }

    public d n(w wVar) {
        if (this.f97849e == null && this.f97855k == null && this.f97856l == null) {
            this.f97853i = 2;
            this.f97854j = new r(wVar);
            return this;
        }
        throw new IllegalStateException("only one proof of possession allowed");
    }

    public d o(c1 c1Var) {
        if (c1Var != null) {
            this.f97847c.g(c1Var);
        }
        return this;
    }

    public d p(BigInteger bigInteger) {
        if (bigInteger != null) {
            this.f97847c.h(new t(bigInteger));
        }
        return this;
    }

    public d q(org.bouncycastle.asn1.x500.d dVar) {
        if (dVar != null) {
            this.f97847c.j(dVar);
        }
        return this;
    }

    public d r(Date date, Date date2) {
        this.f97847c.l(new n(e(date), e(date2)));
        return this;
    }
}
