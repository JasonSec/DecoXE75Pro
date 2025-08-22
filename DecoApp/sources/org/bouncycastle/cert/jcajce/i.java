package org.bouncycastle.cert.jcajce;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.b1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.f;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.j;

public class i extends f {

    private static class a implements o {

        /* renamed from: a  reason: collision with root package name */
        private ByteArrayOutputStream f97962a = new ByteArrayOutputStream();

        /* renamed from: b  reason: collision with root package name */
        private MessageDigest f97963b;

        public a(MessageDigest messageDigest) {
            this.f97963b = messageDigest;
        }

        public b a() {
            return new b(org.bouncycastle.asn1.oiw.b.f96700i);
        }

        public byte[] c() {
            byte[] digest = this.f97963b.digest(this.f97962a.toByteArray());
            this.f97962a.reset();
            return digest;
        }

        public OutputStream getOutputStream() {
            return this.f97962a;
        }
    }

    public i() throws NoSuchAlgorithmException {
        super(new a(MessageDigest.getInstance("SHA1")));
    }

    public i(o oVar) {
        super(oVar);
    }

    private static Collection n(byte[] bArr) throws CertificateParsingException {
        Object o10;
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration d02 = f0.a0(q(bArr)).d0();
            while (d02.hasMoreElements()) {
                b0 K = b0.K(d02.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(j.g(K.n()));
                switch (K.n()) {
                    case 0:
                    case 3:
                    case 5:
                        o10 = K.Q().o();
                        break;
                    case 1:
                    case 2:
                    case 6:
                        o10 = ((k0) K.Q()).getString();
                        break;
                    case 4:
                        o10 = d.L(K.Q()).toString();
                        break;
                    case 7:
                        arrayList2.add(z.Z(K.Q()).b0());
                        continue;
                    case 8:
                        o10 = y.e0(K.Q()).d0();
                        break;
                    default:
                        throw new IOException("Bad tag number: " + K.n());
                }
                arrayList2.add(o10);
                arrayList.add(arrayList2);
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e10) {
            throw new CertificateParsingException(e10.getMessage());
        }
    }

    public static Collection o(X509Certificate x509Certificate) throws CertificateParsingException {
        return n(x509Certificate.getExtensionValue(org.bouncycastle.asn1.x509.y.f97631i.d0()));
    }

    public static Collection p(X509Certificate x509Certificate) throws CertificateParsingException {
        return n(x509Certificate.getExtensionValue(org.bouncycastle.asn1.x509.y.f97630h.d0()));
    }

    public static c0 q(byte[] bArr) throws IOException {
        return c0.V(z.Z(bArr).b0());
    }

    public org.bouncycastle.asn1.x509.i h(PublicKey publicKey) {
        return super.b(c1.L(publicKey.getEncoded()));
    }

    public org.bouncycastle.asn1.x509.i i(PublicKey publicKey, X500Principal x500Principal, BigInteger bigInteger) {
        return super.c(c1.L(publicKey.getEncoded()), new org.bouncycastle.asn1.x509.c0(new b0(d.L(x500Principal.getEncoded()))), bigInteger);
    }

    public org.bouncycastle.asn1.x509.i j(PublicKey publicKey, org.bouncycastle.asn1.x509.c0 c0Var, BigInteger bigInteger) {
        return super.c(c1.L(publicKey.getEncoded()), c0Var, bigInteger);
    }

    public org.bouncycastle.asn1.x509.i k(X509Certificate x509Certificate) throws CertificateEncodingException {
        return super.d(new JcaX509CertificateHolder(x509Certificate));
    }

    public b1 l(PublicKey publicKey) {
        return super.e(c1.L(publicKey.getEncoded()));
    }

    public b1 m(PublicKey publicKey) {
        return super.f(c1.L(publicKey.getEncoded()));
    }
}
