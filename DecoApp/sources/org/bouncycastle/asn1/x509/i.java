package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.digests.c0;

public class i extends w {

    /* renamed from: a  reason: collision with root package name */
    z f97313a;

    /* renamed from: b  reason: collision with root package name */
    c0 f97314b;

    /* renamed from: c  reason: collision with root package name */
    t f97315c;

    protected i(f0 f0Var) {
        this.f97313a = null;
        this.f97314b = null;
        this.f97315c = null;
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            n0 k02 = n0.k0(d02.nextElement());
            int n10 = k02.n();
            if (n10 == 0) {
                this.f97313a = z.a0(k02, false);
            } else if (n10 == 1) {
                this.f97314b = c0.Q(k02, false);
            } else if (n10 == 2) {
                this.f97315c = t.a0(k02, false);
            } else {
                throw new IllegalArgumentException("illegal tag");
            }
        }
    }

    public i(c0 c0Var, BigInteger bigInteger) {
        this((byte[]) null, c0Var, bigInteger);
    }

    public i(c1 c1Var) {
        this(c1Var, (c0) null, (BigInteger) null);
    }

    public i(c1 c1Var, c0 c0Var, BigInteger bigInteger) {
        t tVar = null;
        this.f97313a = null;
        this.f97314b = null;
        this.f97315c = null;
        c0 c0Var2 = new c0();
        byte[] bArr = new byte[c0Var2.e()];
        byte[] Z = c1Var.T().Z();
        c0Var2.update(Z, 0, Z.length);
        c0Var2.doFinal(bArr, 0);
        this.f97313a = new f2(bArr);
        this.f97314b = c0Var;
        this.f97315c = bigInteger != null ? new t(bigInteger) : tVar;
    }

    public i(byte[] bArr) {
        this(bArr, (c0) null, (BigInteger) null);
    }

    public i(byte[] bArr, c0 c0Var, BigInteger bigInteger) {
        t tVar = null;
        this.f97313a = null;
        this.f97314b = null;
        this.f97315c = null;
        this.f97313a = bArr != null ? new f2(bArr) : null;
        this.f97314b = c0Var;
        this.f97315c = bigInteger != null ? new t(bigInteger) : tVar;
    }

    public static i J(z zVar) {
        return Q(z.W(zVar, y.f97644v));
    }

    public static i Q(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(f0.a0(obj));
        }
        return null;
    }

    public static i S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public c0 K() {
        return this.f97314b;
    }

    public BigInteger L() {
        t tVar = this.f97315c;
        if (tVar != null) {
            return tVar.c0();
        }
        return null;
    }

    public byte[] T() {
        z zVar = this.f97313a;
        if (zVar != null) {
            return zVar.b0();
        }
        return null;
    }

    public org.bouncycastle.asn1.c0 o() {
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i(3);
        z zVar = this.f97313a;
        if (zVar != null) {
            iVar.a(new n2(false, 0, (h) zVar));
        }
        c0 c0Var = this.f97314b;
        if (c0Var != null) {
            iVar.a(new n2(false, 1, (h) c0Var));
        }
        t tVar = this.f97315c;
        if (tVar != null) {
            iVar.a(new n2(false, 2, (h) tVar));
        }
        return new j2(iVar);
    }

    public String toString() {
        z zVar = this.f97313a;
        String j10 = zVar != null ? org.bouncycastle.util.encoders.h.j(zVar.b0()) : "null";
        return "AuthorityKeyIdentifier: KeyID(" + j10 + ")";
    }
}
