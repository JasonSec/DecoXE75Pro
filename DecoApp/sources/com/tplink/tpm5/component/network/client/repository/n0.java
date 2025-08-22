package com.tplink.tpm5.component.network.client.repository;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import io.reactivex.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import q4.b;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J8\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0007H\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0007H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007H\u0016J\u0016\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0007H\u0016J0\u0010\u0013\u001a\u00020\u00112\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0007H\u0016¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpm5/component/network/client/repository/n0;", "Lcom/tplink/tpm5/component/network/client/repository/TopoClientRepository;", "Lq4/b;", "", "", "", "priorityClients", "", "unPriorityClients", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "D", "mac", "C", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "j", "l", "clientList", "Lio/reactivex/a;", "i", "f", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class n0 extends TopoClientRepository implements b {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public n0(@NotNull c cVar) {
        super(cVar);
        f0.p(cVar, "networkContext");
    }

    private final ClientBean C(String str) {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        for (ClientBean next : d02) {
            boolean z10 = false;
            if (str != null && u.K1(str, next.getMac(), true)) {
                z10 = true;
                continue;
            }
            if (z10) {
                return next;
            }
        }
        return null;
    }

    private final List<ClientBean> D(Map<String, Integer> map, List<String> list) {
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, Integer>> it2 = map.entrySet().iterator();
        while (true) {
            int i10 = -1;
            String str = null;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry next = it2.next();
            ClientBean C = C((String) next.getKey());
            ClientBean clientBean = new ClientBean();
            clientBean.setName(C != null ? C.getName() : null);
            clientBean.setMac(C != null ? C.getMac() : null);
            clientBean.setClientType(C != null ? C.getClientType() : null);
            Integer num = (Integer) next.getValue();
            if (num != null) {
                i10 = num.intValue();
            }
            clientBean.setRemainTime(i10);
            clientBean.setTimePeriod((Integer) next.getValue());
            clientBean.setEnablePriority(true);
            ClientBean C2 = C(C != null ? C.getMac() : null);
            if (C2 != null) {
                str = C2.getSpaceId();
            }
            clientBean.setSpaceId(str);
            arrayList.add(clientBean);
        }
        Iterable<String> iterable = list;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable, 10));
        for (String C3 : iterable) {
            ClientBean C4 = C(C3);
            ClientBean clientBean2 = new ClientBean();
            clientBean2.setName(C4 != null ? C4.getName() : null);
            clientBean2.setMac(C4 != null ? C4.getMac() : null);
            clientBean2.setClientType(C4 != null ? C4.getClientType() : null);
            clientBean2.setRemainTime(-1);
            clientBean2.setTimePeriod(-1);
            clientBean2.setEnablePriority(false);
            ClientBean C5 = C(C4 != null ? C4.getMac() : null);
            clientBean2.setSpaceId(C5 != null ? C5.getSpaceId() : null);
            arrayList2.add(clientBean2);
        }
        return CollectionsKt___CollectionsKt.y4(arrayList, arrayList2);
    }

    @NotNull
    public a f(@NotNull Map<String, Integer> map, @NotNull List<String> list) {
        f0.p(map, "priorityClients");
        f0.p(list, "unPriorityClients");
        a m22 = x().m2(D(map, list));
        f0.o(m22, "clientRepository.setClie…ents, unPriorityClients))");
        return m22;
    }

    @NotNull
    public a i(@NotNull List<ClientSampleModel> list) {
        f0.p(list, v6.a.f35153u);
        a w10 = a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    @NotNull
    public List<ClientSampleModel> j() {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            if (((ClientBean) next).isEnablePriority()) {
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
    public List<ClientSampleModel> l() {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            if (!((ClientBean) next).isEnablePriority()) {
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
