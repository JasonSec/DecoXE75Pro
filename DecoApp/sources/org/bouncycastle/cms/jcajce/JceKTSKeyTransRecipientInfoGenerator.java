package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.cms.y;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.cms.i1;
import org.bouncycastle.operator.d;
import org.bouncycastle.operator.jcajce.f;
import org.bouncycastle.operator.jcajce.j;
import org.bouncycastle.util.encoders.h;

public class JceKTSKeyTransRecipientInfoGenerator extends i1 {

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f21920d = h.b("0c14416e6f6e796d6f75732053656e64657220202020");

    public JceKTSKeyTransRecipientInfoGenerator(X509Certificate x509Certificate, String str, int i10) throws CertificateEncodingException {
        this(x509Certificate, new y(new JcaX509CertificateHolder(x509Certificate).toASN1Structure()), str, i10);
    }

    private JceKTSKeyTransRecipientInfoGenerator(X509Certificate x509Certificate, y yVar, String str, int i10) throws CertificateEncodingException {
        super(yVar, (d) new j(x509Certificate, str, i10, f21920d, b(yVar)));
    }

    public JceKTSKeyTransRecipientInfoGenerator(X509Certificate x509Certificate, b bVar) throws CertificateEncodingException {
        super(new y(new JcaX509CertificateHolder(x509Certificate).toASN1Structure()), (d) new f(bVar, x509Certificate.getPublicKey()));
    }

    public JceKTSKeyTransRecipientInfoGenerator(byte[] bArr, PublicKey publicKey, String str, int i10) {
        super(bArr, (d) new j(publicKey, str, i10, f21920d, c(bArr)));
    }

    public JceKTSKeyTransRecipientInfoGenerator(byte[] bArr, b bVar, PublicKey publicKey) {
        super(bArr, (d) new f(bVar, publicKey));
    }

    private static byte[] b(y yVar) throws CertificateEncodingException {
        try {
            return yVar.G(org.bouncycastle.asn1.j.f96487a);
        } catch (IOException e10) {
            throw new CertificateEncodingException("Cannot process extracted IssuerAndSerialNumber: " + e10.getMessage()) {
                public Throwable getCause() {
                    return e10;
                }
            };
        }
    }

    private static byte[] c(byte[] bArr) {
        try {
            return new f2(bArr).getEncoded();
        } catch (IOException e10) {
            throw new IllegalArgumentException("Cannot process subject key identifier: " + e10.getMessage()) {
                public Throwable getCause() {
                    return e10;
                }
            };
        }
    }

    public JceKTSKeyTransRecipientInfoGenerator d(String str) {
        ((j) this.f21905a).c(str);
        return this;
    }

    public JceKTSKeyTransRecipientInfoGenerator e(Provider provider) {
        ((j) this.f21905a).d(provider);
        return this;
    }
}
