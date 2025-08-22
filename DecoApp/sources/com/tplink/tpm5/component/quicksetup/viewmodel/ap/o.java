package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class o extends a {

    /* renamed from: g  reason: collision with root package name */
    private String f78632g;

    /* renamed from: h  reason: collision with root package name */
    private List<TssDeviceBean> f78633h;

    /* renamed from: i  reason: collision with root package name */
    private final List<String> f78634i = Arrays.asList(new String[]{"tssV1", "IoT", "RE"});

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, Set<String>> f78635j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, TssDeviceBean> f78636k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, TssNetworkBean> f78637l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    private final TssAccountRepository f78638m = ((TssAccountRepository) f.a(this.f60392b, TssAccountRepository.class));

    public o(@NonNull Application application, m0 m0Var, c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    private void e(@NonNull List<String> list, TssDeviceBean tssDeviceBean) {
        for (String next : list) {
            List<TssNetworkBean> M2 = this.f78638m.M2(tssDeviceBean.getDeviceMac(), next, true);
            if (!M2.isEmpty()) {
                for (TssNetworkBean next2 : M2) {
                    if (Objects.equals(next2.getSystemMode(), next)) {
                        m(next2, tssDeviceBean);
                    }
                }
            }
        }
    }

    private void m(@NonNull TssNetworkBean tssNetworkBean, TssDeviceBean tssDeviceBean) {
        TssNetworkBean tssNetworkBean2 = this.f78637l.get(tssNetworkBean.getDeviceMac());
        if (tssNetworkBean2 == null) {
            this.f78637l.put(tssNetworkBean.getDeviceMac(), tssNetworkBean);
        } else {
            tssNetworkBean = tssNetworkBean2;
        }
        Set set = this.f78635j.get(tssNetworkBean.getDeviceMac());
        if (set == null) {
            set = new HashSet();
        }
        if (set.add(tssDeviceBean.getDeviceMac())) {
            this.f78635j.put(tssNetworkBean.getDeviceMac(), set);
            this.f78636k.put(tssDeviceBean.getDeviceMac(), tssDeviceBean);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DeviceTSSV2ProvisioneeNotifyParams n(TssDeviceBean tssDeviceBean, TssNetworkBean tssNetworkBean) throws Exception {
        DeviceTSSV2ProvisioneeNotifyParams deviceTSSV2ProvisioneeNotifyParams = new DeviceTSSV2ProvisioneeNotifyParams();
        deviceTSSV2ProvisioneeNotifyParams.setSync(Boolean.TRUE);
        deviceTSSV2ProvisioneeNotifyParams.setOwner("True");
        deviceTSSV2ProvisioneeNotifyParams.setSystemMode("Gateway");
        deviceTSSV2ProvisioneeNotifyParams.setDeviceId(tssDeviceBean.getDeviceId());
        deviceTSSV2ProvisioneeNotifyParams.setSyncDeviceMac(tssNetworkBean.getDeviceMac());
        deviceTSSV2ProvisioneeNotifyParams.setProvisionerDeviceId(tssNetworkBean.getDeviceId());
        return deviceTSSV2ProvisioneeNotifyParams;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 o(DeviceTSSV2ProvisioneeNotifyParams deviceTSSV2ProvisioneeNotifyParams) throws Exception {
        return this.f78638m.X2(Collections.singletonList(deviceTSSV2ProvisioneeNotifyParams));
    }

    public TssNetworkBean f(String str) {
        for (TssNetworkBean next : this.f78638m.M2(str, "Gateway", false)) {
            if ("Tapo".equals(next.getBrandType())) {
                return next;
            }
        }
        return null;
    }

    public List<TssNetworkBean> g() {
        return new ArrayList(this.f78637l.values());
    }

    public List<TssDeviceBean> h() {
        List<TssDeviceBean> list = this.f78633h;
        return list == null ? new ArrayList() : list;
    }

    public TssNetworkBean i() {
        return this.f78637l.get(this.f78632g);
    }

    public String j() {
        TssNetworkBean tssNetworkBean = this.f78637l.get(this.f78632g);
        return tssNetworkBean != null ? tssNetworkBean.getSsid() : "";
    }

    public void k(String str) {
        Set<String> set = this.f78635j.get(str);
        if (set != null && !set.isEmpty()) {
            this.f78632g = str;
            ArrayList arrayList = new ArrayList();
            for (String str2 : set) {
                TssDeviceBean tssDeviceBean = this.f78636k.get(str2);
                if (tssDeviceBean != null) {
                    arrayList.add(tssDeviceBean);
                }
            }
            this.f78633h = arrayList;
        }
    }

    public void l(@NonNull List<TssDeviceBean> list) {
        this.f78635j.clear();
        this.f78636k.clear();
        this.f78637l.clear();
        for (TssDeviceBean next : list) {
            if (!next.getSupportSystemModeList().isEmpty()) {
                ArrayList arrayList = new ArrayList(next.getSupportSystemModeList());
                arrayList.removeAll(this.f78634i);
                if (!arrayList.isEmpty()) {
                    e(arrayList, next);
                }
            }
        }
    }

    public void p(TssDeviceBean tssDeviceBean) {
        TssNetworkBean tssNetworkBean = this.f78637l.get(this.f78632g);
        if (tssNetworkBean != null) {
            DeviceTSSV2ProvisioneeNotifyParams deviceTSSV2ProvisioneeNotifyParams = new DeviceTSSV2ProvisioneeNotifyParams();
            deviceTSSV2ProvisioneeNotifyParams.setSync(Boolean.TRUE);
            deviceTSSV2ProvisioneeNotifyParams.setOwner("True");
            deviceTSSV2ProvisioneeNotifyParams.setDeviceId(tssDeviceBean.getDeviceId());
            deviceTSSV2ProvisioneeNotifyParams.setSystemMode(tssNetworkBean.getSystemMode());
            deviceTSSV2ProvisioneeNotifyParams.setSyncDeviceMac(tssNetworkBean.getDeviceMac());
            deviceTSSV2ProvisioneeNotifyParams.setProvisionerDeviceId(tssNetworkBean.getDeviceId());
            this.f78638m.X2(Collections.singletonList(deviceTSSV2ProvisioneeNotifyParams)).subscribeOn(b.d()).subscribe();
        }
    }

    public void q(TssDeviceBean tssDeviceBean, TssNetworkBean tssNetworkBean) {
        z.fromCallable(new m(tssDeviceBean, tssNetworkBean)).flatMap(new n(this)).subscribeOn(b.d()).subscribe();
    }
}
