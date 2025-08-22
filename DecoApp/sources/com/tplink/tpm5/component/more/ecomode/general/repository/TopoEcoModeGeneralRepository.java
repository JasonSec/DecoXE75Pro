package com.tplink.tpm5.component.more.ecomode.general.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.ecomode.general.model.LedControlBean;
import com.tplink.apps.data.ecomode.general.model.WifiScheduleBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import com.tplink.tpm5.component.more.led.repository.g;
import com.tplink.tpm5.component.more.wifischedule.repository.e;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gm.l;
import io.reactivex.z;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b:\u0010;J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0010H\u0016J\b\u0010 \u001a\u00020\u0010H\u0016R\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\"R#\u0010)\u001a\n %*\u0004\u0018\u00010$0$8BX\u0002¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R#\u0010-\u001a\n %*\u0004\u0018\u00010*0*8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b+\u0010,R#\u00101\u001a\n %*\u0004\u0018\u00010.0.8BX\u0002¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b/\u00100R#\u00105\u001a\n %*\u0004\u0018\u000102028BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b3\u00104R#\u00109\u001a\n %*\u0004\u0018\u000106068BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/tplink/tpm5/component/more/ecomode/general/repository/TopoEcoModeGeneralRepository;", "Ls4/a;", "Lio/reactivex/z;", "Lcom/tplink/apps/data/ecomode/general/model/a;", "b", "Lcom/tplink/apps/data/ecomode/general/model/WifiScheduleBean;", "d", "Lcom/tplink/apps/data/ecomode/general/model/LedControlBean;", "s", "params", "Lio/reactivex/a;", "n", "k", "t", "Landroidx/lifecycle/LiveData;", "q", "", "c", "o", "g", "p", "f", "", "j", "r", "l", "m", "", "e", "isShow", "Lkotlin/d1;", "h", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/ecomode/general/repository/e;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "z", "()Lcom/tplink/tpm5/component/more/ecomode/general/repository/e;", "ecoModeGeneralRepository", "Lcom/tplink/tpm5/component/more/wifischedule/repository/e;", "E", "()Lcom/tplink/tpm5/component/more/wifischedule/repository/e;", "wifiScheduleRepository", "Lcom/tplink/tpm5/component/more/led/repository/g;", "B", "()Lcom/tplink/tpm5/component/more/led/repository/g;", "ledControlRepository", "Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "F", "()Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "wirelessRepository", "Lcom/tplink/libtpnetwork/mesh/repository/s1;", "C", "()Lcom/tplink/libtpnetwork/mesh/repository/s1;", "networkRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoEcoModeGeneralRepository implements s4.a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f62726a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f62727b = r.a(new TopoEcoModeGeneralRepository$ecoModeGeneralRepository$2(this));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f62728c = r.a(new TopoEcoModeGeneralRepository$wifiScheduleRepository$2(this));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f62729d = r.a(new TopoEcoModeGeneralRepository$ledControlRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f62730e = r.a(new TopoEcoModeGeneralRepository$wirelessRepository$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f62731f = r.a(new TopoEcoModeGeneralRepository$networkRepository$2(this));

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
            r8 = dh.a.c((r8 = (com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean) r8.c()));
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.ecomode.general.model.a apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean> r8) {
            /*
                r7 = this;
                com.tplink.apps.extensions.resource.k r8 = (com.tplink.apps.extensions.resource.k) r8
                if (r8 == 0) goto L_0x0012
                java.lang.Object r8 = r8.c()
                com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean r8 = (com.tplink.tpm5.component.more.ecomode.general.repository.bo.EcoModeBean) r8
                if (r8 == 0) goto L_0x0012
                com.tplink.apps.data.ecomode.general.model.a r8 = dh.a.c(r8)
                if (r8 != 0) goto L_0x001f
            L_0x0012:
                com.tplink.apps.data.ecomode.general.model.a r8 = new com.tplink.apps.data.ecomode.general.model.a
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 15
                r6 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6)
            L_0x001f:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.general.repository.TopoEcoModeGeneralRepository.a.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
            r8 = dh.a.e((r8 = (com.tplink.tpm5.component.more.led.repository.bo.LEDBean) r8.c()));
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.ecomode.general.model.LedControlBean apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.led.repository.bo.LEDBean> r8) {
            /*
                r7 = this;
                com.tplink.apps.extensions.resource.k r8 = (com.tplink.apps.extensions.resource.k) r8
                if (r8 == 0) goto L_0x0012
                java.lang.Object r8 = r8.c()
                com.tplink.tpm5.component.more.led.repository.bo.LEDBean r8 = (com.tplink.tpm5.component.more.led.repository.bo.LEDBean) r8
                if (r8 == 0) goto L_0x0012
                com.tplink.apps.data.ecomode.general.model.LedControlBean r8 = dh.a.e(r8)
                if (r8 != 0) goto L_0x001f
            L_0x0012:
                com.tplink.apps.data.ecomode.general.model.LedControlBean r8 = new com.tplink.apps.data.ecomode.general.model.LedControlBean
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 15
                r6 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6)
            L_0x001f:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.general.repository.TopoEcoModeGeneralRepository.b.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
            r9 = dh.a.i((r9 = (com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean) r9.c()));
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.tplink.apps.data.ecomode.general.model.WifiScheduleBean apply(com.tplink.apps.extensions.resource.k<com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean> r9) {
            /*
                r8 = this;
                com.tplink.apps.extensions.resource.k r9 = (com.tplink.apps.extensions.resource.k) r9
                if (r9 == 0) goto L_0x0012
                java.lang.Object r9 = r9.c()
                com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean r9 = (com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean) r9
                if (r9 == 0) goto L_0x0012
                com.tplink.apps.data.ecomode.general.model.WifiScheduleBean r9 = dh.a.i(r9)
                if (r9 != 0) goto L_0x0020
            L_0x0012:
                com.tplink.apps.data.ecomode.general.model.WifiScheduleBean r9 = new com.tplink.apps.data.ecomode.general.model.WifiScheduleBean
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 31
                r7 = 0
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            L_0x0020:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.general.repository.TopoEcoModeGeneralRepository.c.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<I, O> implements m.a {
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
            r1 = ld.b.S(r1);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String apply(com.tplink.apps.network.manager.model.GenericNetwork r1) {
            /*
                r0 = this;
                com.tplink.apps.network.manager.model.GenericNetwork r1 = (com.tplink.apps.network.manager.model.GenericNetwork) r1
                if (r1 == 0) goto L_0x000a
                java.lang.String r1 = ld.b.S(r1)
                if (r1 != 0) goto L_0x000c
            L_0x000a:
                java.lang.String r1 = ""
            L_0x000c:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.ecomode.general.repository.TopoEcoModeGeneralRepository.d.apply(java.lang.Object):java.lang.Object");
        }
    }

    @Inject
    public TopoEcoModeGeneralRepository(@NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        f0.p(cVar, "networkContext");
        this.f62726a = cVar;
    }

    /* access modifiers changed from: private */
    public static final LedControlBean A(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (LedControlBean) lVar.invoke(obj);
    }

    private final g B() {
        return (g) this.f62729d.getValue();
    }

    private final s1 C() {
        return (s1) this.f62731f.getValue();
    }

    /* access modifiers changed from: private */
    public static final WifiScheduleBean D(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (WifiScheduleBean) lVar.invoke(obj);
    }

    private final e E() {
        return (e) this.f62728c.getValue();
    }

    private final MeshWirelessRepository F() {
        return (MeshWirelessRepository) this.f62730e.getValue();
    }

    /* access modifiers changed from: private */
    public static final com.tplink.apps.data.ecomode.general.model.a y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (com.tplink.apps.data.ecomode.general.model.a) lVar.invoke(obj);
    }

    private final e z() {
        return (e) this.f62727b.getValue();
    }

    public boolean a() {
        return this.f62726a.A3();
    }

    @NotNull
    public z<com.tplink.apps.data.ecomode.general.model.a> b() {
        z<R> map = z().i().map(new h(TopoEcoModeGeneralRepository$getEcoModeGeneralInfo$1.f62732a));
        f0.o(map, "ecoModeGeneralRepository…GeneralResult()\n        }");
        return map;
    }

    public boolean c() {
        return this.f62726a.P5();
    }

    @NotNull
    public z<WifiScheduleBean> d() {
        z<R> map = E().j().map(new f(TopoEcoModeGeneralRepository$getWifiScheduleInfo$1.f62734a));
        f0.o(map, "wifiScheduleRepository.w…cheduleResult()\n        }");
        return map;
    }

    @NotNull
    public LiveData<String> e() {
        LiveData<String> b10 = r0.b(this.f62726a.w(), new d());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public LiveData<WifiScheduleBean> f() {
        LiveData<k<com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean>> i10 = E().i();
        f0.o(i10, "wifiScheduleRepository.wifiScheduleData");
        LiveData<WifiScheduleBean> b10 = r0.b(i10, new c());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public boolean g() {
        return this.f62726a.q9() && F().K0();
    }

    public void h(boolean z10) {
        C().e1(z10);
    }

    public int j() {
        return OnboardingDeviceModel.fromCloudModelOrDefault(this.f62726a.r()).getDeviceLedOffResource();
    }

    @NotNull
    public io.reactivex.a k(@NotNull WifiScheduleBean wifiScheduleBean) {
        f0.p(wifiScheduleBean, "params");
        io.reactivex.a o10 = E().o(dh.a.h(wifiScheduleBean));
        f0.o(o10, "wifiScheduleRepository.s…s.asWifiScheduleParams())");
        return o10;
    }

    public boolean l() {
        return f0.g("band24_off", this.f62726a.J0()) || f0.g("band24_on", this.f62726a.J0());
    }

    @NotNull
    public z<Boolean> m() {
        z<Boolean> q10 = B().q();
        f0.o(q10, "ledControlRepository.isLedFirstSet");
        return q10;
    }

    @NotNull
    public io.reactivex.a n(@NotNull com.tplink.apps.data.ecomode.general.model.a aVar) {
        f0.p(aVar, "params");
        io.reactivex.a o10 = z().o(dh.a.b(aVar));
        f0.o(o10, "ecoModeGeneralRepository…asEcoModeGeneralParams())");
        return o10;
    }

    public boolean o() {
        return this.f62726a.e9();
    }

    @NotNull
    public LiveData<LedControlBean> p() {
        LiveData<k<LEDBean>> p10 = B().p();
        f0.o(p10, "ledControlRepository.ledInfoLiveData");
        LiveData<LedControlBean> b10 = r0.b(p10, new b());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public LiveData<com.tplink.apps.data.ecomode.general.model.a> q() {
        LiveData<k<EcoModeBean>> j10 = z().j();
        f0.o(j10, "ecoModeGeneralRepository.ecoModeLiveData");
        LiveData<com.tplink.apps.data.ecomode.general.model.a> b10 = r0.b(j10, new a());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public int r() {
        return OnboardingDeviceModel.fromCloudModelOrDefault(this.f62726a.r()).getDeviceLedDotResource();
    }

    @NotNull
    public z<LedControlBean> s() {
        z<R> map = B().n().map(new g(TopoEcoModeGeneralRepository$getLedControlInfo$1.f62733a));
        f0.o(map, "ledControlRepository.led…ControlResult()\n        }");
        return map;
    }

    @NotNull
    public io.reactivex.a t(@NotNull LedControlBean ledControlBean) {
        f0.p(ledControlBean, "params");
        io.reactivex.a y10 = B().y(dh.a.d(ledControlBean));
        f0.o(y10, "ledControlRepository.set…rams.asLeControlParams())");
        return y10;
    }
}
