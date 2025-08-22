package org.bouncycastle.pkcs.bc;

import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.l;
import org.bouncycastle.operator.y;
import org.bouncycastle.pkcs.e;

public class d implements e {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public l f101165a;

    class a implements org.bouncycastle.pkcs.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f101166a;

        a(b bVar) {
            this.f101166a = bVar;
        }

        public y a(char[] cArr) throws OperatorCreationException {
            return g.b(this.f101166a.J(), d.this.f101165a.a(this.f101166a), r.K(this.f101166a.Q()), cArr);
        }

        public b b() {
            return new b(this.f101166a.J(), d2.f96091b);
        }
    }

    public d(l lVar) {
        this.f101165a = lVar;
    }

    public org.bouncycastle.pkcs.d a(b bVar) {
        return new a(bVar);
    }
}
