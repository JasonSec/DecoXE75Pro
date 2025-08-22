package of;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.core.repository.b;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.cloud.m;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.base.e;
import com.tplink.tpm5.base.g;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;
import ob.a;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class o extends g {

    /* renamed from: b  reason: collision with root package name */
    private final MeshNetworkManager f67470b;

    /* renamed from: c  reason: collision with root package name */
    private final TCAccountRepository f67471c;

    /* renamed from: d  reason: collision with root package name */
    private final TcMFAIntegratedRepository f67472d;

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f67473e = new SingleLiveEvent<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<TCAccountBean> f67474f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private LoginErrResult f67475g = null;

    /* renamed from: h  reason: collision with root package name */
    private String f67476h = null;

    public o(@NotNull @NonNull Application application, m0 m0Var) {
        super(application, m0Var);
        b c10 = c.c(AppCloudNetworkService.o());
        this.f67470b = (MeshNetworkManager) c10.a(MeshNetworkManager.class);
        this.f67471c = (TCAccountRepository) c10.a(TCAccountRepository.class);
        this.f67472d = (TcMFAIntegratedRepository) c10.a(TcMFAIntegratedRepository.class);
    }

    /* access modifiers changed from: private */
    public void n(Throwable th2) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        if (th2 instanceof NetworkConnectException) {
            NetworkConnectException networkConnectException = (NetworkConnectException) th2;
            i10 = networkConnectException.getErrCode();
            this.f67475g = networkConnectException.getLoginErrResult();
            this.f67476h = networkConnectException.getMsg();
            singleLiveEvent = this.f67473e;
        } else if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            this.f67475g = a.b(cloudException);
            this.f67473e.n(Integer.valueOf(cloudException.getErrCode()));
            return;
        } else {
            singleLiveEvent = this.f67473e;
            i10 = -1;
        }
        singleLiveEvent.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(io.reactivex.disposables.b bVar) throws Exception {
        this.f67473e.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() throws Exception {
        this.f67473e.n(Integer.valueOf(a.b.f49563s1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g t(String str, String str2, Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (cloudException.getErrCode() == -20677) {
                this.f67475g = ta.a.b(cloudException);
                return this.f67472d.N0(str, str2).M(new j(this));
            }
        }
        return io.reactivex.a.T(th2);
    }

    public boolean f() {
        return NetworkConnectException.LOCAL_CONNECTION_UN_SUPPORT_TDP_VERSION.equals(this.f67476h);
    }

    public void g() {
        this.f67471c.f5(TCAccountRepository.f56005v).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public LiveData<TCAccountBean> h() {
        return this.f67474f;
    }

    public String i(String str, int i10) {
        mb.c a10 = e.s().a();
        if (a10 == null) {
            return "";
        }
        try {
            str = URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            td.a.c("getCaptchaLoginUrl UnsupportedEncodingException");
        }
        return "https://account-captcha.tplinkcloud.com/#/?cloudUserName=" + str + "&termID=" + a10.v() + "&platform=" + a10.r() + "&locale=" + a10.o() + "&appType=" + a10.d() + "&appVer=" + a10.f() + "&interfaceStyle=" + ok.a.d(i10) + "&isHighContrastMode=" + AccessibilityManager.f58274a.l();
    }

    public LiveData<TCAccountBean> j() {
        return this.f67471c.L();
    }

    public LoginErrResult k() {
        return this.f67475g;
    }

    public LiveData<Integer> l() {
        return this.f67473e;
    }

    public LiveData<Boolean> m() {
        return this.f67471c.j5();
    }

    public void o() {
        this.f67473e.n(0);
        com.tplink.tpm5.base.lifecycle.e.o(this.f67470b.j3(), false);
    }

    public boolean p() {
        return this.f67470b.f3();
    }

    public boolean q() {
        RegionCode region = RegionCode.getRegion(getApplication());
        return RegionCode.SG.getRegionCode().equals(region == null ? Locale.getDefault().getCountry() : region.getRegionCode());
    }

    public void u(String str, String str2, boolean z10) {
        this.f67470b.K3(getApplication(), new TCAccountBean(str, str2), (ba.a) null, z10).N0(io.reactivex.schedulers.b.d()).R(new k(this)).M(new l(this)).u0(new m(this, str, str2)).O(new n(this)).J0();
    }

    public void v(String str) {
        this.f67471c.s(str, m.a(Locale.getDefault())).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void w(TCAccountBean tCAccountBean) {
        this.f67474f.n(tCAccountBean);
    }

    public void x() {
        this.f67471c.t5();
    }

    public void y(@NonNull RegionCode regionCode) {
        this.f67471c.G(regionCode.getRegionCode()).N0(io.reactivex.schedulers.b.d()).J0();
    }
}
