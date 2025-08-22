package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.operator.s;

public class x extends y {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f22068a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f22069b;

        a(b bVar, Cipher cipher) {
            this.f22068a = bVar;
            this.f22069b = cipher;
        }

        public b a() {
            return this.f22068a;
        }

        public InputStream b(InputStream inputStream) {
            return new org.bouncycastle.jcajce.io.a(inputStream, this.f22069b);
        }
    }

    public x(PrivateKey privateKey) {
        super(privateKey);
    }

    public z1 d(b bVar, b bVar2, c1 c1Var, z zVar, byte[] bArr) throws CMSException {
        return new z1((s) new a(bVar2, this.f22077e.g(h(bVar, bVar2, c1Var, zVar, bArr), bVar2)));
    }
}
