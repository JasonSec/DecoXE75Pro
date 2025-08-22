package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class f extends w {

    /* renamed from: a  reason: collision with root package name */
    int f96066a;

    /* renamed from: b  reason: collision with root package name */
    t f96067b;

    /* renamed from: c  reason: collision with root package name */
    t f96068c;

    /* renamed from: d  reason: collision with root package name */
    t f96069d;

    public f(int i10, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f96066a = i10;
        this.f96067b = new t(bigInteger);
        this.f96068c = new t(bigInteger2);
        this.f96069d = new t(bigInteger3);
    }

    public f(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96066a = ((t) d02.nextElement()).i0();
        this.f96067b = (t) d02.nextElement();
        this.f96068c = (t) d02.nextElement();
        this.f96069d = (t) d02.nextElement();
    }

    public static f K(Object obj) {
        if (obj == null || (obj instanceof f)) {
            return (f) obj;
        }
        if (obj instanceof f0) {
            return new f((f0) obj);
        }
        throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public static f L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public BigInteger J() {
        return this.f96069d.b0();
    }

    public int Q() {
        return this.f96066a;
    }

    public int S() {
        return this.f96066a;
    }

    public BigInteger T() {
        return this.f96067b.b0();
    }

    public BigInteger V() {
        return this.f96068c.b0();
    }

    public c0 o() {
        i iVar = new i(4);
        iVar.a(new t((long) this.f96066a));
        iVar.a(this.f96067b);
        iVar.a(this.f96068c);
        iVar.a(this.f96069d);
        return new j2(iVar);
    }
}
