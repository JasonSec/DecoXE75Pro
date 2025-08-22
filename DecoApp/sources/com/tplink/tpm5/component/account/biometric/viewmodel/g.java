package com.tplink.tpm5.component.account.biometric.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.tpm5.component.account.biometric.bean.BiometricInfoBean;
import javax.crypto.Cipher;
import rd.b;
import td.a;

@RequiresApi(api = 23)
public class g extends c {

    /* renamed from: s  reason: collision with root package name */
    private final f0<Integer> f58319s = new f0<>();

    /* renamed from: t  reason: collision with root package name */
    private final TCAccountBean f58320t = new TCAccountBean();

    public g(@NonNull Application application, m0 m0Var) {
        super(application, m0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(BiometricInfoBean biometricInfoBean) throws Exception {
        biometricInfoBean.setUsername((String) null);
        biometricInfoBean.setCipherPassword((String) null);
        biometricInfoBean.setIv((String) null);
        this.f58311f.z5(b.a().z(biometricInfoBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(BiometricInfoBean biometricInfoBean) throws Exception {
        f0<Integer> f0Var;
        int i10;
        this.f58320t.setCloudUserName(biometricInfoBean.getUsername());
        this.f58320t.setPassword(biometricInfoBean.getCipherPassword());
        if (biometricInfoBean.getUsername() != null && this.f58311f.i1().getCloudUserName().equals(biometricInfoBean.getUsername())) {
            if (biometricInfoBean.getCipherPassword() == null) {
                f0Var = this.f58319s;
                i10 = 2;
            } else {
                f0Var = this.f58319s;
                i10 = 1;
            }
            f0Var.n(Integer.valueOf(i10));
            return;
        }
        this.f58319s.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Cipher cipher, BiometricInfoBean biometricInfoBean) throws Exception {
        BiometricInfoBean h10 = h(cipher, this.f58311f.i1().getPassword());
        if (h10 != null) {
            biometricInfoBean.setUsername(this.f58311f.i1().getCloudUserName());
            biometricInfoBean.setCipherPassword(h10.getCipherPassword());
            biometricInfoBean.setIv(h10.getIv());
            this.f58311f.z5(b.a().z(biometricInfoBean));
        }
    }

    private void x() {
        this.f58311f.k5().compose(s()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f(this));
    }

    public void D(Cipher cipher) {
        this.f58311f.k5().compose(s()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new d(this, cipher));
    }

    public void E() {
        if (m() == null) {
            f();
        }
        this.f58308c.c(this.f58309d, new BiometricPrompt.c(m()));
    }

    public void o(FragmentActivity fragmentActivity) {
        super.o(fragmentActivity);
        if (p() == 0) {
            x();
            return;
        }
        a.c("BiometricSettingViewModel: isBiometricSupport() = false");
        this.f58319s.n(-1);
    }

    public void w() {
        this.f58311f.k5().compose(s()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new e(this));
    }

    public LiveData<Integer> y() {
        return this.f58319s;
    }

    public boolean z() {
        if (this.f58320t.getCloudUserName() == null) {
            return false;
        }
        return !this.f58320t.getCloudUserName().equals(this.f58311f.i1().getCloudUserName());
    }
}
