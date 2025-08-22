package nf;

import com.tplink.tpm5.component.account.biometric.bean.BiometricInfoBean;
import javax.crypto.Cipher;
import ol.g;

public final /* synthetic */ class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f67393a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Cipher f67394b;

    public /* synthetic */ a(b bVar, Cipher cipher) {
        this.f67393a = bVar;
        this.f67394b = cipher;
    }

    public final void accept(Object obj) {
        this.f67393a.u(this.f67394b, (BiometricInfoBean) obj);
    }
}
