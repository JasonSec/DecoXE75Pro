package com.tplink.tpm5.component.more.avs.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductVoiceLangParams;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductActionResult;
import com.tplink.tpm5.component.more.avs.repository.c;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import eg.a;
import eg.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class r extends h0 {

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, GenericDevice> f61319m = new HashMap();

    /* renamed from: n  reason: collision with root package name */
    private final HashSet<String> f61320n = new HashSet<>();

    /* renamed from: o  reason: collision with root package name */
    private final d0<List<a>> f61321o;

    /* renamed from: p  reason: collision with root package name */
    private final f0<k<String>> f61322p;

    /* renamed from: q  reason: collision with root package name */
    private final c f61323q;

    /* renamed from: r  reason: collision with root package name */
    private final MeshWirelessRepository f61324r;

    /* renamed from: s  reason: collision with root package name */
    private final c0 f61325s;

    /* renamed from: t  reason: collision with root package name */
    private List<ProductInfoBean> f61326t;

    public r(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        d0<List<a>> d0Var = new d0<>();
        this.f61321o = d0Var;
        this.f61322p = new f0<>();
        this.f61324r = (MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class);
        this.f61325s = (c0) t.a(this.f60585c, c0.class);
        this.f61323q = (c) t.a(this.f60585c, c.class);
        d0Var.r(this.f60585c.w(), new p(this));
        d0Var.r(D(), new q(this));
    }

    private void B0() {
        z.timer(15, TimeUnit.SECONDS).flatMap(new m(this)).subscribe();
    }

    private void G0() {
        ArrayList arrayList = new ArrayList();
        List<ProductInfoBean> list = this.f61326t;
        if (list != null) {
            for (ProductInfoBean next : list) {
                GenericDevice genericDevice = this.f61319m.get(next.getDeviceId());
                if (genericDevice != null) {
                    arrayList.add(new a(next.getDeviceId(), genericDevice, next));
                }
            }
        }
        Collections.sort(arrayList, new i());
        this.f61321o.n(arrayList);
    }

    private void H0() {
        List<ProductInfoBean> list = this.f61326t;
        if (list != null) {
            for (ProductInfoBean next : list) {
                if (ProductInfoBean.AvsStatus.LOGGED.equals(next.getStatus())) {
                    this.f61320n.add(next.getDeviceId());
                }
            }
        }
    }

    private void I0(List<ProductActionResult.ResultBean> list, String str) {
        List<a> f10 = this.f61321o.f();
        if (f10 != null && list != null) {
            for (a aVar : f10) {
                for (ProductActionResult.ResultBean next : list) {
                    if (next.getDeviceId().equals(aVar.b()) && next.getErrorCode() == 0 && aVar.c() != null) {
                        aVar.c().setLang(str);
                    }
                }
            }
            this.f61321o.n(f10);
        }
    }

    /* access modifiers changed from: private */
    public List<b> j0(List<a> list) {
        if (list == null) {
            return null;
        }
        HashSet<String> hashSet = new HashSet<>();
        for (a next : list) {
            if (!(next.c() == null || next.c().getLangList() == null)) {
                hashSet.addAll(next.c().getLangList());
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str : hashSet) {
            ArrayList arrayList2 = new ArrayList();
            for (a next2 : list) {
                if (!(next2.c() == null || next2.c().getLangList() == null || next2.c().getLangList().contains(str) || next2.a() == null)) {
                    arrayList2.add(next2.a().getDeviceNickname());
                }
            }
            arrayList.add(new b(str, arrayList2));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public Boolean p0(List<ProductInfoBean> list) {
        if (list != null) {
            for (ProductInfoBean status : list) {
                if (ProductInfoBean.AvsStatus.LOGGED.equals(status.getStatus())) {
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }

    /* access modifiers changed from: private */
    public void q0(GenericNetwork genericNetwork) {
        this.f61319m.clear();
        if (genericNetwork != null) {
            for (GenericDevice next : genericNetwork.j()) {
                this.f61319m.put(next.getDeviceId(), next);
            }
        }
        G0();
    }

    /* access modifiers changed from: private */
    public void r0(List<ProductInfoBean> list) {
        this.f61326t = list;
        G0();
        H0();
    }

    private void s0(List<ProductActionResult.ResultBean> list) {
        StringBuilder sb2 = new StringBuilder();
        HashMap hashMap = new HashMap();
        List<a> f10 = k0().f();
        if (f10 != null) {
            for (a aVar : f10) {
                if (aVar.a() != null) {
                    hashMap.put(aVar.b(), aVar.a().getDeviceNickname());
                }
            }
        }
        boolean z10 = true;
        for (ProductActionResult.ResultBean next : list) {
            if (next.getErrorCode() == 1) {
                if (!z10) {
                    sb2.append(", ");
                }
                sb2.append((String) hashMap.get(next.getDeviceId()));
                z10 = false;
            }
        }
        if (z10) {
            this.f61322p.n(k.m(null));
        } else {
            this.f61322p.n(k.a(sb2.toString(), (Throwable) null));
        }
    }

    private void t0() {
        this.f61322p.n(k.a(null, (Throwable) null));
    }

    /* access modifiers changed from: private */
    /* renamed from: u0 */
    public void y0(ProductActionResult productActionResult, String str) {
        if (productActionResult == null) {
            return;
        }
        if (productActionResult.getResultList() == null) {
            t0();
            return;
        }
        s0(productActionResult.getResultList());
        I0(productActionResult.getResultList(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 w0(Long l10) throws Exception {
        return this.f61325s.L();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(io.reactivex.disposables.b bVar) throws Exception {
        this.f61322p.n(k.k(null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(Throwable th2) throws Exception {
        t0();
    }

    public void C0() {
        B0();
        y();
        u();
    }

    public void D0(String str, String str2, boolean z10) {
        this.f61323q.v(new ProductVoiceLangParams(str, str2, z10)).doOnSubscribe(new j(this)).subscribe(new k(this, str2), new l(this));
    }

    public void E0(String str) {
        Y(str, !this.f61320n.contains(str));
    }

    public void F0(String str, String str2, String str3) {
        Y(str3, !this.f61320n.contains(str3));
    }

    public LiveData<List<a>> k0() {
        return this.f61321o;
    }

    public LiveData<Boolean> l0() {
        return r0.b(D(), new o(this));
    }

    public LiveData<k<String>> m0() {
        return this.f61322p;
    }

    public LiveData<List<b>> n0() {
        return r0.b(k0(), new n(this));
    }

    public String o0() {
        WirelessHostBean k02 = this.f61324r.k0();
        return k02 != null ? k02.getSsid() : "";
    }

    public boolean v0() {
        return this.f60585c.W0();
    }
}
