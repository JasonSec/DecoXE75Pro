package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.d;
import com.tplink.tpm5.component.more.hybridmesh.bean.HybridMeshSettingItemBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshComponentBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshDeviceBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import com.tplink.tpm5.component.more.workingmode.repository.bo.OfflineDetectionBean;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class z extends h {

    /* renamed from: e  reason: collision with root package name */
    private final g f63165e;

    /* renamed from: f  reason: collision with root package name */
    private final s1 f63166f;

    /* renamed from: g  reason: collision with root package name */
    private final d f63167g;

    /* renamed from: h  reason: collision with root package name */
    private final f0<Integer> f63168h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final d0<List<HybridMeshSettingItemBean>> f63169i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> f63170j;

    /* renamed from: k  reason: collision with root package name */
    private final g0<k<OfflineDetectionBean>> f63171k;

    public z(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<HybridMeshSettingItemBean>> d0Var = new d0<>();
        this.f63169i = d0Var;
        this.f63170j = new HashMap();
        this.f63171k = new t(this);
        this.f63165e = (g) t.a(this.f60585c, g.class);
        this.f63166f = (s1) t.a(this.f60585c, s1.class);
        this.f63167g = (d) t.a(this.f60585c, d.class);
        d0Var.r(t(), new u(this));
        d0Var.r(q(), new v(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(HybridMeshInfoBean hybridMeshInfoBean) {
        u(l());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(HybridMeshComponentBean hybridMeshComponentBean) {
        u(l());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f63168h.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f63168h.n(0);
        this.f63166f.Y0().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f63168h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f63168h.n(1);
        }
    }

    private void i(k<OfflineDetectionBean> kVar) {
        Application application;
        int i10;
        OfflineDetectionBean c10 = kVar != null ? kVar.c() : null;
        if (c10 == null || !"dual".equals(c10.getDetectMode())) {
            application = getApplication();
            i10 = R.string.common_single;
        } else {
            application = getApplication();
            i10 = R.string.common_dual;
        }
        String string = application.getString(i10);
        Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> map = this.f63170j;
        HybridMeshSettingItemBean.SettingFeature settingFeature = HybridMeshSettingItemBean.SettingFeature.OFFLINE_DETECTION;
        map.put(settingFeature, new HybridMeshSettingItemBean(HybridMeshSettingItemBean.SettingCategory.BACKUP, settingFeature, string));
    }

    private String k(String str) {
        if (str == null) {
            return null;
        }
        for (GenericDevice next : this.f60585c.u().j()) {
            if (str.equals(next.getDeviceId())) {
                return next.getDeviceNickname();
            }
        }
        return null;
    }

    private String m() {
        HybridMeshComponentBean f10 = q().f();
        if (f10 == null || f10.getDeviceList().isEmpty()) {
            return null;
        }
        return f10.getDeviceList().get(0).getDeviceId();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(k kVar) {
        if (n(l()).contains(EnumComponent.HY_OFFLINE_DETECTION)) {
            i(kVar);
            this.f63169i.q(new ArrayList(this.f63170j.values()));
        }
    }

    public void F() {
        this.f63165e.X().subscribe();
        this.f63165e.W().subscribe();
        this.f63165e.q().subscribe();
    }

    public void G(boolean z10) {
        HybridMeshInfoBean hybridMeshInfoBean = new HybridMeshInfoBean(Boolean.valueOf(z10));
        hybridMeshInfoBean.setHasSetHybridMesh(Boolean.TRUE);
        if (z10) {
            hybridMeshInfoBean.setDeviceId(m());
        }
        this.f63165e.e0(hybridMeshInfoBean).R(new w(this)).L0(new x(this), new y(this));
    }

    public int j() {
        if (q().f() == null) {
            return 0;
        }
        return q().f().getDeviceList().size();
    }

    public List<NegotiationComponentBean> l() {
        HybridMeshInfoBean f10 = t().f();
        HybridMeshComponentBean f11 = q().f();
        if (!(f10 == null || f11 == null || f10.getDeviceId() == null)) {
            for (HybridMeshDeviceBean next : f11.getDeviceList()) {
                if (next.getDeviceId() != null && next.getDeviceId().equals(f10.getDeviceId())) {
                    return next.getComponentList();
                }
            }
        }
        return null;
    }

    public Set<EnumComponent> n(List<NegotiationComponentBean> list) {
        HashSet hashSet = new HashSet();
        if (list != null) {
            for (NegotiationComponentBean componentId : list) {
                hashSet.add(componentId.getComponentId());
            }
        }
        return hashSet;
    }

    public void o() {
        if (w()) {
            this.f63167g.h().J0();
        }
    }

    public LiveData<FixedWanPortBean> p() {
        return this.f63167g.i();
    }

    public LiveData<HybridMeshComponentBean> q() {
        return this.f63165e.V();
    }

    public LiveData<List<HybridMeshSettingItemBean>> r() {
        return this.f63169i;
    }

    public LiveData<Integer> s() {
        return this.f63168h;
    }

    public LiveData<HybridMeshInfoBean> t() {
        return this.f63165e.Z();
    }

    public void u(List<NegotiationComponentBean> list) {
        HybridMeshInfoBean f10 = t().f();
        HybridMeshComponentBean f11 = q().f();
        this.f63170j.clear();
        if (f10 == null || f11 == null || f10.getDeviceId() == null) {
            this.f63169i.n(null);
            return;
        }
        HashSet hashSet = new HashSet();
        if (list != null) {
            for (NegotiationComponentBean componentId : list) {
                hashSet.add(componentId.getComponentId());
            }
        }
        if (f11.getDeviceList().size() > 1) {
            Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> map = this.f63170j;
            HybridMeshSettingItemBean.SettingFeature settingFeature = HybridMeshSettingItemBean.SettingFeature.BACKUP_DECO;
            map.put(settingFeature, new HybridMeshSettingItemBean(HybridMeshSettingItemBean.SettingCategory.BACKUP, settingFeature, k(f10.getDeviceId())));
        }
        if (!hashSet.isEmpty()) {
            if (hashSet.contains(EnumComponent.HY_OFFLINE_DETECTION)) {
                i(this.f63165e.p().f());
                this.f63169i.r(this.f63165e.p(), this.f63171k);
            }
            if (hashSet.contains(EnumComponent.HY_MOBILE_CPE)) {
                Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> map2 = this.f63170j;
                HybridMeshSettingItemBean.SettingFeature settingFeature2 = HybridMeshSettingItemBean.SettingFeature.INTERNET;
                map2.put(settingFeature2, new HybridMeshSettingItemBean(HybridMeshSettingItemBean.SettingCategory.CONTROL, settingFeature2));
            }
            if (hashSet.contains(EnumComponent.HY_CELLULAR_DATA)) {
                Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> map3 = this.f63170j;
                HybridMeshSettingItemBean.SettingFeature settingFeature3 = HybridMeshSettingItemBean.SettingFeature.DATA_SETTING;
                map3.put(settingFeature3, new HybridMeshSettingItemBean(HybridMeshSettingItemBean.SettingCategory.CONTROL, settingFeature3));
            }
            if (hashSet.contains(EnumComponent.HY_SMS)) {
                Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> map4 = this.f63170j;
                HybridMeshSettingItemBean.SettingFeature settingFeature4 = HybridMeshSettingItemBean.SettingFeature.SMS;
                map4.put(settingFeature4, new HybridMeshSettingItemBean(HybridMeshSettingItemBean.SettingCategory.CONTROL, settingFeature4));
            }
            if (hashSet.contains(EnumComponent.HY_PIN)) {
                Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> map5 = this.f63170j;
                HybridMeshSettingItemBean.SettingFeature settingFeature5 = HybridMeshSettingItemBean.SettingFeature.PIN_MANAGEMENT;
                map5.put(settingFeature5, new HybridMeshSettingItemBean(HybridMeshSettingItemBean.SettingCategory.CONTROL, settingFeature5));
            }
            if (hashSet.contains(EnumComponent.HY_EXT_ANTENNA)) {
                Map<HybridMeshSettingItemBean.SettingFeature, HybridMeshSettingItemBean> map6 = this.f63170j;
                HybridMeshSettingItemBean.SettingFeature settingFeature6 = HybridMeshSettingItemBean.SettingFeature.EXTERNAL_ANTENNAS;
                map6.put(settingFeature6, new HybridMeshSettingItemBean(HybridMeshSettingItemBean.SettingCategory.CONTROL, settingFeature6));
            }
            this.f63169i.n(new ArrayList(this.f63170j.values()));
        } else if (!this.f63170j.isEmpty()) {
            this.f63169i.n(new ArrayList(this.f63170j.values()));
        } else {
            this.f63169i.n(null);
        }
    }

    public boolean v() {
        boolean z10 = false;
        if (!this.f63165e.z()) {
            return false;
        }
        if (this.f63165e.y()) {
            z10 = this.f63165e.x();
        }
        return (z10 || !this.f60585c.d5()) ? z10 : ((com.tplink.tpm5.component.more.internetbackup.repository.k) t.a(this.f60585c, com.tplink.tpm5.component.more.internetbackup.repository.k.class)).v();
    }

    public boolean w() {
        return this.f60585c.M3();
    }

    public boolean x() {
        return this.f60585c.L4();
    }

    public boolean y() {
        c cVar = this.f60585c;
        if (cVar == null || cVar.j() == null) {
            return false;
        }
        return this.f60585c.I4();
    }
}
