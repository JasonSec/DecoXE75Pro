package com.amazon.identity.auth.device.datastore;

import android.annotation.TargetApi;
import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import com.amazon.identity.auth.device.h;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

public final class b {

    /* renamed from: e  reason: collision with root package name */
    private static b f17694e = null;

    /* renamed from: f  reason: collision with root package name */
    private static final int f17695f = 256;

    /* renamed from: g  reason: collision with root package name */
    private static final int f17696g = 2048;

    /* renamed from: h  reason: collision with root package name */
    private static final String f17697h = "AES_00";

    /* renamed from: i  reason: collision with root package name */
    private static final String f17698i = "LWA_KEYSTORE_ALIAS";

    /* renamed from: j  reason: collision with root package name */
    private static final String f17699j = "RSA";

    /* renamed from: k  reason: collision with root package name */
    private static final String f17700k = "AES";

    /* renamed from: l  reason: collision with root package name */
    private static final String f17701l = "AndroidKeyStore";

    /* renamed from: m  reason: collision with root package name */
    private static final String f17702m = "AES/CBC/PKCS5Padding";

    /* renamed from: n  reason: collision with root package name */
    private static final String f17703n = "RSA/ECB/PKCS1Padding";

    /* renamed from: o  reason: collision with root package name */
    private static final String f17704o = "b";

    /* renamed from: p  reason: collision with root package name */
    public static final int f17705p = 16;

    /* renamed from: a  reason: collision with root package name */
    private final Context f17706a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f17707b;

    /* renamed from: c  reason: collision with root package name */
    private final SecretKeySpec f17708c;

    /* renamed from: d  reason: collision with root package name */
    private KeyStore f17709d;

    private b(Context context) throws KeyStoreException, IOException, NoSuchAlgorithmException, CertificateException, InvalidAlgorithmParameterException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, UnrecoverableEntryException {
        if (context != null) {
            this.f17706a = context;
            KeyStore instance = KeyStore.getInstance(f17701l);
            this.f17709d = instance;
            instance.load((KeyStore.LoadStoreParameter) null);
            h(context);
            this.f17707b = j();
            this.f17708c = l();
            return;
        }
        throw new IllegalArgumentException("Context can not be null");
    }

    public b(Context context, byte[] bArr, SecretKeySpec secretKeySpec, KeyStore keyStore) {
        this.f17706a = context;
        this.f17707b = bArr;
        this.f17708c = secretKeySpec;
        this.f17709d = keyStore;
    }

    private Cipher b(int i10, String str, AlgorithmParameterSpec algorithmParameterSpec) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher instance = Cipher.getInstance(str);
        instance.init(i10, this.f17708c, algorithmParameterSpec);
        return instance;
    }

    private Cipher c(int i10, String str, Key key) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException {
        Cipher instance = Cipher.getInstance(str);
        instance.init(i10, key);
        return instance;
    }

    private static byte[] g() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static synchronized b k(Context context) throws KeyStoreException, NoSuchAlgorithmException, IOException, CertificateException, InvalidAlgorithmParameterException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, UnrecoverableEntryException {
        b bVar;
        synchronized (b.class) {
            if (f17694e == null) {
                a.a(f17704o, "Creating AESEncryptor for encrypting data");
                f17694e = new b(context);
            }
            bVar = f17694e;
        }
        return bVar;
    }

    public static byte[] m(Cipher cipher, byte[] bArr, int i10, int i11) throws IllegalBlockSizeException, BadPaddingException {
        if (cipher == null) {
            return null;
        }
        return cipher.doFinal(bArr, i10, i11);
    }

    public static byte[] n(Cipher cipher, byte[] bArr) throws IllegalBlockSizeException, BadPaddingException {
        if (cipher == null) {
            return null;
        }
        return cipher.doFinal(bArr);
    }

    public String a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[(bArr.length + bArr2.length)];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return "AES_00|" + g.a(bArr3);
    }

    public String d(String str) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        a.a(f17704o, "Decrypting data with AES key");
        if (str != null) {
            byte[] c10 = g.c(str.substring(7));
            return g.b(m(b(2, f17702m, new IvParameterSpec(c10, 0, 16)), c10, 16, c10.length - 16));
        }
        throw new IllegalArgumentException("cipherText is null!");
    }

    public String e(byte[] bArr) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, KeyStoreException, IllegalBlockSizeException, BadPaddingException {
        a.a(f17704o, "Encrypting AES encryption key with RSA public key");
        return g.a(n(c(1, f17703n, this.f17709d.getCertificate(f17698i).getPublicKey()), bArr));
    }

    public String f(String str) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        a.a(f17704o, "Encrypting data with AES key");
        if (str != null) {
            byte[] g10 = g();
            byte[] h10 = g.h(str);
            return a(g10, m(b(1, f17702m, new IvParameterSpec(g10)), h10, 0, h10.length));
        }
        throw new IllegalArgumentException("The data to be encrypted is null!");
    }

    @TargetApi(18)
    public void h(Context context) throws KeyStoreException, InvalidAlgorithmParameterException, NoSuchAlgorithmException, NoSuchProviderException {
        KeyStore keyStore = this.f17709d;
        if (keyStore == null) {
            throw new IllegalArgumentException("Keystore is null!");
        } else if (keyStore.containsAlias(f17698i)) {
            a.g(f17704o, "RSA keypair is already generated, returning");
        } else {
            a.g(f17704o, "Generating RSA keypair...");
            Calendar instance = Calendar.getInstance();
            Calendar instance2 = Calendar.getInstance();
            instance2.add(1, 30);
            KeyPairGeneratorSpec build = new KeyPairGeneratorSpec.Builder(context).setAlias(f17698i).setSubject(new X500Principal("CN=LWA_KEYSTORE_ALIAS")).setSerialNumber(BigInteger.TEN).setKeySize(2048).setStartDate(instance.getTime()).setEndDate(instance2.getTime()).build();
            KeyPairGenerator instance3 = KeyPairGenerator.getInstance(f17699j, f17701l);
            instance3.initialize(build);
            instance3.generateKeyPair();
        }
    }

    public byte[] i(String str) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, KeyStoreException, UnrecoverableEntryException {
        a.a(f17704o, "Decrypting AES key with RSA private key");
        return n(c(2, f17703n, (PrivateKey) this.f17709d.getKey(f17698i, (char[]) null)), g.c(str));
    }

    public byte[] j() throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, KeyStoreException, IllegalBlockSizeException, BadPaddingException, UnrecoverableEntryException {
        String a10 = h.a(this.f17706a);
        if (a10 != null) {
            return i(a10);
        }
        KeyGenerator instance = KeyGenerator.getInstance(f17700k);
        instance.init(256);
        byte[] encoded = instance.generateKey().getEncoded();
        h.g(this.f17706a, e(encoded));
        return encoded;
    }

    public SecretKeySpec l() {
        if (this.f17707b != null) {
            a.a(f17704o, "Generate keyspec with given encryption key");
            return new SecretKeySpec(this.f17707b, f17700k);
        }
        throw new IllegalArgumentException("Encryption key is null!");
    }
}
