package mh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationListBean;
import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import com.tplink.tpm5.component.more.lan.repository.i;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.s;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class p extends h {

    /* renamed from: e  reason: collision with root package name */
    private final i f67374e = ((i) t.a(this.f60585c, i.class));

    /* renamed from: f  reason: collision with root package name */
    private final s f67375f;

    /* renamed from: g  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.ipreservation.repository.h f67376g;

    /* renamed from: h  reason: collision with root package name */
    private final d0<IPv4WanBean> f67377h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f67378i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private LanIPResult f67379j = null;

    public p(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<IPv4WanBean> d0Var = new d0<>();
        this.f67377h = d0Var;
        s sVar = (s) t.a(this.f60585c, s.class);
        this.f67375f = sVar;
        this.f67376g = (com.tplink.tpm5.component.more.ipreservation.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.ipreservation.repository.h.class);
        d0Var.r(sVar.E(), new h(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LanIPResult B(k kVar) {
        if (kVar == null) {
            return null;
        }
        LanIPResult lanIPResult = (LanIPResult) kVar.c();
        this.f67379j = lanIPResult;
        return lanIPResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List C(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((ReservationListBean) kVar.c()).getReservationList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f67377h.q(((IPv4InfoBean) kVar.c()).getIPv4WanBean());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(LanIPBean lanIPBean, Boolean bool) throws Exception {
        com.tplink.tpm5.component.analysis.p.t().T2(lanIPBean, true);
        this.f67378i.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(LanIPBean lanIPBean, Throwable th2) throws Exception {
        com.tplink.tpm5.component.analysis.p.t().T2(lanIPBean, false);
        this.f67378i.n(Integer.valueOf(th2 instanceof TMPException ? ((TMPException) th2).getErrCode() : 1));
    }

    /* access modifiers changed from: private */
    public void G() {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.T5()) {
            arrayList.add(this.f67374e.o());
        }
        if (this.f60585c.b3()) {
            arrayList.add(this.f67374e.n());
        }
        arrayList.add(this.f67375f.T());
        arrayList.add(((c0) t.a(this.f60585c, c0.class)).L());
        z.mergeDelayError(arrayList).subscribe();
    }

    private z<Boolean> m() {
        return z.intervalRange(0, 30, 0, 1000, TimeUnit.MILLISECONDS).filter(new l(this)).defaultIfEmpty(1L).take(1).flatMap(new m()).filter(new n(this)).defaultIfEmpty(1L).take(1).map(new o());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean x(Long l10) throws Exception {
        return !PlatformUtils.x(getApplication());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z(Long l10) throws Exception {
        return PlatformUtils.t(getApplication());
    }

    public void H(LanIPBean lanIPBean) {
        this.f67374e.C(lanIPBean).M(new i(this)).o(w() ? m() : z.just(Boolean.TRUE)).subscribe(new j(this, lanIPBean), new k(this, lanIPBean));
    }

    public String n() {
        LanIPResult lanIPResult = this.f67379j;
        return (lanIPResult == null || lanIPResult.getLanIPBean() == null) ? "" : this.f67379j.getLanIPBean().getIp();
    }

    public String o() {
        LanIPResult lanIPResult = this.f67379j;
        return (lanIPResult == null || lanIPResult.getLanIPBean() == null) ? "" : this.f67379j.getLanIPBean().getMask();
    }

    public void p() {
        this.f67374e.o().subscribe();
        this.f67375f.T().subscribe();
        this.f67376g.l().subscribe();
    }

    public LiveData<LanIPResult> q() {
        return r0.b(this.f67374e.q(), new f(this));
    }

    public LiveData<Integer> r() {
        return this.f67378i;
    }

    public String s() {
        return ((c) this.f67374e.getNetworkContext()).B();
    }

    public LiveData<List<ReservationBean>> t() {
        return r0.b(this.f67376g.n(), new g());
    }

    public LiveData<IPv4WanBean> u() {
        return this.f67377h;
    }

    public boolean v() {
        return this.f60585c.S5();
    }

    public boolean w() {
        return !((c) this.f67374e.getNetworkContext()).G();
    }
}
