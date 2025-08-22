package of;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.account.biometric.bean.BiometricInfoBean;
import com.tplink.tpm5.component.account.biometric.viewmodel.c;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import io.reactivex.disposables.b;
import io.reactivex.z;
import javax.crypto.Cipher;
import xd.a;

@RequiresApi(api = 23)
public class i extends c {

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f67459s = new SingleLiveEvent<>();

    /* renamed from: t  reason: collision with root package name */
    private final TCAccountBean f67460t = new TCAccountBean();

    /* renamed from: u  reason: collision with root package name */
    private String f67461u;

    /* renamed from: v  reason: collision with root package name */
    private byte[] f67462v;

    public i(@NonNull Application application, m0 m0Var) {
        super(application, m0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f67461u = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean D(String str, BiometricInfoBean biometricInfoBean) throws Exception {
        String str2;
        if (p() == 0) {
            if (biometricInfoBean.getUsername() != null || biometricInfoBean.getLoginSucceededCount() > 3) {
                if (biometricInfoBean.getUsername() != null && !biometricInfoBean.getUsername().equals(str)) {
                    str2 = LoginGuideContainerActivity.Q;
                }
                biometricInfoBean.setLoginSucceededCount(biometricInfoBean.getLoginSucceededCount() + 1);
                this.f58311f.z5(rd.b.a().z(biometricInfoBean));
            } else {
                str2 = LoginGuideContainerActivity.S;
            }
            this.f67461u = str2;
            biometricInfoBean.setLoginSucceededCount(biometricInfoBean.getLoginSucceededCount() + 1);
            this.f58311f.z5(rd.b.a().z(biometricInfoBean));
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(String str, BiometricInfoBean biometricInfoBean) throws Exception {
        SingleLiveEvent<Integer> singleLiveEvent;
        SingleLiveEvent<Integer> singleLiveEvent2;
        int i10;
        Integer valueOf;
        this.f67460t.setCloudUserName(biometricInfoBean.getUsername());
        this.f67460t.setPassword(biometricInfoBean.getCipherPassword());
        this.f67462v = a.c(biometricInfoBean.getIv());
        int i11 = -1;
        if (biometricInfoBean.getUsername() == null) {
            singleLiveEvent = this.f67459s;
        } else {
            if (m() == null && biometricInfoBean.getUsername().equals(str)) {
                G(biometricInfoBean);
                singleLiveEvent2 = this.f67459s;
                i10 = 3;
            } else if (biometricInfoBean.getCipherPassword() != null || !biometricInfoBean.getUsername().equals(str)) {
                singleLiveEvent = this.f67459s;
                if (p() == 0 && !xd.b.i(biometricInfoBean.getCipherPassword())) {
                    i11 = 1;
                }
            } else {
                G(biometricInfoBean);
                singleLiveEvent2 = this.f67459s;
                i10 = 2;
            }
            valueOf = Integer.valueOf(i10);
            singleLiveEvent2.n(valueOf);
        }
        valueOf = Integer.valueOf(i11);
        singleLiveEvent2.n(valueOf);
    }

    /* access modifiers changed from: private */
    public void G(@NonNull BiometricInfoBean biometricInfoBean) {
        f();
        biometricInfoBean.setUsername((String) null);
        biometricInfoBean.setCipherPassword((String) null);
        biometricInfoBean.setIv((String) null);
        biometricInfoBean.setLoginSucceededCount(3);
        this.f58311f.z5(rd.b.a().z(biometricInfoBean));
    }

    public void A(String str) {
        this.f58311f.k5().compose(s()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new e(this, str));
    }

    public LiveData<Integer> B() {
        return this.f67459s;
    }

    public void F() {
        this.f58311f.k5().compose(s()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f(this));
    }

    public void H() {
        Cipher l10 = l(this.f67462v);
        if (l10 == null) {
            this.f67459s.n(null);
        } else {
            this.f58308c.c(this.f58309d, new BiometricPrompt.c(l10));
        }
    }

    public TCAccountBean x() {
        return this.f67460t;
    }

    public String y() {
        return this.f67461u;
    }

    public z<Boolean> z(String str) {
        return this.f58311f.k5().doOnSubscribe(new g(this)).compose(s()).map(new h(this, str));
    }
}
