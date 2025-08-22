package ee;

import com.tplink.nbu.bean.cert.NocCertificateParams;
import com.tplink.nbu.bean.cert.NocCertificateResult;
import ep.b;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x500.e;
import org.bouncycastle.asn1.x509.a0;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.k0;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.openssl.i;
import org.bouncycastle.openssl.jcajce.c;
import org.bouncycastle.operator.OperatorCreationException;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f66062a;

    /* renamed from: b  reason: collision with root package name */
    private String f66063b;

    /* renamed from: c  reason: collision with root package name */
    private NocCertificateParams f66064c;

    /* renamed from: d  reason: collision with root package name */
    private NocCertificateResult f66065d;

    private a() {
    }

    public static a a() throws InvalidAlgorithmParameterException, NoSuchAlgorithmException, IOException, OperatorCreationException, InvalidKeySpecException {
        a aVar = new a();
        KeyPair e10 = e();
        aVar.f66064c = new NocCertificateParams((String) null, d(e10));
        aVar.f66062a = b(e10.getPrivate());
        aVar.f66063b = f(e10.getPublic());
        return aVar;
    }

    private static String b(PrivateKey privateKey) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException {
        byte[] encoded = ((PKCS8EncodedKeySpec) KeyFactory.getInstance("EC").getKeySpec(privateKey, PKCS8EncodedKeySpec.class)).getEncoded();
        StringWriter stringWriter = new StringWriter();
        c cVar = new c(stringWriter);
        try {
            cVar.e(new b(i.f100914t, encoded));
            cVar.close();
            String stringWriter2 = stringWriter.toString();
            stringWriter.close();
            return stringWriter2;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    private static z c(KeyPair keyPair) throws IOException, NoSuchAlgorithmException {
        a0 a0Var = new a0();
        a0Var.a(y.f97628f, true, new k0(128));
        a0Var.a(y.f97632j, true, new j(false));
        a0Var.a(y.f97627e, false, new org.bouncycastle.cert.jcajce.i().l(keyPair.getPublic()));
        return a0Var.e();
    }

    private static String d(KeyPair keyPair) throws NoSuchAlgorithmException, IOException, OperatorCreationException {
        e eVar = new e(org.bouncycastle.asn1.x500.style.c.Q);
        eVar.d(org.bouncycastle.asn1.x500.style.c.f97154e, "UNOC");
        org.bouncycastle.pkcs.jcajce.b bVar = new org.bouncycastle.pkcs.jcajce.b(eVar.g(), keyPair.getPublic());
        bVar.a(s.f96820j6, c(keyPair));
        return f(bVar.c(new org.bouncycastle.operator.jcajce.b("SHA256withECDSA").b(keyPair.getPrivate())));
    }

    private static KeyPair e() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        KeyPairGenerator instance = KeyPairGenerator.getInstance("EC");
        instance.initialize(new ECGenParameterSpec("secp256r1"), new SecureRandom());
        return instance.generateKeyPair();
    }

    private static String f(Object obj) throws IOException {
        StringWriter stringWriter = new StringWriter();
        c cVar = new c(stringWriter);
        try {
            cVar.writeObject(obj);
            cVar.close();
            String stringWriter2 = stringWriter.toString();
            stringWriter.close();
            return stringWriter2;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public NocCertificateParams g() {
        return this.f66064c;
    }

    public NocCertificateResult h() {
        return this.f66065d;
    }

    public String i() {
        return this.f66062a;
    }

    public String j() {
        return this.f66063b;
    }

    public boolean k() {
        NocCertificateResult nocCertificateResult;
        ep.e eVar;
        if (!(xd.b.i(this.f66062a) || xd.b.i(this.f66063b) || (nocCertificateResult = this.f66065d) == null || nocCertificateResult.getCertificate() == null || this.f66065d.getCertificateChain() == null)) {
            try {
                eVar = new ep.e(new StringReader(this.f66065d.getCertificate()));
                ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(eVar.c().b()))).checkValidity();
                eVar.close();
                return true;
            } catch (IOException | CertificateException unused) {
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        }
        return false;
        throw th;
    }

    public void l(NocCertificateParams nocCertificateParams) {
        this.f66064c = nocCertificateParams;
    }

    public void m(NocCertificateResult nocCertificateResult) {
        this.f66065d = nocCertificateResult;
    }

    public void n(String str) {
        this.f66062a = str;
    }

    public void o(String str) {
        this.f66063b = str;
    }
}
