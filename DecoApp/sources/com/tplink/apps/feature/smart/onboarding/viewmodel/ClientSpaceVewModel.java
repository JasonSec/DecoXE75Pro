package com.tplink.apps.feature.smart.onboarding.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.space.IoTClientSpaceBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.onboarding.bean.analysis.DeviceInfoBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.a;
import k5.b;
import k5.c;

@HiltViewModel
public class ClientSpaceVewModel extends BaseSavedStateViewModel {

    /* renamed from: h  reason: collision with root package name */
    public static final int f41870h = 64;

    /* renamed from: c  reason: collision with root package name */
    private a f41871c;

    /* renamed from: d  reason: collision with root package name */
    private c f41872d;

    /* renamed from: e  reason: collision with root package name */
    private b f41873e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<List<SpaceBean>> f41874f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f41875g = new f0<>();

    @Inject
    public ClientSpaceVewModel(m0 m0Var, a aVar, c cVar, b bVar) {
        super(m0Var);
        this.f41871c = aVar;
        this.f41872d = cVar;
        this.f41873e = bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        this.f41874f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f41874f.n(null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List C(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((j5.a) kVar.c()).b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f41875g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f41875g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 y(Long l10) throws Exception {
        return this.f41872d.h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(j5.a aVar) throws Exception {
        p();
        this.f41874f.n(aVar.b());
    }

    public void G(String str) {
        this.f41872d.e(str).M(new c(this)).O(new d(this)).J0();
    }

    public void H(List<IotInfoBean> list, List<IotInfoBean> list2, List<DeviceInfoBean> list3) {
        this.f41872d.g(list, (List<? extends IotInfoBean>) null, (List<? extends IoTClientSpaceBean>) null).J0();
    }

    public void I(List<SpaceBean> list) {
        Collections.sort(list, new a());
    }

    public void o(SpaceBean spaceBean) {
        this.f41872d.a(spaceBean).o(z.timer(1, TimeUnit.SECONDS).flatMap(new e(this))).doOnNext(new f(this)).doOnError(new g(this)).doOnDispose(new h(this)).subscribe();
    }

    public void p() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(io.reactivex.a.Z(this.f41871c.g()));
        arrayList.add(io.reactivex.a.Z(this.f41873e.a()));
        io.reactivex.a.m0(arrayList).J0();
    }

    public LiveData<List<SpaceBean>> q() {
        return r0.b(this.f41872d.b(), new b());
    }

    public List<SpaceBean> r() {
        return this.f41872d.d();
    }

    public int s() {
        return this.f41872d.c();
    }

    public LiveData<Boolean> t() {
        return this.f41875g;
    }

    public void u() {
        this.f41872d.h().subscribe();
    }

    public LiveData<List<SpaceBean>> v() {
        return this.f41874f;
    }

    public boolean w() {
        return this.f41873e.x();
    }

    public boolean x() {
        return this.f41872d.f();
    }
}
