package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class e0 extends w {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f97252d = BigInteger.valueOf(0);

    /* renamed from: a  reason: collision with root package name */
    private b0 f97253a;

    /* renamed from: b  reason: collision with root package name */
    private t f97254b;

    /* renamed from: c  reason: collision with root package name */
    private t f97255c;

    private e0(f0 f0Var) {
        n0 n0Var;
        this.f97253a = b0.K(f0Var.c0(0));
        int size = f0Var.size();
        if (size != 1) {
            if (size == 2) {
                n0Var = n0.k0(f0Var.c0(1));
                int n10 = n0Var.n();
                if (n10 == 0) {
                    this.f97254b = t.a0(n0Var, false);
                    return;
                } else if (n10 != 1) {
                    throw new IllegalArgumentException("Bad tag number: " + n0Var.n());
                }
            } else if (size == 3) {
                n0 k02 = n0.k0(f0Var.c0(1));
                if (k02.n() == 0) {
                    this.f97254b = t.a0(k02, false);
                    n0Var = n0.k0(f0Var.c0(2));
                    if (n0Var.n() != 1) {
                        throw new IllegalArgumentException("Bad tag number for 'maximum': " + n0Var.n());
                    }
                } else {
                    throw new IllegalArgumentException("Bad tag number for 'minimum': " + k02.n());
                }
            } else {
                throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
            }
            this.f97255c = t.a0(n0Var, false);
        }
    }

    public e0(b0 b0Var) {
        this(b0Var, (BigInteger) null, (BigInteger) null);
    }

    public e0(b0 b0Var, BigInteger bigInteger, BigInteger bigInteger2) {
        this.f97253a = b0Var;
        if (bigInteger2 != null) {
            this.f97255c = new t(bigInteger2);
        }
        this.f97254b = bigInteger == null ? null : new t(bigInteger);
    }

    public static e0 K(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof e0 ? (e0) obj : new e0(f0.a0(obj));
    }

    public static e0 L(n0 n0Var, boolean z10) {
        return new e0(f0.b0(n0Var, z10));
    }

    public b0 J() {
        return this.f97253a;
    }

    public BigInteger Q() {
        t tVar = this.f97255c;
        if (tVar == null) {
            return null;
        }
        return tVar.c0();
    }

    public BigInteger S() {
        t tVar = this.f97254b;
        return tVar == null ? f97252d : tVar.c0();
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f97253a);
        t tVar = this.f97254b;
        if (tVar != null && !tVar.d0(0)) {
            iVar.a(new n2(false, 0, (h) this.f97254b));
        }
        t tVar2 = this.f97255c;
        if (tVar2 != null) {
            iVar.a(new n2(false, 1, (h) tVar2));
        }
        return new j2(iVar);
    }
}
