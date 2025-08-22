package org.bouncycastle.cms.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.operator.bc.u;
import org.bouncycastle.operator.s;

public class d extends e {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f21777a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f21778b;

        a(b bVar, Object obj) {
            this.f21777a = bVar;
            this.f21778b = obj;
        }

        public b a() {
            return this.f21777a;
        }

        public InputStream b(InputStream inputStream) {
            return this.f21778b instanceof h ? new org.bouncycastle.crypto.io.a(inputStream, (h) this.f21778b) : new org.bouncycastle.crypto.io.a(inputStream, (k0) this.f21778b);
        }
    }

    public d(u uVar) {
        super(uVar);
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        return new z1((s) new a(bVar2, p.a(false, (n1) g(bVar, bVar2, bArr), bVar2)));
    }
}
