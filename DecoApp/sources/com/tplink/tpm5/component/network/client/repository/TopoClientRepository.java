package com.tplink.tpm5.component.network.client.repository;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.repository.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q4.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b-\u0010.J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0002J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\u001e\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\u001e\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0016J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eH\u0016J\n\u0010\u0017\u001a\u00020\u0010*\u00020\u0016J\n\u0010\u0019\u001a\u00020\u0010*\u00020\u0018R\u001a\u0010\u001f\u001a\u00020\u001a8\u0004X\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8DX\u0002¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010(\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u001c\u0010,\u001a\n &*\u0004\u0018\u00010)0)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/tplink/tpm5/component/network/client/repository/TopoClientRepository;", "Lq4/a;", "", "", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBlockBean;", "w", "mac", "B", "u", "ip", "e", "r", "o", "g", "", "v", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "b", "macList", "k", "m", "c", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientBean;", "y", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "z", "Lcom/tplink/libtpnetwork/mesh/context/c;", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "A", "()Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "Lkotlin/p;", "x", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "clientRepository", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "kotlin.jvm.PlatformType", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "ioTDeviceRepository", "Lcom/tplink/tpm5/component/more/camerasecurity/repository/g;", "d", "Lcom/tplink/tpm5/component/more/camerasecurity/repository/g;", "cameraSecurityRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public class TopoClientRepository implements a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f72461a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f72462b = r.a(new TopoClientRepository$clientRepository$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final r f72463c;

    /* renamed from: d  reason: collision with root package name */
    private final g f72464d;

    @Inject
    public TopoClientRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f72461a = cVar;
        this.f72463c = (r) t.a(cVar, r.class);
        this.f72464d = (g) t.a(cVar, g.class);
    }

    private final String B(String str) {
        return str == null || str.length() == 0 ? "" : u.k2(u.k2(str, "-", "", false, 4, (Object) null), ":", "", false, 4, (Object) null);
    }

    private final Map<String, ClientBlockBean> w() {
        List f10 = (x().l1() ? x().X0() : x().g0()).f();
        if (f10 == null) {
            return new HashMap();
        }
        Iterable iterable = f10;
        LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(v.Z(iterable, 10)), 16));
        for (Object next : iterable) {
            String mac = ((ClientBlockBean) next).getMac();
            f0.o(mac, "it.mac");
            linkedHashMap.put(mac, next);
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final c A() {
        return this.f72461a;
    }

    @NotNull
    public List<ClientSampleModel> b() {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        Iterable<ClientBean> iterable = d02;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (ClientBean clientBean : iterable) {
            f0.o(clientBean, "it");
            arrayList.add(y(clientBean));
        }
        return arrayList;
    }

    @NotNull
    public List<ClientSampleModel> c(@Nullable List<String> list) {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            if (list == null || !list.contains(((ClientBean) next).getMac())) {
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

    @Nullable
    public String e(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            return null;
        }
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        for (ClientBean next : d02) {
            boolean z10 = true;
            if (!u.K1(str, next.getMac(), true)) {
                if (str2 == null || !str2.equals(next.getIp())) {
                    z10 = false;
                    continue;
                }
                if (z10) {
                }
            }
            return next.getClientType();
        }
        return null;
    }

    @Nullable
    public String g(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            return null;
        }
        String B = B(str);
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        for (ClientBean next : d02) {
            boolean z10 = true;
            if (!u.K1(B, B(next.getMac()), true)) {
                if (str2 == null || !str2.equals(next.getIp())) {
                    z10 = false;
                    continue;
                }
                if (z10) {
                }
            }
            return next.getName();
        }
        return null;
    }

    @NotNull
    public List<ClientSampleModel> k(@NotNull List<String> list) {
        f0.p(list, "macList");
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            if (list.contains(((ClientBean) next).getMac())) {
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

    @Nullable
    public ClientSampleModel m(@Nullable String str) {
        boolean z10;
        boolean z11;
        ClientBean next;
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        List<IotClientBean> K = this.f72463c.K();
        f0.o(K, "ioTDeviceRepository.allIotDeviceList");
        Iterator<ClientBean> it2 = d02.iterator();
        do {
            z10 = false;
            if (it2.hasNext()) {
                next = it2.next();
                if (str != null && u.K1(str, next.getMac(), true)) {
                    z10 = true;
                    continue;
                }
            } else {
                for (IotClientBean next2 : K) {
                    if (str == null || !u.K1(str, next2.getMac(), true)) {
                        z11 = false;
                        continue;
                    } else {
                        z11 = true;
                        continue;
                    }
                    if (z11) {
                        return z(next2);
                    }
                }
                return null;
            }
        } while (!z10);
        return y(next);
    }

    @Nullable
    public String o(@Nullable String str) {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        for (ClientBean next : d02) {
            boolean z10 = false;
            if (str != null && u.K1(str, next.getMac(), true)) {
                z10 = true;
                continue;
            }
            if (z10) {
                return next.getIp();
            }
        }
        return null;
    }

    @Nullable
    public String r(@Nullable String str) {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        for (ClientBean next : d02) {
            boolean z10 = false;
            if (str != null && u.K1(str, next.getMac(), true)) {
                z10 = true;
                continue;
            }
            if (z10) {
                return next.getName();
            }
        }
        return null;
    }

    @Nullable
    public String u(@Nullable String str) {
        List<ClientBean> d02 = x().d0();
        f0.o(d02, "clientRepository.allClients");
        for (ClientBean next : d02) {
            boolean z10 = false;
            if (str != null && u.K1(str, next.getMac(), true)) {
                z10 = true;
                continue;
            }
            if (z10) {
                return next.getClientType();
            }
        }
        return null;
    }

    @NotNull
    public List<String> v() {
        List<ClientBean> u02 = x().u0();
        f0.o(u02, "clientRepository.clients");
        Iterable<ClientBean> iterable = u02;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (ClientBean mac : iterable) {
            arrayList.add(mac.getMac());
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final k0 x() {
        Object value = this.f72462b.getValue();
        f0.o(value, "<get-clientRepository>(...)");
        return (k0) value;
    }

    @NotNull
    public final ClientSampleModel y(@NotNull ClientBean clientBean) {
        f0.p(clientBean, "<this>");
        List<String> q10 = this.f72464d.q();
        return l0.c(clientBean, l0.g(w(), clientBean.getMac(), clientBean.isOnline(), x().g1(), x().l1(), clientBean.getLinkedDeviceInfo(), clientBean.getInterfaceType(), false), Boolean.valueOf(q10 != null && q10.contains(clientBean.getMac())), l0.h(clientBean.isOnline(), clientBean.getMac(), clientBean.getIp()), this.f72461a.Q0(), Boolean.valueOf(this.f72461a.R7()));
    }

    @NotNull
    public final ClientSampleModel z(@NotNull IotClientBean iotClientBean) {
        f0.p(iotClientBean, "<this>");
        List<String> q10 = this.f72464d.q();
        String mac = iotClientBean.getMac();
        return l0.a(iotClientBean, mac, l0.g(w(), mac, iotClientBean.isOnline(), x().g1(), x().l1(), x.n(iotClientBean.getLinked_device_info()), iotClientBean.getInterfaceType(), true), Boolean.valueOf(q10 != null && q10.contains(mac)), Boolean.valueOf(this.f72461a.R7()));
    }
}
