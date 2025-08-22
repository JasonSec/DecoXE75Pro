package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.p;

public class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private f0 f95703a;

    private d(f0 f0Var) {
        this.f95703a = f0Var;
    }

    public d(p pVar) {
        this.f95703a = new j2((h) pVar);
    }

    public static d K(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(f0.a0(obj));
        }
        return null;
    }

    public p[] J() {
        int size = this.f95703a.size();
        p[] pVarArr = new p[size];
        for (int i10 = 0; i10 != size; i10++) {
            pVarArr[i10] = p.J(this.f95703a.c0(i10));
        }
        return pVarArr;
    }

    public c0 o() {
        return this.f95703a;
    }
}
