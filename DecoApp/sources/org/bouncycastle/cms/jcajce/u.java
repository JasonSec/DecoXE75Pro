package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.io.InputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.h1;
import org.bouncycastle.cms.z1;
import org.bouncycastle.operator.s;

public class u extends v {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f22053a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f22054b;

        a(b bVar, Cipher cipher) {
            this.f22053a = bVar;
            this.f22054b = cipher;
        }

        public b a() {
            return this.f22053a;
        }

        public InputStream b(InputStream inputStream) {
            return new org.bouncycastle.jcajce.io.a(inputStream, this.f22054b);
        }
    }

    public u(PrivateKey privateKey, h1 h1Var) throws IOException {
        super(privateKey, v.h(h1Var));
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        return new z1((s) new a(bVar2, this.f22060f.g(g(bVar, bVar2, bArr), bVar2)));
    }
}
