package com.tplink.tpm5.component.quicksetup.viewmodel.easymesh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssResponse;
import com.tplink.apps.data.tss.utils.TlvUtils;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyResult;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.TssNicknameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDateTimeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsMasterParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsModeParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.l0;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

public class a0 extends a {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78770t = "0";

    /* renamed from: u  reason: collision with root package name */
    private static final int f78771u = 60;

    /* renamed from: v  reason: collision with root package name */
    private static final long f78772v = 10;

    /* renamed from: w  reason: collision with root package name */
    private static final long f78773w = 300000;

    /* renamed from: x  reason: collision with root package name */
    private static final long f78774x = 30;

    /* renamed from: y  reason: collision with root package name */
    private static final long f78775y = 1000;

    /* renamed from: z  reason: collision with root package name */
    private static final int f78776z = 60000;

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, DiscoveredDeviceAliasBean> f78777g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private final Set<String> f78778h = new HashSet();

    /* renamed from: i  reason: collision with root package name */
    private List<TssDeviceBean> f78779i;

    /* renamed from: j  reason: collision with root package name */
    private TDPMeshDevice f78780j;

    /* renamed from: k  reason: collision with root package name */
    private String f78781k;

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, Set<String>> f78782l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, TssNetworkBean> f78783m = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    private final Map<String, TssDeviceBean> f78784n = new HashMap();

    /* renamed from: o  reason: collision with root package name */
    private final TssAccountRepository f78785o = ((TssAccountRepository) f.a(this.f60392b, TssAccountRepository.class));

    /* renamed from: p  reason: collision with root package name */
    private final io.reactivex.disposables.a f78786p = new io.reactivex.disposables.a();

    /* renamed from: q  reason: collision with root package name */
    private final TDPNetworkService f78787q = TDPNetworkService.f44820a;

    /* renamed from: r  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f78788r = new SingleLiveEvent<>();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f78789s = new SingleLiveEvent<>();

    public a0(@NonNull Application application, m0 m0Var, c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    private void C(@NonNull List<TssNetworkBean> list, TssDeviceBean tssDeviceBean) {
        for (TssNetworkBean next : list) {
            TssNetworkBean tssNetworkBean = this.f78783m.get(next.getDeviceMac());
            if (tssNetworkBean == null) {
                this.f78783m.put(next.getDeviceMac(), next);
            } else {
                next = tssNetworkBean;
            }
            Set set = this.f78782l.get(next.getDeviceMac());
            if (set == null) {
                set = new HashSet();
            }
            set.add(tssDeviceBean.getDeviceMac());
            this.f78784n.put(tssDeviceBean.getDeviceMac(), tssDeviceBean);
            this.f78782l.put(next.getDeviceMac(), set);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean D(Set set, TDPMeshDevice tDPMeshDevice) throws Exception {
        if (!tDPMeshDevice.isMaster() || !set.contains(tDPMeshDevice.getMac().replace(":", "-").toUpperCase())) {
            return false;
        }
        this.f78780j = tDPMeshDevice;
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 E(TDPMeshDevice tDPMeshDevice) throws Exception {
        c cVar = new c(AppCloudNetworkService.k(), new GenericNetwork(new GenericDevice(this.f78780j), (com.tplink.apps.network.manager.model.f) null));
        return ((MeshNetworkManager) f.c(this.f60392b).a(MeshNetworkManager.class)).I3(cVar).o(z.just(cVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 F(com.tplink.tpm5.component.quicksetup.repository.c cVar, QsNegotiationResult qsNegotiationResult) throws Exception {
        boolean z10 = qsNegotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP) > 2;
        QsMasterParams qsMasterParams = new QsMasterParams();
        qsMasterParams.setDateTime(r());
        qsMasterParams.setCloudAccount(q(z10));
        return cVar.C(qsMasterParams, 30);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(QsMasterResult qsMasterResult) throws Exception {
        this.f78789s.n(Boolean.TRUE);
        this.f78786p.e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 H(c cVar) throws Exception {
        com.tplink.tpm5.component.quicksetup.repository.c cVar2 = (com.tplink.tpm5.component.quicksetup.repository.c) t.a(cVar, com.tplink.tpm5.component.quicksetup.repository.c.class);
        return cVar2.r((QsModeParams) null).flatMap(new z(this, cVar2)).doOnNext(new q(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 I(long j10, z zVar) throws Exception {
        if (System.currentTimeMillis() - j10 <= f78773w) {
            return zVar.delay((long) f78772v, TimeUnit.SECONDS);
        }
        throw new AppException();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f78789s.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean K(CloudResult cloudResult) throws Exception {
        z(cloudResult);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f78788r.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    @NonNull
    public List<DeviceTSSV2ProvisioneeNotifyParams> o() {
        ArrayList arrayList = new ArrayList();
        TssNetworkBean tssNetworkBean = this.f78783m.get(this.f78781k);
        if (tssNetworkBean != null) {
            for (DiscoveredDeviceAliasBean next : this.f78777g.values()) {
                TssDeviceBean tssDeviceBean = this.f78784n.get(next.getMac().replace("-", ""));
                if (tssDeviceBean != null && !this.f78778h.contains(tssDeviceBean.getDeviceId())) {
                    DeviceTSSV2ProvisioneeNotifyParams deviceTSSV2ProvisioneeNotifyParams = new DeviceTSSV2ProvisioneeNotifyParams();
                    deviceTSSV2ProvisioneeNotifyParams.setSystemMode("RE");
                    deviceTSSV2ProvisioneeNotifyParams.setOwner("True");
                    deviceTSSV2ProvisioneeNotifyParams.setDeviceId(tssDeviceBean.getDeviceId());
                    deviceTSSV2ProvisioneeNotifyParams.setProvisionerDeviceId(tssNetworkBean.getDeviceId());
                    TssResponse tssResponse = new TssResponse();
                    tssResponse.setTimezone(d.f());
                    if (next.getNickname() != null) {
                        tssResponse.setLocation(new TssNicknameBean(next.getNickname()).toString());
                    }
                    deviceTSSV2ProvisioneeNotifyParams.setAttributes(TlvUtils.f29430a.a(tssResponse));
                    arrayList.add(deviceTSSV2ProvisioneeNotifyParams);
                }
            }
        }
        return arrayList;
    }

    @NonNull
    private QsCloudAccountBean q(boolean z10) {
        return d.a(this.f60392b.d(), z10);
    }

    @NonNull
    private QsDateTimeBean r() {
        TimeZone timeZone = TimeZone.getDefault();
        return new QsDateTimeBean(System.currentTimeMillis() / 1000, timeZone.getRawOffset() / f78776z, timeZone.getID());
    }

    private void z(@NonNull CloudResult<DeviceTSSV2NotifyListResult> cloudResult) {
        if (!(cloudResult.getErrorCode() != 0 || cloudResult.getResult() == null || cloudResult.getResult().getDeviceList() == null)) {
            for (DeviceTSSV2NotifyResult next : cloudResult.getResult().getDeviceList()) {
                if ("0".equals(next.getErrorCode())) {
                    this.f78778h.add(next.getDeviceId());
                }
            }
        }
        this.f78788r.n(Boolean.valueOf(!this.f78778h.isEmpty()));
    }

    public void A(String str) {
        Set<String> set = this.f78782l.get(str);
        if (set != null && !set.isEmpty()) {
            this.f78781k = str;
            ArrayList arrayList = new ArrayList();
            for (String str2 : set) {
                TssDeviceBean tssDeviceBean = this.f78784n.get(str2);
                if (tssDeviceBean != null) {
                    arrayList.add(tssDeviceBean);
                }
            }
            this.f78779i = arrayList;
        }
    }

    public void B(@NonNull List<TssDeviceBean> list) {
        this.f78784n.clear();
        this.f78783m.clear();
        this.f78782l.clear();
        for (TssDeviceBean next : list) {
            List<TssNetworkBean> M2 = this.f78785o.M2(next.getDeviceMac(), "RE", true);
            if (!M2.isEmpty()) {
                C(M2, next);
            }
        }
    }

    public void M() {
        z fromCallable = z.fromCallable(new v(this));
        TssAccountRepository tssAccountRepository = this.f78785o;
        Objects.requireNonNull(tssAccountRepository);
        fromCallable.flatMap(new w(tssAccountRepository)).map(new x(this)).doOnError(new y(this)).subscribeOn(b.d()).subscribe();
    }

    public void N() {
        if (this.f78778h.isEmpty()) {
            M();
        } else {
            n();
        }
    }

    public void m(@NonNull List<DiscoveredDeviceAliasBean> list) {
        this.f78777g.clear();
        for (DiscoveredDeviceAliasBean next : list) {
            this.f78777g.put(next.getDeviceId(), next);
        }
    }

    public void n() {
        HashSet hashSet = new HashSet();
        for (DiscoveredDeviceAliasBean mac : this.f78777g.values()) {
            hashSet.add(mac.getMac());
        }
        this.f78786p.e();
        this.f78787q.N1();
        long currentTimeMillis = System.currentTimeMillis();
        io.reactivex.disposables.a aVar = this.f78786p;
        z<R> doOnError = this.f78787q.p1(getApplication(), v(), 60).filter(new p(this, hashSet)).flatMap(new r(this)).flatMap(new s(this)).repeatWhen(new t(currentTimeMillis)).doOnError(new u(this));
        TDPNetworkService tDPNetworkService = this.f78787q;
        Objects.requireNonNull(tDPNetworkService);
        aVar.b(doOnError.doFinally(new l0(tDPNetworkService)).subscribeOn(b.d()).subscribe());
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f78786p.e();
        this.f78787q.N1();
    }

    public LiveData<Boolean> p() {
        return this.f78788r;
    }

    public LiveData<Boolean> s() {
        return this.f78789s;
    }

    public String t() {
        TssNetworkBean tssNetworkBean = this.f78783m.get(this.f78781k);
        return tssNetworkBean == null ? "" : tssNetworkBean.getBrandType();
    }

    public List<TssNetworkBean> u() {
        return new ArrayList(this.f78783m.values());
    }

    public String v() {
        TssNetworkBean tssNetworkBean = this.f78783m.get(this.f78781k);
        return tssNetworkBean == null ? "" : tssNetworkBean.getSsid();
    }

    public QsMasterResult w() {
        QsMasterResult qsMasterResult = new QsMasterResult();
        qsMasterResult.setGroupId(this.f78780j.getGroupId());
        qsMasterResult.setMasterDeviceId(this.f78780j.getDeviceId());
        qsMasterResult.setDeviceModel(this.f78780j.getDeviceModel());
        qsMasterResult.setDeviceColor(this.f78780j.getDeviceColor());
        return qsMasterResult;
    }

    public List<TssDeviceBean> x() {
        List<TssDeviceBean> list = this.f78779i;
        return list == null ? new ArrayList() : list;
    }

    public List<DiscoveredDeviceAliasBean> y() {
        return new ArrayList(this.f78777g.values());
    }
}
