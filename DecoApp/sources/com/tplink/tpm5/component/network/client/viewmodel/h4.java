package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import java.util.ArrayList;
import java.util.List;

public class h4 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f73007e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final u0 f73008f = ((u0) t.a(this.f60585c, u0.class));

    /* renamed from: g  reason: collision with root package name */
    private final com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 f73009g = ((com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0) t.a(this.f60585c, com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.class));

    /* renamed from: h  reason: collision with root package name */
    private final n0 f73010h = ((n0) t.a(this.f60585c, n0.class));

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f73011i = new f0<>();

    public h4(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List A(k kVar) {
        if (kVar == null || kVar.c() == null) {
            return null;
        }
        return (List) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(ClientBean clientBean, String str, boolean z10) throws Exception {
        J(clientBean, str, z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(ClientBean clientBean, String str, boolean z10, Throwable th2) throws Exception {
        J(clientBean, str, z10, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f73011i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        f0<Boolean> f0Var;
        Boolean bool;
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3402) {
            f0Var = this.f73011i;
            bool = Boolean.FALSE;
        } else {
            f0Var = this.f73011i;
            bool = null;
        }
        f0Var.n(bool);
    }

    private void J(ClientBean clientBean, String str, boolean z10, boolean z11) {
        clientBean.setInterfaceType(str);
        p.t().g2(clientBean, z10, z11);
    }

    public void F(List<ClientBean> list) {
        this.f73007e.b2(list).J0();
    }

    public void G(ClientBean clientBean) {
        this.f73007e.j2(clientBean);
    }

    public void H(ClientBean clientBean, String str, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(clientBean);
        this.f73007e.m2(arrayList).L0(new c4(this, clientBean, str, z10), new d4(this, clientBean, str, z10));
    }

    public void I(List<ClientBean> list) {
        this.f73007e.m2(list).L0(new f4(this), new g4(this));
    }

    public List<ClientBean> h() {
        return this.f73007e.d0();
    }

    public List<ClientBean> i(boolean z10) {
        return this.f73007e.e0(z10);
    }

    public int j() {
        List<ClientBean> d02 = this.f73007e.d0();
        int i10 = 0;
        if (d02 != null && d02.size() > 0) {
            for (ClientBean next : d02) {
                if (next != null && next.isEnablePriority()) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public ClientBean k(String str) {
        return this.f73007e.c0().get(str);
    }

    public void l() {
        this.f73007e.l0().subscribe();
    }

    public LiveData<List<ClientBean>> m() {
        return r0.b(this.f73007e.m0(), new e4());
    }

    public LiveData<Boolean> n() {
        return this.f73011i;
    }

    public List<ClientSpeedBean> o() {
        return this.f73007e.s0();
    }

    public int p() {
        int O0 = this.f73007e.O0();
        if (O0 > 0) {
            return O0;
        }
        return 16;
    }

    public List<GenericDevice> q() {
        return this.f60585c.i();
    }

    public String r(ClientBean clientBean) {
        if (this.f60585c.e4() || this.f60585c.d4()) {
            return this.f73010h.r0(clientBean.getOwnerId());
        }
        if (this.f60585c.q1() || this.f60585c.p1()) {
            return this.f73009g.u0(clientBean.getOwnerId());
        }
        OwnerBean E0 = this.f73008f.E0(clientBean.getOwnerId());
        return E0 == null ? "" : E0.getName();
    }

    public boolean s() {
        return this.f60585c.n2(2);
    }

    public boolean t() {
        return this.f60585c.Y1();
    }

    public boolean u() {
        return this.f60585c.c2();
    }

    public boolean v() {
        return this.f60585c.e2();
    }

    public boolean w() {
        return this.f73007e.O0() > 0 || (this.f60585c.B1() && !this.f60585c.d7());
    }

    public boolean x() {
        return this.f60585c.h2();
    }

    public boolean y() {
        return this.f60585c.k2() || this.f60585c.u7();
    }

    public boolean z() {
        return this.f60585c.c7();
    }
}
