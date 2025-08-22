package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.operator.s;

public class i0 extends j0 {

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f21991a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f21992b;

        a(b bVar, Cipher cipher) {
            this.f21991a = bVar;
            this.f21992b = cipher;
        }

        public b a() {
            return this.f21991a;
        }

        public InputStream b(InputStream inputStream) {
            return new org.bouncycastle.jcajce.io.a(inputStream, this.f21992b);
        }
    }

    public i0(char[] cArr) {
        super(cArr);
    }

    public z1 b(b bVar, b bVar2, byte[] bArr, byte[] bArr2) throws CMSException {
        return new z1((s) new a(bVar2, this.f22001d.g(g(bVar, bVar2, bArr, bArr2), bVar2)));
    }
}
