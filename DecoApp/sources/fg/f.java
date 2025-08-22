package fg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.m;
import io.reactivex.disposables.b;

public class f extends h {

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.backhaul.repository.f f66107e = ((com.tplink.tpm5.component.more.backhaul.repository.f) t.a(this.f60585c, com.tplink.tpm5.component.more.backhaul.repository.f.class));

    /* renamed from: f  reason: collision with root package name */
    private final m f66108f = ((m) t.a(this.f60585c, m.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f66109g = new SingleLiveEvent<>();

    public f(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BackhaulOptimizationBean o(k kVar) {
        if (kVar == null) {
            return null;
        }
        return this.f60585c.M2() ? new BackhaulOptimizationBean(BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_DOWN) : (BackhaulOptimizationBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ EcoModeAdvancedBean p(k kVar) {
        if (kVar.c() != null) {
            return (EcoModeAdvancedBean) kVar.c();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(b bVar) throws Exception {
        this.f66109g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Throwable th2) throws Exception {
        this.f66109g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() throws Exception {
        this.f66109g.n(Boolean.TRUE);
    }

    public LiveData<BackhaulOptimizationBean> h() {
        return r0.b(this.f66107e.j(), new d(this));
    }

    public void i() {
        this.f66107e.k().subscribe();
    }

    public LiveData<EcoModeAdvancedBean> j() {
        return r0.b(this.f66108f.w(), new e());
    }

    public LiveData<Boolean> k() {
        return this.f66109g;
    }

    public boolean l() {
        return this.f60585c.w1();
    }

    public boolean m() {
        return this.f60585c.M2();
    }

    public boolean n() {
        return this.f60585c.z3();
    }

    public void t(String str) {
        this.f66107e.q(new BackhaulOptimizationBean(str)).R(new a(this)).O(new b(this)).M(new c(this)).J0();
        sk.c.k().v(a.b.f59264a1, a.C0470a.f59219t5, rd.b.a().z(new BackhaulOptimizationBean.OptimizationInfo(str)));
    }
}
