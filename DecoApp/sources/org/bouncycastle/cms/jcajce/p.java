package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.jcajce.io.d;
import org.bouncycastle.operator.jcajce.g;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;

public class p extends r {

    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f22033a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f22034b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Mac f22035c;

        a(b bVar, Key key, Mac mac) {
            this.f22033a = bVar;
            this.f22034b = key;
            this.f22035c = mac;
        }

        public b a() {
            return this.f22033a;
        }

        public q getKey() {
            return new g(this.f22033a, this.f22034b);
        }

        public byte[] getMac() {
            return this.f22035c.doFinal();
        }

        public OutputStream getOutputStream() {
            return new d(this.f22035c);
        }
    }

    public p(SecretKey secretKey) {
        super(secretKey);
    }

    public z1 a(b bVar, b bVar2, byte[] bArr) throws CMSException {
        Key g10 = g(bVar, bVar2, bArr);
        return new z1((y) new a(bVar2, g10, this.f22047e.h(g10, bVar2)));
    }
}
