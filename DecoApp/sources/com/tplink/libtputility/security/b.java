package com.tplink.libtputility.security;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;

public class b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f57215b = "AndroidKeyStoreDelegate";

    /* renamed from: c  reason: collision with root package name */
    private static final String f57216c = "AndroidKeyStore";

    /* renamed from: d  reason: collision with root package name */
    private static final String f57217d = "RSA";

    /* renamed from: e  reason: collision with root package name */
    private static final String f57218e = "RSA/ECB/PKCS1Padding";

    /* renamed from: f  reason: collision with root package name */
    private static volatile b f57219f;

    /* renamed from: g  reason: collision with root package name */
    private static a f57220g;

    /* renamed from: a  reason: collision with root package name */
    private KeyStore f57221a;

    public interface a {
        void onException(Exception exc);
    }

    private b() {
        try {
            KeyStore instance = KeyStore.getInstance(f57216c);
            this.f57221a = instance;
            instance.load((KeyStore.LoadStoreParameter) null);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
            td.a.h(f57215b, e10, f57215b, new Object[0]);
        }
    }

    public static b c() {
        if (f57219f == null) {
            synchronized (b.class) {
                if (f57219f == null) {
                    f57219f = new b();
                }
            }
        }
        return f57219f;
    }

    private KeyStore.PrivateKeyEntry d(@NonNull String str) {
        try {
            this.f57221a.load((KeyStore.LoadStoreParameter) null);
            KeyStore.Entry entry = this.f57221a.getEntry(str, (KeyStore.ProtectionParameter) null);
            if (entry == null) {
                td.a.B(f57215b, "No key found under alias: " + str);
                return null;
            } else if (entry instanceof KeyStore.PrivateKeyEntry) {
                return (KeyStore.PrivateKeyEntry) entry;
            } else {
                td.a.B(f57215b, "Not an instance of a PrivateKeyEntry");
                return null;
            }
        } catch (IOException | NullPointerException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableEntryException | CertificateException e10) {
            td.a.h(f57215b, e10, "getPrivateKey", new Object[0]);
            return null;
        }
    }

    public static void g(a aVar) {
        f57220g = aVar;
    }

    private void h(Context context) {
        i(context, Locale.ENGLISH);
    }

    private void i(Context context, Locale locale) {
        Locale.setDefault(locale);
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public String a(@NonNull String str, @NonNull String str2) {
        KeyStore.PrivateKeyEntry d10;
        if (str.isEmpty() || str2.isEmpty() || (d10 = d(str2)) == null) {
            return "";
        }
        try {
            Cipher instance = Cipher.getInstance(f57218e);
            instance.init(2, d10.getPrivateKey());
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
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            td.a.h(f57215b, e10, "decryptString", new Object[0]);
            return "";
        }
    }

    public String b(@NonNull String str, @NonNull String str2) {
        KeyStore.PrivateKeyEntry d10;
        byte[] bArr;
        if (str.isEmpty() || str2.isEmpty() || (d10 = d(str2)) == null) {
            return "";
        }
        try {
            Cipher instance = Cipher.getInstance(f57218e);
            instance.init(1, d10.getCertificate().getPublicKey());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, instance);
            cipherOutputStream.write(str.getBytes("UTF-8"));
            cipherOutputStream.close();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            td.a.h(f57215b, e10, "encryptString", new Object[0]);
            bArr = null;
        }
        return Base64.encodeToString(bArr, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(android.content.Context r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "initKeyStore"
            java.lang.String r1 = "AndroidKeyStoreDelegate"
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L_0x00a9
            boolean r2 = r8.f(r10)
            if (r2 != 0) goto L_0x00a9
            r2 = 0
            r3 = 0
            java.util.Locale r3 = java.util.Locale.getDefault()     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            r8.h(r9)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.util.Locale r4 = java.util.Locale.getDefault()     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.util.Calendar r4 = java.util.Calendar.getInstance(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.util.Locale r5 = java.util.Locale.getDefault()     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.util.Calendar r5 = java.util.Calendar.getInstance(r5)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            r6 = 1
            r7 = 100
            r5.add(r6, r7)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec$Builder r6 = new android.security.keystore.KeyGenParameterSpec$Builder     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            r7 = 3
            r6.<init>(r10, r7)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            javax.security.auth.x500.X500Principal r10 = new javax.security.auth.x500.X500Principal     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.lang.String r7 = "CN=Sample Name, O=Android Authority"
            r10.<init>(r7)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r6.setCertificateSubject(r10)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.lang.String r6 = "SHA-256"
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setDigests(r6)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.lang.String r6 = "PKCS1Padding"
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setEncryptionPaddings(r6)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.math.BigInteger r6 = java.math.BigInteger.ONE     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setCertificateSerialNumber(r6)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.util.Date r4 = r4.getTime()     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setCertificateNotBefore(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.util.Date r4 = r5.getTime()     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec$Builder r10 = r10.setCertificateNotAfter(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            android.security.keystore.KeyGenParameterSpec r10 = r10.build()     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            java.lang.String r4 = "RSA"
            java.lang.String r5 = "AndroidKeyStore"
            java.security.KeyPairGenerator r4 = java.security.KeyPairGenerator.getInstance(r4, r5)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            r4.initialize(r10)     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            r4.generateKeyPair()     // Catch:{ NoSuchAlgorithmException -> 0x0097, NoSuchProviderException -> 0x0095, InvalidAlgorithmParameterException -> 0x0093, ProviderException -> 0x0091, Exception -> 0x0081 }
            if (r3 == 0) goto L_0x00a9
            goto L_0x009f
        L_0x007f:
            r10 = move-exception
            goto L_0x00a3
        L_0x0081:
            r10 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x007f }
            td.a.h(r1, r10, r0, r2)     // Catch:{ all -> 0x007f }
            com.tplink.libtputility.security.b$a r0 = f57220g     // Catch:{ all -> 0x007f }
            if (r0 == 0) goto L_0x008e
            r0.onException(r10)     // Catch:{ all -> 0x007f }
        L_0x008e:
            if (r3 == 0) goto L_0x00a9
            goto L_0x009f
        L_0x0091:
            r10 = move-exception
            goto L_0x0098
        L_0x0093:
            r10 = move-exception
            goto L_0x0098
        L_0x0095:
            r10 = move-exception
            goto L_0x0098
        L_0x0097:
            r10 = move-exception
        L_0x0098:
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x007f }
            td.a.h(r1, r10, r0, r2)     // Catch:{ all -> 0x007f }
            if (r3 == 0) goto L_0x00a9
        L_0x009f:
            r8.i(r9, r3)
            goto L_0x00a9
        L_0x00a3:
            if (r3 == 0) goto L_0x00a8
            r8.i(r9, r3)
        L_0x00a8:
            throw r10
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.security.b.e(android.content.Context, java.lang.String):void");
    }

    public boolean f(@NonNull String str) {
        KeyStore keyStore = this.f57221a;
        if (keyStore == null) {
            return false;
        }
        try {
            return keyStore.containsAlias(str) && this.f57221a.getCertificateChain(str) != null;
        } catch (NullPointerException | KeyStoreException e10) {
            td.a.h(f57215b, e10, "isKeyStorePrepared", new Object[0]);
            return false;
        }
    }
}
