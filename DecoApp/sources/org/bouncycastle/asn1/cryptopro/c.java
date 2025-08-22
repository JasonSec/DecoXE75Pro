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

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96052a;

    /* renamed from: b  reason: collision with root package name */
    t f96053b;

    /* renamed from: c  reason: collision with root package name */
    t f96054c;

    /* renamed from: d  reason: collision with root package name */
    t f96055d;

    /* renamed from: e  reason: collision with root package name */
    t f96056e;

    /* renamed from: f  reason: collision with root package name */
    t f96057f;

    public c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10, BigInteger bigInteger5) {
        this.f96054c = new t(bigInteger);
        this.f96055d = new t(bigInteger2);
        this.f96052a = new t(bigInteger3);
        this.f96053b = new t(bigInteger4);
        this.f96056e = new t((long) i10);
        this.f96057f = new t(bigInteger5);
    }

    public c(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96054c = (t) d02.nextElement();
        this.f96055d = (t) d02.nextElement();
        this.f96052a = (t) d02.nextElement();
        this.f96053b = (t) d02.nextElement();
        this.f96056e = (t) d02.nextElement();
        this.f96057f = (t) d02.nextElement();
    }

    public static c K(Object obj) {
        if (obj == null || (obj instanceof c)) {
            return (c) obj;
        }
        if (obj instanceof f0) {
            return new c((f0) obj);
        }
        throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public static c L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public BigInteger J() {
        return this.f96054c.b0();
    }

    public BigInteger Q() {
        return this.f96052a.b0();
    }

    public BigInteger S() {
        return this.f96053b.b0();
    }

    public c0 o() {
        i iVar = new i(6);
        iVar.a(this.f96054c);
        iVar.a(this.f96055d);
        iVar.a(this.f96052a);
        iVar.a(this.f96053b);
        iVar.a(this.f96056e);
        iVar.a(this.f96057f);
        return new j2(iVar);
    }
}
