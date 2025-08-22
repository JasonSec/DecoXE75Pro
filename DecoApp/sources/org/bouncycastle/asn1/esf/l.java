package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class l extends w {

    /* renamed from: a  reason: collision with root package name */
    private j f96296a;

    /* renamed from: b  reason: collision with root package name */
    private m f96297b;

    public l(j jVar) {
        this(jVar, (m) null);
    }

    public l(j jVar, m mVar) {
        this.f96296a = jVar;
        this.f96297b = mVar;
    }

    private l(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f96296a = j.J(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f96297b = m.L(f0Var.c0(1));
        }
    }

    public static l J(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(f0.a0(obj));
        }
        return null;
    }

    public j K() {
        return this.f96296a;
    }

    public m L() {
        return this.f96297b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96296a);
        m mVar = this.f96297b;
        if (mVar != null) {
            iVar.a(mVar);
        }
        return new j2(iVar);
    }
}
