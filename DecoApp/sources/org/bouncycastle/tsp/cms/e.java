package org.bouncycastle.tsp.cms;

import java.io.IOException;
import org.bouncycastle.asn1.cms.c;
import org.bouncycastle.asn1.cms.e0;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.o;

class e {

    /* renamed from: a  reason: collision with root package name */
    private final e0 f102303a;

    e(e0 e0Var) {
        this.f102303a = e0Var;
    }

    private String a(k0 k0Var) {
        if (k0Var != null) {
            return k0Var.toString();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public String b() {
        e0 e0Var = this.f102303a;
        if (e0Var != null) {
            return a(e0Var.K());
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public String c() {
        e0 e0Var = this.f102303a;
        if (e0Var != null) {
            return a(e0Var.Q());
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public c d() {
        e0 e0Var = this.f102303a;
        if (e0Var != null) {
            return e0Var.T();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void e(o oVar) throws CMSException {
        e0 e0Var = this.f102303a;
        if (e0Var != null && e0Var.V()) {
            try {
                oVar.getOutputStream().write(this.f102303a.G(j.f96487a));
            } catch (IOException e10) {
                throw new CMSException("unable to initialise calculator from metaData: " + e10.getMessage(), e10);
            }
        }
    }
}
