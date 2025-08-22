package com.tplink.tpm5.component.more.hybridmesh.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshComponentBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshDeviceBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import io.reactivex.a;
import io.reactivex.q;
import io.reactivex.z;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public class g extends j {

    /* renamed from: h  reason: collision with root package name */
    private HybridMeshInfoBean f63115h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<HybridMeshInfoBean> f63116i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<HybridMeshComponentBean> f63117j = new f0<>();

    protected g(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public void Y(HybridMeshInfoBean hybridMeshInfoBean) {
        this.f63115h = hybridMeshInfoBean;
        this.f63116i.n(hybridMeshInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(Throwable th2) throws Exception {
        this.f63116i.n(this.f63115h);
    }

    /* access modifiers changed from: private */
    /* renamed from: f0 */
    public void d0(HybridMeshInfoBean hybridMeshInfoBean) {
        if (hybridMeshInfoBean != null) {
            if (this.f63115h == null) {
                this.f63115h = new HybridMeshInfoBean();
            }
            if (hybridMeshInfoBean.getEnable() != null) {
                this.f63115h.setEnable(hybridMeshInfoBean.getEnable());
            }
            if (hybridMeshInfoBean.getDeviceId() != null) {
                this.f63115h.setDeviceId(hybridMeshInfoBean.getDeviceId());
            }
        }
        this.f63116i.n(this.f63115h);
    }

    public LiveData<HybridMeshComponentBean> V() {
        return this.f63117j;
    }

    public z<HybridMeshComponentBean> W() {
        q<R> postRequestForGet = postRequestForGet(r.G5, null, HybridMeshComponentBean.class);
        f0<HybridMeshComponentBean> f0Var = this.f63117j;
        Objects.requireNonNull(f0Var);
        return postRequestForGet.V(new e(f0Var)).N1();
    }

    public z<HybridMeshInfoBean> X() {
        return postRequestForGet(r.E5, null, HybridMeshInfoBean.class).V(new c(this)).S(new d(this)).N1();
    }

    public LiveData<HybridMeshInfoBean> Z() {
        return this.f63116i;
    }

    public boolean a0() {
        HybridMeshInfoBean f10 = this.f63116i.f();
        HybridMeshComponentBean f11 = this.f63117j.f();
        if (f10 == null || f11 == null) {
            return ((c) this.networkContext).G4();
        }
        Map enumMap = new EnumMap(EnumComponent.class);
        if (!(f10.getDeviceId() == null || f11.getDeviceList() == null || f11.getDeviceList().isEmpty())) {
            for (HybridMeshDeviceBean next : f11.getDeviceList()) {
                if (next.getDeviceId() != null && next.getDeviceId().equals(f10.getDeviceId())) {
                    enumMap = next.getBackupComponentVersionMap();
                }
            }
        }
        Integer num = (Integer) enumMap.get(EnumComponent.HY_SMS);
        return num != null && num.intValue() >= 2;
    }

    public boolean b0() {
        if (this.f63116i.f() == null) {
            return false;
        }
        return this.f63116i.f().isEnable();
    }

    public a e0(HybridMeshInfoBean hybridMeshInfoBean) {
        return postRequestForSet(r.F5, hybridMeshInfoBean, Boolean.class).t0().M(new f(this, hybridMeshInfoBean));
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return "HyOfflineDetectionModel";
    }

    /* access modifiers changed from: protected */
    public short r() {
        return r.H5;
    }

    /* access modifiers changed from: protected */
    public short s() {
        return r.I5;
    }
}
