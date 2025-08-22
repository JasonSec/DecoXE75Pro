package xh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.pp.repository.bo.AcceptPpInfo;
import com.tplink.tpm5.component.more.pp.repository.e;
import com.tplink.tpm5.component.network.client.repository.k0;
import io.reactivex.disposables.b;

public class g extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f68337e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f68338f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f68339g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f68340h = new SingleLiveEvent2<>();

    public g(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        this.f68340h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(boolean z10) throws Exception {
        this.f68340h.n(Boolean.TRUE);
        this.f68337e.y(z10);
        this.f68338f.l0().subscribe();
        p.t().A0(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        this.f68340h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(b bVar) throws Exception {
        this.f68339g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(AcceptPpInfo acceptPpInfo) throws Exception {
        this.f68339g.n(Boolean.valueOf(acceptPpInfo != null && acceptPpInfo.isAcceptFingPp()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        this.f68339g.n(Boolean.FALSE);
    }

    public void i(boolean z10) {
        this.f68337e.s(new AcceptPpInfo(z10, AcceptPpInfo.PrivacyPolicy.FING)).R(new a(this)).L0(new b(this, z10), new c(this));
    }

    public LiveData<Boolean> j() {
        return this.f68339g;
    }

    public LiveData<Boolean> k() {
        return this.f68340h;
    }

    public void l() {
        this.f68337e.j().doOnSubscribe(new d(this)).subscribe(new e(this), new f(this));
    }

    public boolean m() {
        return this.f60585c.X1();
    }

    public void t() {
        this.f68337e.w(false);
    }
}
