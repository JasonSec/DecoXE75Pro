package ne;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jce.b;
import org.bouncycastle.math.ec.i;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f67390a = "aes_128_ccm";

    /* renamed from: b  reason: collision with root package name */
    public static final String f67391b = "aes_256_ccm";

    /* renamed from: c  reason: collision with root package name */
    public static final String f67392c = "chacha20_poly1305";

    private c() {
    }

    public static PublicKey a(byte[] bArr, String str) throws GeneralSecurityException {
        org.bouncycastle.jce.spec.c b10 = b.b(str);
        i k10 = b10.a().k(bArr);
        return KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(new ECPoint(k10.f().v(), k10.g().v()), new ECParameterSpec(new EllipticCurve(new ECFieldFp(b10.a().u().c()), b10.a().o().v(), b10.a().q().v()), new ECPoint(b10.b().f().v(), b10.b().g().v()), b10.d(), b10.c().intValue())));
    }

    public static byte[] b(ECPublicKey eCPublicKey, String str) {
        return b.b(str).a().h(eCPublicKey.getW().getAffineX(), eCPublicKey.getW().getAffineY()).l(true);
    }
}
