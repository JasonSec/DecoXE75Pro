package org.bouncycastle.asn1.x509.qualified;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private c f97491a;

    /* renamed from: b  reason: collision with root package name */
    private t f97492b;

    /* renamed from: c  reason: collision with root package name */
    private t f97493c;

    private d(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        this.f97491a = c.K(d02.nextElement());
        this.f97492b = t.Z(d02.nextElement());
        this.f97493c = t.Z(d02.nextElement());
    }

    public d(c cVar, int i10, int i11) {
        this.f97491a = cVar;
        this.f97492b = new t((long) i10);
        this.f97493c = new t((long) i11);
    }

    public static d Q(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public BigInteger J() {
        return this.f97492b.c0();
    }

    public c K() {
        return this.f97491a;
    }

    public BigInteger L() {
        return this.f97493c.c0();
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f97491a);
        iVar.a(this.f97492b);
        iVar.a(this.f97493c);
        return new j2(iVar);
    }
}
