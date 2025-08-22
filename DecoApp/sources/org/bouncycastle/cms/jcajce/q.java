package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.operator.s;

public class q extends r {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f22038a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f22039b;

        a(b bVar, Cipher cipher) {
            this.f22038a = bVar;
            this.f22039b = cipher;
        }

        public b a() {
            return this.f22038a;
        }

        public InputStream b(InputStream inputStream) {
            return new org.bouncycastle.jcajce.io.a(inputStream, this.f22039b);
        }
    }

    public q(SecretKey secretKey) {
        super(secretKey);
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        return new z1((s) new a(bVar2, this.f22047e.g(g(bVar, bVar2, bArr), bVar2)));
    }
}
