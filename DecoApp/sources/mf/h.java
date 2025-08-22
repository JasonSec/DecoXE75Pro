package mf;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.core.repository.b;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.component.account.biometric.bean.BiometricInfoBean;
import com.tplink.tpm5.component.core.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import mb.d;

public class h extends a {

    /* renamed from: c  reason: collision with root package name */
    private final TCAccountRepository f67322c;

    /* renamed from: d  reason: collision with root package name */
    private final MeshNetworkManager f67323d;

    /* renamed from: e  reason: collision with root package name */
    private final f0<Integer> f67324e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f67325f;

    /* renamed from: g  reason: collision with root package name */
    private LoginErrResult f67326g;

    public h(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        f0<Boolean> f0Var = new f0<>();
        this.f67325f = f0Var;
        this.f67326g = null;
        b c10 = c.c(dVar);
        this.f67322c = (TCAccountRepository) c10.a(TCAccountRepository.class);
        this.f67323d = (MeshNetworkManager) c10.a(MeshNetworkManager.class);
        f0Var.n(Boolean.valueOf(p()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(io.reactivex.disposables.b bVar) throws Exception {
        this.f67324e.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g r(String str, String str2, CheckPasswordV2Result checkPasswordV2Result) throws Exception {
        return this.f67322c.Q0(this.f60392b.d().getCloudUserName(), str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() throws Exception {
        this.f67323d.L3().J0();
        this.f67324e.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(String str) throws Exception {
        y();
        this.f67323d.a4(str).S0(5, TimeUnit.SECONDS).L(new e(this)).J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            this.f67326g = ta.a.b(cloudException);
            this.f67324e.n(Integer.valueOf(cloudException.getErrCode()));
            return;
        }
        this.f67324e.n(-1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 v(String str) throws Exception {
        if (str.isEmpty()) {
            return z.empty();
        }
        BiometricInfoBean biometricInfoBean = (BiometricInfoBean) rd.b.a().n(str, BiometricInfoBean.class);
        return biometricInfoBean == null ? z.empty() : z.just(biometricInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(BiometricInfoBean biometricInfoBean) throws Exception {
        if (biometricInfoBean.getUsername() != null && this.f67322c.i1().getCloudUserName().equals(biometricInfoBean.getUsername())) {
            biometricInfoBean.setCipherPassword((String) null);
            this.f67322c.z5(rd.b.a().z(biometricInfoBean));
        }
    }

    private void y() {
        this.f67322c.k5().flatMap(new f()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new g(this));
    }

    public String i() {
        return this.f60392b.d().getCloudUserName();
    }

    public LoginErrResult j() {
        return this.f67326g;
    }

    public LiveData<Boolean> k() {
        return this.f67325f;
    }

    public LiveData<Integer> l() {
        return this.f67324e;
    }

    public String m() {
        d dVar = this.f60392b;
        return (dVar == null || dVar.d() == null || this.f60392b.d().getCountryCode() == null) ? ExtensionsKt.m(getApplication()) : this.f60392b.d().getCountryCode();
    }

    public boolean n() {
        return ExtensionsKt.D(this.f60392b, getApplication());
    }

    public boolean o() {
        return ExtensionsKt.I(this.f60392b, getApplication());
    }

    public boolean p() {
        return this.f67323d.h3();
    }

    public void x(String str, String str2) {
        this.f67322c.b1(this.f60392b.d().getCloudUserName(), str).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new a(this)).flatMapCompletable(new b(this, str, str2)).M(new c(this, str2)).O(new d(this)).J0();
    }
}
