package com.tplink.apps.feature.smart.management.space.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.space.IoTClientSpaceBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.extensions.resource.k;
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
    public static final int f40755h = 64;

    /* renamed from: c  reason: collision with root package name */
    private b f40756c;

    /* renamed from: d  reason: collision with root package name */
    private c f40757d;

    /* renamed from: e  reason: collision with root package name */
    private a f40758e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<List<SpaceBean>> f40759f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f40760g = new f0<>();

    @Inject
    public ClientSpaceVewModel(m0 m0Var, b bVar, c cVar, a aVar) {
        super(m0Var);
        this.f40756c = bVar;
        this.f40757d = cVar;
        this.f40758e = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        this.f40759f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f40759f.n(null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List C(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((j5.a) kVar.c()).b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f40760g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f40760g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 y(Long l10) throws Exception {
        return this.f40757d.h();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(j5.a aVar) throws Exception {
        p();
        this.f40759f.n(aVar.b());
    }

    public void G(String str, String str2) {
        this.f40758e.s(str, str2);
    }

    public void H(String str) {
        this.f40757d.e(str).M(new g(this)).O(new h(this)).J0();
    }

    public void I(List<IotInfoBean> list, List<IotInfoBean> list2, List<IoTClientSpaceBean> list3) {
        this.f40757d.g(list, list2, list3).J0();
    }

    public void J(List<SpaceBean> list) {
        Collections.sort(list, new e());
    }

    public void o(SpaceBean spaceBean) {
        this.f40757d.a(spaceBean).o(z.timer(1, TimeUnit.SECONDS).flatMap(new a(this))).doOnNext(new b(this)).doOnError(new c(this)).doOnDispose(new d(this)).subscribe();
    }

    public void p() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f40758e.g());
        arrayList.add(this.f40756c.a());
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public LiveData<List<SpaceBean>> q() {
        return r0.b(this.f40757d.b(), new f());
    }

    public List<SpaceBean> r() {
        return this.f40757d.d();
    }

    public int s() {
        return this.f40757d.c();
    }

    public LiveData<Boolean> t() {
        return this.f40760g;
    }

    public void u() {
        this.f40757d.h().subscribe();
    }

    public LiveData<List<SpaceBean>> v() {
        return this.f40759f;
    }

    public boolean w() {
        return this.f40756c.x();
    }

    public boolean x() {
        return this.f40757d.f();
    }
}
