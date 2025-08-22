package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.z1;
import org.bouncycastle.operator.r;
import org.bouncycastle.operator.s;

public class b0 extends e0 {

    class a implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f21934a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f21935b;

        a(org.bouncycastle.asn1.x509.b bVar, Cipher cipher) {
            this.f21934a = bVar;
            this.f21935b = cipher;
        }

        public org.bouncycastle.asn1.x509.b a() {
            return this.f21934a;
        }

        public InputStream b(InputStream inputStream) {
            return new org.bouncycastle.jcajce.io.a(inputStream, this.f21935b);
        }

        public OutputStream c() {
            return new b(this.f21935b);
        }

        public byte[] d() {
            return new byte[0];
        }
    }

    private static class b extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private Cipher f21937a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f21938b = new byte[1];

        public b(Cipher cipher) {
            this.f21937a = cipher;
        }

        public void write(int i10) throws IOException {
            byte[] bArr = this.f21938b;
            bArr[0] = (byte) i10;
            this.f21937a.updateAAD(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f21937a.updateAAD(bArr, i10, i11);
        }
    }

    public b0(PrivateKey privateKey) {
        super(privateKey);
    }

    public z1 a(org.bouncycastle.asn1.x509.b bVar, org.bouncycastle.asn1.x509.b bVar2, byte[] bArr) throws CMSException {
        return new z1((s) new a(bVar2, this.f21963e.g(g(bVar, bVar2, bArr), bVar2)));
    }
}
