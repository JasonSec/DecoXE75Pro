package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.g0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ClientSpeedLimitAnalysisBean;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.repository.x;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class b4 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f72946e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final r f72947f = ((r) t.a(this.f60585c, r.class));

    /* renamed from: g  reason: collision with root package name */
    private final List<NetworkDeviceBean> f72948g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f72949h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f72950i = new SingleLiveEvent<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<List<NetworkDeviceBean>> f72951j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private int f72952k = 0;

    public b4(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        q();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(b bVar) throws Exception {
        this.f72949h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(NetworkDeviceBean networkDeviceBean) throws Exception {
        this.f72949h.n(Boolean.TRUE);
        L(networkDeviceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        this.f72949h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int D(NetworkDeviceBean networkDeviceBean, NetworkDeviceBean networkDeviceBean2) {
        Long accessTime = networkDeviceBean.isIotDevice() ? networkDeviceBean.getIotClient().getAccessTime() : networkDeviceBean.getClientBean().getAccessTime();
        Long accessTime2 = networkDeviceBean2.isIotDevice() ? networkDeviceBean2.getIotClient().getAccessTime() : networkDeviceBean2.getClientBean().getAccessTime();
        if (accessTime == null && accessTime2 == null) {
            return I(networkDeviceBean, networkDeviceBean2);
        }
        if (accessTime == null) {
            return 1;
        }
        if (accessTime2 == null) {
            return -1;
        }
        return accessTime.longValue() > accessTime2.longValue() ? -1 : 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 E(NetworkDeviceBean networkDeviceBean, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return this.f72946e.l0();
        }
        IotClientBean iotClientBean = new IotClientBean();
        iotClientBean.setIot_client_id(networkDeviceBean.getIotClient().getIot_client_id());
        iotClientBean.setModule(networkDeviceBean.getIotClient().getModule());
        iotClientBean.setCategory(networkDeviceBean.getIotClient().getCategory());
        return this.f72947f.X(iotClientBean);
    }

    /* access modifiers changed from: private */
    public int I(NetworkDeviceBean networkDeviceBean, NetworkDeviceBean networkDeviceBean2) {
        String name = networkDeviceBean.getName();
        String name2 = networkDeviceBean2.getName();
        if (TextUtils.isEmpty(name) && TextUtils.isEmpty(name2)) {
            return 0;
        }
        if (TextUtils.isEmpty(name)) {
            return 1;
        }
        if (TextUtils.isEmpty(name2)) {
            return -1;
        }
        return name.compareToIgnoreCase(name2);
    }

    private void J(List<NetworkDeviceBean> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new p3(this));
        }
    }

    private void K(List<NetworkDeviceBean> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new r3(this));
        }
    }

    private void L(NetworkDeviceBean networkDeviceBean) {
        Objects.requireNonNull(networkDeviceBean);
        z.fromCallable(new v3(networkDeviceBean)).flatMap(new w3(this, networkDeviceBean)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private a n(NetworkDeviceBean networkDeviceBean, SpeedLimitInfoBean speedLimitInfoBean) {
        Objects.requireNonNull(networkDeviceBean);
        return z.fromCallable(new v3(networkDeviceBean)).flatMapCompletable(new q3(this, networkDeviceBean, speedLimitInfoBean));
    }

    private void q() {
        z subscribeOn = z.fromCallable(new z3(this)).map(new a4(this)).subscribeOn(io.reactivex.schedulers.b.d());
        f0<List<NetworkDeviceBean>> f0Var = this.f72951j;
        Objects.requireNonNull(f0Var);
        subscribeOn.subscribe(new g0(f0Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g v(NetworkDeviceBean networkDeviceBean, SpeedLimitInfoBean speedLimitInfoBean, Boolean bool) throws Exception {
        if (Boolean.TRUE.equals(bool)) {
            IotClientBean clone = networkDeviceBean.getIotClient().clone();
            clone.setSpeedLimit(x.M(speedLimitInfoBean));
            if (speedLimitInfoBean.isEnable()) {
                sk.c.k().v(a.b.E0, a.C0470a.I1, new ClientSpeedLimitAnalysisBean(clone).toString());
            }
            return this.f72947f.r1(clone);
        }
        ClientBean clone2 = networkDeviceBean.getClientBean().clone();
        clone2.setSpeedLimit(speedLimitInfoBean);
        if (speedLimitInfoBean.isEnable()) {
            clone2.setEnablePriority(false);
            sk.c.k().v(a.b.E0, a.C0470a.I1, new ClientSpeedLimitAnalysisBean(clone2).toString());
        }
        return this.f72946e.m2(Collections.singletonList(clone2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List w() throws Exception {
        return this.f72948g;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List x(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ClientBean next : this.f72946e.d0()) {
            if (next.getSpeedLimit() != null && next.getSpeedLimit().isEnable()) {
                if (next.isOnline()) {
                    arrayList2.add(new NetworkDeviceBean(next));
                } else {
                    arrayList.add(new NetworkDeviceBean(next));
                }
            }
        }
        for (IotClientBean next2 : this.f72947f.K()) {
            if (next2.getSpeedLimit() != null && next2.getSpeedLimit().isEnable()) {
                if (next2.isOnline()) {
                    arrayList2.add(new NetworkDeviceBean(next2));
                } else {
                    arrayList.add(new NetworkDeviceBean(next2));
                }
            }
        }
        K(arrayList);
        this.f72952k = arrayList.size();
        J(arrayList2);
        list.clear();
        list.addAll(arrayList);
        list.addAll(arrayList2);
        return list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(NetworkDeviceBean networkDeviceBean) throws Exception {
        this.f72950i.n(Boolean.TRUE);
        L(networkDeviceBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f72950i.n(Boolean.FALSE);
        q();
    }

    public void F(NetworkDeviceBean networkDeviceBean, SpeedLimitInfoBean speedLimitInfoBean) {
        n(networkDeviceBean, speedLimitInfoBean).N0(io.reactivex.schedulers.b.d()).L0(new x3(this, networkDeviceBean), new y3(this));
    }

    public void G(NetworkDeviceBean networkDeviceBean, SpeedLimitInfoBean speedLimitInfoBean) {
        n(networkDeviceBean, speedLimitInfoBean).R(new s3(this)).N0(io.reactivex.schedulers.b.d()).L0(new t3(this, networkDeviceBean), new u3(this));
    }

    public void H(List<NetworkDeviceBean> list) {
        this.f72948g.clear();
        this.f72948g.addAll(list);
    }

    public int o() {
        return this.f72946e.P0();
    }

    public int p() {
        return this.f72952k;
    }

    public LiveData<List<NetworkDeviceBean>> r() {
        return this.f72951j;
    }

    public LiveData<Boolean> s() {
        return this.f72949h;
    }

    public LiveData<Boolean> t() {
        return this.f72950i;
    }

    public boolean u() {
        return this.f72948g.size() >= o();
    }
}
