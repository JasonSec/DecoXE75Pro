package com.tplink.tpm5.component.network.client.viewmodel;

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
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.List;

public class m4 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final n0 f73066e = ((n0) t.a(this.f60585c, n0.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f73067f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f73068g = new f0<>();

    public m4(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private String o(ClientBean clientBean) {
        if (clientBean == null || m().f() == null) {
            return null;
        }
        for (HomeCareOwnerBean next : this.f73066e.E0()) {
            if (clientBean.getOwnerId().equals(next.getOwnerId())) {
                return next.getName();
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(HomeCareOwnerBean homeCareOwnerBean) throws Exception {
        w(homeCareOwnerBean, homeCareOwnerBean.getClientList());
        this.f73068g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Throwable th2) throws Exception {
        this.f73068g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(List list) throws Exception {
        this.f73068g.n(Boolean.TRUE);
        x(o((ClientBean) list.get(0)), (ClientBean) list.get(0), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(List list, Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3402) {
            this.f73068g.n(Boolean.FALSE);
            x(o((ClientBean) list.get(0)), (ClientBean) list.get(0), false);
            return;
        }
        this.f73068g.n(null);
    }

    private void w(HomeCareOwnerBean homeCareOwnerBean, List<String> list) {
        for (String contains : list) {
            ClientBean clientBean = new ClientBean();
            clientBean.setOwnerId(homeCareOwnerBean.getClientList().contains(contains) ? homeCareOwnerBean.getOwnerId() : "");
            this.f73067f.j2(clientBean);
        }
        this.f73067f.l0().subscribe();
    }

    private void x(String str, ClientBean clientBean, boolean z10) {
        p.t().o3(clientBean, str, z10);
    }

    public String g(String str) {
        return this.f73066e.b0(str);
    }

    public List<ClientBean> h() {
        return this.f73067f.d0();
    }

    public LiveData<Boolean> i() {
        return this.f73068g;
    }

    public int j() {
        return this.f73066e.i0();
    }

    public String k(String str) {
        return this.f73066e.j0(str);
    }

    public void l() {
        this.f73066e.G0().subscribe();
    }

    public LiveData<List<HomeCareOwnerBean>> m() {
        return this.f73066e.F0();
    }

    public int n() {
        return this.f73066e.I0();
    }

    public boolean p(HomeCareOwnerBean homeCareOwnerBean, String str) {
        if (homeCareOwnerBean == null || homeCareOwnerBean.getClientList() == null || homeCareOwnerBean.getClientList().isEmpty()) {
            return false;
        }
        List<ClientBean> d02 = this.f73067f.d0();
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : d02) {
            if (!b.M(next, getApplication().getApplicationContext()) && homeCareOwnerBean.getClientList().contains(next.getMac())) {
                arrayList.add(next.getName());
            }
        }
        return arrayList.contains(str);
    }

    public void u(String str, String str2) {
        HomeCareOwnerBean C0 = this.f73066e.C0(str);
        if (C0 == null) {
            this.f73068g.n(Boolean.TRUE);
            return;
        }
        ArrayList arrayList = new ArrayList(C0.getClientList());
        arrayList.remove(str2);
        this.f73066e.O1(new HomeCareOwnerBean(str, (List<String>) arrayList)).L0(new i4(this, C0), new j4(this));
    }

    public void v(List<ClientBean> list) {
        this.f73067f.m2(list).L0(new k4(this, list), new l4(this, list));
    }
}
