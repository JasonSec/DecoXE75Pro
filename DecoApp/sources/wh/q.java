package wh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.more.lan.repository.i;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import com.tplink.tpm5.component.more.portforwarding.repository.e;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.z;
import java.util.Collections;
import org.jetbrains.annotations.NotNull;

public class q extends h {

    /* renamed from: e  reason: collision with root package name */
    private final e f68302e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.ipreservation.repository.h f68303f = ((com.tplink.tpm5.component.more.ipreservation.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.ipreservation.repository.h.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Integer> f68304g = new f0<>();

    public q(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68304g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68304g.n(1);
        }
        P(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(b bVar) throws Exception {
        this.f68304g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() throws Exception {
        this.f68304g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68304g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68304g.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g E(ReservationBean reservationBean) throws Exception {
        return this.f68303f.t() ? a.w() : this.f68303f.j(Collections.singletonList(reservationBean));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ g F(Throwable th2) throws Exception {
        return (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -2402) ? a.T(th2) : a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g G(String str, PortForwardingBean portForwardingBean, Boolean bool) throws Exception {
        return bool.equals(Boolean.TRUE) ? t(str, portForwardingBean.getInternalIp()) : a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(b bVar) throws Exception {
        this.f68304g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f68304g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68304g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68304g.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(b bVar) throws Exception {
        this.f68304g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f68304g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f68304g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f68304g.n(1);
        }
    }

    private void P(boolean z10) {
        if (this.f68302e.n() != null && this.f68302e.n().getPortForwardingList() != null) {
            p.t().n3(this.f68302e.n().getPortForwardingList().size(), z10);
        }
    }

    private a t(String str, String str2) {
        return z.just(new ReservationBean(str2, str)).flatMapCompletable(new c(this)).u0(new d());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(b bVar) throws Exception {
        this.f68304g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f68304g.n(0);
        P(true);
    }

    public void N(String str, PortForwardingBean portForwardingBean) {
        z.just(Boolean.valueOf(str != null)).flatMapCompletable(new j(this, str, portForwardingBean)).l(this.f68302e.t(portForwardingBean)).R(new k(this)).L0(new l(this), new m(this));
    }

    public void O(String str, PortForwardingBean portForwardingBean) {
        this.f68303f.z(portForwardingBean.getInternalIp(), str).l(this.f68302e.t(portForwardingBean)).R(new e(this)).L0(new f(this), new g(this));
    }

    public void r(String str, PortForwardingBean portForwardingBean) {
        t(str, portForwardingBean.getInternalIp()).l(this.f68302e.i(portForwardingBean)).R(new n(this)).L0(new o(this), new p(this));
    }

    public void s(String str, PortForwardingBean portForwardingBean) {
        this.f68303f.z(portForwardingBean.getInternalIp(), str).l(this.f68302e.i(portForwardingBean)).R(new b(this)).L0(new h(this), new i(this));
    }

    public LiveData<Integer> u() {
        return this.f68304g;
    }

    public boolean v() {
        return this.f60585c.U6();
    }

    public boolean w() {
        return this.f60585c.V6();
    }

    public boolean x(String str) {
        if (!vd.b.j(str)) {
            return false;
        }
        return ((i) t.a(this.f60585c, i.class)).s(str);
    }
}
