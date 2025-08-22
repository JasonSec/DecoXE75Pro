package lg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.clientisolation.repository.bo.ClientIsolationBean;
import com.tplink.tpm5.component.more.clientisolation.repository.d;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.smart.client.repository.r;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;

public class k extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f67255e = ((d) t.a(this.f60585c, d.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f67256f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final r f67257g = ((r) t.a(this.f60585c, r.class));

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f67258h = new f0<>();

    public k(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        this.f67258h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(b bVar) throws Exception {
        this.f67258h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() throws Exception {
        this.f67258h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        this.f67258h.n(Boolean.FALSE);
    }

    private List<ClientBean> m(ClientBean clientBean) {
        ArrayList arrayList = new ArrayList();
        ClientBean clientBean2 = new ClientBean();
        clientBean2.setMac(clientBean.getMac());
        clientBean2.setEnableIsolation(Boolean.TRUE);
        arrayList.add(clientBean2);
        return arrayList;
    }

    private void o() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f67256f.l0());
        if (this.f60585c.m5()) {
            arrayList.add(this.f67257g.a0());
        }
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g u(IotClientBean iotClientBean, ClientBean clientBean, Boolean bool) throws Exception {
        if (iotClientBean != null) {
            iotClientBean.setEnableIsolation(Boolean.valueOf(!iotClientBean.isEnableIsolation()));
            return this.f67257g.n1(iotClientBean);
        } else if (clientBean == null) {
            return a.w();
        } else {
            clientBean.setEnableIsolation(Boolean.valueOf(!clientBean.isEnableIsolation()));
            return this.f67256f.m2(m(clientBean));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(b bVar) throws Exception {
        this.f67258h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() throws Exception {
        this.f67258h.n(Boolean.TRUE);
        o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Throwable th2) throws Exception {
        this.f67258h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(b bVar) throws Exception {
        this.f67258h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f67258h.n(Boolean.TRUE);
    }

    public void E(IotClientBean iotClientBean) {
        this.f67257g.n1(iotClientBean).R(new h(this)).L0(new i(this), new j(this));
    }

    public void F(List<ClientBean> list) {
        this.f67256f.m2(list).R(new e(this)).L0(new f(this), new g(this));
    }

    public void n(IotClientBean iotClientBean, ClientBean clientBean) {
        this.f67255e.o(new ClientIsolationBean(true)).o(z.just(Boolean.TRUE)).flatMapCompletable(new a(this, iotClientBean, clientBean)).R(new b(this)).L0(new c(this), new d(this));
    }

    public void p() {
        this.f67255e.h().subscribe();
    }

    public LiveData<com.tplink.apps.extensions.resource.k<ClientIsolationBean>> q() {
        return this.f67255e.i();
    }

    public LiveData<Boolean> r() {
        return this.f67258h;
    }

    public boolean s() {
        return this.f67255e.j();
    }

    public boolean t() {
        return this.f60585c.b2();
    }
}
