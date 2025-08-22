package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.NetworkSelection;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.NetworkSearchResult;
import com.tplink.tpm5.component.more.cpe.repository.q;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import org.jetbrains.annotations.NotNull;

public class j1 extends h {

    /* renamed from: i  reason: collision with root package name */
    private static final long f62227i = 180000;

    /* renamed from: e  reason: collision with root package name */
    private final q f62228e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<NetworkSearchResult> f62229f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final d0<CpeInternetInfoBean> f62230g;

    /* renamed from: h  reason: collision with root package name */
    private final a f62231h;

    public j1(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<CpeInternetInfoBean> d0Var = new d0<>();
        this.f62230g = d0Var;
        this.f62231h = new a();
        q qVar = (q) t.a(this.f60585c, n());
        this.f62228e = qVar;
        d0Var.r(qVar.G(), new f1(this));
    }

    private void p(String str) {
        this.f62229f.n(new NetworkSearchResult(str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(k kVar) {
        this.f62230g.n(kVar == null ? null : (CpeInternetInfoBean) kVar.c());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r(long j10, NetworkSearchResult networkSearchResult) throws Exception {
        Throwable tPGeneralNetworkException;
        if (!"registering".equals(networkSearchResult.getStatus()) && !"searching".equals(networkSearchResult.getStatus()) && !NetworkSearchResult.NetworkSearchStatus.SAVING.equals(networkSearchResult.getStatus())) {
            this.f62229f.n(networkSearchResult);
            tPGeneralNetworkException = new AppException();
        } else if (System.currentTimeMillis() - j10 <= f62227i) {
            return z.empty();
        } else {
            tPGeneralNetworkException = new TPGeneralNetworkException(-1);
        }
        return z.error(tPGeneralNetworkException);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2) && !(th2 instanceof AppException)) {
            p("failed");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Throwable th2) throws Exception {
        p(NetworkSearchResult.NetworkSearchStatus.REJECTED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(b bVar) throws Exception {
        this.f62229f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Throwable th2) throws Exception {
        p("failed");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(b bVar) throws Exception {
        this.f62229f.n(null);
    }

    private z<Boolean> z() {
        return this.f62228e.S().flatMap(new g1(this, System.currentTimeMillis())).repeatWhen(new h1()).doOnError(new i1(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    public void A(NetworkSelection networkSelection) {
        this.f62231h.b(this.f62228e.V0(networkSelection).O(new c1(this)).o(z()).doOnSubscribe(new d1(this)).subscribe());
    }

    public void B() {
        this.f62231h.b(this.f62228e.X0().O(new a1(this)).o(z()).doOnSubscribe(new b1(this)).subscribe());
    }

    public CpeInternetInfoBean l() {
        return this.f62230g.f();
    }

    public LiveData<CpeInternetInfoBean> m() {
        return this.f62230g;
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> n() {
        return q.class;
    }

    public LiveData<NetworkSearchResult> o() {
        return this.f62229f;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f62231h.e();
    }
}
