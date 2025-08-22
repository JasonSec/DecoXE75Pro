package wh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationListBean;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.result.PortForwardingListResult;
import com.tplink.tpm5.component.more.portforwarding.repository.e;
import io.reactivex.disposables.b;
import io.reactivex.z;
import org.jetbrains.annotations.NotNull;

public class x extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f68319e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.ipreservation.repository.h f68320f = ((com.tplink.tpm5.component.more.ipreservation.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.ipreservation.repository.h.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f68321g = new f0<>();

    public x(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        this.f68321g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        this.f68321g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f68321g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f68321g.n(Boolean.FALSE);
    }

    public void g(PortForwardingBean portForwardingBean) {
        this.f68319e.j(portForwardingBean.getPortForwardingId()).R(new t(this)).N(new u(this)).L0(new v(this), new w(this));
    }

    public LiveData<Boolean> h() {
        return this.f68321g;
    }

    public void i() {
        z.mergeDelayError(this.f68320f.l(), (z<ReservationListBean>) this.f68319e.k()).subscribe();
    }

    public LiveData<k<PortForwardingListResult>> j() {
        return this.f68319e.l();
    }

    public int k() {
        return this.f68319e.m();
    }

    public boolean l() {
        return this.f68319e.o();
    }

    public boolean m() {
        return this.f60585c.W6();
    }
}
