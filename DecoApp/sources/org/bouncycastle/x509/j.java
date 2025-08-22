package org.bouncycastle.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.e;
import org.bouncycastle.asn1.y;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    e f102514a;

    public j(String str, h hVar) {
        this.f102514a = new e(new y(str), new l2(hVar));
    }

    public j(String str, i iVar) {
        this.f102514a = new e(new y(str), new l2(iVar));
    }

    j(h hVar) {
        this.f102514a = e.Q(hVar);
    }

    public String J() {
        return this.f102514a.J().d0();
    }

    public h[] K() {
        h0 K = this.f102514a.K();
        h[] hVarArr = new h[K.size()];
        for (int i10 = 0; i10 != K.size(); i10++) {
            hVarArr[i10] = K.b0(i10);
        }
        return hVarArr;
    }

    public c0 o() {
        return this.f102514a.o();
    }
}
