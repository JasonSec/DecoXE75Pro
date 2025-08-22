package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.operator.s;

public class d0 extends e0 {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f21958a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f21959b;

        a(b bVar, Cipher cipher) {
            this.f21958a = bVar;
            this.f21959b = cipher;
        }

        public b a() {
            return this.f21958a;
        }

        public InputStream b(InputStream inputStream) {
            return new org.bouncycastle.jcajce.io.a(inputStream, this.f21959b);
        }
    }

    public d0(PrivateKey privateKey) {
        super(privateKey);
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        return new z1((s) new a(bVar2, this.f21963e.g(g(bVar, bVar2, bArr), bVar2)));
    }
}
