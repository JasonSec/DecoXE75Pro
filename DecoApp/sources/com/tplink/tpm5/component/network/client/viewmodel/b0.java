package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientAccessSetParams;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import q4.a;

public class b0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f72931e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final r f72932f = ((r) t.a(this.f60585c, r.class));

    /* renamed from: g  reason: collision with root package name */
    private final a f72933g = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: h  reason: collision with root package name */
    private boolean f72934h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f72935i = true;

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f72936j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f72937k = new SingleLiveEvent<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Pair<String, Integer>> f72938l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f72939m = new SingleLiveEvent<>();

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f72940n = new SingleLiveEvent<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Integer> f72941o = new f0<>();

    /* renamed from: p  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f72942p = new SingleLiveEvent2<>();

    public b0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0() throws Exception {
        this.f72940n.n(Boolean.TRUE);
        if (this.f72931e.b0().f() == null && this.f72931e.X0().f() == null) {
            O().subscribe();
        }
        if (this.f72931e.g0().f() == null) {
            this.f72931e.k0().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(Throwable th2) throws Exception {
        this.f72940n.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0() throws Exception {
        this.f72936j.n(Boolean.TRUE);
    }

    private void D(boolean z10) {
        this.f72931e.Y().subscribeOn(b.d()).doOnNext(new p(this, z10)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(Throwable th2) throws Exception {
        this.f72936j.n(Boolean.FALSE);
    }

    private List<IotClientBean> V(List<IotClientBean> list, List<ClientBlockBean> list2) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (IotClientBean next : list) {
                Iterator<ClientBlockBean> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    ClientBlockBean next2 = it2.next();
                    if (next2.getMac() != null && next2.getMac().equals(ExtensionsKt.o(next))) {
                        z10 = true;
                        break;
                    }
                }
                if (!z10) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(io.reactivex.disposables.b bVar) throws Exception {
        this.f72940n.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f72940n.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(Throwable th2) throws Exception {
        this.f72940n.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(io.reactivex.disposables.b bVar) throws Exception {
        this.f72937k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0() throws Exception {
        this.f72937k.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(Throwable th2) throws Exception {
        this.f72937k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0() throws Exception {
        this.f72941o.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f72941o.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f72941o.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(boolean z10, Boolean bool) throws Exception {
        boolean equals = Boolean.TRUE.equals(bool);
        this.f72942p.n(Boolean.valueOf(equals && z10));
        if (equals) {
            this.f72931e.c2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r0(AccessControlModeBean accessControlModeBean) throws Exception {
        D(AccessControlModeBean.Mode.BLOCK_LIST.equals(accessControlModeBean.getAccessControlMode()));
        return z.mergeDelayError(O(), (z<?>) this.f72931e.k0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(Boolean bool) throws Exception {
        this.f72934h = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(Boolean bool) throws Exception {
        this.f72935i = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(List list, boolean z10) throws Exception {
        this.f72938l.n(new Pair((String) list.get(0), Integer.valueOf(z10 ? 1 : 2)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0(List list, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f72938l.n(new Pair((String) list.get(0), Integer.valueOf(((TMPException) th2).getErrCode())));
        } else {
            this.f72938l.n(new Pair((String) list.get(0), 3));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(Throwable th2) throws Exception {
        this.f72939m.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(io.reactivex.disposables.b bVar) throws Exception {
        this.f72939m.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0() throws Exception {
        this.f72939m.n(Boolean.TRUE);
        if (this.f72931e.b0().f() == null && this.f72931e.X0().f() == null) {
            O().subscribe();
        }
        if (this.f72931e.g0().f() == null) {
            this.f72931e.k0().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(io.reactivex.disposables.b bVar) throws Exception {
        this.f72940n.n(null);
    }

    public void A(List<ClientBlockBean> list) {
        this.f72931e.U(list).L0(new j(this), new k(this));
    }

    public void B(Context context, List<SelectClientBean> list, boolean z10) {
        boolean z11;
        List<ClientBean> K = K();
        List<IotClientBean> L = L();
        List<ClientBlockBean> S = S();
        if ((K != null && !K.isEmpty()) || (L != null && !L.isEmpty())) {
            ArrayList<ClientBean> arrayList = new ArrayList<>();
            ClientBean clientBean = null;
            if (K != null && !K.isEmpty()) {
                for (ClientBean next : K) {
                    Iterator<ClientBlockBean> it2 = S.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z11 = false;
                            break;
                        }
                        ClientBlockBean next2 = it2.next();
                        if (next2.getMac() != null && next2.getMac().equals(next.getMac())) {
                            z11 = true;
                            break;
                        }
                    }
                    if (!z11) {
                        if (ExtensionsKt.C(context, next.getMac(), next.getIp())) {
                            clientBean = next;
                        } else if ((next.getLinkedDeviceInfo() != null && next.getLinkedDeviceInfo().getConnectionType() != null && com.tplink.tpm5.util.extensions.b.L(next.getLinkedDeviceInfo().getConnectionType())) || !next.isOnline()) {
                            arrayList.add(next);
                        }
                    }
                }
            }
            list.clear();
            for (ClientBean clientBean2 : arrayList) {
                SelectClientBean selectClientBean = new SelectClientBean(clientBean2, this.f72933g.m(clientBean2.getMac()));
                if (z10) {
                    if (this.f72935i) {
                        selectClientBean.setSelected(clientBean2.isOnline());
                    } else {
                        selectClientBean.setSelected(true);
                    }
                }
                list.add(selectClientBean);
            }
            List<IotClientBean> V = V(L, S);
            if (!V.isEmpty()) {
                for (IotClientBean next3 : V) {
                    SelectClientBean selectClientBean2 = new SelectClientBean(next3, this.f72933g.m(ExtensionsKt.o(next3)));
                    if (z10) {
                        if (this.f72935i) {
                            selectClientBean2.setSelected(next3.isOnline());
                        } else {
                            selectClientBean2.setSelected(true);
                        }
                    }
                    list.add(selectClientBean2);
                }
            }
            q7.z(list);
            if (clientBean != null && z10) {
                SelectClientBean selectClientBean3 = new SelectClientBean(clientBean, true, this.f72933g.m(clientBean.getMac()));
                selectClientBean3.setSelected(true);
                list.add(0, selectClientBean3);
            }
        }
    }

    public LiveData<Pair<String, Integer>> C() {
        return this.f72938l;
    }

    public void E() {
        this.f72931e.Z().flatMap(new a0(this)).subscribe();
    }

    public void E0(List<String> list) {
        this.f72931e.Y1(list).J0();
    }

    public LiveData<AccessControlModeBean> F() {
        return this.f72931e.a0();
    }

    public void F0(boolean z10, List<String> list) {
        ClientAccessSetParams clientAccessSetParams = new ClientAccessSetParams();
        clientAccessSetParams.setEnable(z10);
        clientAccessSetParams.setClientList(list);
        this.f72931e.h2(clientAccessSetParams).L0(new y(this, list, z10), new z(this, list));
    }

    public LiveData<Boolean> G() {
        return this.f72937k;
    }

    public void G0(AccessControlModeBean accessControlModeBean) {
        this.f72931e.i2(accessControlModeBean).R(new g(this)).L0(new h(this), new i(this));
    }

    public LiveData<Boolean> H() {
        return this.f72940n;
    }

    public void H0(AccessControlModeBean accessControlModeBean) {
        this.f72931e.i2(accessControlModeBean).R(new v(this)).L0(new w(this), new x(this));
    }

    public Map<String, IotClientBean> I() {
        return this.f72932f.J();
    }

    public void I0() {
        this.f72934h = false;
        this.f72931e.n2();
    }

    public Map<String, ClientBean> J() {
        return this.f72931e.c0();
    }

    public void J0() {
        this.f72935i = false;
        this.f72931e.r2();
    }

    public List<ClientBean> K() {
        return this.f72931e.d0();
    }

    public void K0(List<String> list) {
        this.f72931e.x2(list).L0(new r(this), new s(this));
    }

    public List<IotClientBean> L() {
        return this.f72932f.w0();
    }

    public void L0(List<kj.a> list) {
        for (kj.a next : list) {
            next.h(this.f72933g.m(next.e()));
        }
    }

    public LiveData<Integer> M() {
        return this.f72941o;
    }

    public LiveData<List<ClientAccessBean>> N() {
        return this.f72931e.b0();
    }

    public z<?> O() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f72931e.h0());
        arrayList.add(this.f72931e.t0());
        return z.mergeDelayError(arrayList, 1);
    }

    public LiveData<List<ClientBlockBean>> P() {
        return this.f72931e.X0();
    }

    public LiveData<Boolean> Q() {
        return this.f72942p;
    }

    public List<ClientBlockBean> R() {
        return this.f72931e.x0();
    }

    public List<ClientBlockBean> S() {
        return this.f72931e.y0();
    }

    public void T() {
        this.f72931e.z0().subscribeOn(b.d()).subscribe(new u(this));
    }

    public void U() {
        this.f72931e.C0().subscribeOn(b.d()).subscribe(new o(this));
    }

    public int W() {
        return this.f72931e.M0();
    }

    public int X() {
        return this.f72931e.N0();
    }

    public LiveData<List<ClientBlockBean>> Y() {
        return this.f72931e.g0();
    }

    public LiveData<Boolean> Z() {
        return this.f72939m;
    }

    public LiveData<Boolean> a0() {
        return this.f72936j;
    }

    public boolean b0() {
        boolean z10;
        List f10 = this.f72931e.X0().f();
        List<ClientBean> u02 = this.f72931e.u0();
        if (!(f10 == null || u02 == null)) {
            for (ClientBean next : u02) {
                Iterator it2 = f10.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Objects.equals(((ClientBlockBean) it2.next()).getMac(), next.getMac())) {
                            z10 = false;
                            continue;
                            break;
                        }
                    } else {
                        z10 = true;
                        continue;
                        break;
                    }
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean c0() {
        return this.f72934h;
    }

    public boolean d0() {
        return this.f72935i;
    }

    public boolean e0(Context context) {
        List<ClientBlockBean> f10 = this.f72931e.X0().f();
        if (f10 == null) {
            return false;
        }
        for (ClientBlockBean clientBlockBean : f10) {
            if (ExtensionsKt.C(context, clientBlockBean.getMac(), clientBlockBean.getIp())) {
                return true;
            }
        }
        return false;
    }

    public boolean f0() {
        return this.f60585c.N() || this.f60585c.O();
    }

    public boolean g0(int i10) {
        return S().size() + i10 > this.f72931e.M0();
    }

    public boolean h0() {
        return this.f60585c.c9();
    }

    public void y(List<ClientBlockBean> list) {
        AccessControlModeBean f10 = this.f72931e.a0().f();
        if (f10 == null) {
            f10 = new AccessControlModeBean();
        }
        f10.setAccessControlMode(AccessControlModeBean.Mode.WHITE_LIST);
        f10.setNewDeviceNotify(Boolean.TRUE);
        f10.setGuestNetworkAccess(Boolean.FALSE);
        this.f72931e.O(list).R(new f(this)).l(this.f72931e.i2(f10)).L0(new q(this), new t(this));
    }

    public void z(List<ClientBlockBean> list) {
        this.f72931e.O(list).R(new l(this)).L0(new m(this), new n(this));
    }
}
