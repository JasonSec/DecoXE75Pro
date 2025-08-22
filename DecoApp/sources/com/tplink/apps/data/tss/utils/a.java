package com.tplink.apps.data.tss.utils;

import com.tplink.apps.data.tss.model.EccKeyPairBean;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.text.d;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007R\"\u0010\u0012\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u0012\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\u00198\u0002XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00020\r8\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\u000f¨\u0006\""}, d2 = {"Lcom/tplink/apps/data/tss/utils/a;", "", "Lcom/tplink/apps/data/tss/model/EccKeyPairBean;", "c", "", "remotePublicKey", "Ljava/security/PrivateKey;", "localPrivateKey", "d", "src", "sharedKey", "b", "a", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "getTAG$annotations", "()V", "TAG", "ALGORITHM_EC", "ALGORITHM_ECDH", "e", "NAME_SECP256R1", "f", "ALGORITHM_AES", "", "g", "I", "AES_IV_BYTE_LENGTH", "h", "AES_KEY_BYTE_LENGTH", "i", "AES_TRANSFORMATION", "<init>", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29439a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f29440b = a.class.getSimpleName();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f29441c = "EC";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f29442d = "ECDH";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f29443e = "secp256r1";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f29444f = "AES";

    /* renamed from: g  reason: collision with root package name */
    private static final int f29445g = 16;

    /* renamed from: h  reason: collision with root package name */
    private static final int f29446h = 16;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f29447i = "AES/CBC/PKCS5Padding";

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    private a() {
    }

    @JvmStatic
    @NotNull
    public static final byte[] a(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        f0.p(bArr, "src");
        f0.p(bArr2, "sharedKey");
        td.a.e(f29440b, "DecryptWithSharedKey");
        try {
            Cipher instance = Cipher.getInstance(f29447i);
            f0.o(instance, "getInstance(AES_TRANSFORMATION)");
            instance.init(2, new SecretKeySpec(bArr2, 0, 16, f29444f), new IvParameterSpec(new byte[16]));
            byte[] doFinal = instance.doFinal(bArr);
            f0.o(doFinal, "{\n            val cipher…er.doFinal(src)\n        }");
            return doFinal;
        } catch (IllegalStateException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            td.a.e(f29440b, e10.getClass().getSimpleName());
            return bArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final byte[] b(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        f0.p(bArr, "src");
        f0.p(bArr2, "sharedKey");
        td.a.e(f29440b, "EncryptWithSharedKey");
        try {
            Cipher instance = Cipher.getInstance(f29447i);
            f0.o(instance, "getInstance(AES_TRANSFORMATION)");
            instance.init(1, new SecretKeySpec(bArr2, 0, 16, f29444f), new IvParameterSpec(new byte[16]));
            byte[] doFinal = instance.doFinal(bArr);
            f0.o(doFinal, "{\n            val cipher…er.doFinal(src)\n        }");
            return doFinal;
        } catch (IllegalStateException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            td.a.e(f29440b, e10.getClass().getSimpleName());
            return bArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final EccKeyPairBean c() {
        td.a.e(f29440b, "GenerateEccKeyPair");
        try {
            KeyPairGenerator instance = KeyPairGenerator.getInstance(f29441c);
            f0.o(instance, "getInstance(ALGORITHM_EC)");
            instance.initialize(new ECGenParameterSpec(f29443e));
            KeyPair generateKeyPair = instance.generateKeyPair();
            f0.o(generateKeyPair, "keyPairGenerator.generateKeyPair()");
            PublicKey publicKey = generateKeyPair.getPublic();
            f0.n(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
            PrivateKey privateKey = generateKeyPair.getPrivate();
            f0.n(privateKey, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey");
            return new EccKeyPairBean((ECPublicKey) publicKey, (ECPrivateKey) privateKey);
        } catch (InvalidAlgorithmParameterException e10) {
            td.a.e(f29440b, e10.getClass().getSimpleName());
            return new EccKeyPairBean((ECPublicKey) null, (ECPrivateKey) null);
        } catch (NoSuchAlgorithmException e11) {
            td.a.e(f29440b, e11.getClass().getSimpleName());
            return new EccKeyPairBean((ECPublicKey) null, (ECPrivateKey) null);
        }
    }

    @JvmStatic
    @NotNull
    public static final byte[] d(@NotNull byte[] bArr, @NotNull PrivateKey privateKey) {
        f0.p(bArr, "remotePublicKey");
        f0.p(privateKey, "localPrivateKey");
        td.a.e(f29440b, "GenerateSharedKey");
        try {
            KeyFactory instance = KeyFactory.getInstance(f29441c);
            f0.o(instance, "getInstance(ALGORITHM_EC)");
            PublicKey generatePublic = instance.generatePublic(new X509EncodedKeySpec(bArr));
            f0.o(generatePublic, "keyFactory.generatePubli…KeySpec(remotePublicKey))");
            KeyAgreement instance2 = KeyAgreement.getInstance(f29442d);
            f0.o(instance2, "getInstance(ALGORITHM_ECDH)");
            instance2.init(privateKey);
            instance2.doPhase(generatePublic, true);
            byte[] generateSecret = instance2.generateSecret();
            f0.o(generateSecret, "{\n            val keyFac…enerateSecret()\n        }");
            return generateSecret;
        } catch (NoSuchAlgorithmException e10) {
            td.a.e(f29440b, e10.getClass().getSimpleName());
            byte[] bytes = "".getBytes(d.f92868b);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        } catch (InvalidKeySpecException e11) {
            td.a.e(f29440b, e11.getClass().getSimpleName());
            byte[] bytes2 = "".getBytes(d.f92868b);
            f0.o(bytes2, "this as java.lang.String).getBytes(charset)");
            return bytes2;
        }
    }

    @JvmStatic
    private static /* synthetic */ void e() {
    }
}
