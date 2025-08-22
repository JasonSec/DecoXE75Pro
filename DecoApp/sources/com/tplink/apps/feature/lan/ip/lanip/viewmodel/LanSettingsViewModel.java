package com.tplink.apps.feature.lan.ip.lanip.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.lan.ip.lanip.model.c;
import com.tplink.apps.data.lan.ip.lanip.model.d;
import com.tplink.apps.data.lan.ip.lanip.model.e;
import com.tplink.apps.data.lan.ip.lanip.model.i;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vd.b;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001eB\u0019\b\u0007\u0012\u0006\u0010b\u001a\u00020a\u0012\u0006\u0010B\u001a\u00020?¢\u0006\u0004\bc\u0010dJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006J\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\u0004J\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u001a\u001a\u00020\u0004J\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\nJ\u0006\u0010\u001f\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010!\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0002J\u000e\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0002J\u000e\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0002J\u000e\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u0002J\b\u0010(\u001a\u0004\u0018\u00010\u0002J\u000e\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0002J\u0006\u0010+\u001a\u00020\u0004J.\u0010-\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0002J\u0010\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u0002J\u0010\u00100\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002J\u0010\u00101\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002J\b\u00102\u001a\u0004\u0018\u00010\u0002J\u000e\u00104\u001a\u00020\f2\u0006\u00103\u001a\u00020\u0002J\b\u00105\u001a\u0004\u0018\u00010\u0002J\b\u00106\u001a\u0004\u0018\u00010\u0002J\b\u00107\u001a\u0004\u0018\u00010\u0002J\b\u00108\u001a\u0004\u0018\u00010\u0002J\b\u00109\u001a\u0004\u0018\u00010\u0002J\u0006\u0010:\u001a\u00020\u0004J\u0006\u0010;\u001a\u00020\u0004J\u0006\u0010<\u001a\u00020\fJ\u0006\u0010=\u001a\u00020\u0004J\u0010\u0010>\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u0002R\u0014\u0010B\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010%R\u0016\u0010L\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010%R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010NR\u0018\u0010T\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010NR\u0018\u0010U\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010NR\u0018\u0010V\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010NR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020X0W8\u0006¢\u0006\f\n\u0004\b\u0017\u0010Y\u001a\u0004\bZ\u0010[R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00020W8\u0006¢\u0006\f\n\u0004\b=\u0010Y\u001a\u0004\b]\u0010[R\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00040W8\u0006¢\u0006\f\n\u0004\b\u0013\u0010Y\u001a\u0004\b_\u0010[¨\u0006f"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "ip", "", "K", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "z", "Lcom/tplink/apps/data/lan/ip/lanip/model/d;", "y", "Lkotlin/d1;", "S", "isRx", "d0", "c0", "r", "q", "p", "subnetMask", "s", "lanIP", "n", "mask", "Q", "L", "N", "result", "f0", "e0", "m", "R", "b0", "gateway", "setGateway", "priDns", "Z", "sndDns", "a0", "A", "connectType", "X", "J", "defaultGateway", "k", "ipStr", "l", "t", "O", "x", "mac", "Y", "B", "H", "w", "C", "G", "E", "I", "P", "o", "M", "Lq5/a;", "c", "Lq5/a;", "lanIpRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "F", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "setLanSettingsInfoEvent", "e", "rxEnable", "f", "txEnable", "g", "Ljava/lang/String;", "h", "i", "macAddress", "j", "lanType", "lanDefaultGateway", "lanPriDns", "lanSndDns", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "v", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "dataChangeEvent", "u", "commonSwitchFragmentEvent", "D", "refreshSettingsEvent", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lq5/a;)V", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class LanSettingsViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f32281q = new a((u) null);

    /* renamed from: r  reason: collision with root package name */
    public static final int f32282r = 1;

    /* renamed from: s  reason: collision with root package name */
    public static final int f32283s = 2;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f32284t = "FLOW_CONTROL_PAGE";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f32285u = "FLOW_CONTROL_PAGE_SUPPORT_SAVE";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f32286v = "SUBNET_MASK_PAGE";
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final String f32287w = "SETTING_PAGE";
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final String f32288x = "SELECT_TYPE_PAGE";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final q5.a f32289c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f32290d = new SingleLiveEvent2<>((Object) null, 1, (u) null);

    /* renamed from: e  reason: collision with root package name */
    private boolean f32291e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f32292f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f32293g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f32294h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f32295i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private String f32296j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private String f32297k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f32298l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f32299m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f32300n = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final SingleLiveEvent<String> f32301o = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f32302p = new SingleLiveEvent<>();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel$a;", "", "", "FLOW_CONTROL_CHANGE", "I", "", "FLOW_CONTROL_PAGE", "Ljava/lang/String;", "FLOW_CONTROL_PAGE_SUPPORT_SAVE", "SELECT_TYPE_PAGE", "SETTING_PAGE", "SUBNET_MASK_CHANGE", "SUBNET_MASK_PAGE", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public LanSettingsViewModel(@NotNull m0 m0Var, @NotNull q5.a aVar) {
        super(m0Var);
        f0.p(m0Var, "savedStateHandle");
        f0.p(aVar, "lanIpRepository");
        this.f32289c = aVar;
        if (aVar.w()) {
            aVar.k().subscribe();
        }
    }

    private final boolean K(String str) {
        return l(str) && !n(str);
    }

    /* access modifiers changed from: private */
    public static final Boolean T(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void W(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Nullable
    public final String A() {
        return this.f32296j;
    }

    @Nullable
    public final String B() {
        return this.f32295i;
    }

    @Nullable
    public final String C() {
        return this.f32298l;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> D() {
        return this.f32302p;
    }

    public final boolean E() {
        return this.f32291e;
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> F() {
        return this.f32290d;
    }

    @Nullable
    public final String G() {
        return this.f32299m;
    }

    @Nullable
    public final String H() {
        return this.f32294h;
    }

    public final boolean I() {
        return this.f32292f;
    }

    public final boolean J() {
        return this.f32289c.q();
    }

    public final boolean L() {
        return this.f32289c.l();
    }

    public final boolean M(@Nullable String str) {
        if (!l(str) || !t(this.f32294h)) {
            return false;
        }
        return !b.d(str, this.f32294h);
    }

    public final boolean N() {
        return this.f32289c.v();
    }

    public final boolean O(@Nullable String str) {
        return f0.g(str, "255.255.255.255");
    }

    public final void P() {
        d dVar;
        e eVar;
        k f10 = z().f();
        if (!(f10 == null || (eVar = (e) f10.c()) == null)) {
            f0(eVar);
        }
        k f11 = y().f();
        if (f11 != null && (dVar = (d) f11.c()) != null) {
            e0(dVar);
        }
    }

    public final void Q(@Nullable String str) {
        this.f32294h = str;
        this.f32300n.n(1);
    }

    public final void R(@NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        this.f32293g = str;
    }

    public final void S() {
        com.tplink.apps.data.lan.ip.lanip.model.b e10;
        k f10 = z().f();
        e eVar = f10 != null ? (e) f10.c() : null;
        e eVar2 = new e(new com.tplink.apps.data.lan.ip.lanip.model.b((eVar == null || (e10 = eVar.e()) == null) ? null : e10.p(), this.f32293g, this.f32294h, (Boolean) null, (i) null, (String) null, this.f32296j, this.f32297k, this.f32298l, this.f32299m, 56, (u) null), (c) null, 2, (u) null);
        d dVar = new d(Boolean.valueOf(this.f32291e), Boolean.valueOf(this.f32292f));
        ArrayList arrayList = new ArrayList();
        if (q()) {
            arrayList.add(this.f32289c.m(eVar2, true).o(z.just(0)));
        }
        if (p()) {
            arrayList.add(this.f32289c.y(dVar));
        }
        z.zip(arrayList, new j(LanSettingsViewModel$setLanSettings$1.f32303a)).doOnSubscribe(new k(new LanSettingsViewModel$setLanSettings$2(this))).subscribe(new l(new LanSettingsViewModel$setLanSettings$3(this)), new m(new LanSettingsViewModel$setLanSettings$4(this)));
    }

    public final void X(@NotNull String str) {
        f0.p(str, "connectType");
        this.f32296j = str;
        this.f32302p.n(Boolean.TRUE);
    }

    public final void Y(@NotNull String str) {
        f0.p(str, "mac");
        this.f32295i = str;
    }

    public final void Z(@NotNull String str) {
        f0.p(str, "priDns");
        this.f32298l = str;
    }

    public final void a0(@NotNull String str) {
        f0.p(str, "sndDns");
        this.f32299m = str;
    }

    public final void b0(@NotNull String str) {
        f0.p(str, "mask");
        this.f32294h = str;
    }

    public final void c0(boolean z10) {
        if (z10) {
            this.f32291e = false;
        } else {
            this.f32292f = false;
        }
        this.f32300n.n(2);
    }

    public final void d0(boolean z10) {
        if (z10) {
            this.f32291e = true;
        } else {
            this.f32292f = true;
        }
        this.f32300n.n(2);
    }

    public final void e0(@NotNull d dVar) {
        f0.p(dVar, "result");
        Boolean f10 = dVar.f();
        Boolean bool = Boolean.TRUE;
        this.f32292f = f0.g(f10, bool);
        this.f32291e = f0.g(dVar.e(), bool);
    }

    public final void f0(@NotNull e eVar) {
        f0.p(eVar, "result");
        com.tplink.apps.data.lan.ip.lanip.model.b e10 = eVar.e();
        String str = null;
        this.f32293g = e10 != null ? e10.o() : null;
        com.tplink.apps.data.lan.ip.lanip.model.b e11 = eVar.e();
        this.f32294h = e11 != null ? e11.v() : null;
        com.tplink.apps.data.lan.ip.lanip.model.b e12 = eVar.e();
        this.f32295i = e12 != null ? e12.p() : null;
        com.tplink.apps.data.lan.ip.lanip.model.b e13 = eVar.e();
        this.f32296j = e13 != null ? e13.q() : null;
        com.tplink.apps.data.lan.ip.lanip.model.b e14 = eVar.e();
        this.f32297k = e14 != null ? e14.n() : null;
        com.tplink.apps.data.lan.ip.lanip.model.b e15 = eVar.e();
        this.f32298l = e15 != null ? e15.r() : null;
        com.tplink.apps.data.lan.ip.lanip.model.b e16 = eVar.e();
        if (e16 != null) {
            str = e16.u();
        }
        this.f32299m = str;
    }

    public final boolean k(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "subnetMask");
        f0.p(str3, "defaultGateway");
        f0.p(str4, "priDns");
        f0.p(str5, "sndDns");
        if (!l(str) || M(str) || !l(str3) || M(str3) || !l(str4) || M(str4)) {
            return false;
        }
        return (!(str5.length() > 0) || (l(str5) && !M(str5))) && t(str2);
    }

    public final boolean l(@Nullable String str) {
        return b.j(str) && b.i(str);
    }

    public final boolean m() {
        return !f0.g(this.f32294h, SubnetMaskFragment.f32174v) && !f0.g(this.f32294h, SubnetMaskFragment.f32176x) && !f0.g(this.f32294h, SubnetMaskFragment.f32177y);
    }

    public final boolean n(@Nullable String str) {
        if (b.j(str) && b.j(this.f32294h)) {
            if (!(str == null || str.length() == 0)) {
                String str2 = this.f32294h;
                if (!(str2 == null || str2.length() == 0)) {
                    int a10 = b.a(str);
                    int a11 = b.a(this.f32294h);
                    int a12 = b.a(this.f32289c.u());
                    int a13 = b.a(this.f32289c.j());
                    if (a12 == 0 || a13 == 0) {
                        return false;
                    }
                    int i10 = a12 & a13;
                    return (a11 & a10) == i10 || (a10 & a13) == i10;
                }
            }
        }
        return true;
    }

    public final boolean o() {
        if (!l(this.f32293g) || !l(this.f32297k) || !t(this.f32294h)) {
            return false;
        }
        int a10 = b.a(this.f32293g);
        int a11 = b.a(this.f32294h);
        return (a10 & a11) == (a11 & b.a(this.f32297k));
    }

    public final boolean p() {
        d dVar;
        k f10 = y().f();
        if (f10 == null || (dVar = (d) f10.c()) == null) {
            return false;
        }
        return !f0.g(dVar.e(), Boolean.valueOf(this.f32291e)) || !f0.g(dVar.f(), Boolean.valueOf(this.f32292f));
    }

    public final boolean q() {
        e eVar;
        com.tplink.apps.data.lan.ip.lanip.model.b e10;
        k f10 = z().f();
        if (f10 == null || (eVar = (e) f10.c()) == null || (e10 = eVar.e()) == null) {
            return false;
        }
        return (!f0.g(e10.o(), this.f32293g) || !f0.g(e10.v(), this.f32294h) || !f0.g(e10.q(), this.f32296j) || !f0.g(e10.n(), this.f32297k) || !f0.g(e10.r(), this.f32298l) || !f0.g(e10.u(), this.f32299m)) && K(this.f32293g) && !M(this.f32293g);
    }

    public final boolean r() {
        return q() || p();
    }

    public final boolean s(@Nullable String str) {
        return t(str) && !f0.g(this.f32294h, str) && !O(str);
    }

    public final void setGateway(@NotNull String str) {
        f0.p(str, "gateway");
        this.f32297k = str;
    }

    public final boolean t(@Nullable String str) {
        return b.j(str) && b.r(str) && b.s(str);
    }

    @NotNull
    public final SingleLiveEvent<String> u() {
        return this.f32301o;
    }

    @NotNull
    public final SingleLiveEvent<Integer> v() {
        return this.f32300n;
    }

    @Nullable
    public final String w() {
        return this.f32297k;
    }

    @Nullable
    public final String x() {
        return this.f32293g;
    }

    @NotNull
    public final LiveData<k<d>> y() {
        return this.f32289c.h();
    }

    @NotNull
    public final LiveData<k<e>> z() {
        return this.f32289c.e();
    }
}
