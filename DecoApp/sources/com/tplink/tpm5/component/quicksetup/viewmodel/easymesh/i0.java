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

public class i0 extends a {

    /* renamed from: r  reason: collision with root package name */
    private static final String f78805r = "0";

    /* renamed from: s  reason: collision with root package name */
    private static final long f78806s = 5;

    /* renamed from: t  reason: collision with root package name */
    private static final long f78807t = 120000;

    /* renamed from: g  reason: collision with root package name */
    private boolean f78808g;

    /* renamed from: h  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f78809h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f78810i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final Set<String> f78811j = new HashSet();

    /* renamed from: k  reason: collision with root package name */
    private final Set<String> f78812k = new HashSet();

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, TssDeviceBean> f78813l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, DiscoveredDeviceAliasBean> f78814m = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    private final c0 f78815n = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: o  reason: collision with root package name */
    private final TssAccountRepository f78816o = ((TssAccountRepository) f.a(this.f60392b, TssAccountRepository.class));

    /* renamed from: p  reason: collision with root package name */
    private final io.reactivex.disposables.a f78817p = new io.reactivex.disposables.a();

    /* renamed from: q  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f78818q = new SingleLiveEvent<>();

    public i0(@NonNull Application application, m0 m0Var, c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        if (meshOnboardingCriteria != null && meshOnboardingCriteria.getTssDeviceList() != null) {
            for (TssDeviceBean next : meshOnboardingCriteria.getTssDeviceList()) {
                this.f78813l.put(next.getDeviceId(), next);
            }
        }
    }

    private void k() {
        this.f78817p.e();
        this.f78817p.b(this.f78815n.L().map(new f0(this, System.currentTimeMillis())).repeatWhen(new g0()).doOnError(new h0(this)).subscribeOn(b.d()).subscribe());
    }

    @NonNull
    private List<DeviceTSSV2ProvisioneeNotifyParams> l() {
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean next : this.f78809h) {
            TssDeviceBean tssDeviceBean = this.f78813l.get(next.getDeviceId());
            if (tssDeviceBean != null && !this.f78812k.contains(tssDeviceBean.getDeviceId())) {
                List<TssNetworkBean> M2 = this.f78816o.M2(tssDeviceBean.getDeviceMac(), "RE", false);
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
        for (DiscoveredDeviceAliasBean next : this.f78809h) {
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
                    this.f78812k.add(next.getDeviceId());
                }
            }
        }
        if (this.f78812k.isEmpty()) {
            this.f78818q.n(Boolean.FALSE);
        } else {
            k();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        for (DiscoveredDeviceAliasBean mac : this.f78809h) {
            this.f78812k.add(mac.getMac());
        }
        k();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        this.f78818q.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean v(CloudResult cloudResult) throws Exception {
        r(cloudResult);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        this.f78818q.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean x(long j10, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TMPDeviceBaseBean tMPDeviceBaseBean = (TMPDeviceBaseBean) it2.next();
            DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f78814m.get(tMPDeviceBaseBean.getMac());
            if (discoveredDeviceAliasBean != null && tMPDeviceBaseBean.isInetAvailable() && this.f78811j.add(discoveredDeviceAliasBean.getMac())) {
                this.f78810i.add(discoveredDeviceAliasBean);
            }
        }
        if (this.f78810i.size() != this.f78809h.size() && System.currentTimeMillis() - j10 <= f78807t) {
            return Boolean.FALSE;
        }
        throw new AppException();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f78818q.n(Boolean.valueOf(this.f78810i.size() == this.f78809h.size()));
    }

    public void A(@NonNull List<DiscoveredDeviceAliasBean> list) {
        this.f78808g = list.get(0).isLocalDevice();
        this.f78809h.clear();
        this.f78809h.addAll(list);
        this.f78814m.clear();
        for (DiscoveredDeviceAliasBean next : list) {
            this.f78814m.put(next.getMac(), next);
        }
    }

    public void j() {
        if (this.f78812k.size() == this.f78809h.size()) {
            k();
        } else if (this.f78808g) {
            ((MeshTssRepository) t.a(this.f60585c, MeshTssRepository.class)).i(m()).M(new b0(this)).O(new c0(this)).N0(b.d()).J0();
        } else {
            this.f78816o.X2(l()).map(new d0(this)).doOnError(new e0(this)).subscribeOn(b.d()).subscribe();
        }
    }

    public LiveData<Boolean> n() {
        return this.f78818q;
    }

    public List<DiscoveredDeviceAliasBean> o() {
        return this.f78809h;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f78817p.e();
    }

    public List<DiscoveredDeviceAliasBean> p() {
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean next : this.f78809h) {
            if (!this.f78811j.contains(next.getMac())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<DiscoveredDeviceAliasBean> q() {
        return this.f78810i;
    }

    public boolean s() {
        return this.f60585c.W5();
    }
}
