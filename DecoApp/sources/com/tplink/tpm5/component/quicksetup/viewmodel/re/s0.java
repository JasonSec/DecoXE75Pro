package com.tplink.tpm5.component.quicksetup.viewmodel.re;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssResponse;
import com.tplink.apps.data.tss.utils.TlvUtils;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyResult;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.bean.TssNicknameBean;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.component.smart.tss.repository.MeshTssRepository;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import io.reactivex.schedulers.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class s0 extends a {

    /* renamed from: t  reason: collision with root package name */
    private static final String f79030t = "0";

    /* renamed from: u  reason: collision with root package name */
    private static final long f79031u = 5;

    /* renamed from: v  reason: collision with root package name */
    private static final long f79032v = 120000;

    /* renamed from: g  reason: collision with root package name */
    private boolean f79033g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f79034h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f79035i;

    /* renamed from: j  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f79036j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f79037k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private final Set<String> f79038l = new HashSet();

    /* renamed from: m  reason: collision with root package name */
    private final Set<String> f79039m = new HashSet();

    /* renamed from: n  reason: collision with root package name */
    private final Map<String, TssDeviceBean> f79040n = new HashMap();

    /* renamed from: o  reason: collision with root package name */
    private final Map<String, DiscoveredDeviceAliasBean> f79041o = new HashMap();

    /* renamed from: p  reason: collision with root package name */
    private final c0 f79042p = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: q  reason: collision with root package name */
    private final TssAccountRepository f79043q = ((TssAccountRepository) f.a(this.f60392b, TssAccountRepository.class));

    /* renamed from: r  reason: collision with root package name */
    private final io.reactivex.disposables.a f79044r = new io.reactivex.disposables.a();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f79045s = new SingleLiveEvent<>();

    public s0(@NonNull Application application, m0 m0Var, c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        if (meshOnboardingCriteria != null && meshOnboardingCriteria.getTssDeviceList() != null) {
            for (TssDeviceBean next : meshOnboardingCriteria.getTssDeviceList()) {
                this.f79040n.put(next.getDeviceId(), next);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        this.f79045s.n(Boolean.valueOf(this.f79037k.size() == this.f79036j.size()));
    }

    private void k() {
        this.f79044r.e();
        this.f79044r.b(this.f79042p.L().map(new p0(this, System.currentTimeMillis())).repeatWhen(new q0()).doOnError(new r0(this)).subscribeOn(b.d()).subscribe());
    }

    @NonNull
    private List<DeviceTSSV2ProvisioneeNotifyParams> l() {
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean next : this.f79036j) {
            TssDeviceBean tssDeviceBean = this.f79040n.get(next.getDeviceId());
            if (tssDeviceBean != null && !this.f79039m.contains(tssDeviceBean.getDeviceId())) {
                List<TssNetworkBean> M2 = this.f79043q.M2(tssDeviceBean.getDeviceMac(), "RE", false);
                if (!M2.isEmpty()) {
                    DeviceTSSV2ProvisioneeNotifyParams deviceTSSV2ProvisioneeNotifyParams = new DeviceTSSV2ProvisioneeNotifyParams();
                    deviceTSSV2ProvisioneeNotifyParams.setSystemMode("RE");
                    deviceTSSV2ProvisioneeNotifyParams.setOwner("True");
                    deviceTSSV2ProvisioneeNotifyParams.setDeviceId(tssDeviceBean.getDeviceId());
                    deviceTSSV2ProvisioneeNotifyParams.setProvisionerDeviceId(M2.get(0).getDeviceId());
                    if (next.getNickname() != null) {
                        TssResponse tssResponse = new TssResponse();
                        tssResponse.setLocation(new TssNicknameBean(next.getNickname()).toString());
                        deviceTSSV2ProvisioneeNotifyParams.setAttributes(TlvUtils.f29430a.a(tssResponse));
                    }
                    arrayList.add(deviceTSSV2ProvisioneeNotifyParams);
                }
            }
        }
        return arrayList;
    }

    @NonNull
    private List<TssResponse> m() {
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean next : this.f79036j) {
            TssResponse tssResponse = new TssResponse();
            tssResponse.setSystemMode("RE");
            tssResponse.setOwner("True");
            tssResponse.setProvisioneeMac(next.getMac().replace("-", ""));
            if (next.getNickname() != null) {
                tssResponse.setLocation(new TssNicknameBean(next.getNickname()).toString());
            }
            arrayList.add(tssResponse);
        }
        return arrayList;
    }

    private void r(@NonNull CloudResult<DeviceTSSV2NotifyListResult> cloudResult) {
        if (!(cloudResult.getErrorCode() != 0 || cloudResult.getResult() == null || cloudResult.getResult().getDeviceList() == null)) {
            for (DeviceTSSV2NotifyResult next : cloudResult.getResult().getDeviceList()) {
                if ("0".equals(next.getErrorCode())) {
                    this.f79039m.add(next.getDeviceId());
                }
            }
        }
        if (this.f79039m.isEmpty()) {
            this.f79045s.n(Boolean.FALSE);
        } else {
            k();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() throws Exception {
        for (DiscoveredDeviceAliasBean mac : this.f79036j) {
            this.f79039m.add(mac.getMac());
        }
        k();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        this.f79045s.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean x(CloudResult cloudResult) throws Exception {
        r(cloudResult);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        this.f79045s.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean z(long j10, List list) throws Exception {
        Map<String, DiscoveredDeviceAliasBean> map;
        String str;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TMPDeviceBaseBean tMPDeviceBaseBean = (TMPDeviceBaseBean) it2.next();
            if (tMPDeviceBaseBean.isGroupConnected()) {
                if (this.f79033g) {
                    map = this.f79041o;
                    str = tMPDeviceBaseBean.getMac();
                } else {
                    map = this.f79041o;
                    str = tMPDeviceBaseBean.getDeviceId();
                }
                DiscoveredDeviceAliasBean discoveredDeviceAliasBean = map.get(str);
                if (discoveredDeviceAliasBean != null && this.f79038l.add(discoveredDeviceAliasBean.getMac())) {
                    this.f79037k.add(discoveredDeviceAliasBean);
                    boolean z10 = false;
                    this.f79034h = this.f79034h || OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).isPoE();
                    if (this.f79035i || OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel()).isOutdoor()) {
                        z10 = true;
                    }
                    this.f79035i = z10;
                }
            }
        }
        if (this.f79037k.size() != this.f79036j.size() && System.currentTimeMillis() - j10 <= f79032v) {
            return Boolean.FALSE;
        }
        throw new AppException();
    }

    public void C(@NonNull List<DiscoveredDeviceAliasBean> list) {
        String str;
        Map<String, DiscoveredDeviceAliasBean> map;
        this.f79033g = list.get(0).isLocalDevice();
        this.f79036j.clear();
        this.f79036j.addAll(list);
        this.f79041o.clear();
        for (DiscoveredDeviceAliasBean next : list) {
            if (this.f79033g) {
                map = this.f79041o;
                str = next.getMac();
            } else {
                map = this.f79041o;
                str = next.getDeviceId();
            }
            map.put(str, next);
        }
    }

    public void j() {
        if (this.f79039m.size() == this.f79036j.size()) {
            k();
        } else if (this.f79033g) {
            ((MeshTssRepository) t.a(this.f60585c, MeshTssRepository.class)).i(m()).M(new l0(this)).O(new m0(this)).N0(b.d()).J0();
        } else {
            this.f79043q.X2(l()).map(new n0(this)).doOnError(new o0(this)).subscribeOn(b.d()).subscribe();
        }
    }

    public LiveData<Boolean> n() {
        return this.f79045s;
    }

    public List<DiscoveredDeviceAliasBean> o() {
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean next : this.f79036j) {
            if (!this.f79038l.contains(next.getMac())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f79044r.e();
    }

    public List<DiscoveredDeviceAliasBean> p() {
        return this.f79036j;
    }

    public List<DiscoveredDeviceAliasBean> q() {
        return this.f79037k;
    }

    public boolean s() {
        return this.f79035i;
    }

    public boolean t() {
        return this.f79034h;
    }

    public boolean u() {
        return this.f60585c.W5();
    }
}
