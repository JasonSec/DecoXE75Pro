package org.bouncycastle.jce.provider;

import java.util.Collection;
import org.bouncycastle.util.e;
import org.bouncycastle.util.q;
import org.bouncycastle.x509.s;
import org.bouncycastle.x509.t;

public class o0 extends t {

    /* renamed from: a  reason: collision with root package name */
    private e f99748a;

    public Collection a(q qVar) {
        return this.f99748a.b(qVar);
    }

    public void b(s sVar) {
        if (sVar instanceof org.bouncycastle.x509.q) {
            this.f99748a = new e(((org.bouncycastle.x509.q) sVar).a());
            return;
        }
        throw new IllegalArgumentException(sVar.toString());
    }
}
