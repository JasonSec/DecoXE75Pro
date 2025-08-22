package com.tplink.tpm5.component.account.biometric.viewmodel;

import android.app.Application;
import android.app.KeyguardManager;
import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.q;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.g;
import com.tplink.tpm5.component.account.biometric.bean.BiometricInfoBean;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import rd.b;

@RequiresApi(api = 23)
public class c extends g {

    /* renamed from: i  reason: collision with root package name */
    protected static final int f58297i = 3;

    /* renamed from: j  reason: collision with root package name */
    public static final int f58298j = -1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f58299k = 1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f58300l = 2;

    /* renamed from: m  reason: collision with root package name */
    public static final int f58301m = 3;

    /* renamed from: n  reason: collision with root package name */
    private static final String f58302n = "biometric_encryption_key";

    /* renamed from: o  reason: collision with root package name */
    private static final String f58303o = "AndroidKeyStore";

    /* renamed from: p  reason: collision with root package name */
    private static final String f58304p = "AES";

    /* renamed from: q  reason: collision with root package name */
    private static final String f58305q = "CBC";

    /* renamed from: r  reason: collision with root package name */
    private static final String f58306r = "PKCS7Padding";

    /* renamed from: b  reason: collision with root package name */
    protected q f58307b;

    /* renamed from: c  reason: collision with root package name */
    protected BiometricPrompt f58308c;

    /* renamed from: d  reason: collision with root package name */
    protected BiometricPrompt.d f58309d;

    /* renamed from: e  reason: collision with root package name */
    protected BiometricPrompt.a f58310e;

    /* renamed from: f  reason: collision with root package name */
    protected final TCAccountRepository f58311f = ((TCAccountRepository) com.tplink.apps.network.cloud.c.c(AppCloudNetworkService.o()).a(TCAccountRepository.class));
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final f0<Integer> f58312g = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final f0<BiometricPrompt.b> f58313h = new f0<>();

    class a extends BiometricPrompt.a {
        a() {
        }

        public void a(int i10, @NonNull CharSequence charSequence) {
            super.a(i10, charSequence);
            c.this.f58312g.n(Integer.valueOf(i10));
        }

        public void b() {
            super.b();
            c.this.f58313h.n(null);
        }

        public void c(@NonNull BiometricPrompt.b bVar) {
            super.c(bVar);
            c.this.f58313h.n(bVar);
        }
    }

    public c(@NonNull Application application, m0 m0Var) {
        super(application, m0Var);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ BiometricInfoBean q(String str) throws Exception {
        BiometricInfoBean biometricInfoBean;
        if (str.isEmpty()) {
            biometricInfoBean = new BiometricInfoBean();
        } else {
            biometricInfoBean = (BiometricInfoBean) b.a().n(str, BiometricInfoBean.class);
            if (biometricInfoBean == null) {
                biometricInfoBean = new BiometricInfoBean();
            }
            return biometricInfoBean;
        }
        biometricInfoBean.setLoginSucceededCount(1);
        return biometricInfoBean;
    }

    /* access modifiers changed from: protected */
    public void f() {
        try {
            KeyStore instance = KeyStore.getInstance(f58303o);
            instance.load((KeyStore.LoadStoreParameter) null);
            instance.deleteEntry(f58302n);
        } catch (Exception e10) {
            td.a.c("BiometricViewModel clearSecretKey:" + e10.getMessage());
        }
    }

    public String g(Cipher cipher, String str) {
        try {
            return new String(cipher.doFinal(xd.a.c(str)), StandardCharsets.UTF_8);
        } catch (Exception e10) {
            td.a.c("BiometricViewModel decryptData:" + e10.getMessage());
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public BiometricInfoBean h(Cipher cipher, String str) {
        try {
            byte[] doFinal = cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
            BiometricInfoBean biometricInfoBean = new BiometricInfoBean();
            biometricInfoBean.setCipherPassword(xd.a.f(doFinal));
            biometricInfoBean.setIv(xd.a.f(cipher.getIV()));
            return biometricInfoBean;
        } catch (Exception e10) {
            td.a.c("BiometricViewModel encryptData:" + e10.getMessage());
            return null;
        }
    }

    public LiveData<Integer> i() {
        return this.f58312g;
    }

    public LiveData<BiometricPrompt.b> j() {
        return this.f58313h;
    }

    /* access modifiers changed from: protected */
    public Cipher k() {
        try {
            return Cipher.getInstance(String.format("%s/%s/%s", new Object[]{f58304p, f58305q, f58306r}));
        } catch (Exception e10) {
            td.a.c("BiometricViewModel getCipher:" + e10.getMessage());
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public Cipher l(byte[] bArr) {
        try {
            Cipher k10 = k();
            SecretKey n10 = n();
            Objects.requireNonNull(k10);
            k10.init(2, n10, new IvParameterSpec(bArr));
            return k10;
        } catch (Exception e10) {
            td.a.c("BiometricViewModel getDecryptCipher:" + e10.getMessage());
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public Cipher m() {
        try {
            Cipher k10 = k();
            SecretKey n10 = n();
            Objects.requireNonNull(k10);
            k10.init(1, n10);
            return k10;
        } catch (Exception e10) {
            td.a.c("BiometricViewModel getEncryptCipher:" + e10.getMessage());
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public SecretKey n() {
        try {
            KeyStore instance = KeyStore.getInstance(f58303o);
            instance.load((KeyStore.LoadStoreParameter) null);
            SecretKey secretKey = (SecretKey) instance.getKey(f58302n, (char[]) null);
            if (secretKey != null) {
                return secretKey;
            }
            KeyGenParameterSpec build = new KeyGenParameterSpec.Builder(f58302n, 3).setBlockModes(new String[]{f58305q}).setEncryptionPaddings(new String[]{f58306r}).setUserAuthenticationRequired(true).setKeySize(128).build();
            KeyGenerator instance2 = KeyGenerator.getInstance(f58304p, f58303o);
            instance2.init(build);
            return instance2.generateKey();
        } catch (Exception e10) {
            td.a.c("BiometricViewModel getOrGenerateSecretKey:" + e10.getMessage());
            return null;
        }
    }

    public void o(FragmentActivity fragmentActivity) {
        this.f58307b = q.h(fragmentActivity);
        this.f58310e = new a();
        this.f58309d = new BiometricPrompt.d.a().h(getApplication().getString(R.string.biometric_login_title, new Object[]{getApplication().getString(R.string.biometric_fingerprint)})).f(getApplication().getString(R.string.common_cancel)).c(false).a();
        this.f58308c = new BiometricPrompt(fragmentActivity, ContextCompat.getMainExecutor(fragmentActivity), this.f58310e);
    }

    public int p() {
        if (!((KeyguardManager) getApplication().getSystemService("keyguard")).isKeyguardSecure()) {
            return 11;
        }
        return this.f58307b.b(15);
    }

    /* access modifiers changed from: protected */
    public io.reactivex.f0<String, BiometricInfoBean> s() {
        return new b();
    }
}
