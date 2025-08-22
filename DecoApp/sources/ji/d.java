package ji;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.speednegotiation.repository.bo.SpeedNegotiationBean;
import com.tplink.tpm5.component.more.speednegotiation.repository.e;
import io.reactivex.disposables.b;

public class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f67151e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f67152f = new SingleLiveEvent<>();

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(b bVar) throws Exception {
        this.f67152f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() throws Exception {
        this.f67152f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Throwable th2) throws Exception {
        this.f67152f.n(Boolean.FALSE);
    }

    public void f() {
        this.f67151e.i().subscribe();
    }

    public LiveData<k<SpeedNegotiationBean>> g() {
        return this.f67151e.j();
    }

    public boolean h(int i10) {
        k f10 = g().f();
        return f10 == null || f10.c() == null || ((SpeedNegotiationBean) f10.c()).getNegotiationSpeed() != i10;
    }

    public boolean i() {
        return this.f60585c.S7();
    }

    public void m(SpeedNegotiationBean speedNegotiationBean) {
        this.f67151e.o(speedNegotiationBean).R(new a(this)).M(new b(this)).O(new c(this)).J0();
    }
}
