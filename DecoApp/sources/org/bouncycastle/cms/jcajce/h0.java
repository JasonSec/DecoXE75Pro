package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.jcajce.io.d;
import org.bouncycastle.operator.jcajce.g;
import org.bouncycastle.operator.q;
import org.bouncycastle.operator.y;

public class h0 extends j0 {

    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f21977a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f21978b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Mac f21979c;

        a(b bVar, Key key, Mac mac) {
            this.f21977a = bVar;
            this.f21978b = key;
            this.f21979c = mac;
        }

        public b a() {
            return this.f21977a;
        }

        public q getKey() {
            return new g(this.f21977a, this.f21978b);
        }

        public byte[] getMac() {
            return this.f21979c.doFinal();
        }

        public OutputStream getOutputStream() {
            return new d(this.f21979c);
        }
    }

    public h0(char[] cArr) {
        super(cArr);
    }

    public z1 b(b bVar, b bVar2, byte[] bArr, byte[] bArr2) throws CMSException {
        Key g10 = g(bVar, bVar2, bArr, bArr2);
        return new z1((y) new a(bVar2, g10, this.f22001d.h(g10, bVar2)));
    }
}
