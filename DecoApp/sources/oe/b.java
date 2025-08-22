package oe;

import com.tplink.security.cipher.SecEncryptor;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import javax.crypto.KeyAgreement;
import ne.c;

public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final String f67429c = "EC";

    /* renamed from: d  reason: collision with root package name */
    private static final String f67430d = "ECDH";

    /* renamed from: e  reason: collision with root package name */
    private static final String f67431e = "SHA256withECDSA";

    /* renamed from: f  reason: collision with root package name */
    private static final String f67432f = "secp256r1";

    /* renamed from: a  reason: collision with root package name */
    private KeyPair f67433a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f67434b;

    private byte[] a() throws GeneralSecurityException {
        KeyAgreement instance = KeyAgreement.getInstance(f67430d);
        instance.init((ECPrivateKey) this.f67433a.getPrivate());
        instance.doPhase((ECPublicKey) c.a(this.f67434b, f67432f), true);
        return instance.generateSecret();
    }

    private KeyPair b() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        KeyPairGenerator instance = KeyPairGenerator.getInstance(f67429c);
        org.bouncycastle.jce.spec.c b10 = org.bouncycastle.jce.b.b(f67432f);
        instance.initialize(new ECParameterSpec(new EllipticCurve(new ECFieldFp(b10.a().u().c()), b10.a().o().v(), b10.a().q().v()), new ECPoint(b10.b().f().v(), b10.b().g().v()), b10.d(), b10.c().intValue()));
        return instance.generateKeyPair();
    }

    private byte[] e(PrivateKey privateKey, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, InvalidAlgorithmParameterException {
        Signature instance = Signature.getInstance(f67431e);
        instance.initSign(privateKey);
        instance.update(bArr);
        instance.update(bArr2);
        instance.update(d());
        instance.update(this.f67434b);
        return instance.sign();
    }

    public a c(byte[] bArr, PrivateKey privateKey, byte[] bArr2, byte[] bArr3, SecEncryptor secEncryptor) throws GeneralSecurityException {
        this.f67434b = bArr;
        return new a(secEncryptor, e(privateKey, bArr2, bArr3), a());
    }

    public byte[] d() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        if (this.f67433a == null) {
            this.f67433a = b();
        }
        return c.b((ECPublicKey) this.f67433a.getPublic(), f67432f);
    }

    public boolean f(PublicKey publicKey, byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature instance = Signature.getInstance(f67431e);
        instance.initVerify(publicKey);
        instance.update(bArr);
        instance.update(bArr2);
        instance.update(this.f67434b);
        instance.update(d());
        return instance.verify(bArr3);
    }
}
