package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.tss.model.a;
import com.tplink.apps.data.tss.repository.TssLocalIntegratedRepository;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.client.repository.bo.params.IotTssParams;
import com.tplink.tpm5.component.smart.client.repository.r;
import gm.l;
import io.reactivex.z;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import yf.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b(\u0010)J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR#\u0010#\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010'\u001a\n \u001e*\u0004\u0018\u00010$0$8BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/repository/TopoTssLocalRepository;", "Lcom/tplink/apps/data/tss/repository/TssLocalIntegratedRepository;", "", "", "l", "Lio/reactivex/z;", "", "e", "", "j", "Lcom/tplink/apps/data/tss/model/a;", "deviceImageResourceParams", "", "k", "Lkotlin/d1;", "b", "Lio/reactivex/a;", "m", "Lcom/tplink/apps/data/tss/model/c;", "params", "Lcom/tplink/apps/data/tss/model/b;", "f", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lyf/b;", "c", "Lyf/b;", "notificationManager", "Lcom/tplink/tpm5/component/smart/tss/repository/MeshTssRepository;", "kotlin.jvm.PlatformType", "d", "Lkotlin/p;", "Q", "()Lcom/tplink/tpm5/component/smart/tss/repository/MeshTssRepository;", "meshTssRepository", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "P", "()Lcom/tplink/tpm5/component/smart/client/repository/r;", "meshIoTDeviceRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;Lyf/b;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoTssLocalRepository extends TssLocalIntegratedRepository {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c f79389b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b f79390c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f79391d = r.a(new TopoTssLocalRepository$meshTssRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f79392e = r.a(new TopoTssLocalRepository$meshIoTDeviceRepository$2(this));

    @Inject
    public TopoTssLocalRepository(@NotNull c cVar, @NotNull b bVar) {
        f0.p(cVar, "networkContext");
        f0.p(bVar, "notificationManager");
        this.f79389b = cVar;
        this.f79390c = bVar;
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.tss.model.b O(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.tss.model.b) lVar.invoke(obj);
    }

    private final r P() {
        return (r) this.f79392e.getValue();
    }

    private final MeshTssRepository Q() {
        return (MeshTssRepository) this.f79391d.getValue();
    }

    /* access modifiers changed from: private */
    public static final List R(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    public void b() {
        this.f79390c.g();
    }

    @NotNull
    public z<List<String>> e() {
        z<R> map = Q().h().map(new d(TopoTssLocalRepository$getTssDevices$1.f79394a));
        f0.o(map, "meshTssRepository.getTss…es().map { it.tssReport }");
        return map;
    }

    @NotNull
    public z<com.tplink.apps.data.tss.model.b> f(@NotNull com.tplink.apps.data.tss.model.c cVar) {
        f0.p(cVar, "params");
        z<R> map = P().o0(new IotTssParams(cVar.e(), cVar.f())).map(new c(TopoTssLocalRepository$getIotTssResult$1.f79393a));
        f0.o(map, "meshIoTDeviceRepository.…sResponse()\n            }");
        return map;
    }

    @NotNull
    public Set<String> j() {
        String mac;
        List<String> I0 = this.f79389b.I0();
        r rVar = (r) t.a(this.f79389b, r.class);
        if (this.f79389b.m5()) {
            for (IotClientBean next : rVar.K()) {
                if (next.isOnline() && (mac = next.getMac()) != null) {
                    I0.add(u.k2(mac, "-", "", false, 4, (Object) null));
                }
            }
        }
        f0.o(I0, "macList");
        return CollectionsKt___CollectionsKt.U5(I0);
    }

    public int k(@NotNull a aVar) {
        f0.p(aVar, "deviceImageResourceParams");
        String h10 = aVar.h();
        if (f0.g(h10, "Deco")) {
            return OnboardingDeviceModel.fromModelOrDefault(aVar.j()).getCategoryImageResource();
        }
        if (!f0.g(h10, "Tapo")) {
            return R.mipmap.ic_device_router;
        }
        IoTOnboardingDeviceModel fromDeviceModel = IoTOnboardingDeviceModel.fromDeviceModel(aVar.j());
        Integer num = null;
        Integer valueOf = fromDeviceModel != null ? Integer.valueOf(fromDeviceModel.getDeviceImageRes()) : null;
        IoTOnboardingDeviceModel fromDeviceType = IoTOnboardingDeviceModel.fromDeviceType(aVar.k());
        if (fromDeviceType != null) {
            num = Integer.valueOf(fromDeviceType.getDeviceImageRes());
        }
        return valueOf != null ? valueOf.intValue() : num != null ? num.intValue() : R.mipmap.ill_tss_default_device_icon;
    }

    @NotNull
    public Set<String> l() {
        return e1.f("Deco");
    }

    @NotNull
    public io.reactivex.a m() {
        io.reactivex.a L1 = P().L1();
        f0.o(L1, "meshIoTDeviceRepository.syncAccountInfo()");
        return L1;
    }
}
