package com.tplink.tpm5.component.quicksetup.viewmodel.re;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuProviderRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceNickParams;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.tpm5.component.more.avs.bean.AvsDeviceReItem;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductDeviceListParams;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductInfoResult;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.bean.VoiceSupportFirmwareInfo;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsSlaverParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DeviceAliasBatchResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsSlaverResult;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class k extends a {
    private final SingleLiveEvent2<Boolean> A = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<Boolean> B = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<Boolean> C = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<Boolean> D = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final TCDeviceRepository f78976g = ((TCDeviceRepository) c.a(this.f60392b, TCDeviceRepository.class));

    /* renamed from: h  reason: collision with root package name */
    private final NbuProviderRepository f78977h = ((NbuProviderRepository) c.a(this.f60392b, NbuProviderRepository.class));

    /* renamed from: i  reason: collision with root package name */
    private final MeshWirelessRepository f78978i = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: j  reason: collision with root package name */
    private com.tplink.tpm5.component.quicksetup.repository.c f78979j;

    /* renamed from: k  reason: collision with root package name */
    private final com.tplink.tpm5.component.quicksetup.repository.c f78980k = ((com.tplink.tpm5.component.quicksetup.repository.c) t.a(this.f60585c, com.tplink.tpm5.component.quicksetup.repository.c.class));

    /* renamed from: l  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.avs.repository.c f78981l = ((com.tplink.tpm5.component.more.avs.repository.c) t.a(this.f60585c, com.tplink.tpm5.component.more.avs.repository.c.class));

    /* renamed from: m  reason: collision with root package name */
    private final c0 f78982m = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: n  reason: collision with root package name */
    private boolean f78983n;

    /* renamed from: o  reason: collision with root package name */
    private QsNickNameBean f78984o;

    /* renamed from: p  reason: collision with root package name */
    private String f78985p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f78986q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f78987r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f78988s = false;

    /* renamed from: t  reason: collision with root package name */
    private QsMasterResult f78989t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f78990u;

    /* renamed from: v  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f78991v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f78992w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f78993x = new ArrayList();

    /* renamed from: y  reason: collision with root package name */
    private final List<AvsDeviceReItem> f78994y = new ArrayList();

    /* renamed from: z  reason: collision with root package name */
    private Map<String, VoiceSupportFirmwareInfo.a> f78995z = null;

    public k(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    private void C0(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (!this.f78988s) {
            this.f78988s = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).isIndoorOutdoorSuit();
        }
    }

    private void D0(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (!this.f78987r) {
            this.f78987r = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).isOutdoor();
        }
    }

    private void E0(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (!this.f78986q) {
            this.f78986q = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).isPoE();
        }
    }

    private String F() {
        QsMasterResult qsMasterResult = this.f78989t;
        return qsMasterResult != null ? qsMasterResult.getGroupId() : this.f60585c.x();
    }

    private String G() {
        QsMasterResult qsMasterResult = this.f78989t;
        return qsMasterResult != null ? qsMasterResult.getGroupKey() : this.f60585c.B0();
    }

    private boolean T(ProductInfoResult productInfoResult) {
        boolean z10 = false;
        if (!(productInfoResult == null || productInfoResult.getProductList() == null)) {
            for (ProductInfoBean next : productInfoResult.getProductList()) {
                Iterator<AvsDeviceReItem> it2 = this.f78994y.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().getDeviceId().equals(next.getDeviceId()) && ProductInfoBean.AvsStatus.NOT_LOGIN.equals(next.getStatus())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        return z10;
    }

    private void W() {
        this.f78995z = new HashMap();
        VoiceSupportFirmwareInfo voiceSupportFirmwareInfo = (VoiceSupportFirmwareInfo) kk.a.a(getApplication(), "voice_support_models.json", VoiceSupportFirmwareInfo.class);
        if (voiceSupportFirmwareInfo != null && voiceSupportFirmwareInfo.getSupportModels() != null) {
            for (VoiceSupportFirmwareInfo.a next : voiceSupportFirmwareInfo.getSupportModels()) {
                this.f78995z.put(next.d(), next);
            }
        }
    }

    private boolean f0(EnumDeviceNicknameType enumDeviceNicknameType) {
        if (EnumDeviceNicknameType.GARDEN == enumDeviceNicknameType || EnumDeviceNicknameType.BACK_YARD == enumDeviceNicknameType || EnumDeviceNicknameType.FRONT_DOOR == enumDeviceNicknameType) {
            return true;
        }
        if (EnumDeviceNicknameType.GARAGE == enumDeviceNicknameType) {
            return !this.f60585c.W5();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(ProductInfoResult productInfoResult) throws Exception {
        this.C.n(Boolean.valueOf(T(productInfoResult)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(Throwable th2) throws Exception {
        this.C.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(b bVar) throws Exception {
        this.f78980k.y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(List list, DeviceAliasBatchResult deviceAliasBatchResult) throws Exception {
        if (deviceAliasBatchResult != null) {
            q0(deviceAliasBatchResult, list);
            return;
        }
        this.f78993x.clear();
        this.f78993x.addAll(this.f78991v);
        n(this.f78991v);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(List list, Throwable th2) throws Exception {
        this.f78992w.clear();
        this.f78992w.addAll(list);
        this.B.n(Boolean.FALSE);
    }

    private void l(QsSlaverResult qsSlaverResult) {
        if (qsSlaverResult != null) {
            m(qsSlaverResult.getSlaveDeviceId());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DeviceNickParams l0(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) throws Exception {
        DeviceNickParams deviceNickParams;
        String deviceId = discoveredDeviceAliasBean.getDeviceId();
        String nickname = discoveredDeviceAliasBean.getNickname().getNickname();
        if (nickname.equals("custom")) {
            return new DeviceNickParams(deviceId, EnumDeviceNicknameType.CUSTOM, discoveredDeviceAliasBean.getNickname().getCustomNickname());
        }
        if (this.f60585c.W5()) {
            deviceNickParams = new DeviceNickParams(deviceId, EnumDeviceNicknameType.fromString(nickname));
        } else if (!this.f60585c.c3()) {
            String customNicknameWithMagicIfNeed = EnumDeviceNicknameType.getCustomNicknameWithMagicIfNeed(nickname);
            if (!TextUtils.isEmpty(customNicknameWithMagicIfNeed)) {
                return new DeviceNickParams(deviceId, EnumDeviceNicknameType.CUSTOM, customNicknameWithMagicIfNeed);
            }
            deviceNickParams = new DeviceNickParams(deviceId, EnumDeviceNicknameType.fromString(nickname));
        } else {
            deviceNickParams = new DeviceNickParams(deviceId, EnumDeviceNicknameType.fromString(nickname));
        }
        return deviceNickParams;
    }

    private void m(String str) {
        if (str != null && !str.isEmpty()) {
            this.f78976g.A(this.f78985p, str).N0(io.reactivex.schedulers.b.d()).J0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0() throws Exception {
        this.D.n(Boolean.TRUE);
    }

    private void n(List<DiscoveredDeviceAliasBean> list) {
        HashMap hashMap = new HashMap();
        for (DiscoveredDeviceAliasBean next : list) {
            if (next != null) {
                hashMap.put(next.getDeviceId(), next.getMac());
                m(next.getDeviceId());
            }
        }
        r0(hashMap);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(QsSlaverResult qsSlaverResult) throws Exception {
        l(qsSlaverResult);
        this.A.n(Boolean.TRUE);
    }

    private void o(Map<String, String> map) {
        for (String m10 : map.keySet()) {
            m(m10);
        }
        r0(map);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(Throwable th2) throws Exception {
        this.A.n(Boolean.FALSE);
    }

    private void p(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (discoveredDeviceAliasBean.isAvsSupport()) {
            AvsDeviceReItem avsDeviceReItem = new AvsDeviceReItem();
            avsDeviceReItem.setDeviceId(discoveredDeviceAliasBean.getDeviceId());
            avsDeviceReItem.setMac(discoveredDeviceAliasBean.getMac());
            avsDeviceReItem.setNickname(discoveredDeviceAliasBean.getNickname());
            avsDeviceReItem.setDeviceModel(discoveredDeviceAliasBean.getDeviceModel());
            avsDeviceReItem.setDeviceColor(discoveredDeviceAliasBean.getDeviceColor());
            this.f78994y.add(avsDeviceReItem);
        }
    }

    private ProductDeviceListParams q(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return new ProductDeviceListParams(list);
    }

    private void t0(DeviceAliasBatchResult.DeviceAliasErrorBean deviceAliasErrorBean, List<DiscoveredDeviceAliasBean> list) {
        for (DiscoveredDeviceAliasBean next : list) {
            if (deviceAliasErrorBean.getDeviceId() != null && next != null && deviceAliasErrorBean.getDeviceId().equals(next.getDeviceId())) {
                p(next);
                E0(next);
                D0(next);
                C0(next);
                this.f78992w.remove(next);
                this.f78993x.add(next);
                return;
            }
        }
    }

    private void z0() {
        if (this.f78979j == null) {
            this.A.n(Boolean.FALSE);
            return;
        }
        this.f78979j.B(M()).doOnNext(new i(this)).doOnError(new j(this)).subscribe();
    }

    public void A() {
        ArrayList arrayList = new ArrayList();
        for (AvsDeviceReItem deviceId : this.f78994y) {
            arrayList.add(deviceId.getDeviceId());
        }
        this.f78981l.k(q(arrayList)).doOnNext(new a(this)).doOnError(new b(this)).subscribe();
    }

    public void A0(QsNickNameBean qsNickNameBean) {
        this.f78984o = Q(qsNickNameBean);
    }

    public QsCloudAccountBean B(boolean z10) {
        return d.a(this.f60392b.d(), z10);
    }

    public void B0(List<DiscoveredDeviceAliasBean> list) {
        if (list != null) {
            this.f78991v.clear();
            this.f78991v.addAll(list);
            Collections.sort(this.f78991v);
        }
    }

    public List<DiscoveredDeviceAliasBean> C() {
        return this.f78992w;
    }

    public String D() {
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f60585c;
        return (cVar == null || cVar.j() == null) ? "" : this.f60585c.j().getFirmwareVersion();
    }

    public String E() {
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f60585c;
        return (cVar == null || cVar.j() == null) ? "" : this.f60585c.j().getHardwareVersion();
    }

    public String H() {
        return this.f60585c.r();
    }

    public QsNickNameBean I() {
        return this.f78984o;
    }

    public LiveData<Boolean> J() {
        return this.D;
    }

    public List<DiscoveredDeviceAliasBean> K() {
        return this.f78991v;
    }

    public LiveData<Boolean> L() {
        return this.A;
    }

    public QsSlaverParams M() {
        return new QsSlaverParams(this.f78984o, N(), B(false), F(), G(), this.f78985p);
    }

    public QsWirelessBean N() {
        String str;
        String str2;
        QsMasterResult qsMasterResult = this.f78989t;
        if (qsMasterResult != null) {
            return qsMasterResult.getWireless();
        }
        WirelessHostBean k02 = this.f78978i.k0();
        if (k02 != null) {
            str = k02.getSsid();
            str2 = k02.getPassword();
        } else {
            str = "";
            str2 = str;
        }
        return new QsWirelessBean(str, str2);
    }

    public void O() {
        for (DiscoveredDeviceAliasBean next : this.f78991v) {
            next.setNickname(Q(next.getNickname()));
            if (next.getNickname() == null) {
                QsNickNameBean qsNickNameBean = new QsNickNameBean();
                qsNickNameBean.setNickname(EnumDeviceNicknameType.CUSTOM.getName());
                qsNickNameBean.setCustomNickname(d.c(next.getMac()));
                next.setNickname(qsNickNameBean);
            }
        }
    }

    public void P(QsNickNameBean qsNickNameBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        for (DiscoveredDeviceAliasBean next : this.f78991v) {
            if (next.getMac().equals(discoveredDeviceAliasBean.getMac()) && (next.getDeviceId() == null || next.getDeviceId().equals(discoveredDeviceAliasBean.getDeviceId()))) {
                next.setNickname(Q(qsNickNameBean));
            }
        }
    }

    public QsNickNameBean Q(QsNickNameBean qsNickNameBean) {
        if (qsNickNameBean == null) {
            return null;
        }
        QsNickNameBean qsNickNameBean2 = new QsNickNameBean();
        if (Y() || !f0(EnumDeviceNicknameType.fromString(qsNickNameBean.getNickname()))) {
            return qsNickNameBean;
        }
        qsNickNameBean2.setDeviceId(qsNickNameBean.getDeviceId());
        qsNickNameBean2.setNickname(EnumDeviceNicknameType.CUSTOM.getName());
        qsNickNameBean2.setCustomNickname(EnumDeviceNicknameType.getCustomNicknameWithMagicIfNeed(qsNickNameBean.getNickname()));
        return qsNickNameBean2;
    }

    public boolean R() {
        for (DiscoveredDeviceAliasBean nickname : this.f78991v) {
            if (nickname.getNickname() == null) {
                return true;
            }
        }
        return false;
    }

    public boolean S(OnboardingDeviceModel onboardingDeviceModel) {
        GenericDevice j10 = this.f60585c.j();
        if (j10 == null || onboardingDeviceModel == null) {
            return false;
        }
        OnboardingDeviceModel onboardingDeviceModel2 = OnboardingDeviceModel.X20_VOICE;
        if (onboardingDeviceModel2.getModel().equals(j10.getDeviceModel()) || !onboardingDeviceModel2.getModel().equals(onboardingDeviceModel.getModel())) {
            return false;
        }
        if (this.f78995z == null) {
            W();
        }
        VoiceSupportFirmwareInfo.a aVar = this.f78995z.get(j10.getOemId());
        return aVar != null && j10.getHwId().equals(aVar.a()) && j10.getFirmwareVersion().compareTo(aVar.b()) < 0;
    }

    public void U(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (cVar != null) {
            this.f78979j = (com.tplink.tpm5.component.quicksetup.repository.c) t.a(cVar, com.tplink.tpm5.component.quicksetup.repository.c.class);
        }
    }

    public void V(MeshOnboardingCriteria meshOnboardingCriteria) {
        this.f78990u = meshOnboardingCriteria.isReWifiOnboarding();
        this.f78983n = meshOnboardingCriteria.getOnboardingApVersion() >= 3;
        QsMasterResult masterResult = meshOnboardingCriteria.getMasterResult();
        this.f78989t = masterResult;
        this.f78985p = masterResult != null ? masterResult.getMasterDeviceId() : this.f60585c.B();
    }

    public boolean X() {
        for (DiscoveredDeviceAliasBean deviceModel : this.f78991v) {
            if (OnboardingDeviceModel.fromModel(deviceModel.getDeviceModel()) != OnboardingDeviceModel.X20_VOICE) {
                return false;
            }
        }
        return true;
    }

    public boolean Y() {
        return this.f60585c.c3();
    }

    public boolean Z() {
        return this.f78988s;
    }

    public boolean a0() {
        return this.f78987r;
    }

    public boolean b0() {
        return this.f78986q;
    }

    public boolean c0() {
        return this.f60585c.W5();
    }

    public boolean d0(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (discoveredDeviceAliasBean == null) {
            return false;
        }
        if (discoveredDeviceAliasBean.getNicknameCategory() == 1) {
            return true;
        }
        return OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).isOutdoor();
    }

    public boolean e0() {
        return this.f78990u;
    }

    public void p0(QsNickNameBean qsNickNameBean, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        for (DiscoveredDeviceAliasBean next : this.f78991v) {
            if (next.getMac().equals(discoveredDeviceAliasBean.getMac()) && (next.getDeviceId() == null || next.getDeviceId().equals(discoveredDeviceAliasBean.getDeviceId()))) {
                next.setNickname(qsNickNameBean);
            }
        }
    }

    public void q0(DeviceAliasBatchResult deviceAliasBatchResult, List<DiscoveredDeviceAliasBean> list) {
        Boolean bool;
        SingleLiveEvent2<Boolean> singleLiveEvent2;
        if (deviceAliasBatchResult.getDeviceList() == null || deviceAliasBatchResult.getDeviceList().isEmpty()) {
            n(this.f78991v);
            singleLiveEvent2 = this.B;
            bool = Boolean.TRUE;
        } else {
            List<DeviceAliasBatchResult.DeviceAliasErrorBean> deviceList = deviceAliasBatchResult.getDeviceList();
            HashMap hashMap = new HashMap();
            this.f78992w.clear();
            this.f78992w.addAll(list);
            for (DeviceAliasBatchResult.DeviceAliasErrorBean next : deviceList) {
                if (next != null && next.getErrorCode() == 0) {
                    hashMap.put(next.getDeviceId(), next.getMac());
                    t0(next, list);
                }
            }
            o(hashMap);
            singleLiveEvent2 = this.B;
            bool = Boolean.valueOf(this.f78992w.isEmpty());
        }
        singleLiveEvent2.n(bool);
    }

    public boolean r() {
        for (DiscoveredDeviceAliasBean deviceModel : this.f78991v) {
            if (S(OnboardingDeviceModel.fromModel(deviceModel.getDeviceModel()))) {
                return true;
            }
        }
        return false;
    }

    public void r0(Map<String, String> map) {
        if (!map.isEmpty() && this.f78977h.a() && this.f60585c != null) {
            HashMap hashMap = new HashMap();
            String deviceMac = this.f60585c.j().getDeviceMac();
            String str = this.f78985p;
            hashMap.put(str, new DeviceBindBean(str, deviceMac));
            for (Map.Entry next : map.entrySet()) {
                hashMap.put((String) next.getKey(), new DeviceBindBean((String) next.getKey(), (String) next.getValue()));
            }
            this.f78977h.i(hashMap).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public void s(List<DeviceTssBean> list) {
        O();
        HashMap hashMap = new HashMap();
        for (DiscoveredDeviceAliasBean next : this.f78991v) {
            hashMap.put(next.getMac(), next);
        }
        for (DeviceTssBean next2 : list) {
            DiscoveredDeviceAliasBean discoveredDeviceAliasBean = (DiscoveredDeviceAliasBean) hashMap.get(next2.getDeviceMac());
            if (!(discoveredDeviceAliasBean == null || discoveredDeviceAliasBean.getNickname() == null)) {
                next2.setNickname(discoveredDeviceAliasBean.getNickname().getNickname());
                next2.setCustomNickname(discoveredDeviceAliasBean.getNickname().getCustomNickname());
            }
        }
        Iterator<DeviceTssBean> it2 = list.iterator();
        while (it2.hasNext()) {
            if (it2.next().getNickname() == null) {
                it2.remove();
            }
        }
    }

    public void s0(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        Iterator<DiscoveredDeviceAliasBean> it2 = this.f78991v.iterator();
        while (it2.hasNext()) {
            if (it2.next().getMac().equals(discoveredDeviceAliasBean.getMac())) {
                it2.remove();
            }
        }
    }

    public void t(List<DeviceTssBean> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (DeviceTssBean next : list) {
                DiscoveredDeviceAliasBean discoveredDeviceAliasBean = new DiscoveredDeviceAliasBean();
                discoveredDeviceAliasBean.setDeviceModel(next.getDeviceModel());
                discoveredDeviceAliasBean.setDeviceColor(next.getDeviceColor());
                discoveredDeviceAliasBean.setMac(next.getDeviceMac());
                arrayList.add(discoveredDeviceAliasBean);
            }
            this.f78991v.clear();
            this.f78991v.addAll(arrayList);
            Collections.sort(this.f78991v);
        }
    }

    public List<DiscoveredDeviceAliasBean> u() {
        return this.f78992w;
    }

    public void u0() {
        Iterator<DiscoveredDeviceAliasBean> it2 = this.f78991v.iterator();
        while (it2.hasNext()) {
            if (S(OnboardingDeviceModel.fromModel(it2.next().getDeviceModel()))) {
                it2.remove();
            }
        }
    }

    public List<DiscoveredDeviceAliasBean> v() {
        return this.f78993x;
    }

    public void v0() {
        if (this.f78990u) {
            w0(this.f78992w);
        } else {
            z0();
        }
    }

    public LiveData<Boolean> w() {
        return this.B;
    }

    public void w0(List<DiscoveredDeviceAliasBean> list) {
        if (this.f78980k == null) {
            this.B.n(Boolean.FALSE);
        } else if (list.isEmpty()) {
            this.B.n(Boolean.TRUE);
        } else {
            ArrayList<DiscoveredDeviceAliasBean> arrayList = new ArrayList<>(list);
            ArrayList arrayList2 = new ArrayList();
            for (DiscoveredDeviceAliasBean deviceAliasBean : arrayList) {
                arrayList2.add(deviceAliasBean.toDeviceAliasBean());
            }
            this.f78980k.x(arrayList2, B(this.f78983n)).doOnSubscribe(new f(this)).doOnNext(new g(this, arrayList)).doOnError(new h(this, arrayList)).subscribe();
        }
    }

    public int x() {
        List<Integer> H0 = this.f60585c.H0();
        return Math.max(1, (H0 == null || H0.isEmpty()) ? 1 : H0.get(H0.size() - 1).intValue());
    }

    public void x0(List<DiscoveredDeviceAliasBean> list) {
        z<R> map = z.fromIterable(list).map(new c(this));
        c0 c0Var = this.f78982m;
        Objects.requireNonNull(c0Var);
        map.flatMapCompletable(new d(c0Var)).L(new e(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public List<AvsDeviceReItem> y() {
        return this.f78994y;
    }

    public void y0() {
        if (this.f78990u) {
            w0(this.f78991v);
        } else {
            z0();
        }
    }

    public LiveData<Boolean> z() {
        return this.C;
    }
}
