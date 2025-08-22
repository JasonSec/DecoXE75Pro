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

public class y extends w {

    /* renamed from: a  reason: collision with root package name */
    private int f96895a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f96896b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f96897c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f96898d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f96899e;

    /* renamed from: f  reason: collision with root package name */
    private BigInteger f96900f;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f96901g;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f96902h;

    /* renamed from: i  reason: collision with root package name */
    private BigInteger f96903i;

    /* renamed from: j  reason: collision with root package name */
    private f0 f96904j;

    public y(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f96904j = null;
        this.f96895a = 0;
        this.f96896b = bigInteger;
        this.f96897c = bigInteger2;
        this.f96898d = bigInteger3;
        this.f96899e = bigInteger4;
        this.f96900f = bigInteger5;
        this.f96901g = bigInteger6;
        this.f96902h = bigInteger7;
        this.f96903i = bigInteger8;
    }

    public y(f0 f0Var) {
        this.f96904j = null;
        Enumeration d02 = f0Var.d0();
        int i02 = ((t) d02.nextElement()).i0();
        if (i02 < 0 || i02 > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        this.f96895a = i02;
        this.f96896b = ((t) d02.nextElement()).c0();
        this.f96897c = ((t) d02.nextElement()).c0();
        this.f96898d = ((t) d02.nextElement()).c0();
        this.f96899e = ((t) d02.nextElement()).c0();
        this.f96900f = ((t) d02.nextElement()).c0();
        this.f96901g = ((t) d02.nextElement()).c0();
        this.f96902h = ((t) d02.nextElement()).c0();
        this.f96903i = ((t) d02.nextElement()).c0();
        if (d02.hasMoreElements()) {
            this.f96904j = (f0) d02.nextElement();
        }
    }

    public static y Q(Object obj) {
        if (obj instanceof y) {
            return (y) obj;
        }
        if (obj instanceof f0) {
            return new y((f0) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public static y S(n0 n0Var, boolean z10) {
        return Q(f0.b0(n0Var, z10));
    }

    public BigInteger J() {
        return this.f96903i;
    }

    public BigInteger K() {
        return this.f96901g;
    }

    public BigInteger L() {
        return this.f96902h;
    }

    public BigInteger T() {
        return this.f96896b;
    }

    public BigInteger V() {
        return this.f96899e;
    }

    public BigInteger W() {
        return this.f96900f;
    }

    public BigInteger X() {
        return this.f96898d;
    }

    public BigInteger Y() {
        return this.f96897c;
    }

    public int Z() {
        return this.f96895a;
    }

    public c0 o() {
        i iVar = new i(10);
        iVar.a(new t((long) this.f96895a));
        iVar.a(new t(T()));
        iVar.a(new t(Y()));
        iVar.a(new t(X()));
        iVar.a(new t(V()));
        iVar.a(new t(W()));
        iVar.a(new t(K()));
        iVar.a(new t(L()));
        iVar.a(new t(J()));
        f0 f0Var = this.f96904j;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        return new j2(iVar);
    }
}
