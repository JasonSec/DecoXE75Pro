package com.tplink.tpm5.component.more.camerasecurity.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraClientBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.LocalOnlyModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import ig.a;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class i0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final g f61820e = ((g) t.a(this.f60585c, g.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f61821f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final r f61822g = ((r) t.a(this.f60585c, r.class));

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f61823h = new SingleLiveEvent2<>();

    /* renamed from: i  reason: collision with root package name */
    private b f61824i = null;

    public i0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61823h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61823h.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(boolean z10) throws Exception {
        this.f61823h.n(0);
        n();
        p.t().Y1(z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(boolean z10, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61823h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61823h.n(1);
        }
        p.t().Y1(z10, false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int D(a aVar, a aVar2) {
        String c10 = aVar.c();
        String c11 = aVar2.c();
        String f10 = aVar.f();
        String f11 = aVar2.f();
        boolean h10 = aVar.h();
        boolean h11 = aVar2.h();
        String e10 = aVar.e();
        String e11 = aVar2.e();
        if (Objects.equals(c10, c11)) {
            return q7.h(f10, h10, e10, f11, h11, e11);
        }
        if ("IP Camera".equals(c11)) {
            return 1;
        }
        if ("IP Camera".equals(c10)) {
            return -1;
        }
        return q7.h(f10, h10, e10, f11, h11, e11);
    }

    private io.reactivex.a G(CameraSecurityBean cameraSecurityBean) {
        return this.f61820e.J(cameraSecurityBean).M(new a0());
    }

    private void J(List<a> list) {
        Collections.sort(list, new d0());
    }

    private void n() {
        b bVar = this.f61824i;
        if (bVar != null) {
            bVar.dispose();
            this.f61824i = null;
        }
        this.f61824i = this.f61820e.k(10).J0();
    }

    private List<CameraClientBean> p(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.l2()) {
            for (ClientBean next : o()) {
                if (list.contains(next.getMac())) {
                    arrayList.add(new CameraClientBean(next.getMac(), next.getName(), next.getClientType()));
                }
            }
        }
        if (this.f60585c.m5()) {
            for (IotClientBean next2 : this.f61822g.w0()) {
                String o10 = ExtensionsKt.o(next2);
                if (o10 != null && !o10.isEmpty() && list.contains(o10)) {
                    arrayList.add(new CameraClientBean(o10, next2.getName(), "iot_device"));
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ LocalOnlyModeBean v(k kVar) {
        if (kVar == null || kVar.c() == null) {
            return null;
        }
        return ((CameraSecurityBean) kVar.c()).getLocalOnlyMode();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(boolean z10, List list) throws Exception {
        this.f61823h.n(0);
        n();
        p.t().Z1(false, z10, list, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(boolean z10, List list, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61823h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61823h.n(1);
        }
        p.t().Z1(false, z10, list, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f61823h.n(0);
        n();
    }

    public void E(List<CameraClientBean> list, boolean z10) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        LocalOnlyModeBean localOnlyModeBean = new LocalOnlyModeBean();
        localOnlyModeBean.setCameraList(list);
        cameraSecurityBean.setLocalOnlyMode(localOnlyModeBean);
        G(cameraSecurityBean).L0(new g0(this, z10, list), new h0(this, z10, list));
    }

    public void F(String str) {
        if (s() != null) {
            ArrayList arrayList = new ArrayList(s());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (Objects.equals(((CameraClientBean) arrayList.get(size)).getMac(), str)) {
                    arrayList.remove(size);
                }
            }
            E(arrayList, false);
        }
    }

    public void H(LocalOnlyModeBean localOnlyModeBean) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        cameraSecurityBean.setLocalOnlyMode(localOnlyModeBean);
        G(cameraSecurityBean).L0(new b0(this), new c0(this));
    }

    public void I(boolean z10) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        LocalOnlyModeBean localOnlyModeBean = new LocalOnlyModeBean();
        localOnlyModeBean.setEnable(Boolean.valueOf(z10));
        cameraSecurityBean.setLocalOnlyMode(localOnlyModeBean);
        G(cameraSecurityBean).L0(new e0(this, z10), new f0(this, z10));
    }

    public void l(List<String> list) {
        List<CameraClientBean> p10 = p(list);
        if (s() != null) {
            p10.addAll(s());
        }
        E(p10, true);
    }

    public void m(List<String> list) {
        List<CameraClientBean> p10 = p(list);
        LocalOnlyModeBean localOnlyModeBean = new LocalOnlyModeBean();
        localOnlyModeBean.setCameraList(p10);
        localOnlyModeBean.setEnable(Boolean.valueOf(!p10.isEmpty()));
        H(localOnlyModeBean);
    }

    public List<ClientBean> o() {
        return this.f61821f.d0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        b bVar = this.f61824i;
        if (bVar != null) {
            bVar.dispose();
            this.f61824i = null;
        }
    }

    public LiveData<Integer> q() {
        return this.f61823h;
    }

    public List<a> r(List<CameraClientBean> list) {
        ArrayList<ClientBean> arrayList = new ArrayList<>(o());
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (CameraClientBean mac : list) {
            arrayList3.add(mac.getMac());
        }
        if (this.f60585c.l2()) {
            for (ClientBean clientBean : arrayList) {
                if (arrayList3.contains(clientBean.getMac())) {
                    arrayList2.add(new a(clientBean.getMac(), clientBean.getName(), clientBean.getClientType(), clientBean.isOnline(), clientBean.getIp()));
                }
            }
        }
        if (this.f60585c.m5()) {
            for (IotClientBean next : this.f61822g.w0()) {
                String o10 = ExtensionsKt.o(next);
                if (o10 != null && !o10.isEmpty() && arrayList3.contains(o10)) {
                    arrayList2.add(new a(o10, next.getName(), "iot_device", next.getInet_status() == x.C(EnumIotInetStatus.ONLINE), x.g(next.getCategory()), next.getSubcategory()));
                }
            }
        }
        J(arrayList2);
        return arrayList2;
    }

    public List<CameraClientBean> s() {
        return this.f61820e.w();
    }

    public LiveData<LocalOnlyModeBean> t() {
        return r0.b(this.f61820e.r(), new z());
    }

    public GenericDevice u() {
        return this.f60585c.j();
    }
}
