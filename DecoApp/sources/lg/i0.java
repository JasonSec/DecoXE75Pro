package lg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.clientisolation.repository.bo.ClientIsolationBean;
import com.tplink.tpm5.component.more.clientisolation.repository.d;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q4.a;

public class i0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f67247e;

    /* renamed from: f  reason: collision with root package name */
    private final k0 f67248f;

    /* renamed from: g  reason: collision with root package name */
    private final r f67249g;

    /* renamed from: h  reason: collision with root package name */
    private final a f67250h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f67251i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f67252j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final d0<List<kg.a>> f67253k;

    public i0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<kg.a>> d0Var = new d0<>();
        this.f67253k = d0Var;
        this.f67247e = (d) t.a(this.f60585c, d.class);
        k0 k0Var = (k0) t.a(this.f60585c, k0.class);
        this.f67248f = k0Var;
        r rVar = (r) t.a(this.f60585c, r.class);
        this.f67249g = rVar;
        this.f67250h = ClientModule.f72455a.a(this.f60585c);
        d0Var.r(k0Var.m0(), new c0(this));
        d0Var.r(rVar.b0(), new d0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g C(IotClientBean iotClientBean, ClientBean clientBean, Boolean bool) throws Exception {
        if (iotClientBean != null) {
            return this.f67249g.j1(iotClientBean);
        }
        if (clientBean == null) {
            return io.reactivex.a.w();
        }
        clientBean.setEnableIsolation(Boolean.valueOf(!clientBean.isEnableIsolation()));
        return this.f67248f.m2(s(clientBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(b bVar) throws Exception {
        this.f67252j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E() throws Exception {
        this.f67252j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        this.f67252j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(b bVar) throws Exception {
        this.f67252j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() throws Exception {
        this.f67252j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f67252j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J() throws Exception {
        this.f67252j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f67252j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(b bVar) throws Exception {
        this.f67252j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(k kVar) {
        if (kVar != null && kVar.c() != null) {
            W();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(List list) {
        if (list != null) {
            W();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(b bVar) throws Exception {
        this.f67251i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(boolean z10) throws Exception {
        this.f67251i.n(Boolean.TRUE);
        if (z10) {
            u();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f67251i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int R(kg.a aVar, kg.a aVar2) {
        String name = aVar.getName();
        String name2 = aVar2.getName();
        return q7.h(name, aVar.k(), aVar.j(), name2, aVar2.k(), aVar2.j());
    }

    private void W() {
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : this.f67248f.d0()) {
            if (next.isEnableIsolation()) {
                kg.a aVar = new kg.a(next);
                aVar.m(this.f67250h.m(next.getMac()));
                arrayList.add(aVar);
            }
        }
        for (IotClientBean next2 : this.f67249g.K()) {
            if (next2.isEnableIsolation()) {
                kg.a aVar2 = new kg.a(next2);
                aVar2.m(this.f67250h.m(ExtensionsKt.o(next2)));
                arrayList.add(aVar2);
            }
        }
        Collections.sort(arrayList, new v());
        this.f67253k.n(arrayList);
    }

    private List<ClientBean> s(ClientBean clientBean) {
        ArrayList arrayList = new ArrayList();
        ClientBean clientBean2 = this.f67248f.c0().get(clientBean.getMac());
        ClientBean clientBean3 = new ClientBean();
        clientBean3.setMac(clientBean.getMac());
        clientBean3.setEnableIsolation(Boolean.valueOf(clientBean.isEnableIsolation()));
        if (clientBean2 != null) {
            clientBean3.setEnablePriority(clientBean2.isEnablePriority());
            clientBean3.setRemainTime(clientBean2.getRemainTime());
            clientBean3.setSpaceId(clientBean2.getSpaceId());
        }
        arrayList.add(clientBean3);
        return arrayList;
    }

    private void u() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f67248f.l0());
        if (this.f60585c.m5()) {
            arrayList.add(this.f67249g.a0());
        }
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public boolean A() {
        return this.f67247e.j() && this.f67247e.k();
    }

    public boolean B() {
        return this.f60585c.b2();
    }

    public void S(ClientBean clientBean) {
        clientBean.setEnableIsolation(Boolean.valueOf(!clientBean.isEnableIsolation()));
        this.f67248f.m2(s(clientBean)).R(new h0(this)).L0(new t(this), new u(this));
    }

    public void T(IotClientBean iotClientBean) {
        iotClientBean.setEnableIsolation(Boolean.valueOf(!iotClientBean.isEnableIsolation()));
        this.f67249g.n1(iotClientBean).R(new w(this)).L0(new x(this), new y(this));
    }

    public void U(boolean z10) {
        this.f67247e.o(new ClientIsolationBean(z10)).R(new e0(this)).L0(new f0(this, z10), new g0(this));
    }

    public void V() {
        this.f67247e.p();
    }

    public void t(IotClientBean iotClientBean, ClientBean clientBean) {
        this.f67247e.o(new ClientIsolationBean(true)).o(z.just(Boolean.TRUE)).flatMapCompletable(new s(this, iotClientBean, clientBean)).R(new z(this)).L0(new a0(this), new b0(this));
    }

    public void v() {
        this.f67247e.h().subscribe();
    }

    public LiveData<k<ClientIsolationBean>> w() {
        return this.f67247e.i();
    }

    public LiveData<Boolean> x() {
        return this.f67251i;
    }

    public LiveData<List<kg.a>> y() {
        return this.f67253k;
    }

    public LiveData<Boolean> z() {
        return this.f67252j;
    }
}
