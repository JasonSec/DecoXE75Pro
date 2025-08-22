package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import q4.a;

public class g0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f72989e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final r f72990f = ((r) t.a(this.f60585c, r.class));

    /* renamed from: g  reason: collision with root package name */
    private final a f72991g = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f72992h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f72993i = new f0<>();

    public g0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private List<IotClientBean> p(List<IotClientBean> list, List<ClientBlockBean> list2) {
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
    public /* synthetic */ void w() throws Exception {
        this.f72993i.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f72993i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f72993i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() throws Exception {
        this.f72992h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f72992h.n(Boolean.FALSE);
    }

    public void A() {
        this.f72989e.o2();
    }

    public void B(List<String> list) {
        this.f72989e.x2(list).L0(new e0(this), new f0(this));
    }

    public void g(List<ClientBlockBean> list) {
        this.f72989e.U(list).L0(new c0(this), new d0(this));
    }

    public void h(Context context, List<SelectClientBean> list, List<ClientBean> list2) {
        boolean z10;
        List<ClientBlockBean> n10 = n();
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        List<IotClientBean> l10 = l();
        if ((list2 != null && !list2.isEmpty()) || (l10 != null && !l10.isEmpty())) {
            if (list2 != null && !list2.isEmpty()) {
                for (ClientBean next : list2) {
                    Iterator<ClientBlockBean> it2 = n10.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z10 = false;
                            break;
                        }
                        ClientBlockBean next2 = it2.next();
                        if (next2.getMac() != null && next2.getMac().equals(next.getMac())) {
                            z10 = true;
                            break;
                        }
                    }
                    if (!z10 && !ExtensionsKt.C(context, next.getMac(), next.getIp())) {
                        arrayList.add(next);
                    }
                }
            }
            list.clear();
            for (ClientBean clientBean : arrayList) {
                list.add(new SelectClientBean(clientBean, this.f72991g.m(clientBean.getMac())));
            }
            List<IotClientBean> p10 = p(l10, n10);
            if (!p10.isEmpty()) {
                for (IotClientBean next3 : p10) {
                    list.add(new SelectClientBean(next3, this.f72991g.m(ExtensionsKt.o(next3))));
                }
            }
            q7.z(list);
        }
    }

    public Map<String, IotClientBean> i() {
        return this.f72990f.J();
    }

    public Map<String, ClientBean> j() {
        return this.f72989e.c0();
    }

    public List<ClientBean> k() {
        return this.f72989e.d0();
    }

    public List<IotClientBean> l() {
        return this.f72990f.w0();
    }

    public LiveData<Integer> m() {
        return this.f72993i;
    }

    public List<ClientBlockBean> n() {
        return this.f72989e.x0();
    }

    public void o() {
        this.f72989e.k0().subscribe();
    }

    public int q() {
        return this.f72989e.N0();
    }

    public LiveData<List<ClientBlockBean>> r() {
        return this.f72989e.g0();
    }

    public LiveData<Boolean> s() {
        return this.f72992h;
    }

    public boolean t() {
        return this.f60585c.H1();
    }

    public boolean u() {
        return this.f72989e.e1();
    }

    public boolean v(int i10) {
        return n().size() + i10 > this.f72989e.N0();
    }
}
