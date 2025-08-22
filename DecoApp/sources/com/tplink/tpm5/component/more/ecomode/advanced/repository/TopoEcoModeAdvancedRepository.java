package com.tplink.tpm5.component.more.ecomode.advanced.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceListResult;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean;
import gm.l;
import io.reactivex.z;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010&\u001a\u00020$¢\u0006\u0004\b-\u0010.J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0016J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0002H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014H\u0016J\u001e\u0010\u001e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001d0\u0014H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u0010\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0017H\u0016J\b\u0010#\u001a\u00020\u0017H\u0016R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010%R#\u0010,\u001a\n (*\u0004\u0018\u00010'0'8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010)\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/TopoEcoModeAdvancedRepository;", "Lr4/a;", "Lio/reactivex/z;", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "r", "modeSettingsInfo", "Lio/reactivex/a;", "j", "Lcom/tplink/apps/data/ecomode/advanced/model/c;", "x", "", "deviceId", "A", "f", "Lcom/tplink/apps/data/ecomode/advanced/model/a;", "ecoModeChangeMode", "y", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "ecoModeSetSchedule", "h", "Landroidx/lifecycle/LiveData;", "p", "q", "", "k", "t", "Lcom/tplink/apps/data/ecomode/advanced/model/b;", "w", "o", "Lkotlin/Pair;", "i", "b", "isExpanded", "Lkotlin/d1;", "c", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/m;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "J", "()Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/m;", "meshEcoModeAdvancedRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoEcoModeAdvancedRepository implements r4.a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f62679a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f62680b = r.a(new TopoEcoModeAdvancedRepository$meshEcoModeAdvancedRepository$2(this));

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        public final Pair<? extends String, ? extends com.tplink.apps.data.ecomode.advanced.model.c> apply(android.util.Pair<String, SavingPowerPeriodBean> pair) {
            SavingPowerPeriodBean savingPowerPeriodBean;
            android.util.Pair pair2 = pair;
            com.tplink.apps.data.ecomode.advanced.model.c cVar = null;
            String str = pair2 != null ? (String) pair2.first : null;
            if (!(pair2 == null || (savingPowerPeriodBean = (SavingPowerPeriodBean) pair2.second) == null)) {
                f0.o(savingPowerPeriodBean, "second");
                cVar = ch.a.g(savingPowerPeriodBean);
            }
            return new Pair<>(str, cVar);
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoEcoModeAdvancedRepository f62681a;

        public b(TopoEcoModeAdvancedRepository topoEcoModeAdvancedRepository) {
            this.f62681a = topoEcoModeAdvancedRepository;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
            r2 = ch.a.d((r2 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean) r2.c()), com.tplink.tpm5.component.more.ecomode.advanced.repository.TopoEcoModeAdvancedRepository.F(r1.f62681a).i());
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean> r2) {
            /*
                r1 = this;
                com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
                if (r2 == 0) goto L_0x001c
                java.lang.Object r2 = r2.c()
                com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean r2 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean) r2
                if (r2 == 0) goto L_0x001c
                com.tplink.tpm5.component.more.ecomode.advanced.repository.TopoEcoModeAdvancedRepository r0 = r1.f62681a
                com.tplink.libtpnetwork.mesh.context.c r0 = r0.f62679a
                java.util.List r0 = r0.i()
                com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r2 = ch.a.d(r2, r0)
                if (r2 != 0) goto L_0x0021
            L_0x001c:
                com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo r2 = new com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo
                r2.<init>()
            L_0x0021:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.advanced.repository.TopoEcoModeAdvancedRepository.b.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
            r8 = ch.a.g((r8 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean) r8.c()));
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.ecomode.advanced.model.c apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean> r8) {
            /*
                r7 = this;
                com.tplink.apps.extensions.resource.k r8 = (com.tplink.apps.extensions.resource.k) r8
                if (r8 == 0) goto L_0x0012
                java.lang.Object r8 = r8.c()
                com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean r8 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean) r8
                if (r8 == 0) goto L_0x0012
                com.tplink.apps.data.ecomode.advanced.model.c r8 = ch.a.g(r8)
                if (r8 != 0) goto L_0x001f
            L_0x0012:
                com.tplink.apps.data.ecomode.advanced.model.c r8 = new com.tplink.apps.data.ecomode.advanced.model.c
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 14
                r6 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6)
            L_0x001f:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.advanced.repository.TopoEcoModeAdvancedRepository.c.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<I, O> implements m.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TopoEcoModeAdvancedRepository f62682a;

        public d(TopoEcoModeAdvancedRepository topoEcoModeAdvancedRepository) {
            this.f62682a = topoEcoModeAdvancedRepository;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
            r2 = ch.a.j((r2 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceListResult) r2.c()), com.tplink.tpm5.component.more.ecomode.advanced.repository.TopoEcoModeAdvancedRepository.F(r1.f62682a).i());
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.ecomode.advanced.model.b apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceListResult> r2) {
            /*
                r1 = this;
                com.tplink.apps.extensions.resource.k r2 = (com.tplink.apps.extensions.resource.k) r2
                if (r2 == 0) goto L_0x001c
                java.lang.Object r2 = r2.c()
                com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceListResult r2 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoDeviceListResult) r2
                if (r2 == 0) goto L_0x001c
                com.tplink.tpm5.component.more.ecomode.advanced.repository.TopoEcoModeAdvancedRepository r0 = r1.f62682a
                com.tplink.libtpnetwork.mesh.context.c r0 = r0.f62679a
                java.util.List r0 = r0.i()
                com.tplink.apps.data.ecomode.advanced.model.b r2 = ch.a.j(r2, r0)
                if (r2 != 0) goto L_0x0026
            L_0x001c:
                com.tplink.apps.data.ecomode.advanced.model.b r2 = new com.tplink.apps.data.ecomode.advanced.model.b
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.<init>(r0)
            L_0x0026:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.advanced.repository.TopoEcoModeAdvancedRepository.d.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Inject
    public TopoEcoModeAdvancedRepository(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        this.f62679a = cVar;
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.ecomode.advanced.model.c G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.ecomode.advanced.model.c) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final EcoModeAdvancedSettingsInfo H(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (EcoModeAdvancedSettingsInfo) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.ecomode.advanced.model.c I(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.ecomode.advanced.model.c) lVar.invoke(obj);
    }

    private final m J() {
        return (m) this.f62680b.getValue();
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.ecomode.advanced.model.b K(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.ecomode.advanced.model.b) lVar.invoke(obj);
    }

    @NotNull
    public z<com.tplink.apps.data.ecomode.advanced.model.c> A(@Nullable String str) {
        z<R> map = J().s(str).map(new o(TopoEcoModeAdvancedRepository$getDeviceEcoModeSavingPeriod$1.f62683a));
        f0.o(map, "meshEcoModeAdvancedRepos…sPeriodResult()\n        }");
        return map;
    }

    public boolean a() {
        return this.f62679a.A3();
    }

    public boolean b() {
        return J().z();
    }

    public void c(boolean z10) {
        m J = J();
        boolean z11 = true;
        if (!z10) {
            z11 = false;
        }
        J.O(z11);
    }

    @NotNull
    public io.reactivex.a f(@Nullable String str) {
        io.reactivex.a aVar;
        String str2;
        if (str == null || str.length() == 0) {
            aVar = J().S();
            str2 = "{\n            meshEcoMod….skipSchedule()\n        }";
        } else {
            aVar = J().R(str);
            str2 = "{\n            meshEcoMod…edule(deviceId)\n        }";
        }
        f0.o(aVar, str2);
        return aVar;
    }

    @NotNull
    public io.reactivex.a h(@NotNull PowerModeBean powerModeBean) {
        f0.p(powerModeBean, "ecoModeSetSchedule");
        io.reactivex.a w10 = io.reactivex.a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    @NotNull
    public LiveData<Pair<String, com.tplink.apps.data.ecomode.advanced.model.c>> i() {
        LiveData<android.util.Pair<String, SavingPowerPeriodBean>> r10 = J().r();
        f0.o(r10, "meshEcoModeAdvancedRepos…ry.deviceSavingPeriodData");
        LiveData<Pair<String, com.tplink.apps.data.ecomode.advanced.model.c>> b10 = r0.b(r10, new a());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public io.reactivex.a j(@NotNull EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        f0.p(ecoModeAdvancedSettingsInfo, "modeSettingsInfo");
        io.reactivex.a P = J().P(ch.a.f(ecoModeAdvancedSettingsInfo));
        f0.o(P, "meshEcoModeAdvancedRepos….asEcoModeModifyParams())");
        return P;
    }

    public boolean k() {
        return true;
    }

    @NotNull
    public LiveData<com.tplink.apps.data.ecomode.advanced.model.b> o() {
        LiveData<k<EcoDeviceListResult>> u10 = J().u();
        f0.o(u10, "meshEcoModeAdvancedRepository.ecoDeviceListResult");
        LiveData<com.tplink.apps.data.ecomode.advanced.model.b> b10 = r0.b(u10, new d(this));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public LiveData<EcoModeAdvancedSettingsInfo> p() {
        LiveData<k<EcoModeAdvancedBean>> w10 = J().w();
        f0.o(w10, "meshEcoModeAdvancedRepos…y.ecoModeAdvancedLiveData");
        LiveData<EcoModeAdvancedSettingsInfo> b10 = r0.b(w10, new b(this));
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public LiveData<com.tplink.apps.data.ecomode.advanced.model.c> q() {
        LiveData<k<SavingPowerPeriodBean>> y10 = J().y();
        f0.o(y10, "meshEcoModeAdvancedRepos…savingPowerPeriodLiveData");
        LiveData<com.tplink.apps.data.ecomode.advanced.model.c> b10 = r0.b(y10, new c());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public z<EcoModeAdvancedSettingsInfo> r() {
        z<R> map = J().v().map(new p(new TopoEcoModeAdvancedRepository$getEcoModeInfo$1(this)));
        f0.o(map, "override fun getEcoModeI…ceList())\n        }\n    }");
        return map;
    }

    public boolean t() {
        return this.f62679a.z3();
    }

    @NotNull
    public z<com.tplink.apps.data.ecomode.advanced.model.b> w() {
        z<R> map = J().t().map(new n(new TopoEcoModeAdvancedRepository$getSupportedEcoDeviceList$1(this)));
        f0.o(map, "override fun getSupporte…ceList())\n        }\n    }");
        return map;
    }

    @NotNull
    public z<com.tplink.apps.data.ecomode.advanced.model.c> x() {
        z<R> map = J().x().map(new q(TopoEcoModeAdvancedRepository$getEcoModeSavingPowerPeriod$1.f62684a));
        f0.o(map, "meshEcoModeAdvancedRepos…sPeriodResult()\n        }");
        return map;
    }

    @NotNull
    public io.reactivex.a y(@NotNull com.tplink.apps.data.ecomode.advanced.model.a aVar) {
        f0.p(aVar, "ecoModeChangeMode");
        io.reactivex.a w10 = io.reactivex.a.w();
        f0.o(w10, "complete()");
        return w10;
    }
}
