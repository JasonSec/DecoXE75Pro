package com.tplink.tpm5.component.smart.client.repository;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q4.c;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\bR#\u0010\u000f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0002¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/TopoIoTClientRepository;", "Lq4/c;", "", "mac", "b", "", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "d", "()Lcom/tplink/tpm5/component/smart/client/repository/r;", "meshIoTClientRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIoTClientRepository implements c {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f79060a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f79061b = r.a(new TopoIoTClientRepository$meshIoTClientRepository$2(this));

    @Inject
    public TopoIoTClientRepository(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        this.f79060a = cVar;
    }

    private final r d() {
        return (r) this.f79061b.getValue();
    }

    @NotNull
    public List<String> a() {
        List<IotClientBean> v02 = d().v0();
        f0.o(v02, "meshIoTClientRepository.onlineIoTClientList");
        Iterable<IotClientBean> iterable = v02;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (IotClientBean mac : iterable) {
            String mac2 = mac.getMac();
            if (mac2 == null) {
                mac2 = "";
            } else {
                f0.o(mac2, "it.getMac() ?: \"\"");
            }
            arrayList.add(mac2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @Nullable
    public String b(@Nullable String str) {
        IotClientBean Z = d().Z(str);
        if (Z != null) {
            return Z.getName();
        }
        return null;
    }
}
