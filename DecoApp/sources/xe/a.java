package xe;

import android.text.TextUtils;
import com.tplink.apps.network.manager.repo.AbstractNetworkActivityRepository;
import com.tplink.tls.exception.TlaException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.TrustManagerFactory;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.p0;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.generators.x;
import org.bouncycastle.crypto.params.f1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;
import org.bouncycastle.util.encoders.c;
import org.bouncycastle.util.encoders.h;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f68322a = "SHA256withECDSA";

    private a() {
    }

    public static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(c.d(str.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        byte[] b10 = h.b(str.replace(":", "").replace("-", ""));
        byte[] bArr = new byte[(b10.length + 30)];
        System.arraycopy(AbstractNetworkActivityRepository.f44424g.getBytes(), 0, bArr, 0, 30);
        System.arraycopy(b10, 3, bArr, 30, 3);
        System.arraycopy(b10, 0, bArr, 33, 3);
        s e10 = f.e();
        x xVar = new x(e10);
        xVar.a(new f1(bArr, AbstractNetworkActivityRepository.f44425h.getBytes(), AbstractNetworkActivityRepository.f44426i.getBytes()));
        int e11 = e10.e();
        byte[] bArr2 = new byte[e11];
        xVar.b(bArr2, 0, e11);
        return h.j(bArr2).toUpperCase();
    }

    public static String c(d dVar, y yVar) {
        for (org.bouncycastle.asn1.x500.c cVar : dVar.V(yVar)) {
            if (cVar.L().K().T(yVar)) {
                return cVar.L().L().toString();
            }
        }
        return null;
    }

    public static String d(z zVar, y yVar, int i10) {
        if (zVar == null) {
            return null;
        }
        for (b0 b0Var : c0.K(zVar, yVar).S()) {
            if (b0Var.n() == i10) {
                return new String(org.bouncycastle.asn1.z.Z(p0.J(b0Var.Q()).L()).b0(), StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    private static void e(X509Certificate x509Certificate, X509Certificate x509Certificate2, X509Certificate x509Certificate3) throws CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException, InvalidAlgorithmParameterException, CertPathValidatorException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(x509Certificate2);
        if (x509Certificate3 != null) {
            arrayList.add(x509Certificate3);
        }
        arrayList.add(x509Certificate);
        KeyStore instance = KeyStore.getInstance(KeyStore.getDefaultType());
        instance.load((InputStream) null, (char[]) null);
        instance.setCertificateEntry("root", x509Certificate);
        TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).init(instance);
        CertPath generateCertPath = CertificateFactory.getInstance("X.509").generateCertPath(arrayList);
        CertPathValidator instance2 = CertPathValidator.getInstance("PKIX");
        PKIXParameters pKIXParameters = new PKIXParameters(instance);
        pKIXParameters.setRevocationEnabled(false);
        instance2.validate(generateCertPath, pKIXParameters);
    }

    public static void f(X509Certificate x509Certificate, X509Certificate x509Certificate2, X509Certificate x509Certificate3, int i10) {
        try {
            e(x509Certificate, x509Certificate2, x509Certificate3);
            x509Certificate2.checkValidity();
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | CertPathValidatorException | CertificateException e10) {
            throw new TlaException(i10, e10);
        }
    }

    public static boolean g(PublicKey publicKey, byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature instance = Signature.getInstance(f68322a);
        instance.initVerify(publicKey);
        instance.update(bArr);
        instance.update(bArr2);
        return instance.verify(bArr3);
    }
}
