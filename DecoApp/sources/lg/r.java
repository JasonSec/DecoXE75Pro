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
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.viewmodel.h0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import q4.a;

public class r extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f67265e;

    /* renamed from: f  reason: collision with root package name */
    private final com.tplink.tpm5.component.smart.client.repository.r f67266f;

    /* renamed from: g  reason: collision with root package name */
    private final MeshWirelessRepository f67267g;

    /* renamed from: h  reason: collision with root package name */
    private final a f67268h;

    /* renamed from: i  reason: collision with root package name */
    private final d0<List<kg.a>> f67269i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<List<kg.a>> f67270j;

    /* renamed from: k  reason: collision with root package name */
    private final f0<Integer> f67271k = new f0<>();

    public r(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<kg.a>> d0Var = new d0<>();
        this.f67269i = d0Var;
        d0<List<kg.a>> d0Var2 = new d0<>();
        this.f67270j = d0Var2;
        k0 k0Var = (k0) t.a(this.f60585c, k0.class);
        this.f67265e = k0Var;
        com.tplink.tpm5.component.smart.client.repository.r rVar = (com.tplink.tpm5.component.smart.client.repository.r) t.a(this.f60585c, com.tplink.tpm5.component.smart.client.repository.r.class);
        this.f67266f = rVar;
        this.f67267g = (MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class);
        this.f67268h = ClientModule.f72455a.a(this.f60585c);
        d0Var2.r(k0Var.m0(), new n(this));
        d0Var.r(rVar.b0(), new o(this));
    }

    private List<ClientBean> i(List<ClientBean> list) {
        ArrayList arrayList = new ArrayList();
        Map<String, ClientBean> c02 = this.f67265e.c0();
        for (ClientBean next : list) {
            ClientBean clientBean = new ClientBean();
            clientBean.setMac(next.getMac());
            clientBean.setEnableIsolation(Boolean.TRUE);
            ClientBean clientBean2 = c02.get(next.getMac());
            if (clientBean2 != null) {
                clientBean.setEnablePriority(clientBean2.isEnablePriority());
                clientBean.setRemainTime(clientBean2.getRemainTime());
                clientBean.setSpaceId(clientBean2.getSpaceId());
            }
            arrayList.add(clientBean);
        }
        return arrayList;
    }

    private List<IotClientBean> j(List<IotClientBean> list) {
        for (IotClientBean enableIsolation : list) {
            enableIsolation.setEnableIsolation(Boolean.TRUE);
        }
        return list;
    }

    private boolean n() {
        return this.f60585c.q9() && this.f67267g.K0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 o(List list) throws Exception {
        return list.isEmpty() ? z.just(Boolean.TRUE) : this.f67265e.m2(i(list)).o(z.just(Boolean.TRUE));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 p(List list) throws Exception {
        return list.isEmpty() ? z.just(Boolean.TRUE) : this.f67266f.o1(j(list)).o(z.just(Boolean.TRUE));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean q(Boolean bool, Boolean bool2) throws Exception {
        int i10;
        f0<Integer> f0Var;
        if (bool.booleanValue() && bool2.booleanValue()) {
            f0Var = this.f67271k;
            i10 = 0;
        } else if (bool.booleanValue() || bool2.booleanValue()) {
            f0Var = this.f67271k;
            i10 = 1;
        } else {
            f0Var = this.f67271k;
            i10 = -1;
        }
        f0Var.n(Integer.valueOf(i10));
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(b bVar) throws Exception {
        this.f67271k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(k kVar) {
        if (kVar != null && kVar.c() != null) {
            x();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(List list) {
        if (list != null) {
            x();
        }
    }

    private z<Boolean> u(List<ClientBean> list) {
        return z.just(list).flatMap(new q(this)).onErrorReturnItem(Boolean.FALSE);
    }

    private z<Boolean> v(List<IotClientBean> list) {
        return z.just(list).flatMap(new p(this)).onErrorReturnItem(Boolean.FALSE);
    }

    private void x() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean n10 = n();
        for (ClientBean next : this.f67265e.d0()) {
            if (next.isOnline() && !next.isEnableIsolation()) {
                if ("iot".equals(next.getInterfaceType())) {
                    if (n10) {
                        kg.a aVar = new kg.a(next);
                        aVar.m(this.f67268h.m(next.getMac()));
                        arrayList.add(aVar);
                    }
                } else if (h0.f73000b.equals(next.getInterfaceType()) || h0.f73003e.equals(next.getInterfaceType())) {
                    kg.a aVar2 = new kg.a(next);
                    aVar2.m(this.f67268h.m(next.getMac()));
                    arrayList2.add(aVar2);
                }
            }
        }
        for (IotClientBean next2 : this.f67266f.w0()) {
            if (next2.isOnline() && !next2.isEnableIsolation()) {
                if ("iot".equals(next2.getInterfaceType())) {
                    if (n10) {
                        kg.a aVar3 = new kg.a(next2);
                        aVar3.m(this.f67268h.m(ExtensionsKt.o(next2)));
                        arrayList.add(aVar3);
                    }
                } else if (h0.f73000b.equals(next2.getInterfaceType()) || h0.f73003e.equals(next2.getInterfaceType()) || next2.getInterfaceType() == null) {
                    kg.a aVar4 = new kg.a(next2);
                    aVar4.m(this.f67268h.m(ExtensionsKt.o(next2)));
                    arrayList2.add(aVar4);
                }
            }
        }
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        this.f67269i.n(arrayList);
        this.f67270j.n(arrayList2);
    }

    public LiveData<List<kg.a>> k() {
        return this.f67269i;
    }

    public LiveData<List<kg.a>> l() {
        return this.f67270j;
    }

    public LiveData<Integer> m() {
        return this.f67271k;
    }

    public void w(List<IotClientBean> list, List<ClientBean> list2) {
        z.zip(v(list), u(list2), new l(this)).doOnSubscribe(new m(this)).subscribe();
    }
}
