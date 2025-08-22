package org.bouncycastle.cms.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.operator.s;

public class i extends j {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f21782a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f21783b;

        a(b bVar, Object obj) {
            this.f21782a = bVar;
            this.f21783b = obj;
        }

        public b a() {
            return this.f21782a;
        }

        public InputStream b(InputStream inputStream) {
            return this.f21783b instanceof h ? new org.bouncycastle.crypto.io.a(inputStream, (h) this.f21783b) : new org.bouncycastle.crypto.io.a(inputStream, (k0) this.f21783b);
        }
    }

    public i(char[] cArr) {
        super(cArr);
    }

    public z1 b(b bVar, b bVar2, byte[] bArr, byte[] bArr2) throws CMSException {
        return new z1((s) new a(bVar2, p.a(false, g(bVar, bVar2, bArr, bArr2), bVar2)));
    }
}
