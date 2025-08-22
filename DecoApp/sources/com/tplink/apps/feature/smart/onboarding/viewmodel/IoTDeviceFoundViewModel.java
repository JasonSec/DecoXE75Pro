package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.EnumIotBindStatus;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import k5.a;
import k5.b;
import k5.c;

@HiltViewModel
public class IoTDeviceFoundViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: e  reason: collision with root package name */
    private b f41913e;

    /* renamed from: f  reason: collision with root package name */
    private a f41914f;

    /* renamed from: g  reason: collision with root package name */
    private c f41915g;

    /* renamed from: h  reason: collision with root package name */
    private final List<String> f41916h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final List<IotClientBean> f41917i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41918j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f41919k = new SingleLiveEvent2<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41920l = new SingleLiveEvent2<>();

    /* renamed from: m  reason: collision with root package name */
    private List<IotClientBean> f41921m = new ArrayList();

    @Inject
    public IoTDeviceFoundViewModel(m0 m0Var, b bVar, a aVar, c cVar) {
        super(m0Var);
        this.f41913e = bVar;
        this.f41914f = aVar;
        this.f41915g = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(List list) throws Exception {
        this.f41918j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f41918j.n(Boolean.FALSE);
        this.f41919k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(IotClientBean iotClientBean) throws Exception {
        this.f41920l.n(Boolean.TRUE);
        O(iotClientBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f41920l.n(Boolean.FALSE);
    }

    private void O(IotClientBean iotClientBean) {
        for (IotClientBean next : this.f41921m) {
            if (next.getIot_client_id().equals(iotClientBean.getIot_client_id())) {
                next.setBind_status(EnumIotBindStatus.BINDED);
                return;
            }
        }
    }

    private String v(IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? com.tplink.apps.feature.smart.onboarding.view.utils.a.k(iotClientBean) : name;
    }

    public List<String> A() {
        return this.f41916h;
    }

    public List<SpaceBean> B() {
        return this.f41915g.d();
    }

    public String C() {
        return this.f41913e.P();
    }

    public int D() {
        return E().size();
    }

    public List<IotClientBean> E() {
        return this.f41914f.m();
    }

    public void F(IotClientBean iotClientBean) {
        this.f41914f.x(iotClientBean).J0();
    }

    public void G() {
        this.f41917i.clear();
        this.f41917i.addAll(this.f41914f.q());
        this.f41916h.clear();
        for (IotClientBean iot_client_id : this.f41917i) {
            this.f41916h.add(iot_client_id.getIot_client_id());
        }
    }

    public boolean H(String str) {
        return z(str).getBind_status() == EnumIotBindStatus.BINDED;
    }

    public void M(String str) {
        HueBridgeBean z10 = z(str);
        this.f41914f.p(Collections.singletonList(z10)).M(new o0(this, z10)).O(new p0(this)).J0();
    }

    public void N(IotClientBean iotClientBean) {
        if (this.f41916h.contains(iotClientBean.getIot_client_id())) {
            this.f41916h.remove(iotClientBean.getIot_client_id());
        } else {
            this.f41916h.add(iotClientBean.getIot_client_id());
        }
    }

    public void o() {
        this.f41914f.C(q()).o(this.f41914f.g()).doOnNext(new m0(this)).doOnError(new n0(this)).subscribe();
    }

    public void p() {
        this.f41914f.i().subscribe();
    }

    public List<IotClientBean> q() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f41917i) {
            if (this.f41916h.contains(next.getIot_client_id())) {
                next.setName(v(next));
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public LiveData<Boolean> r() {
        return this.f41920l;
    }

    public LiveData<Void> s() {
        return this.f41919k;
    }

    public LiveData<Boolean> t() {
        return this.f41918j;
    }

    public List<IotClientBean> u() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f41914f.o()) {
            if (this.f41916h.contains(next.getIot_client_id())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public int w() {
        return this.f41913e.K();
    }

    public List<IotClientBean> x() {
        return this.f41917i;
    }

    public List<IotClientBean> y() {
        for (IotClientBean next : this.f41914f.q()) {
            if (EnumIotModuleType.HUE == next.getModule() && EnumIotCategoryType.HUEBRIDGE == next.getCategory()) {
                this.f41921m.add(next.clone());
            }
        }
        return this.f41921m;
    }

    public HueBridgeBean z(String str) {
        Iterator<IotClientBean> it2 = this.f41921m.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            IotClientBean next = it2.next();
            if (next.getIot_client_id().equals(str)) {
                if (next instanceof HueBridgeBean) {
                    return (HueBridgeBean) next;
                }
            }
        }
        return null;
    }
}
