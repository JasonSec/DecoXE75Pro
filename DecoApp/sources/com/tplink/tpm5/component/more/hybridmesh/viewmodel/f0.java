package com.tplink.tpm5.component.more.hybridmesh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshComponentBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshDeviceBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class f0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final g f63153e;

    /* renamed from: f  reason: collision with root package name */
    private final s1 f63154f;

    /* renamed from: g  reason: collision with root package name */
    private final d0<List<GenericDevice>> f63155g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.lifecycle.f0<Boolean> f63156h = new androidx.lifecycle.f0<>();

    public f0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<GenericDevice>> d0Var = new d0<>();
        this.f63155g = d0Var;
        g gVar = (g) t.a(this.f60585c, g.class);
        this.f63153e = gVar;
        this.f63154f = (s1) t.a(this.f60585c, s1.class);
        d0Var.r(this.f60585c.w(), new d0(this));
        d0Var.r(gVar.V(), new e0(this));
    }

    /* access modifiers changed from: private */
    public void l(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            List<GenericDevice> j10 = genericNetwork.j();
            ArrayList arrayList = new ArrayList();
            if (!(this.f63153e.V().f() == null || this.f63153e.V().f().getDeviceList() == null)) {
                List<HybridMeshDeviceBean> deviceList = this.f63153e.V().f().getDeviceList();
                HashSet hashSet = new HashSet();
                for (HybridMeshDeviceBean deviceId : deviceList) {
                    hashSet.add(deviceId.getDeviceId());
                }
                for (GenericDevice next : j10) {
                    if (hashSet.contains(next.getDeviceId())) {
                        arrayList.add(next);
                    }
                }
            }
            this.f63155g.n(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(HybridMeshComponentBean hybridMeshComponentBean) {
        l(this.f60585c.u());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        this.f63156h.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        this.f63156h.n(Boolean.TRUE);
        this.f63154f.Y0().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        this.f63156h.n(Boolean.FALSE);
    }

    public LiveData<List<GenericDevice>> h() {
        return this.f63155g;
    }

    public String i() {
        if (this.f63153e.Z().f() == null) {
            return null;
        }
        return this.f63153e.Z().f().getDeviceId();
    }

    public void j() {
        this.f63153e.W().subscribe();
    }

    public LiveData<Boolean> k() {
        return this.f63156h;
    }

    public void q(String str) {
        HybridMeshInfoBean hybridMeshInfoBean = new HybridMeshInfoBean();
        hybridMeshInfoBean.setDeviceId(str);
        Boolean bool = Boolean.TRUE;
        hybridMeshInfoBean.setHasSetHybridMesh(bool);
        hybridMeshInfoBean.setEnable(bool);
        this.f63153e.e0(hybridMeshInfoBean).R(new a0(this)).L0(new b0(this), new c0(this));
    }
}
