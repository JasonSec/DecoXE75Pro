package com.tplink.tpm5.component.network.client.repository;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gm.l;
import io.reactivex.a;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import q4.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J,\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/tpm5/component/network/client/repository/TopoParentalControlsClientRepository;", "Lcom/tplink/tpm5/component/network/client/repository/TopoClientRepository;", "Lq4/d;", "", "ownerId", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "d", "h", "t", "Lio/reactivex/z;", "", "a", "Lkotlin/d1;", "n", "s", "p", "newClientMacList", "oldClientMacList", "Lio/reactivex/a;", "q", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoParentalControlsClientRepository extends TopoClientRepository implements d {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoParentalControlsClientRepository(@NotNull c cVar) {
        super(cVar);
        f0.p(cVar, "networkContext");
    }

    /* access modifiers changed from: private */
    public static final List F(TopoParentalControlsClientRepository topoParentalControlsClientRepository, List list, String str, List list2) {
        f0.p(topoParentalControlsClientRepository, "this$0");
        f0.p(list, "$newClientMacList");
        f0.p(str, "$ownerId");
        f0.p(list2, "$oldClientMacList");
        ArrayList arrayList = new ArrayList();
        Map<String, ClientBean> c02 = topoParentalControlsClientRepository.x().c0();
        f0.o(c02, "clientRepository.allClientWithMacMap");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            ClientBean clientBean = c02.get(str2);
            if (clientBean != null) {
                clientBean.setMac(str2);
                clientBean.setOwnerId(str);
                arrayList.add(clientBean);
            }
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        for (Object next : list2) {
            if (!list.contains((String) next)) {
                arrayList2.add(next);
            }
        }
        for (String str3 : arrayList2) {
            ClientBean clientBean2 = c02.get(str3);
            if (clientBean2 != null) {
                clientBean2.setMac(str3);
                clientBean2.setOwnerId("");
                arrayList.add(clientBean2);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H(TopoParentalControlsClientRepository topoParentalControlsClientRepository) {
        f0.p(topoParentalControlsClientRepository, "this$0");
        topoParentalControlsClientRepository.x().l0().subscribe();
    }

    @NotNull
    public z<Boolean> a() {
        z<Boolean> subscribeOn = x().i1().subscribeOn(b.d());
        f0.o(subscribeOn, "clientRepository.isParen…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public List<ClientSampleModel> d(@NotNull String str) {
        f0.p(str, "ownerId");
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            if (f0.g(str, ((ClientBean) next).getOwnerId())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (ClientBean clientBean : arrayList) {
            f0.o(clientBean, "it");
            arrayList2.add(y(clientBean));
        }
        return arrayList2;
    }

    @NotNull
    public List<ClientSampleModel> h() {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            String ownerId = ((ClientBean) next).getOwnerId();
            if (!(ownerId == null || ownerId.length() == 0)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (ClientBean clientBean : arrayList) {
            f0.o(clientBean, "it");
            arrayList2.add(y(clientBean));
        }
        return arrayList2;
    }

    public void n() {
        x().v2();
    }

    public void p() {
        x().p2();
    }

    @NotNull
    public a q(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2) {
        f0.p(str, "ownerId");
        f0.p(list, "newClientMacList");
        f0.p(list2, "oldClientMacList");
        a ignoreElements = z.fromCallable(new p0(this, list, str, list2)).doOnNext(new q0(new TopoParentalControlsClientRepository$updateProfileClients$2(this))).doFinally(new r0(this)).ignoreElements();
        f0.o(ignoreElements, "override fun updateProfi… }.ignoreElements()\n    }");
        return ignoreElements;
    }

    @NotNull
    public z<Boolean> s() {
        z<Boolean> subscribeOn = x().A0().subscribeOn(b.d());
        f0.o(subscribeOn, "clientRepository.firstRa…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public List<ClientSampleModel> t() {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            String ownerId = ((ClientBean) next).getOwnerId();
            if (ownerId == null || ownerId.length() == 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (ClientBean clientBean : arrayList) {
            f0.o(clientBean, "it");
            arrayList2.add(y(clientBean));
        }
        return arrayList2;
    }
}
