package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class x extends w {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f96885a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f96886b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f96887c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f96888d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f96889e;

    /* renamed from: f  reason: collision with root package name */
    private BigInteger f96890f;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f96891g;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f96892h;

    /* renamed from: i  reason: collision with root package name */
    private BigInteger f96893i;

    /* renamed from: j  reason: collision with root package name */
    private f0 f96894j;

    public x(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f96894j = null;
        this.f96885a = BigInteger.valueOf(0);
        this.f96886b = bigInteger;
        this.f96887c = bigInteger2;
        this.f96888d = bigInteger3;
        this.f96889e = bigInteger4;
        this.f96890f = bigInteger5;
        this.f96891g = bigInteger6;
        this.f96892h = bigInteger7;
        this.f96893i = bigInteger8;
    }

    private x(f0 f0Var) {
        this.f96894j = null;
        Enumeration d02 = f0Var.d0();
        t tVar = (t) d02.nextElement();
        int i02 = tVar.i0();
        if (i02 < 0 || i02 > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        this.f96885a = tVar.c0();
        this.f96886b = ((t) d02.nextElement()).c0();
        this.f96887c = ((t) d02.nextElement()).c0();
        this.f96888d = ((t) d02.nextElement()).c0();
        this.f96889e = ((t) d02.nextElement()).c0();
        this.f96890f = ((t) d02.nextElement()).c0();
        this.f96891g = ((t) d02.nextElement()).c0();
        this.f96892h = ((t) d02.nextElement()).c0();
        this.f96893i = ((t) d02.nextElement()).c0();
        if (d02.hasMoreElements()) {
            this.f96894j = (f0) d02.nextElement();
        }
    }

    public static x Q(Object obj) {
        if (obj instanceof x) {
            return (x) obj;
        }
        if (obj != null) {
            return new x(f0.a0(obj));
        }
        return null;
    }

    public static x S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public BigInteger J() {
        return this.f96893i;
    }

    public BigInteger K() {
        return this.f96891g;
    }

    public BigInteger L() {
        return this.f96892h;
    }

    public BigInteger T() {
        return this.f96886b;
    }

    public BigInteger V() {
        return this.f96889e;
    }

    public BigInteger W() {
        return this.f96890f;
    }

    public BigInteger X() {
        return this.f96888d;
    }

    public BigInteger Y() {
        return this.f96887c;
    }

    public BigInteger Z() {
        return this.f96885a;
    }

    public c0 o() {
        i iVar = new i(10);
        iVar.a(new t(this.f96885a));
        iVar.a(new t(T()));
        iVar.a(new t(Y()));
        iVar.a(new t(X()));
        iVar.a(new t(V()));
        iVar.a(new t(W()));
        iVar.a(new t(K()));
        iVar.a(new t(L()));
        iVar.a(new t(J()));
        f0 f0Var = this.f96894j;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        return new j2(iVar);
    }
}
