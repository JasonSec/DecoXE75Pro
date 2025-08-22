package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsModeParams;
import com.tplink.tpm5.component.quicksetup.repository.c;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class l extends a {

    /* renamed from: j  reason: collision with root package name */
    public static final int f78622j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static final int f78623k = 1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f78624l = 2;

    /* renamed from: m  reason: collision with root package name */
    public static final int f78625m = 3;

    /* renamed from: g  reason: collision with root package name */
    private c f78626g;

    /* renamed from: h  reason: collision with root package name */
    private q f78627h;

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent<k<InternetBean>> f78628i = new SingleLiveEvent<>();

    public l(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    private CpeInternetInfoBean f() {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setDataRoaming(Boolean.TRUE);
        return cpeInternetInfoBean;
    }

    private QsModeParams k(EnumOperationMode enumOperationMode) {
        if (enumOperationMode == null || enumOperationMode == EnumOperationMode.MODE_ROUTER) {
            return null;
        }
        return new QsModeParams(enumOperationMode);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(InternetBean internetBean) throws Exception {
        this.f78628i.n(k.m(internetBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f78628i.n(k.a(null, (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(EnumOperationMode enumOperationMode, Long l10) throws Exception {
        g(enumOperationMode);
    }

    public void g(EnumOperationMode enumOperationMode) {
        c cVar = this.f78626g;
        if (cVar == null) {
            this.f78628i.n(k.a(null, (Throwable) null));
        } else {
            cVar.o(k(enumOperationMode)).doOnNext(new i(this)).doOnError(new j(this)).subscribe();
        }
    }

    public LiveData<k<InternetBean>> h() {
        return this.f78628i;
    }

    public int i(InternetBean internetBean, boolean z10) {
        if (internetBean == null || !InternetBean.LinkStatus.PLUGGED.equals(internetBean.getLinkStatus())) {
            return 3;
        }
        if (z10) {
            if (internetBean.getCpeWan() == null) {
                return 1;
            }
            return "online".equals(internetBean.getCpeWan().getInetStatus()) ? 0 : 2;
        } else if (internetBean.getIpv4() == null) {
            return 1;
        } else {
            return (!n() || internetBean.getIpv6() == null || !internetBean.getIpv6().getEnableIpv6().booleanValue()) ? "online".equals(internetBean.getIpv4().getInetStatus()) ? 0 : 2 : (!"online".equals(internetBean.getIpv4().getInetStatus()) || !"online".equals(internetBean.getIpv6().getInetStatus())) ? 2 : 0;
        }
    }

    public void j(EnumOperationMode enumOperationMode, long j10) {
        z.timer(j10, TimeUnit.SECONDS).doOnNext(new k(this, enumOperationMode)).subscribe();
    }

    public String l() {
        return ExtensionsKt.u(this.f60392b, getApplication());
    }

    public void m(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (cVar != null) {
            this.f78626g = (c) t.a(cVar, c.class);
            this.f78627h = (q) t.a(cVar, q.class);
        }
    }

    public boolean n() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return (meshOnboardingCriteria == null || meshOnboardingCriteria.getMeshInfoBean() == null || !this.f78671f.getMeshInfoBean().isQuickSetupIPv6Support()) ? false : true;
    }

    public boolean o(InternetCpeBean internetCpeBean) {
        return (internetCpeBean == null || internetCpeBean.getDataRoaming() == null || internetCpeBean.getDataRoaming().booleanValue() || internetCpeBean.getRoamingStatus() == null || !internetCpeBean.getRoamingStatus().booleanValue()) ? false : true;
    }

    public void s() {
        this.f78627h.R0(f()).J0();
    }
}
