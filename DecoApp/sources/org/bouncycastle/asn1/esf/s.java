package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.r;

public class s {

    /* renamed from: a  reason: collision with root package name */
    private r f96311a;

    public s(r rVar) {
        this.f96311a = rVar;
    }

    public static s a(Object obj) {
        if (obj instanceof s) {
            return (s) obj;
        }
        if (obj instanceof r) {
            return new s(r.Z(obj));
        }
        return null;
    }

    public c2 b() {
        r rVar = this.f96311a;
        return (rVar == null || (rVar instanceof c2)) ? (c2) rVar : new c2(this.f96311a.getString(), false);
    }

    public r c() {
        return this.f96311a;
    }

    public c0 d() {
        return this.f96311a.o();
    }
}
