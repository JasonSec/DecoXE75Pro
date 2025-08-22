package com.tplink.tpm5.component.more.macclone.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.macclone.bean.MacCloneClientBean;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneClientListResult;
import com.tplink.tpm5.component.more.macclone.repository.e;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import q4.a;

public class c extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f63799e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f63800f;

    /* renamed from: g  reason: collision with root package name */
    private final a f63801g;

    /* renamed from: h  reason: collision with root package name */
    private final d0<List<MacCloneClientBean>> f63802h;

    public c(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        d0<List<MacCloneClientBean>> d0Var = new d0<>();
        this.f63802h = d0Var;
        e eVar = (e) t.a(this.f60585c, e.class);
        this.f63800f = eVar;
        this.f63801g = ClientModule.f72455a.a(this.f60585c);
        if (this.f60585c.Y5()) {
            d0Var.r(eVar.j(), new a(this));
        } else {
            f();
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList();
        for (ClientBean clientBean : new ArrayList(this.f63799e.d0())) {
            if (this.f60585c.x9(3) || h0.f73000b.equals(clientBean.getInterfaceType()) || h0.f73003e.equals(clientBean.getInterfaceType())) {
                MacCloneClientBean macCloneClientBean = new MacCloneClientBean(clientBean);
                macCloneClientBean.setClientModel(this.f63801g.m(macCloneClientBean.getMac()));
                arrayList.add(macCloneClientBean);
            }
        }
        h(arrayList);
        this.f63802h.q(arrayList);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int g(MacCloneClientBean macCloneClientBean, MacCloneClientBean macCloneClientBean2) {
        String name = macCloneClientBean.getName();
        String name2 = macCloneClientBean2.getName();
        return q7.h(name, macCloneClientBean.isOnline(), macCloneClientBean.getMac(), name2, macCloneClientBean2.isOnline(), macCloneClientBean2.getMac());
    }

    private void h(List<MacCloneClientBean> list) {
        Collections.sort(list, new b());
    }

    /* access modifiers changed from: private */
    public void i(k<MacCloneClientListResult> kVar) {
        ArrayList arrayList = new ArrayList();
        Map<String, ClientBean> c02 = this.f63799e.c0();
        if (!(kVar == null || kVar.c() == null || kVar.c().getClientList() == null)) {
            for (ClientBean next : kVar.c().getClientList()) {
                ClientBean clientBean = c02.get(next.getMac());
                if (clientBean != null) {
                    next = clientBean;
                }
                MacCloneClientBean macCloneClientBean = new MacCloneClientBean(next);
                macCloneClientBean.setClientModel(this.f63801g.m(macCloneClientBean.getMac()));
                arrayList.add(macCloneClientBean);
            }
        }
        h(arrayList);
        this.f63802h.q(arrayList);
    }

    public LiveData<List<MacCloneClientBean>> e() {
        return this.f63802h;
    }
}
