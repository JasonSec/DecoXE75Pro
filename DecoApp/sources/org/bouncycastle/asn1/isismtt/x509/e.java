package org.bouncycastle.asn1.isismtt.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    d0 f96451a;

    /* renamed from: b  reason: collision with root package name */
    t f96452b;

    /* renamed from: c  reason: collision with root package name */
    t f96453c;

    public e(String str, int i10, int i11) {
        this.f96451a = new i2(str, true);
        this.f96452b = new t((long) i10);
        this.f96453c = new t((long) i11);
    }

    private e(f0 f0Var) {
        if (f0Var.size() == 3) {
            Enumeration d02 = f0Var.d0();
            this.f96451a = d0.Z(d02.nextElement());
            this.f96452b = t.Z(d02.nextElement());
            this.f96453c = t.Z(d02.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public static e Q(Object obj) {
        if (obj == null || (obj instanceof e)) {
            return (e) obj;
        }
        if (obj instanceof f0) {
            return new e(f0.a0(obj));
        }
        throw new IllegalArgumentException("unknown object in getInstance");
    }

    public BigInteger J() {
        return this.f96452b.c0();
    }

    public String K() {
        return this.f96451a.getString();
    }

    public BigInteger L() {
        return this.f96453c.c0();
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f96451a);
        iVar.a(this.f96452b);
        iVar.a(this.f96453c);
        return new j2(iVar);
    }
}
