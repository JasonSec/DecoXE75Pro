package com.tplink.tpm5.component.quicksetup.viewmodel.easymesh;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDateTimeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshAgentBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsEasyMeshAgentParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsEasyMeshControllerResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.c;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.TimeZone;

public class o extends a {

    /* renamed from: r  reason: collision with root package name */
    private static final int f78826r = 60;

    /* renamed from: g  reason: collision with root package name */
    private final io.reactivex.disposables.a f78827g = new io.reactivex.disposables.a();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f78828h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f78829i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<QsEasyMeshAgentBean> f78830j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<QsMasterResult> f78831k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f78832l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final AutoUpdateBean f78833m = new AutoUpdateBean();

    /* renamed from: n  reason: collision with root package name */
    private c f78834n;

    /* renamed from: o  reason: collision with root package name */
    private s1 f78835o;

    /* renamed from: p  reason: collision with root package name */
    private volatile long f78836p = 0;

    /* renamed from: q  reason: collision with root package name */
    private String f78837q;

    public o(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        D(this.f60585c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f78831k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(QsMasterResult qsMasterResult) throws Exception {
        V(qsMasterResult);
        this.f78831k.n(qsMasterResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 G(QsEasyMeshAgentBean qsEasyMeshAgentBean) throws Exception {
        Exception exc;
        if (qsEasyMeshAgentBean == null) {
            return z.empty();
        }
        if (!"waiting".equals(qsEasyMeshAgentBean.getAccessState())) {
            this.f78830j.n(qsEasyMeshAgentBean);
            exc = new Exception("Easy Mesh Finish");
        } else if ((System.currentTimeMillis() - this.f78836p) / 1000 <= ((long) qsEasyMeshAgentBean.getMaxWaitingTime())) {
            return z.just(qsEasyMeshAgentBean);
        } else {
            exc = new Exception("Easy Mesh Timeout");
        }
        return z.error((Throwable) exc);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        if (!"Easy Mesh Finish".equals(th2.getMessage())) {
            this.f78830j.n(null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(QsEasyMeshControllerResult qsEasyMeshControllerResult) throws Exception {
        this.f78828h.n(Boolean.valueOf(qsEasyMeshControllerResult.isConnected()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f78828h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(b bVar) throws Exception {
        this.f78832l.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N() throws Exception {
        this.f78832l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        this.f78832l.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g P(QsEasyMeshControllerResult qsEasyMeshControllerResult) throws Exception {
        return Boolean.TRUE.equals(Boolean.valueOf(qsEasyMeshControllerResult.isConnected())) ? this.f78834n.E() : this.f78834n.F();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f78829i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f78829i.n(Boolean.FALSE);
    }

    private void V(QsMasterResult qsMasterResult) {
        MeshInfoBean meshInfoBean;
        if (qsMasterResult != null) {
            MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
            if (meshOnboardingCriteria != null) {
                meshInfoBean = meshOnboardingCriteria.getMeshInfoBean();
                qsMasterResult.setDeviceModel(this.f78671f.getRealDeviceModel());
            } else {
                meshInfoBean = null;
            }
            if (meshInfoBean != null) {
                qsMasterResult.setOnBoardingVersion(meshInfoBean.getOnBoardingVersion());
                qsMasterResult.setSupportREModelVersion(meshInfoBean.getSupportREModelVersion());
                if (meshInfoBean.getExtraInfoBean() != null) {
                    qsMasterResult.setTopologyLimit(meshInfoBean.getExtraInfoBean().getTopologyLimit() != null && meshInfoBean.getExtraInfoBean().getTopologyLimit().booleanValue());
                    qsMasterResult.setDeviceColor(meshInfoBean.getExtraInfoBean().getDeviceColor());
                }
            }
            QsEasyMeshAgentBean f10 = this.f78830j.f();
            QsWirelessBean qsWirelessBean = new QsWirelessBean("", "");
            if (f10 != null) {
                if (f10.getBand24() != null && !TextUtils.isEmpty(f10.getBand24().getSsid())) {
                    qsWirelessBean.setSsid(f10.getBand24().getSsid());
                    qsWirelessBean.setPassword(f10.getBand24().getPassword());
                }
                if (f10.getBand5() != null && !TextUtils.isEmpty(f10.getBand5().getSsid())) {
                    qsWirelessBean.setSsid(f10.getBand5().getSsid());
                    qsWirelessBean.setPassword(f10.getBand5().getPassword());
                }
            }
            qsMasterResult.setWireless(qsWirelessBean);
        }
    }

    private QsCloudAccountBean s(boolean z10) {
        return d.a(this.f60392b.d(), z10);
    }

    private QsDateTimeBean t() {
        TimeZone timeZone = TimeZone.getDefault();
        return new QsDateTimeBean(System.currentTimeMillis() / 1000, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
    }

    public LiveData<QsEasyMeshAgentBean> A() {
        return this.f78830j;
    }

    public LiveData<Boolean> B() {
        return this.f78829i;
    }

    public GenericDevice C() {
        return this.f60585c.j();
    }

    public void D(com.tplink.libtpnetwork.mesh.context.c cVar) {
        Class cls = s1.class;
        Class cls2 = c.class;
        if (cVar != null) {
            this.f78834n = (c) t.a(cVar, cls2);
        } else {
            this.f78834n = (c) t.a(this.f60585c, cls2);
            cVar = this.f60585c;
        }
        this.f78835o = (s1) t.a(cVar, cls);
    }

    public void S() {
        this.f78835o.c1().R(new f(this)).M(new g(this)).O(new h(this)).J0();
    }

    public void T(String str) {
        this.f78837q = str;
    }

    public void U() {
        this.f78834n.j().flatMapCompletable(new n(this)).N0(io.reactivex.schedulers.b.d()).L0(new b(this), new c(this));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.f78827g.e();
        super.onCleared();
    }

    public void q(MeshInfoBean meshInfoBean, QsNickNameBean qsNickNameBean) {
        this.f78834n.g(new QsEasyMeshAgentParams(qsNickNameBean, t(), this.f78833m.getEnableAutoUpdate() == null ? null : this.f78833m, s(meshInfoBean.getOnBoardingVersion() > 2)), 60).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new d(this), new e(this));
    }

    public AutoUpdateBean r() {
        return this.f78833m;
    }

    public String u() {
        return this.f78837q;
    }

    public LiveData<QsMasterResult> v() {
        return this.f78831k;
    }

    public LiveData<Boolean> w() {
        return this.f78832l;
    }

    public void x() {
        this.f78827g.e();
        this.f78836p = System.currentTimeMillis();
        this.f78827g.b(this.f78834n.i().flatMap(new k(this)).repeatWhen(new l()).doOnError(new m(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public LiveData<Boolean> y() {
        return this.f78828h;
    }

    public void z() {
        this.f78834n.j().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new i(this), new j(this));
    }
}
