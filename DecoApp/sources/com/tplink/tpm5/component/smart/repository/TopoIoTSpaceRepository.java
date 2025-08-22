package com.tplink.tpm5.component.smart.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.space.IoTClientSpaceBean;
import com.tplink.apps.data.iot.client.model.space.IotInfoBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.smart.space.repository.bo.result.ObtainSpaceResult;
import com.tplink.tpm5.component.smart.space.repository.h;
import gm.l;
import io.reactivex.z;
import j5.a;
import java.util.List;
import javax.inject.Inject;
import k5.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\t\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0018\u00010\u0006H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J@\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\f2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\f2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\fH\u0016R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR#\u0010#\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0002¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIoTSpaceRepository;", "Lk5/c;", "Lcom/tplink/apps/data/iot/client/model/space/SpaceBean;", "spaceBean", "Lio/reactivex/a;", "a", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "Lj5/a;", "b", "Lio/reactivex/z;", "h", "", "d", "", "c", "", "f", "", "spaceId", "e", "Lcom/tplink/apps/data/iot/client/model/space/IotInfoBean;", "iotList", "skipList", "Lcom/tplink/apps/data/iot/client/model/space/IoTClientSpaceBean;", "clientList", "g", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/smart/space/repository/h;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "m", "()Lcom/tplink/tpm5/component/smart/space/repository/h;", "ioTSpaceRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIoTSpaceRepository implements c {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f79201a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f79202b = r.a(new TopoIoTSpaceRepository$ioTSpaceRepository$2(this));

    @Inject
    public TopoIoTSpaceRepository(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        this.f79201a = cVar;
    }

    /* access modifiers changed from: private */
    public static final k l(k kVar) {
        a aVar = null;
        if (kVar.j()) {
            k.a aVar2 = k.f29754e;
            ObtainSpaceResult obtainSpaceResult = (ObtainSpaceResult) kVar.c();
            if (obtainSpaceResult != null) {
                aVar = q0.e(obtainSpaceResult);
            }
            return aVar2.h(aVar, kVar.i());
        }
        k.a aVar3 = k.f29754e;
        ObtainSpaceResult obtainSpaceResult2 = (ObtainSpaceResult) kVar.c();
        if (obtainSpaceResult2 != null) {
            aVar = q0.e(obtainSpaceResult2);
        }
        return aVar3.b(aVar, kVar.d());
    }

    private final h m() {
        return (h) this.f79202b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a n(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (a) lVar.invoke(obj);
    }

    @NotNull
    public io.reactivex.a a(@NotNull SpaceBean spaceBean) {
        f0.p(spaceBean, "spaceBean");
        io.reactivex.a l10 = m().l(q0.d(spaceBean));
        f0.o(l10, "ioTSpaceRepository.addIo…ceBean.asMeshSpaceInfo())");
        return l10;
    }

    @Nullable
    public LiveData<k<a>> b() {
        return r0.b(m().o(), new p0());
    }

    public int c() {
        return m().t();
    }

    @NotNull
    public List<SpaceBean> d() {
        List<com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean> s10 = m().s();
        f0.o(s10, "ioTSpaceRepository.localIotSpaceList");
        return q0.j(s10);
    }

    @NotNull
    public io.reactivex.a e(@Nullable String str) {
        io.reactivex.a G = m().G(str);
        f0.o(G, "ioTSpaceRepository.removeIotSpace(spaceId)");
        return G;
    }

    public boolean f() {
        return m().w();
    }

    @Nullable
    public io.reactivex.a g(@Nullable List<? extends IotInfoBean> list, @Nullable List<? extends IotInfoBean> list2, @Nullable List<? extends IoTClientSpaceBean> list3) {
        return m().K(q0.c(list), q0.c(list2), q0.a(list3));
    }

    @NotNull
    public z<a> h() {
        z<R> map = m().q().map(new o0(TopoIoTSpaceRepository$getIotSpaceList$1.f79203a));
        f0.o(map, "ioTSpaceRepository.iotSp…SpaceInfo()\n            }");
        return map;
    }
}
