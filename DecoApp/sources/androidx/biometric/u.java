package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.core.hardware.fingerprint.a;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

class u {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2482a = "CryptoObjectUtils";

    /* renamed from: b  reason: collision with root package name */
    private static final String f2483b = "androidxBiometric";

    /* renamed from: c  reason: collision with root package name */
    private static final String f2484c = "AndroidKeyStore";

    @RequiresApi(23)
    private static class a {
        private a() {
        }

        @NonNull
        static KeyGenParameterSpec a(@NonNull KeyGenParameterSpec.Builder builder) {
            return builder.build();
        }

        @NonNull
        static KeyGenParameterSpec.Builder b(@NonNull String str, int i10) {
            return new KeyGenParameterSpec.Builder(str, i10);
        }

        static void c(@NonNull KeyGenerator keyGenerator, @NonNull KeyGenParameterSpec keyGenParameterSpec) throws InvalidAlgorithmParameterException {
            keyGenerator.init(keyGenParameterSpec);
        }

        static void d(@NonNull KeyGenParameterSpec.Builder builder) {
            builder.setBlockModes(new String[]{"CBC"});
        }

        static void e(@NonNull KeyGenParameterSpec.Builder builder) {
            builder.setEncryptionPaddings(new String[]{"PKCS7Padding"});
        }
    }

    @RequiresApi(28)
    private static class b {
        private b() {
        }

        @NonNull
        static BiometricPrompt.CryptoObject a(@NonNull Signature signature) {
            return new BiometricPrompt.CryptoObject(signature);
        }

        @NonNull
        static BiometricPrompt.CryptoObject b(@NonNull Cipher cipher) {
            return new BiometricPrompt.CryptoObject(cipher);
        }

        @NonNull
        static BiometricPrompt.CryptoObject c(@NonNull Mac mac) {
            return new BiometricPrompt.CryptoObject(mac);
        }

        @Nullable
        static Cipher d(@NonNull BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getCipher();
        }

        @Nullable
        static Mac e(@NonNull BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getMac();
        }

        @Nullable
        static Signature f(@NonNull BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getSignature();
        }
    }

    @RequiresApi(30)
    private static class c {
        private c() {
        }

        @NonNull
        static BiometricPrompt.CryptoObject a(@NonNull IdentityCredential identityCredential) {
            return new BiometricPrompt.CryptoObject(identityCredential);
        }

        @Nullable
        static IdentityCredential b(@NonNull BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getIdentityCredential();
        }
    }

    private u() {
    }

    @RequiresApi(23)
    @Nullable
    static BiometricPrompt.c a() {
        try {
            KeyStore instance = KeyStore.getInstance(f2484c);
            instance.load((KeyStore.LoadStoreParameter) null);
            KeyGenParameterSpec.Builder b10 = a.b(f2483b, 3);
            a.d(b10);
            a.e(b10);
            KeyGenerator instance2 = KeyGenerator.getInstance("AES", f2484c);
            a.c(instance2, a.a(b10));
            instance2.generateKey();
            Cipher instance3 = Cipher.getInstance("AES/CBC/PKCS7Padding");
            instance3.init(1, (SecretKey) instance.getKey(f2483b, (char[]) null));
            return new BiometricPrompt.c(instance3);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e10) {
            Log.w(f2482a, "Failed to create fake crypto object.", e10);
            return null;
        }
    }

    @RequiresApi(28)
    @Nullable
    static BiometricPrompt.c b(@Nullable BiometricPrompt.CryptoObject cryptoObject) {
        IdentityCredential b10;
        if (cryptoObject == null) {
            return null;
        }
        Cipher d10 = b.d(cryptoObject);
        if (d10 != null) {
            return new BiometricPrompt.c(d10);
        }
        Signature f10 = b.f(cryptoObject);
        if (f10 != null) {
            return new BiometricPrompt.c(f10);
        }
        Mac e10 = b.e(cryptoObject);
        if (e10 != null) {
            return new BiometricPrompt.c(e10);
        }
        if (Build.VERSION.SDK_INT < 30 || (b10 = c.b(cryptoObject)) == null) {
            return null;
        }
        return new BiometricPrompt.c(b10);
    }

    @Nullable
    static BiometricPrompt.c c(@Nullable a.e eVar) {
        if (eVar == null) {
            return null;
        }
        Cipher a10 = eVar.a();
        if (a10 != null) {
            return new BiometricPrompt.c(a10);
        }
        Signature c10 = eVar.c();
        if (c10 != null) {
            return new BiometricPrompt.c(c10);
        }
        Mac b10 = eVar.b();
        if (b10 != null) {
            return new BiometricPrompt.c(b10);
        }
        return null;
    }

    @RequiresApi(28)
    @Nullable
    static BiometricPrompt.CryptoObject d(@Nullable BiometricPrompt.c cVar) {
        IdentityCredential b10;
        if (cVar == null) {
            return null;
        }
        Cipher a10 = cVar.a();
        if (a10 != null) {
            return b.b(a10);
        }
        Signature d10 = cVar.d();
        if (d10 != null) {
            return b.a(d10);
        }
        Mac c10 = cVar.c();
        if (c10 != null) {
            return b.c(c10);
        }
        if (Build.VERSION.SDK_INT < 30 || (b10 = cVar.b()) == null) {
            return null;
        }
        return c.a(b10);
    }

    @Nullable
    static a.e e(@Nullable BiometricPrompt.c cVar) {
        if (cVar == null) {
            return null;
        }
        Cipher a10 = cVar.a();
        if (a10 != null) {
            return new a.e(a10);
        }
        Signature d10 = cVar.d();
        if (d10 != null) {
            return new a.e(d10);
        }
        Mac c10 = cVar.c();
        if (c10 != null) {
            return new a.e(c10);
        }
        if (Build.VERSION.SDK_INT >= 30 && cVar.b() != null) {
            Log.e(f2482a, "Identity credential is not supported by FingerprintManager.");
        }
        return null;
    }
}
