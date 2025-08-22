package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.h1;
import org.bouncycastle.cms.z1;
import org.bouncycastle.jcajce.io.d;
import org.bouncycastle.operator.jcajce.g;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;

public class t extends v {

    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f22049a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f22050b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Mac f22051c;

        a(b bVar, Key key, Mac mac) {
            this.f22049a = bVar;
            this.f22050b = key;
            this.f22051c = mac;
        }

        public b a() {
            return this.f22049a;
        }

        public q getKey() {
            return new g(this.f22049a, this.f22050b);
        }

        public byte[] getMac() {
            return this.f22051c.doFinal();
        }

        public OutputStream getOutputStream() {
            return new d(this.f22051c);
        }
    }

    public t(PrivateKey privateKey, h1 h1Var) throws IOException {
        super(privateKey, v.h(h1Var));
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        Key g10 = g(bVar, bVar2, bArr);
        return new z1((y) new a(bVar2, g10, this.f22060f.h(g10, bVar2)));
    }
}
