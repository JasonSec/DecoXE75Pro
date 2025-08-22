package org.bouncycastle.cert.ocsp;

import java.util.Date;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.ocsp.l;
import org.bouncycastle.asn1.ocsp.p;
import org.bouncycastle.asn1.x509.z;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private l f98007a;

    public k(l lVar) {
        this.f98007a = lVar;
    }

    public Date a() {
        return i.a(this.f98007a.L());
    }

    public l b() {
        return new l(this.f98007a.Q());
    }

    public z c() {
        return this.f98007a.S();
    }

    public n[] d() {
        f0 T = this.f98007a.T();
        int size = T.size();
        n[] nVarArr = new n[size];
        for (int i10 = 0; i10 != size; i10++) {
            nVarArr[i10] = new n(p.L(T.c0(i10)));
        }
        return nVarArr;
    }

    public int e() {
        return this.f98007a.V().i0() + 1;
    }
}
