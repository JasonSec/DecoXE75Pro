package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private b f96300a;

    /* renamed from: b  reason: collision with root package name */
    private z f96301b;

    private n(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96300a = b.K(f0Var.c0(0));
            this.f96301b = z.Z(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public n(b bVar, z zVar) {
        this.f96300a = bVar;
        this.f96301b = zVar;
    }

    public static n L(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public b J() {
        return this.f96300a;
    }

    public z K() {
        return this.f96301b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96300a);
        iVar.a(this.f96301b);
        return new j2(iVar);
    }
}
