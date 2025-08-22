package org.bouncycastle.asn1.oiw;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class a extends w {

    /* renamed from: a  reason: collision with root package name */
    t f96690a;

    /* renamed from: b  reason: collision with root package name */
    t f96691b;

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f96690a = new t(bigInteger);
        this.f96691b = new t(bigInteger2);
    }

    private a(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f96690a = (t) d02.nextElement();
        this.f96691b = (t) d02.nextElement();
    }

    public static a K(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(f0.a0(obj));
        }
        return null;
    }

    public BigInteger J() {
        return this.f96691b.b0();
    }

    public BigInteger L() {
        return this.f96690a.b0();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96690a);
        iVar.a(this.f96691b);
        return new j2(iVar);
    }
}
