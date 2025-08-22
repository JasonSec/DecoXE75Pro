package org.bouncycastle.cms.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.operator.s;

public class l extends g {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f21787a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f21788b;

        a(b bVar, Object obj) {
            this.f21787a = bVar;
            this.f21788b = obj;
        }

        public b a() {
            return this.f21787a;
        }

        public InputStream b(InputStream inputStream) {
            return this.f21788b instanceof h ? new org.bouncycastle.crypto.io.a(inputStream, (h) this.f21788b) : new org.bouncycastle.crypto.io.a(inputStream, (k0) this.f21788b);
        }
    }

    public l(c cVar) {
        super(cVar);
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        return new z1((s) new a(bVar2, p.a(false, g(bVar, bVar2, bArr), bVar2)));
    }
}
