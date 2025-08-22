package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.jcajce.io.d;
import org.bouncycastle.operator.jcajce.g;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;

public class w extends y {

    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f22064a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f22065b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Mac f22066c;

        a(b bVar, Key key, Mac mac) {
            this.f22064a = bVar;
            this.f22065b = key;
            this.f22066c = mac;
        }

        public b a() {
            return this.f22064a;
        }

        public q getKey() {
            return new g(this.f22064a, this.f22065b);
        }

        public byte[] getMac() {
            return this.f22066c.doFinal();
        }

        public OutputStream getOutputStream() {
            return new d(this.f22066c);
        }
    }

    public w(PrivateKey privateKey) {
        super(privateKey);
    }

    public z1 d(b bVar, b bVar2, c1 c1Var, z zVar, byte[] bArr) throws CMSException {
        Key h10 = h(bVar, bVar2, c1Var, zVar, bArr);
        return new z1((y) new a(bVar2, h10, this.f22077e.h(h10, bVar2)));
    }
}
