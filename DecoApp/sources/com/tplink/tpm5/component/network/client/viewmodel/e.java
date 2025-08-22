package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.List;

public class e extends h {

    /* renamed from: e  reason: collision with root package name */
    private final f0<Boolean> f72975e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    protected u0 f72976f = ((u0) t.a(this.f60585c, u0.class));

    /* renamed from: g  reason: collision with root package name */
    protected k0 f72977g = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: h  reason: collision with root package name */
    protected NbuHomeCareCloudRepository f72978h = ((NbuHomeCareCloudRepository) c.a(this.f60585c.g(), NbuHomeCareCloudRepository.class));

    public e(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    private String o(ClientBean clientBean) {
        if (clientBean == null || m().f() == null) {
            return null;
        }
        for (OwnerBean next : this.f72976f.X0()) {
            if (clientBean.getOwnerId().equals(next.getOwnerId())) {
                return next.getName();
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(OwnerBean ownerBean) throws Exception {
        w(ownerBean, ownerBean.getClientList());
        this.f72975e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Throwable th2) throws Exception {
        this.f72975e.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(List list) throws Exception {
        this.f72975e.n(Boolean.TRUE);
        x(o((ClientBean) list.get(0)), (ClientBean) list.get(0), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(List list, Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3402) {
            this.f72975e.n(Boolean.FALSE);
            x(o((ClientBean) list.get(0)), (ClientBean) list.get(0), false);
            return;
        }
        this.f72975e.n(null);
    }

    private void w(OwnerBean ownerBean, List<String> list) {
        for (String contains : list) {
            ClientBean clientBean = new ClientBean();
            clientBean.setOwnerId(ownerBean.getClientList().contains(contains) ? ownerBean.getOwnerId() : "");
            this.f72977g.j2(clientBean);
        }
        this.f72977g.l0().subscribe();
    }

    private void x(String str, ClientBean clientBean, boolean z10) {
        p.t().o3(clientBean, str, z10);
    }

    public String g(String str) {
        return this.f72976f.i0(str);
    }

    public List<ClientBean> h() {
        return this.f72977g.d0();
    }

    public LiveData<Boolean> i() {
        return this.f72975e;
    }

    public int j() {
        return this.f72976f.x0();
    }

    public String k(String str) {
        return this.f72976f.y0(str);
    }

    public void l() {
        this.f72976f.Z0().subscribe();
    }

    public LiveData<List<OwnerBean>> m() {
        return this.f72976f.Y0();
    }

    public int n() {
        return this.f72976f.b1();
    }

    public boolean p(OwnerBean ownerBean, String str) {
        if (ownerBean == null || ownerBean.getClientList() == null || ownerBean.getClientList().isEmpty()) {
            return false;
        }
        List<ClientBean> d02 = this.f72977g.d0();
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : d02) {
            if (!b.M(next, getApplication().getApplicationContext()) && ownerBean.getClientList().contains(next.getMac())) {
                arrayList.add(next.getName());
            }
        }
        return arrayList.contains(str);
    }

    public void u(String str, String str2) {
        OwnerBean V0 = this.f72976f.V0(str);
        if (V0 == null) {
            this.f72975e.n(Boolean.TRUE);
            return;
        }
        ArrayList arrayList = new ArrayList(V0.getClientList());
        arrayList.remove(str2);
        this.f72976f.y2(new OwnerBean(str, (List<String>) arrayList)).L0(new c(this, V0), new d(this));
    }

    public void v(List<ClientBean> list) {
        this.f72977g.m2(list).L0(new a(this, list), new b(this, list));
    }
}
