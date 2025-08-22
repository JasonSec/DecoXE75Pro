package com.tplink.tpm5.component.network.qos.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.repo.g;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import com.tplink.tpm5.component.network.qos.repository.m;
import io.reactivex.disposables.a;
import io.reactivex.z;
import java.util.ArrayList;

public class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f74647e;

    /* renamed from: f  reason: collision with root package name */
    private final m f74648f;

    /* renamed from: g  reason: collision with root package name */
    private final a f74649g = new a();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f74650h = new SingleLiveEvent<>();

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        g c10 = t.c(this.f60585c);
        this.f74647e = (e) c10.a(this.f60585c, e.class);
        this.f74648f = (m) c10.a(this.f60585c, m.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f74650h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f74650h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public void t() {
        p.t().E1(this.f60585c, this.f74647e.j(), ((k0) t.c(this.f60585c).a(this.f60585c, k0.class)).d0(), this.f74648f.m());
    }

    public QosBean f() {
        return this.f74648f.m();
    }

    public void g() {
        this.f74649g.e();
        ArrayList arrayList = new ArrayList(2);
        if (this.f60585c.d7()) {
            arrayList.add(this.f74648f.o());
        }
        if (this.f60585c.B1() || this.f60585c.j1()) {
            arrayList.add(this.f74647e.i());
        }
        this.f74649g.b(z.mergeDelayError(arrayList, 1).doFinally(new a(this)).subscribe());
    }

    public BandWidthBean h() {
        return this.f74647e.j();
    }

    public LiveData<QosBean> i() {
        return this.f74648f.n();
    }

    public LiveData<k<BandWidthBean>> j() {
        return this.f74647e.m();
    }

    public LiveData<Boolean> k() {
        return this.f74650h;
    }

    public boolean l() {
        if (!this.f60585c.B1()) {
            return true;
        }
        if (h() == null) {
            return false;
        }
        return h().isHasSetBandwidth();
    }

    public boolean m() {
        return this.f60585c.k4();
    }

    public boolean n() {
        return this.f60585c.E1(2);
    }

    public boolean o() {
        return this.f60585c.X7();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f74649g.e();
    }

    public void r() {
        BandWidthBean bandWidthBean;
        if (this.f74647e.m().f() != null && (bandWidthBean = (BandWidthBean) this.f74647e.m().f().c()) != null) {
            bandWidthBean.setEnable(true);
            this.f74647e.r(bandWidthBean).L0(new b(this), new c(this));
        }
    }

    public void s(QosBean qosBean) {
        this.f74648f.x(qosBean).J0();
    }
}
