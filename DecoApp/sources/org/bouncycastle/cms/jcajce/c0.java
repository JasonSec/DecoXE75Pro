package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.jcajce.io.d;
import org.bouncycastle.operator.jcajce.g;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;

public class c0 extends e0 {

    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f21954a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f21955b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Mac f21956c;

        a(b bVar, Key key, Mac mac) {
            this.f21954a = bVar;
            this.f21955b = key;
            this.f21956c = mac;
        }

        public b a() {
            return this.f21954a;
        }

        public q getKey() {
            return new g(this.f21954a, this.f21955b);
        }

        public byte[] getMac() {
            return this.f21956c.doFinal();
        }

        public OutputStream getOutputStream() {
            return new d(this.f21956c);
        }
    }

    public c0(PrivateKey privateKey) {
        super(privateKey);
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        Key g10 = g(bVar, bVar2, bArr);
        return new z1((y) new a(bVar2, g10, this.f21963e.h(g10, bVar2)));
    }
}
