package com.tplink.libtpanalytics.utils.encrypt;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.security.auth.x500.X500Principal;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f55279b = "EncryptUtils";

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f55280c = null;

    /* renamed from: d  reason: collision with root package name */
    private static final String f55281d = "AndroidKeyStore";

    /* renamed from: e  reason: collision with root package name */
    private static final String f55282e = "RSA";

    /* renamed from: f  reason: collision with root package name */
    private static final String f55283f = "RSA/ECB/PKCS1Padding";

    /* renamed from: a  reason: collision with root package name */
    private KeyStore f55284a;

    private a() {
        try {
            KeyStore instance = KeyStore.getInstance(f55281d);
            this.f55284a = instance;
            instance.load((KeyStore.LoadStoreParameter) null);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
            e10.printStackTrace();
        }
    }

    private void a(Context context, @NonNull String str) {
        if (!str.isEmpty() && !g(str)) {
            Locale locale = Locale.getDefault();
            try {
                h(context, Locale.ENGLISH);
                Calendar instance = Calendar.getInstance();
                Calendar instance2 = Calendar.getInstance();
                instance2.add(1, 30);
                KeyGenParameterSpec build = new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal("CN=Sample Name, O=Android Authority")).setDigests(new String[]{"SHA-256"}).setEncryptionPaddings(new String[]{"PKCS1Padding"}).setCertificateSerialNumber(BigInteger.ONE).setCertificateNotBefore(instance.getTime()).setCertificateNotAfter(instance2.getTime()).build();
                KeyPairGenerator instance3 = KeyPairGenerator.getInstance(f55282e, f55281d);
                instance3.initialize(build);
                instance3.generateKeyPair();
            } catch (Exception | InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e10) {
                e10.printStackTrace();
            } catch (Throwable th2) {
                h(context, locale);
                throw th2;
            }
            h(context, locale);
        }
    }

    public static a d() {
        if (f55280c == null) {
            synchronized (a.class) {
                if (f55280c == null) {
                    f55280c = new a();
                }
            }
        }
        return f55280c;
    }

    private KeyStore.PrivateKeyEntry e(@NonNull String str) {
        try {
            this.f55284a.load((KeyStore.LoadStoreParameter) null);
            KeyStore.Entry entry = this.f55284a.getEntry(str, (KeyStore.ProtectionParameter) null);
            if (entry != null && (entry instanceof KeyStore.PrivateKeyEntry)) {
                return (KeyStore.PrivateKeyEntry) entry;
            }
            return null;
        } catch (IOException | Exception | NullPointerException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableEntryException | CertificateException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private void h(Context context, Locale locale) {
        if (context != null && locale != null) {
            Locale.setDefault(locale);
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.locale = locale;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
    }

    public String b(@NonNull String str, @NonNull String str2) {
        KeyStore.PrivateKeyEntry e10;
        if (str.isEmpty() || str2.isEmpty() || (e10 = e(str2)) == null) {
            return "";
        }
        try {
            Cipher instance = Cipher.getInstance(f55283f);
            instance.init(2, e10.getPrivateKey());
            CipherInputStream cipherInputStream = new CipherInputStream(new ByteArrayInputStream(Base64.decode(str, 0)), instance);
            ArrayList arrayList = new ArrayList();
            while (true) {
                int read = cipherInputStream.read();
                if (read == -1) {
                    break;
                }
                arrayList.add(Byte.valueOf((byte) read));
            }
            int size = arrayList.size();
            byte[] bArr = new byte[size];
            for (int i10 = 0; i10 < size; i10++) {
                bArr[i10] = ((Byte) arrayList.get(i10)).byteValue();
            }
            return new String(bArr, 0, size, "UTF-8");
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public String c(@NonNull String str, @NonNull String str2) {
        KeyStore.PrivateKeyEntry e10;
        byte[] bArr;
        if (str.isEmpty() || str2.isEmpty() || (e10 = e(str2)) == null) {
            return "";
        }
        try {
            Cipher instance = Cipher.getInstance(f55283f);
            instance.init(1, e10.getCertificate().getPublicKey());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, instance);
            cipherOutputStream.write(str.getBytes("UTF-8"));
            cipherOutputStream.close();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e11) {
            e11.printStackTrace();
            bArr = null;
        }
        return Base64.encodeToString(bArr, 0);
    }

    public void f(Context context, String str) {
        a(context, str);
    }

    public boolean g(@NonNull String str) {
        KeyStore keyStore = this.f55284a;
        if (keyStore == null) {
            return false;
        }
        try {
            return keyStore.containsAlias(str) && this.f55284a.getCertificateChain(str) != null;
        } catch (KeyStoreException e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
