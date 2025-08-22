package com.tplink.tpm5.component.dashboard.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.a;
import com.tplink.tpm5.component.quicksetup.repository.QuickSetupManager;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import mb.d;
import ol.g;
import yf.e;

public class l1 extends a {

    /* renamed from: k  reason: collision with root package name */
    public static final String f61006k = "ACTION_SCAN_WIFI_PAGE";

    /* renamed from: l  reason: collision with root package name */
    public static final String f61007l = "ACTION_SCAN_LABEL_PAGE";

    /* renamed from: m  reason: collision with root package name */
    private static final Set<String> f61008m = new HashSet();

    /* renamed from: n  reason: collision with root package name */
    private static final Set<String> f61009n = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private final SingleLiveEvent2<String> f61010c = new SingleLiveEvent2<>();

    /* renamed from: d  reason: collision with root package name */
    private final io.reactivex.disposables.a f61011d = new io.reactivex.disposables.a();

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<TDPMeshDevice> f61012e = new SingleLiveEvent2<>();

    /* renamed from: f  reason: collision with root package name */
    private final TssAccountRepository f61013f;

    /* renamed from: g  reason: collision with root package name */
    private final MeshNetworkManager f61014g;

    /* renamed from: h  reason: collision with root package name */
    private final QuickSetupManager f61015h;

    /* renamed from: i  reason: collision with root package name */
    private b f61016i = null;

    /* renamed from: j  reason: collision with root package name */
    private b f61017j = null;

    public l1(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        this.f61014g = (MeshNetworkManager) f.c(dVar).a(MeshNetworkManager.class);
        QuickSetupManager quickSetupManager = (QuickSetupManager) f.c(dVar).a(QuickSetupManager.class);
        this.f61015h = quickSetupManager;
        quickSetupManager.Q2(getApplication());
        this.f61013f = (TssAccountRepository) f.a(this.f60392b, TssAccountRepository.class);
    }

    private void C() {
        if (!m()) {
            G();
            this.f61016i = this.f61015h.t3().map(new j1(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    private void D() {
        b bVar = this.f61017j;
        if (bVar != null && !bVar.isDisposed()) {
            this.f61017j.dispose();
            this.f61017j = null;
        }
    }

    private boolean m() {
        return f61008m.contains(this.f60392b.d().getCloudUserName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean q(Boolean bool) throws Exception {
        return bool.booleanValue() && !p();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean s(rj.b bVar) throws Exception {
        td.a.c("NetworkNoneViewModel scan count = " + bVar.b());
        List<String> O2 = this.f61015h.O2(bVar.c());
        if (!O2.isEmpty()) {
            yf.b.m().n(new yf.a(e.Q, O2), e.f68369b0);
        }
        return Boolean.TRUE;
    }

    private void z() {
        if (!l()) {
            D();
            this.f61017j = this.f61015h.n3().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public void A() {
        C();
        z();
    }

    public void B() {
        F();
        io.reactivex.disposables.a aVar = this.f61011d;
        z<TDPMeshDevice> Y3 = this.f61014g.Y3();
        SingleLiveEvent2<TDPMeshDevice> singleLiveEvent2 = this.f61012e;
        Objects.requireNonNull(singleLiveEvent2);
        aVar.b(Y3.subscribe((g<? super TDPMeshDevice>) new k1(singleLiveEvent2)));
    }

    public void E() {
        G();
        D();
    }

    public void F() {
        this.f61011d.e();
    }

    public void G() {
        b bVar = this.f61016i;
        if (bVar != null && !bVar.isDisposed()) {
            this.f61016i.dispose();
            this.f61016i = null;
        }
    }

    public void H() {
        this.f61015h.v3(getApplication());
    }

    public void I() {
        String str;
        SingleLiveEvent2<String> singleLiveEvent2;
        if (p()) {
            singleLiveEvent2 = this.f61010c;
            str = f61006k;
        } else {
            singleLiveEvent2 = this.f61010c;
            str = f61007l;
        }
        singleLiveEvent2.q(str);
    }

    public void e() {
        this.f61014g.n3().filter(new h1(this)).doOnNext(new i1()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void f() {
        this.f61010c.q(this.f61015h.H2(f61006k));
    }

    public String g() {
        String K2 = this.f61015h.K2();
        return this.f61015h.T2(K2) ? K2 : "";
    }

    public LiveData<TDPMeshDevice> h() {
        return this.f61012e;
    }

    public LiveData<String> i() {
        return this.f61010c;
    }

    public void j() {
        this.f61015h.R2(getApplication(), !l());
    }

    public boolean k() {
        return l() || this.f61015h.L2() == null || this.f61015h.N2() == null;
    }

    public boolean l() {
        return f61009n.contains(this.f60392b.d().getCloudUserName());
    }

    public boolean n() {
        return this.f61015h.M2() == null && this.f61015h.L2() != null;
    }

    public boolean o() {
        return this.f61014g.m3().booleanValue();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        E();
        this.f61015h.l3();
        this.f61015h.clear();
        H();
        this.f61013f.C2();
    }

    public boolean p() {
        return this.f61015h.W2();
    }

    public void t() {
        this.f61013f.a3();
    }

    public void u() {
        f61009n.add(this.f60392b.d().getCloudUserName());
    }

    public void v() {
        f61008m.add(this.f60392b.d().getCloudUserName());
    }

    public void w() {
        this.f61014g.U3();
    }

    public void x() {
        this.f61014g.T3();
    }

    public void y(String str) {
        this.f61013f.Y2(str);
    }
}
