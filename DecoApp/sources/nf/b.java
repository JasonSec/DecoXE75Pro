package nf;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricPrompt;
import androidx.lifecycle.m0;
import com.tplink.tpm5.component.account.biometric.bean.BiometricInfoBean;
import com.tplink.tpm5.component.account.biometric.viewmodel.c;
import javax.crypto.Cipher;

@RequiresApi(api = 23)
public class b extends c {
    public b(@NonNull Application application, m0 m0Var) {
        super(application, m0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Cipher cipher, BiometricInfoBean biometricInfoBean) throws Exception {
        BiometricInfoBean h10 = h(cipher, this.f58311f.i1().getPassword());
        if (h10 != null) {
            biometricInfoBean.setUsername(this.f58311f.i1().getCloudUserName());
            biometricInfoBean.setCipherPassword(h10.getCipherPassword());
            biometricInfoBean.setIv(h10.getIv());
            this.f58311f.z5(rd.b.a().z(biometricInfoBean));
        }
    }

    public void v(Cipher cipher) {
        this.f58311f.k5().compose(s()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new a(this, cipher));
    }

    public void w() {
        if (m() == null) {
            f();
        }
        this.f58308c.c(this.f58309d, new BiometricPrompt.c(m()));
    }
}
