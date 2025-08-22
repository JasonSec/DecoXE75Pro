package org.bouncycastle.tsp.cms;

import java.net.URI;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.cms.c;
import org.bouncycastle.asn1.cms.e0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.o;

public class d {

    /* renamed from: a  reason: collision with root package name */
    protected e0 f102301a;

    /* renamed from: b  reason: collision with root package name */
    protected URI f102302b;

    private void e(boolean z10, r0 r0Var, r rVar, c cVar) {
        this.f102301a = new e0(f.c0(z10), r0Var, rVar, cVar);
    }

    public void a(o oVar) throws CMSException {
        new e(this.f102301a).e(oVar);
    }

    public void b(URI uri) {
        this.f102302b = uri;
    }

    public void c(boolean z10, String str, String str2) {
        d(z10, str, str2, (c) null);
    }

    public void d(boolean z10, String str, String str2, c cVar) {
        c2 c2Var = null;
        p2 p2Var = str != null ? new p2(str) : null;
        if (str2 != null) {
            c2Var = new c2(str2);
        }
        e(z10, p2Var, c2Var, cVar);
    }
}
