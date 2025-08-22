package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;

public class a0 extends w {

    /* renamed from: e  reason: collision with root package name */
    public static final b f96727e;

    /* renamed from: f  reason: collision with root package name */
    public static final b f96728f;

    /* renamed from: g  reason: collision with root package name */
    public static final t f96729g = new t(20);

    /* renamed from: h  reason: collision with root package name */
    public static final t f96730h = new t(1);

    /* renamed from: a  reason: collision with root package name */
    private b f96731a;

    /* renamed from: b  reason: collision with root package name */
    private b f96732b;

    /* renamed from: c  reason: collision with root package name */
    private t f96733c;

    /* renamed from: d  reason: collision with root package name */
    private t f96734d;

    static {
        b bVar = new b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b);
        f96727e = bVar;
        f96728f = new b(s.f96810g5, bVar);
    }

    public a0() {
        this.f96731a = f96727e;
        this.f96732b = f96728f;
        this.f96733c = f96729g;
        this.f96734d = f96730h;
    }

    private a0(f0 f0Var) {
        this.f96731a = f96727e;
        this.f96732b = f96728f;
        this.f96733c = f96729g;
        this.f96734d = f96730h;
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            n0 n0Var = (n0) f0Var.c0(i10);
            int n10 = n0Var.n();
            if (n10 == 0) {
                this.f96731a = b.L(n0Var, true);
            } else if (n10 == 1) {
                this.f96732b = b.L(n0Var, true);
            } else if (n10 == 2) {
                this.f96733c = t.a0(n0Var, true);
            } else if (n10 == 3) {
                this.f96734d = t.a0(n0Var, true);
            } else {
                throw new IllegalArgumentException("unknown tag");
            }
        }
    }

    public a0(b bVar, b bVar2, t tVar, t tVar2) {
        this.f96731a = bVar;
        this.f96732b = bVar2;
        this.f96733c = tVar;
        this.f96734d = tVar2;
    }

    public static a0 K(Object obj) {
        if (obj instanceof a0) {
            return (a0) obj;
        }
        if (obj != null) {
            return new a0(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f96731a;
    }

    public b L() {
        return this.f96732b;
    }

    public BigInteger Q() {
        return this.f96733c.c0();
    }

    public BigInteger S() {
        return this.f96734d.c0();
    }

    public c0 o() {
        i iVar = new i(4);
        if (!this.f96731a.equals(f96727e)) {
            iVar.a(new n2(true, 0, (h) this.f96731a));
        }
        if (!this.f96732b.equals(f96728f)) {
            iVar.a(new n2(true, 1, (h) this.f96732b));
        }
        if (!this.f96733c.T(f96729g)) {
            iVar.a(new n2(true, 2, (h) this.f96733c));
        }
        if (!this.f96734d.T(f96730h)) {
            iVar.a(new n2(true, 3, (h) this.f96734d));
        }
        return new j2(iVar);
    }
}
