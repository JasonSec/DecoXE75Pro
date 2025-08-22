package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelist;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.apps.data.security.homeshield.repository.m0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AllowedClientBean;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.result.AntivirusWhiteListResult;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.smart.client.repository.r;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010$\u001a\u00020\"¢\u0006\u0004\b6\u00107J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016J\"\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u001e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\u0014\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00150\rH\u0016J\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00150\u0010H\u0016J\u0016\u0010!\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0016R\u0014\u0010$\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R#\u0010*\u001a\n &*\u0004\u0018\u00010%0%8BX\u0002¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)R#\u0010.\u001a\n &*\u0004\u0018\u00010+0+8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b,\u0010-R#\u00102\u001a\n &*\u0004\u0018\u00010/0/8BX\u0002¢\u0006\f\n\u0004\b!\u0010'\u001a\u0004\b0\u00101R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0015038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u00104¨\u00068"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/TopoAntivirusWhitelistRepository;", "Lcom/tplink/apps/data/security/homeshield/repository/m0;", "Lkotlin/d1;", "A", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusSecurityType;", "type", "", "j", "f", "", "throwable", "", "b", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelist;", "g", "Lio/reactivex/z;", "i", "", "", "selectedMacList", "", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusWhitelistClient;", "l", "addList", "Lio/reactivex/a;", "a", "macList", "h", "c", "e", "k", "urls", "d", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/antivirus/avira/reposity/t;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "w", "()Lcom/tplink/tpm5/component/antivirus/avira/reposity/t;", "meshAntivirusRepository", "Lcom/tplink/tpm5/component/network/client/repository/k0;", "x", "()Lcom/tplink/tpm5/component/network/client/repository/k0;", "meshClientRepository", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "y", "()Lcom/tplink/tpm5/component/smart/client/repository/r;", "meshIoTClientRepository", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/f0;", "mAntivirusWebsiteWhiteListData", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoAntivirusWhitelistRepository implements m0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f59713a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f59714b = r.a(new TopoAntivirusWhitelistRepository$meshAntivirusRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f59715c = r.a(new TopoAntivirusWhitelistRepository$meshClientRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f59716d = r.a(new TopoAntivirusWhitelistRepository$meshIoTClientRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<List<String>> f59717e = new f0<>();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59718a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f59718a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.avira.reposity.TopoAntivirusWhitelistRepository.a.<clinit>():void");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoAntivirusWhitelistRepository f59719a;

        public b(TopoAntivirusWhitelistRepository topoAntivirusWhitelistRepository) {
            this.f59719a = topoAntivirusWhitelistRepository;
        }

        public final AntivirusWhitelist apply(AntivirusWhiteListResult antivirusWhiteListResult) {
            AntivirusWhiteListResult antivirusWhiteListResult2 = antivirusWhiteListResult;
            kotlin.jvm.internal.f0.o(antivirusWhiteListResult2, "it");
            Map<String, ClientBean> c02 = this.f59719a.x().c0();
            kotlin.jvm.internal.f0.o(c02, "meshClientRepository.allClientWithMacMap");
            return s0.a(antivirusWhiteListResult2, c02);
        }
    }

    @Inject
    public TopoAntivirusWhitelistRepository(@NotNull c cVar) {
        kotlin.jvm.internal.f0.p(cVar, "networkContext");
        this.f59713a = cVar;
    }

    /* access modifiers changed from: private */
    public final void A() {
        this.f59717e.n(w().I());
    }

    /* access modifiers changed from: private */
    public static final AntivirusWhitelist t(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (AntivirusWhitelist) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List v(TopoAntivirusWhitelistRepository topoAntivirusWhitelistRepository, Set set) {
        String str;
        kotlin.jvm.internal.f0.p(topoAntivirusWhitelistRepository, "this$0");
        kotlin.jvm.internal.f0.p(set, "$selectedMacList");
        List<ClientBean> d02 = topoAntivirusWhitelistRepository.x().d0();
        kotlin.jvm.internal.f0.o(d02, "meshClientRepository.allClients");
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (Object next : d02) {
            if (true ^ set.contains(((ClientBean) next).getMac())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (ClientBean clientBean : arrayList) {
            arrayList2.add(new AntivirusWhitelistClient(clientBean.getMac(), clientBean.getName(), clientBean.getClientType(), false));
        }
        List<IotClientBean> K = topoAntivirusWhitelistRepository.y().K();
        kotlin.jvm.internal.f0.o(K, "meshIoTClientRepository.allIotDeviceList");
        ArrayList<IotClientBean> arrayList3 = new ArrayList<>();
        for (Object next2 : K) {
            if (!set.contains(((IotClientBean) next2).getMac())) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList(v.Z(arrayList3, 10));
        for (IotClientBean iotClientBean : arrayList3) {
            String mac = iotClientBean.getMac();
            String name = iotClientBean.getName();
            EnumIotCategoryType category = iotClientBean.getCategory();
            if (category == null || (str = category.getName()) == null) {
                str = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.ALL.getName();
            }
            arrayList4.add(new AntivirusWhitelistClient(mac, name, str, true));
        }
        return CollectionsKt___CollectionsKt.y4(arrayList2, arrayList4);
    }

    private final t w() {
        return (t) this.f59714b.getValue();
    }

    /* access modifiers changed from: private */
    public final k0 x() {
        return (k0) this.f59715c.getValue();
    }

    private final r y() {
        return (r) this.f59716d.getValue();
    }

    /* access modifiers changed from: private */
    public static final void z(TopoAntivirusWhitelistRepository topoAntivirusWhitelistRepository) {
        kotlin.jvm.internal.f0.p(topoAntivirusWhitelistRepository, "this$0");
        topoAntivirusWhitelistRepository.A();
    }

    @NotNull
    public io.reactivex.a a(@NotNull AntivirusSecurityType antivirusSecurityType, @NotNull List<AntivirusWhitelistClient> list) {
        AllowedClientBean allowedClientBean;
        kotlin.jvm.internal.f0.p(antivirusSecurityType, "type");
        kotlin.jvm.internal.f0.p(list, "addList");
        t w10 = w();
        Iterable<AntivirusWhitelistClient> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (AntivirusWhitelistClient antivirusWhitelistClient : iterable) {
            if (antivirusWhitelistClient.getIot()) {
                String mac = antivirusWhitelistClient.getMac();
                String name = antivirusWhitelistClient.getName();
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType fromString = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.fromString(antivirusWhitelistClient.getType());
                IotClientBean Z = y().Z(antivirusWhitelistClient.getMac());
                allowedClientBean = new AllowedClientBean(mac, name, fromString, Z != null ? Z.getSubcategory() : null);
            } else {
                allowedClientBean = new AllowedClientBean(antivirusWhitelistClient.getMac(), antivirusWhitelistClient.getName(), antivirusWhitelistClient.getType());
            }
            arrayList.add(allowedClientBean);
        }
        io.reactivex.a y10 = w10.y(antivirusSecurityType, arrayList);
        kotlin.jvm.internal.f0.o(y10, "meshAntivirusRepository.…\n            }\n        })");
        return y10;
    }

    public boolean b(@NotNull Throwable th2) {
        kotlin.jvm.internal.f0.p(th2, "throwable");
        return (th2 instanceof TMPException) && ((TMPException) th2).getErrCode() == -6101;
    }

    public int c() {
        return w().Q();
    }

    @NotNull
    public io.reactivex.a d(@NotNull List<String> list) {
        kotlin.jvm.internal.f0.p(list, "urls");
        Iterable iterable = list;
        List<String> I = w().I();
        kotlin.jvm.internal.f0.o(I, "meshAntivirusRepository.…irusWebsiteWhiteListCache");
        List Q5 = CollectionsKt___CollectionsKt.Q5(CollectionsKt___CollectionsKt.q5(iterable, CollectionsKt___CollectionsKt.V5(I)));
        List<String> I2 = w().I();
        kotlin.jvm.internal.f0.o(I2, "meshAntivirusRepository.…irusWebsiteWhiteListCache");
        List Q52 = CollectionsKt___CollectionsKt.Q5(CollectionsKt___CollectionsKt.q5(I2, CollectionsKt___CollectionsKt.V5(iterable)));
        io.reactivex.a M = (Q52.isEmpty() ? io.reactivex.a.w() : w().n0(Q52)).l(Q5.isEmpty() ? io.reactivex.a.w() : w().x(Q5)).M(new o0(this));
        kotlin.jvm.internal.f0.o(M, "if (removeWebsites.isEmp…sWebsiteWhiteListData() }");
        return M;
    }

    @NotNull
    public LiveData<List<String>> e() {
        return this.f59717e;
    }

    public int f(@Nullable AntivirusSecurityType antivirusSecurityType) {
        return w().A(antivirusSecurityType);
    }

    @NotNull
    public LiveData<AntivirusWhitelist> g() {
        LiveData<AntivirusWhiteListResult> R = w().R();
        kotlin.jvm.internal.f0.o(R, "meshAntivirusRepository.whiteListData");
        LiveData<AntivirusWhitelist> b10 = r0.b(R, new b(this));
        kotlin.jvm.internal.f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public io.reactivex.a h(@NotNull AntivirusSecurityType antivirusSecurityType, @NotNull List<String> list) {
        kotlin.jvm.internal.f0.p(antivirusSecurityType, "type");
        kotlin.jvm.internal.f0.p(list, "macList");
        io.reactivex.a o02 = w().o0(antivirusSecurityType, list);
        kotlin.jvm.internal.f0.o(o02, "meshAntivirusRepository.…sWhiteList(type, macList)");
        return o02;
    }

    @NotNull
    public z<AntivirusWhitelist> i() {
        z<R> map = w().J().map(new r0(new TopoAntivirusWhitelistRepository$getAntivirusClientWhiteList$1(this)));
        kotlin.jvm.internal.f0.o(map, "override fun getAntiviru…thMacMap)\n        }\n    }");
        return map;
    }

    public int j(@Nullable AntivirusSecurityType antivirusSecurityType) {
        int i10 = antivirusSecurityType == null ? -1 : a.f59718a[antivirusSecurityType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? w().K() : w().M() : w().L() : w().P();
    }

    @NotNull
    public z<List<String>> k() {
        z<R> map = w().H().map(new q0(new TopoAntivirusWhitelistRepository$getAntivirusWebsiteWhiteList$1(this)));
        kotlin.jvm.internal.f0.o(map, "override fun getAntiviru…eList\n            }\n    }");
        return map;
    }

    @NotNull
    public z<List<AntivirusWhitelistClient>> l(@NotNull Set<String> set) {
        kotlin.jvm.internal.f0.p(set, "selectedMacList");
        z<List<AntivirusWhitelistClient>> fromCallable = z.fromCallable(new p0(this, set));
        kotlin.jvm.internal.f0.o(fromCallable, "fromCallable {\n         …(iotDeviceList)\n        }");
        return fromCallable;
    }
}
