package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.IoTClientSpaceBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import k5.a;
import k5.c;

@HiltViewModel
public class IoTDeviceQsViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: e  reason: collision with root package name */
    private a f41955e;

    /* renamed from: f  reason: collision with root package name */
    private c f41956f;

    /* renamed from: g  reason: collision with root package name */
    private final List<IotClientBean> f41957g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<IotClientBean> f41958h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private boolean f41959i = false;

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f41960j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f41961k = new SingleLiveEvent2<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f41962l = new SingleLiveEvent2<>();

    @Inject
    public IoTDeviceQsViewModel(m0 m0Var, a aVar, c cVar) {
        super(m0Var);
        this.f41955e = aVar;
        this.f41956f = cVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List F(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((j5.a) kVar.c()).b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        this.f41959i = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() throws Exception {
        this.f41960j.n(null);
        this.f41955e.e().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f41959i = true;
    }

    public void A() {
        this.f41956f.h().subscribe();
    }

    public void B(IotClientBean iotClientBean) {
        this.f41955e.x(iotClientBean).J0();
    }

    public void C() {
        this.f41957g.clear();
        this.f41957g.addAll(p(this.f41997c.getAddedIoTDeviceIdList()));
    }

    public boolean D() {
        return this.f41956f.f();
    }

    public boolean E() {
        return this.f41959i;
    }

    public io.reactivex.a K(List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : list) {
            for (IotClientBean next2 : this.f41955e.o()) {
                if (next.getIot_client_id().equals(next2.getIot_client_id())) {
                    next2.setName(next.getName());
                    arrayList.add(next2);
                }
            }
        }
        return this.f41955e.h(arrayList).O(new s1(this));
    }

    public void L(List<IotInfoBean> list, List<IotClientBean> list2) {
        this.f41959i = false;
        io.reactivex.a.l0(N(list), K(list2)).L(new v1(this)).J0();
    }

    public void M(boolean z10) {
        (z10 ? this.f41962l : this.f41961k).n(null);
    }

    public io.reactivex.a N(List<IotInfoBean> list) {
        return this.f41956f.g(list, (List<? extends IotInfoBean>) null, (List<? extends IoTClientSpaceBean>) null).O(new w1(this));
    }

    public void O(List<SpaceBean> list) {
        Collections.sort(list, new u1());
    }

    public void P(IotClientBean iotClientBean) {
        for (IotClientBean next : this.f41957g) {
            if (Objects.equals(next.getIot_client_id(), iotClientBean.getIot_client_id())) {
                next.setName(iotClientBean.getName());
                next.setSpace_id(iotClientBean.getSpace_id());
                this.f41958h.add(next);
            }
        }
    }

    public List<IotClientBean> p(List<IotClientBean> list) {
        ArrayList arrayList = new ArrayList();
        List<IotClientBean> o10 = this.f41955e.o();
        HashMap hashMap = new HashMap();
        for (IotClientBean next : o10) {
            hashMap.put(next.getIot_client_id(), next);
        }
        for (IotClientBean next2 : list) {
            if (((IotClientBean) hashMap.get(next2.getIot_client_id())) != null) {
                arrayList.add(next2);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> q() {
        return this.f41957g;
    }

    public LiveData<List<SpaceBean>> r() {
        return r0.b(this.f41956f.b(), new t1());
    }

    public int s(IotClientBean iotClientBean) {
        return (iotClientBean != null && iotClientBean.getModule() == EnumIotModuleType.TPRA) ? 31 : 32;
    }

    public String t(String str, Context context) {
        return com.tplink.apps.feature.smart.onboarding.util.a.d(context, str, this.f41956f.d());
    }

    public List<SpaceBean> u() {
        return this.f41956f.d();
    }

    public int v() {
        return this.f41956f.c();
    }

    public List<IotClientBean> w() {
        return this.f41958h;
    }

    public LiveData<Void> x() {
        return this.f41962l;
    }

    public LiveData<Void> y() {
        return this.f41960j;
    }

    public LiveData<Void> z() {
        return this.f41961k;
    }
}
