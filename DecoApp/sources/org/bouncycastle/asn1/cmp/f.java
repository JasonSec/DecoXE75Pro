package org.bouncycastle.asn1.cmp;

import gn.l;
import gn.m;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;

public class f extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private b f95709a;

    /* renamed from: b  reason: collision with root package name */
    private l f95710b;

    public f(l lVar) {
        if (lVar != null) {
            this.f95710b = lVar;
            return;
        }
        throw new IllegalArgumentException("'encryptedKey' cannot be null");
    }

    public f(m mVar) {
        if (mVar != null) {
            this.f95710b = new l(mVar);
            return;
        }
        throw new IllegalArgumentException("'encryptedCert' cannot be null");
    }

    public f(b bVar) {
        if (bVar != null) {
            this.f95709a = bVar;
            return;
        }
        throw new IllegalArgumentException("'certificate' cannot be null");
    }

    private f(n0 n0Var) {
        if (n0Var.n() == 0) {
            this.f95709a = b.J(n0Var.m0());
        } else if (n0Var.n() == 1) {
            this.f95710b = l.J(n0Var.m0());
        } else {
            throw new IllegalArgumentException("unknown tag: " + n0Var.n());
        }
    }

    public static f L(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj instanceof n0) {
            return new f((n0) obj);
        }
        return null;
    }

    public b J() {
        return this.f95709a;
    }

    public l K() {
        return this.f95710b;
    }

    public c0 o() {
        b bVar = this.f95709a;
        return bVar != null ? new n2(true, 0, (h) bVar) : new n2(true, 1, (h) this.f95710b);
    }
}
