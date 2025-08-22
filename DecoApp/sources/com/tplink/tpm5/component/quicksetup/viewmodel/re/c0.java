package com.tplink.tpm5.component.quicksetup.viewmodel.re;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.QsReAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.cpe.viewmodel.f;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.BackhaulBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsDiscoveredDeviceListParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsSlaverTryParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DiscoveredDeviceListResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsLocationResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.c;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class c0 extends a {

    /* renamed from: g  reason: collision with root package name */
    private final MeshWirelessRepository f78941g = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: h  reason: collision with root package name */
    private c f78942h;

    /* renamed from: i  reason: collision with root package name */
    private final c f78943i = ((c) t.a(this.f60585c, c.class));

    /* renamed from: j  reason: collision with root package name */
    private int f78944j = 60;

    /* renamed from: k  reason: collision with root package name */
    private QsMasterResult f78945k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f78946l = false;

    /* renamed from: m  reason: collision with root package name */
    private long f78947m = 0;

    /* renamed from: n  reason: collision with root package name */
    private boolean f78948n;

    /* renamed from: o  reason: collision with root package name */
    private final io.reactivex.disposables.a f78949o = new io.reactivex.disposables.a();

    /* renamed from: p  reason: collision with root package name */
    private boolean f78950p = false;

    /* renamed from: q  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f78951q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f78952r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f78953s = new SingleLiveEvent2<>();

    /* renamed from: t  reason: collision with root package name */
    private final SingleLiveEvent2<k<Boolean>> f78954t = new SingleLiveEvent2<>();

    /* renamed from: u  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f78955u = new SingleLiveEvent2<>();

    /* renamed from: v  reason: collision with root package name */
    private final SingleLiveEvent2<k<QsLocationResult>> f78956v = new SingleLiveEvent2<>();

    /* renamed from: w  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f78957w = new SingleLiveEvent2<>();

    /* renamed from: x  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f78958x = new SingleLiveEvent2<>();

    /* renamed from: y  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f78959y = new SingleLiveEvent2<>();

    public c0(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        OnboardingDeviceModel onboardingDeviceModel = this.f78670e;
        if (onboardingDeviceModel != null) {
            this.f78948n = onboardingDeviceModel.isREOnlyWifiOnBoarding();
        }
        R();
    }

    private String A() {
        QsMasterResult qsMasterResult = this.f78945k;
        return qsMasterResult != null ? qsMasterResult.getGroupId() : this.f60585c.x();
    }

    private String B() {
        QsMasterResult qsMasterResult = this.f78945k;
        return qsMasterResult != null ? qsMasterResult.getGroupKey() : this.f60585c.B0();
    }

    private void C() {
        c cVar = this.f78942h;
        if (cVar == null) {
            this.f78956v.n(k.a(null, (Throwable) null));
        } else {
            cVar.p().doOnNext(new v(this)).doOnError(new w(this)).subscribe();
        }
    }

    private QsSlaverTryParams G() {
        String A = A();
        String B = B();
        BackhaulBean v10 = v();
        QsSlaverTryParams qsSlaverTryParams = new QsSlaverTryParams();
        qsSlaverTryParams.setGroupId(A);
        qsSlaverTryParams.setGroupKey(B);
        qsSlaverTryParams.setBackhaul(v10);
        return qsSlaverTryParams;
    }

    private void M(DiscoveredDeviceListResult.DiscoveredDeviceBean discoveredDeviceBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        discoveredDeviceAliasBean.setDeviceId(discoveredDeviceBean.getDeviceId());
        discoveredDeviceAliasBean.setMac(discoveredDeviceBean.getMac());
        discoveredDeviceAliasBean.setSignalLevel(discoveredDeviceBean.getSignalLevel());
        discoveredDeviceAliasBean.setDeviceModel(discoveredDeviceBean.getDeviceModel());
        discoveredDeviceAliasBean.setAvsSupport(discoveredDeviceBean.isAvsSupport());
        if (!(discoveredDeviceBean.getExtraInfo() == null || discoveredDeviceBean.getExtraInfo().getNicknameCategory() == null)) {
            discoveredDeviceAliasBean.setNicknameCategory(discoveredDeviceBean.getExtraInfo().getNicknameCategory().intValue());
        }
        discoveredDeviceAliasBean.setDeviceColor(discoveredDeviceBean.getExtraInfo() == null ? null : discoveredDeviceBean.getExtraInfo().getDeviceColor());
    }

    private void N(List<DiscoveredDeviceListResult.DiscoveredDeviceBean> list) {
        ArrayList<DiscoveredDeviceListResult.DiscoveredDeviceBean> arrayList = new ArrayList<>(list);
        this.f78951q.clear();
        this.f78950p = false;
        for (DiscoveredDeviceListResult.DiscoveredDeviceBean discoveredDeviceBean : arrayList) {
            DiscoveredDeviceAliasBean discoveredDeviceAliasBean = new DiscoveredDeviceAliasBean();
            M(discoveredDeviceBean, discoveredDeviceAliasBean);
            if (this.f78946l && !discoveredDeviceBean.isIptvPortEnable()) {
                this.f78950p = true;
            }
            this.f78951q.add(discoveredDeviceAliasBean);
        }
        v0();
    }

    private void O(List<DiscoveredDeviceListResult.DiscoveredDeviceBean> list) {
        if (!list.isEmpty()) {
            ArrayList<DiscoveredDeviceListResult.DiscoveredDeviceBean> arrayList = new ArrayList<>(list);
            this.f78952r.clear();
            for (DiscoveredDeviceListResult.DiscoveredDeviceBean M : arrayList) {
                DiscoveredDeviceAliasBean discoveredDeviceAliasBean = new DiscoveredDeviceAliasBean();
                M(M, discoveredDeviceAliasBean);
                this.f78952r.add(discoveredDeviceAliasBean);
            }
        }
    }

    private void R() {
        VlanBean B;
        List<IPTVPortBean.Port> ports;
        if (this.f60585c.R4() && (B = ((com.tplink.tpm5.component.more.vlan.repository.k) t.a(this.f60585c, com.tplink.tpm5.component.more.vlan.repository.k.class)).B()) != null && B.getIptvEnable() != null && Boolean.TRUE.equals(B.getIptvEnable()) && B.getIptvPort() != null && (ports = B.getIptvPort().getPorts()) != null) {
            for (IPTVPortBean.Port deviceId : ports) {
                if (!this.f60585c.B().equals(deviceId.getDeviceId())) {
                    this.f78946l = true;
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 X(Long l10) throws Exception {
        return y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        if (!"finish status".equals(th2.getMessage())) {
            this.f78953s.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(b bVar) throws Exception {
        this.f78943i.y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 a0(DiscoveredDeviceListResult discoveredDeviceListResult) throws Exception {
        if (discoveredDeviceListResult == null) {
            return new f();
        }
        this.f78944j = discoveredDeviceListResult.getMaxDiscoverTime();
        if (discoveredDeviceListResult.getDeviceList() == null || discoveredDeviceListResult.getDeviceList().isEmpty()) {
            return (System.currentTimeMillis() - this.f78947m) / 1000 <= ((long) this.f78944j) ? z.just(discoveredDeviceListResult) : z.error((Throwable) new Exception("Time out"));
        }
        this.f78947m = 0;
        O(discoveredDeviceListResult.getTssDeviceList());
        N(discoveredDeviceListResult.getDeviceList());
        this.f78953s.n(Boolean.TRUE);
        return z.error((Throwable) new Exception("finish status"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(QsLocationResult qsLocationResult) throws Exception {
        this.f78956v.n(k.m(qsLocationResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        this.f78956v.n(k.a(null, (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(Long l10) throws Exception {
        C();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int g0(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean2) {
        String displayDeviceModel = OnboardingDeviceModel.getDisplayDeviceModel(discoveredDeviceAliasBean.getDeviceModel());
        String displayDeviceModel2 = OnboardingDeviceModel.getDisplayDeviceModel(discoveredDeviceAliasBean2.getDeviceModel());
        return displayDeviceModel.equals(displayDeviceModel2) ? discoveredDeviceAliasBean.getMac().compareToIgnoreCase(discoveredDeviceAliasBean2.getMac()) : displayDeviceModel.compareToIgnoreCase(displayDeviceModel2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(List list, List list2) throws Exception {
        p.t().C0(this.f60585c.r(), this.f60585c.m(), this.f60585c.l(), list, list2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Throwable th2) throws Exception {
        this.f78954t.n(k.a(null, (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f78954t.n(k.m(Boolean.TRUE));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(Long l10) throws Exception {
        r0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List l0() throws Exception {
        return this.f78951q;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice deviceModel : this.f60585c.i()) {
            arrayList.add(deviceModel.getDeviceModel());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((DiscoveredDeviceAliasBean) it2.next()).getDeviceModel());
        }
        sk.c.k().v(a.b.f59313s0, a.C0470a.X4, new QsReAnalysisBean((List<String>) arrayList, (List<String>) arrayList2).toString());
    }

    private QsDiscoveredDeviceListParams u() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (!(meshOnboardingCriteria == null || !meshOnboardingCriteria.isTssSetup() || this.f78671f.getDeviceTssResult() == null)) {
            ArrayList arrayList = new ArrayList();
            for (DeviceTssBean deviceMac : this.f78671f.getDeviceTssResult()) {
                arrayList.add(deviceMac.getDeviceMac());
            }
            if (!arrayList.isEmpty()) {
                return new QsDiscoveredDeviceListParams(arrayList);
            }
        }
        return null;
    }

    private BackhaulBean v() {
        QsMasterResult qsMasterResult = this.f78945k;
        return qsMasterResult != null ? qsMasterResult.getBackhaul() : this.f78941g.g0();
    }

    private void v0() {
        z.fromCallable(new r(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new s(this));
    }

    public LiveData<k<QsLocationResult>> D() {
        return this.f78956v;
    }

    public int E() {
        return this.f78944j;
    }

    public LiveData<Void> F() {
        return this.f78955u;
    }

    public LiveData<Void> H() {
        return this.f78958x;
    }

    public LiveData<k<Boolean>> I() {
        return this.f78954t;
    }

    public List<DiscoveredDeviceAliasBean> J() {
        return this.f78952r;
    }

    public LiveData<Void> K() {
        return this.f78959y;
    }

    public void L() {
        this.f78957w.n(null);
    }

    public void P() {
        this.f78959y.n(null);
    }

    public void Q(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (cVar != null) {
            this.f78942h = (c) t.a(cVar, c.class);
        }
    }

    public void S(QsMasterResult qsMasterResult) {
        this.f78945k = qsMasterResult;
    }

    public boolean T() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return meshOnboardingCriteria != null && meshOnboardingCriteria.isFastSwitchSetup();
    }

    public boolean U() {
        return this.f78950p;
    }

    public boolean V() {
        return this.f78946l;
    }

    public boolean W() {
        return this.f78948n;
    }

    public void n0() {
        this.f78949o.b(z.timer(CoroutineLiveDataKt.f11872a, TimeUnit.MILLISECONDS).observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new x(this)).subscribe());
    }

    public List<DiscoveredDeviceAliasBean> o0(List<DeviceTssBean> list) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (DiscoveredDeviceAliasBean next : this.f78951q) {
            hashMap.put(next.getMac(), next);
        }
        for (DiscoveredDeviceAliasBean next2 : this.f78952r) {
            hashMap.put(next2.getMac(), next2);
        }
        for (DeviceTssBean next3 : list) {
            DiscoveredDeviceAliasBean discoveredDeviceAliasBean = (DiscoveredDeviceAliasBean) hashMap.get(next3.getDeviceMac());
            if (discoveredDeviceAliasBean != null && !TextUtils.isEmpty(next3.getNickname())) {
                QsNickNameBean qsNickNameBean = new QsNickNameBean();
                qsNickNameBean.setNickname(next3.getNickname());
                qsNickNameBean.setCustomNickname(next3.getCustomNickname());
                discoveredDeviceAliasBean.setNickname(qsNickNameBean);
                arrayList.add(discoveredDeviceAliasBean);
            }
        }
        Collections.sort(arrayList, new p());
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f78949o.e();
    }

    public void p0() {
        this.f78958x.n(null);
    }

    public void q0(List<DeviceTssBean> list) {
        z.fromCallable(new a0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new b0(this, list));
    }

    public void r0() {
        c cVar = this.f78942h;
        if (cVar == null) {
            this.f78954t.n(k.a(null, (Throwable) null));
        } else {
            cVar.J(G()).M(new n(this)).O(new o(this)).J0();
        }
    }

    public void s(long j10) {
        this.f78947m = System.currentTimeMillis();
        this.f78949o.b(z.timer(j10, TimeUnit.SECONDS).flatMap(new y(this)).doOnError(new z(this)).subscribe());
    }

    public void s0() {
        this.f78955u.n(null);
        t0();
    }

    public void t() {
        if (!this.f78951q.isEmpty()) {
            Iterator<DiscoveredDeviceAliasBean> it2 = this.f78951q.iterator();
            while (it2.hasNext()) {
                if (it2.next().getNickname() == null) {
                    it2.remove();
                }
            }
        }
        if (!this.f78952r.isEmpty()) {
            Iterator<DiscoveredDeviceAliasBean> it3 = this.f78952r.iterator();
            while (it3.hasNext()) {
                if (it3.next().getNickname() == null) {
                    it3.remove();
                }
            }
        }
    }

    public void t0() {
        u0(2000);
    }

    public void u0(long j10) {
        this.f78949o.b(z.timer(j10, TimeUnit.MILLISECONDS).observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new m(this)).subscribe());
    }

    public LiveData<Void> w() {
        return this.f78957w;
    }

    public List<DiscoveredDeviceAliasBean> x() {
        return this.f78951q;
    }

    public z<DiscoveredDeviceListResult> y() {
        return this.f78943i.h(u()).doOnSubscribe(new l(this)).flatMap(new t(this)).repeatWhen(new u());
    }

    public LiveData<Boolean> z() {
        return this.f78953s;
    }
}
