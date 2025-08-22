package com.tplink.tpm5.component.dashboard.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.component.core.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mb.d;

public class g1 extends a {

    /* renamed from: c  reason: collision with root package name */
    private final MeshNetworkManager f60988c = ((MeshNetworkManager) c.a(this.f60392b, MeshNetworkManager.class));

    /* renamed from: d  reason: collision with root package name */
    private final f0<TDPMeshDevice> f60989d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final io.reactivex.disposables.a f60990e = new io.reactivex.disposables.a();

    public g1(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(TDPMeshDevice tDPMeshDevice) throws Exception {
        if (((TCAccountRepository) c.a(this.f60392b, TCAccountRepository.class)).n5(tDPMeshDevice.getDeviceIdMd5())) {
            this.f60989d.n(tDPMeshDevice);
        }
    }

    public void d() {
        this.f60990e.e();
    }

    public GenericNetwork e() {
        com.tplink.apps.network.manager.context.a U2 = this.f60988c.U2();
        if (U2 == null) {
            return null;
        }
        return U2.u();
    }

    public LiveData<Boolean> f() {
        return this.f60988c.X2();
    }

    public LiveData<TDPMeshDevice> g() {
        return this.f60989d;
    }

    public List<GenericNetwork> h() {
        ArrayList<GenericNetwork> arrayList = new ArrayList<>(this.f60988c.b3());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                it2.remove();
            }
        }
        Boolean f10 = this.f60988c.X2().f();
        if (f10 == null || !f10.booleanValue()) {
            Collections.sort(arrayList, new f1());
        }
        ArrayList arrayList2 = new ArrayList();
        GenericNetwork e10 = e();
        for (GenericNetwork genericNetwork : arrayList) {
            if (genericNetwork != null && !genericNetwork.W(e10)) {
                arrayList2.add(genericNetwork);
            }
        }
        if (e10 != null) {
            arrayList2.add(0, e10);
        }
        return arrayList2;
    }

    public boolean i() {
        com.tplink.apps.network.manager.context.a U2 = this.f60988c.U2();
        return U2 != null && (U2.N() || U2.O());
    }

    public void l() {
        d();
        this.f60990e.b(this.f60988c.R3(getApplication()).doOnNext(new e1(this)).subscribe());
    }

    public String m(GenericNetwork genericNetwork) {
        return this.f60988c.W3(genericNetwork);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        d();
        this.f60990e.e();
        super.onCleared();
    }
}
