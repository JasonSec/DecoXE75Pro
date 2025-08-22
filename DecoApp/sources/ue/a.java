package ue;

import com.tplink.apps.network.tapo.b;
import com.tplink.security.cipher.SecEncryptor;
import com.tplink.security.exception.SecException;
import com.tplink.tls.codec.noc.bo.NocDevProofBean;
import com.tplink.tls.codec.noc.bo.NocKexParams;
import com.tplink.tls.codec.noc.bo.NocKexResult;
import com.tplink.tls.codec.noc.bo.NocProofParams;
import com.tplink.tls.codec.noc.bo.NocProofResult;
import com.tplink.tls.codec.noc.bo.NocUserProofBean;
import com.tplink.tls.codec.tslp.bo.TslpAuthRequest;
import com.tplink.tls.codec.tslp.bo.TslpAuthResponse;
import com.tplink.tls.exception.TlaException;
import com.tplink.tls.session.e;
import com.tplink.tls.session.g;
import com.tplink.tls.session.h;
import com.tplink.tls.session.k;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import oe.b;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.jcajce.JcaX509CertificateHolder;
import org.bouncycastle.util.encoders.c;

public class a extends k {

    /* renamed from: g  reason: collision with root package name */
    private final b f68121g = new b();

    /* renamed from: h  reason: collision with root package name */
    private final String f68122h;

    /* renamed from: i  reason: collision with root package name */
    private final String f68123i;

    /* renamed from: j  reason: collision with root package name */
    private final String f68124j;

    /* renamed from: k  reason: collision with root package name */
    private final String f68125k;

    /* renamed from: l  reason: collision with root package name */
    private final String f68126l;

    /* renamed from: m  reason: collision with root package name */
    private NocKexParams f68127m;

    /* renamed from: n  reason: collision with root package name */
    private NocKexResult f68128n;

    /* renamed from: o  reason: collision with root package name */
    private oe.a f68129o;

    public a(h hVar, String str, List<String> list, String str2, String str3, String str4, String str5, String str6) {
        super(hVar, str, list);
        this.f68122h = str2;
        this.f68123i = str3;
        this.f68124j = str4;
        this.f68125k = str5;
        this.f68126l = str6;
    }

    private TslpAuthRequest f() {
        try {
            NocKexParams nocKexParams = new NocKexParams(this.f68122h, this.f57777b, c.i(this.f68121g.d()), this.f57779d.a() == null ? null : this.f57779d.c());
            this.f68127m = nocKexParams;
            return new TslpAuthRequest("login", (Object) nocKexParams);
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException e10) {
            throw new TlaException(-2301, e10);
        }
    }

    private TslpAuthRequest g() {
        try {
            String str = this.f68125k;
            if (str == null || str.isEmpty()) {
                throw new TlaException((int) TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL, "invalid noc node certificate");
            }
            SecEncryptor fromEncryptionType = SecEncryptor.fromEncryptionType(this.f68128n.getEncryption());
            Certificate b10 = e.b(this.f68126l);
            oe.a c10 = this.f68121g.c(c.c(this.f68128n.getDevPublicKey()), e.c(this.f68124j), e.b(this.f68125k).getEncoded(), b10 == null ? new byte[0] : b10.getEncoded(), fromEncryptionType);
            this.f68129o = c10;
            NocUserProofBean nocUserProofBean = new NocUserProofBean(this.f68125k, this.f68126l, c.i(c10.a()));
            this.f57779d.f(this.f68129o.b());
            SecEncryptor.a b11 = this.f57779d.a().b(e.f57743a.z(nocUserProofBean).getBytes(StandardCharsets.UTF_8), 1);
            return new TslpAuthRequest("login", (Object) new NocProofParams(c.i(b11.b()), c.i(b11.c())));
        } catch (SecException | GeneralSecurityException e10) {
            throw new TlaException(-2301, e10);
        }
    }

    private void h(X509Certificate x509Certificate, X509Certificate x509Certificate2) throws CertificateEncodingException {
        d subject = new JcaX509CertificateHolder(x509Certificate).getSubject();
        y yVar = org.bouncycastle.asn1.x500.style.c.f97156g;
        String c10 = xe.a.c(subject, yVar);
        if (c10 != null && c10.contains("_")) {
            c10 = c10.substring(0, c10.indexOf(95));
        }
        JcaX509CertificateHolder jcaX509CertificateHolder = new JcaX509CertificateHolder(x509Certificate2);
        d issuer = jcaX509CertificateHolder.getIssuer();
        y yVar2 = org.bouncycastle.asn1.x500.style.c.f97154e;
        String c11 = xe.a.c(issuer, yVar2);
        String c12 = xe.a.c(jcaX509CertificateHolder.getIssuer(), yVar);
        if (("RCA".equalsIgnoreCase(c11) || "ICA".equalsIgnoreCase(c11)) && c12 != null && c12.startsWith(c10)) {
            String c13 = xe.a.c(jcaX509CertificateHolder.getSubject(), yVar2);
            String c14 = xe.a.c(jcaX509CertificateHolder.getSubject(), yVar);
            if (h.f57765g.equalsIgnoreCase(c13)) {
                String str = this.f57776a;
                if (str == null) {
                    return;
                }
                if (c14 == null || !c14.equalsIgnoreCase(str)) {
                    String d10 = xe.a.d(jcaX509CertificateHolder.getExtensions(), org.bouncycastle.asn1.x509.y.f97630h, 0);
                    if (d10 == null || !d10.contains(this.f57776a)) {
                        throw new TlaException((int) TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL, "invalid noc cert subject");
                    }
                    return;
                }
                return;
            }
            throw new TlaException((int) TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL, "invalid noc cert subject");
        }
        throw new TlaException((int) TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL, "invalid noc cert issuer");
    }

    private void i(X509Certificate x509Certificate, X509Certificate x509Certificate2, X509Certificate x509Certificate3) {
        xe.a.f(x509Certificate, x509Certificate2, x509Certificate3, TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL);
        try {
            h(x509Certificate, x509Certificate2);
        } catch (CertificateException e10) {
            throw new TlaException((int) TlaException.ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL, (Throwable) e10);
        }
    }

    private void j(NocProofResult nocProofResult) {
        NocDevProofBean rawDevProof = nocProofResult.getRawDevProof(this.f68129o);
        Certificate b10 = e.b(this.f68123i);
        Certificate devNocCertificate = rawDevProof.getDevNocCertificate();
        Certificate devIcacCertificate = rawDevProof.getDevIcacCertificate();
        i((X509Certificate) b10, (X509Certificate) devNocCertificate, (X509Certificate) devIcacCertificate);
        try {
            if (!this.f68121g.f(devNocCertificate.getPublicKey(), devNocCertificate.getEncoded(), devIcacCertificate == null ? new byte[0] : devIcacCertificate.getEncoded(), c.c(rawDevProof.getProof()))) {
                throw new TlaException(-2302);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | CertificateEncodingException e10) {
            throw new TlaException(-2302, e10);
        }
    }

    public void clear() {
        this.f68127m = null;
        this.f68128n = null;
    }

    public TslpAuthRequest d(TslpAuthResponse tslpAuthResponse) throws TlaException {
        String str = null;
        if (tslpAuthResponse != null && tslpAuthResponse.getErrorCode() != 0) {
            int errorCode = tslpAuthResponse.getErrorCode();
            String msg = tslpAuthResponse.getMsg();
            if (tslpAuthResponse.getErrorInfo() != null) {
                str = tslpAuthResponse.getErrorInfo().toString();
            }
            TlaException tlaException = new TlaException(errorCode, msg, (Serializable) str);
            g.b(3, "NocAuthContext", b.C0382b.N + tlaException.getMessage());
            throw tlaException;
        } else if (tslpAuthResponse == null || this.f68127m == null) {
            return f();
        } else {
            if (this.f68128n == null) {
                NocKexResult nocKexResult = (NocKexResult) tslpAuthResponse.fromResult(NocKexResult.class);
                this.f68128n = nocKexResult;
                this.f57779d.g((long) nocKexResult.getSessionExpired());
                if (this.f57779d.c() == null || this.f57779d.b() <= 0 || this.f57779d.a() == null) {
                    return g();
                }
                return null;
            }
            NocProofResult nocProofResult = (NocProofResult) tslpAuthResponse.fromResult(NocProofResult.class);
            j(nocProofResult);
            this.f57779d.h(nocProofResult.getSessionId());
            this.f57779d.g((long) nocProofResult.getSessionExpired());
            this.f57779d.i(h.f57765g);
            return null;
        }
    }
}
