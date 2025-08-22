package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010\n\u001a\u00020\t2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002J,\u0010\r\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002JD\u0010\u000f\u001a\u00020\t2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000eH\u0002J0\u0010\u0010\u001a\u00020\t2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016Jd\u0010\u001b\u001a\u00020\t2\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00182\u0018\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00182\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/network/manager/repo/r1;", "Lcom/tplink/apps/network/manager/repo/m1;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "cloudMeshNetworkMap", "localMeshNetworkMap", "accountNetworkMap", "unspecifiedLocalNetworkMap", "Lkotlin/d1;", "i", "networkKey", "meshNetwork", "h", "", "j", "k", "Lcom/tplink/apps/network/manager/repo/n1;", "connectPreference", "l", "filterDeviceKey", "Lio/reactivex/z;", "a", "b", "Lcom/tplink/apps/extensions/resource/k;", "localNetworks", "cloudNetworks", "c", "<init>", "()V", "manager_release"}, k = 1, mv = {1, 7, 1})
public class r1 implements m1 {
    /* access modifiers changed from: private */
    public static final n1 f(r1 r1Var, n1 n1Var, String str) {
        f0.p(r1Var, "this$0");
        f0.p(n1Var, "$connectPreference");
        n1 l10 = r1Var.l(n1Var);
        if (str == null) {
            str = "";
        }
        l10.b(str);
        return l10;
    }

    /* access modifiers changed from: private */
    public static final n1 g(r1 r1Var, n1 n1Var, String str) {
        f0.p(r1Var, "this$0");
        f0.p(n1Var, "$connectPreference");
        n1 l10 = r1Var.l(n1Var);
        if (str == null) {
            str = "";
        }
        l10.a(str);
        return l10;
    }

    private final void h(String str, GenericNetwork genericNetwork, Map<String, GenericNetwork> map) {
        GenericNetwork remove = map.remove(str);
        genericNetwork.c0(remove);
        if (remove == null) {
            String H = genericNetwork.H();
            if (H == null || H.length() == 0) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry next : map.entrySet()) {
                    String str2 = (String) next.getKey();
                    GenericNetwork genericNetwork2 = (GenericNetwork) next.getValue();
                    if (u.u2(str2, str, false, 2, (Object) null)) {
                        genericNetwork.c0(genericNetwork2);
                        arrayList.add(str2);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    map.remove((String) it2.next());
                }
            }
        }
    }

    private final void i(Map<String, GenericNetwork> map, Map<String, GenericNetwork> map2, Map<String, GenericNetwork> map3, Map<String, GenericNetwork> map4) {
        for (Map.Entry next : map2.entrySet()) {
            String str = (String) next.getKey();
            GenericNetwork genericNetwork = (GenericNetwork) next.getValue();
            GenericNetwork genericNetwork2 = map3.get(str);
            if (genericNetwork2 == null && genericNetwork.p() != null) {
                map3.put(str, genericNetwork);
                genericNetwork2 = genericNetwork;
            }
            if (genericNetwork2 != null) {
                h(str, genericNetwork, map);
                genericNetwork2.c0(genericNetwork);
            }
            if (genericNetwork2 == null) {
                map4.put(str, genericNetwork);
            } else {
                map4.remove(str);
            }
        }
        for (Map.Entry next2 : map.entrySet()) {
            String str2 = (String) next2.getKey();
            GenericNetwork genericNetwork3 = (GenericNetwork) next2.getValue();
            if (genericNetwork3.k() > 0) {
                GenericNetwork genericNetwork4 = map3.get(str2);
                if (genericNetwork4 != null) {
                    genericNetwork3.c0(map2.remove(str2));
                    genericNetwork4.c0(genericNetwork3);
                    map4.remove(str2);
                } else {
                    genericNetwork4 = null;
                }
                if (genericNetwork4 == null && genericNetwork3.p() != null) {
                    map3.put(str2, genericNetwork3);
                }
            }
        }
    }

    private final void j(Map<String, GenericNetwork> map, Map<String, GenericNetwork> map2, Map<String, GenericNetwork> map3) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, GenericNetwork> value : map2.entrySet()) {
            for (GenericDevice genericDevice : ((GenericNetwork) value.getValue()).j()) {
                hashMap.put(genericDevice.getDeviceIdMd5(), genericDevice);
            }
        }
        for (Map.Entry<String, GenericNetwork> value2 : map3.entrySet()) {
            GenericNetwork genericNetwork = (GenericNetwork) value2.getValue();
            for (GenericDevice next : genericNetwork.j()) {
                GenericDevice genericDevice2 = (GenericDevice) hashMap.get(next.getDeviceIdMd5());
                if (genericDevice2 == null) {
                    hashMap.put(next.getDeviceIdMd5(), next);
                } else {
                    genericDevice2.setTdpDevice(next.getTdpDevice());
                    genericNetwork.e0(next);
                }
            }
        }
        for (Map.Entry next2 : map.entrySet()) {
            GenericNetwork genericNetwork2 = (GenericNetwork) next2.getValue();
            if (!map2.containsKey((String) next2.getKey())) {
                for (GenericDevice next3 : genericNetwork2.j()) {
                    GenericDevice genericDevice3 = (GenericDevice) hashMap.get(next3.getDeviceIdMd5());
                    if (genericDevice3 != null) {
                        genericDevice3.setCloudDevice(next3.getCloudDevice());
                        genericNetwork2.e0(next3);
                    }
                }
                if (genericNetwork2.k() > 0) {
                    boolean z10 = false;
                    genericNetwork2.h0(genericNetwork2.N().get(0));
                    GenericDevice p10 = genericNetwork2.p();
                    if (p10 != null && !p10.isFeatureInfoEmpty()) {
                        z10 = true;
                    }
                    if (z10) {
                        map2.put(genericNetwork2.K(), genericNetwork2);
                    }
                }
            }
        }
    }

    private final void k(Map<String, GenericNetwork> map, Map<String, GenericNetwork> map2) {
        for (Map.Entry<String, GenericNetwork> value : map2.entrySet()) {
            GenericNetwork genericNetwork = (GenericNetwork) value.getValue();
            if (genericNetwork.k() > 0) {
                genericNetwork.h0(genericNetwork.N().get(0));
                map.put(genericNetwork.K(), genericNetwork);
            }
        }
    }

    @NotNull
    public z<n1> a(@NotNull n1 n1Var, @Nullable String str) {
        f0.p(n1Var, "connectPreference");
        z<n1> fromCallable = z.fromCallable(new q1(this, n1Var, str));
        f0.o(fromCallable, "fromCallable {\n         …    preferences\n        }");
        return fromCallable;
    }

    @NotNull
    public z<n1> b(@NotNull n1 n1Var, @Nullable String str) {
        f0.p(n1Var, "connectPreference");
        z<n1> fromCallable = z.fromCallable(new p1(this, n1Var, str));
        f0.o(fromCallable, "fromCallable {\n         …    preferences\n        }");
        return fromCallable;
    }

    public void c(@NotNull k<Map<String, GenericNetwork>> kVar, @NotNull k<Map<String, GenericNetwork>> kVar2, @NotNull Map<String, GenericNetwork> map, @NotNull Map<String, GenericNetwork> map2) {
        f0.p(kVar, "localNetworks");
        f0.p(kVar2, "cloudNetworks");
        f0.p(map, "accountNetworkMap");
        f0.p(map2, "unspecifiedLocalNetworkMap");
        Map c10 = kVar2.c();
        if (c10 == null) {
            c10 = new HashMap();
        }
        Map c11 = kVar.c();
        if (c11 == null) {
            c11 = new HashMap();
        }
        i(c10, c11, map, map2);
        if (!kVar2.h() && !kVar.h()) {
            Map c12 = kVar2.c();
            if (c12 == null) {
                c12 = new HashMap();
            }
            j(c12, map, map2);
            if (kVar2.g()) {
                k(map, map2);
            }
        }
    }

    @NotNull
    public n1 l(@NotNull n1 n1Var) {
        f0.p(n1Var, "connectPreference");
        return n1Var;
    }
}
