package com.tplink.apps.feature.advanced.more.led.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.advanced.more.led.model.LEDStatusTipType;
import com.tplink.apps.data.advanced.more.led.model.b;
import com.tplink.apps.data.advanced.more.led.model.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.led.bean.analysis.LEDControlInfoBean;
import com.tplink.apps.feature.advanced.more.led.bean.analysis.LedAnalysis;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import j4.a;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.p;
import ol.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010a\u001a\u00020`\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\bb\u0010cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bJ\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u0002J\u0006\u0010\u0011\u001a\u00020\u0002J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0006J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b8FX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R'\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060&0\u000b8FX\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b8\u0010+\u001a\u0004\b9\u0010-R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b;\u0010+\u001a\u0004\b<\u0010-R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b>\u0010+\u001a\u0004\b?\u0010-R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010$R\"\u0010K\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010O\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR$\u0010V\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010]\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001c\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010B¨\u0006d"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/led/viewmodel/LedControlViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "z", "d0", "h0", "", "M", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/advanced/more/led/model/b;", "F", "Landroidx/lifecycle/f0;", "Lcom/tplink/apps/data/advanced/more/led/model/a;", "D", "isEnable", "n0", "x", "y", "O", "Lcom/tplink/apps/data/advanced/more/led/model/LEDStatusTipType;", "K", "X", "", "J", "()Ljava/lang/Integer;", "Lj4/a;", "c", "Lj4/a;", "repository", "Lcom/tplink/apps/data/advanced/more/led/model/c;", "d", "Lcom/tplink/apps/data/advanced/more/led/model/c;", "backupLedControlBean", "e", "Lkotlin/p;", "H", "()Landroidx/lifecycle/f0;", "ledControlBean", "Lcom/tplink/apps/extensions/livedata/a;", "f", "I", "ledControlSetEvent", "g", "Landroidx/lifecycle/LiveData;", "Y", "()Landroidx/lifecycle/LiveData;", "isSaveEnable", "h", "P", "isLedSyncEnable", "i", "a0", "isStatusVisible", "j", "R", "isLoadingComplete", "k", "V", "isOffTimeVisible", "l", "T", "isOffTimeNoteVisible", "m", "L", "statusIsCheck", "n", "Landroidx/lifecycle/f0;", "G", "getResultLivedata", "o", "Z", "N", "()Z", "m0", "(Z)V", "isFromPickerVisibility", "p", "c0", "o0", "isToPickerVisibility", "q", "Lcom/tplink/apps/data/advanced/more/led/model/b;", "E", "()Lcom/tplink/apps/data/advanced/more/led/model/b;", "l0", "(Lcom/tplink/apps/data/advanced/more/led/model/b;)V", "customizedButtonInfo", "r", "Lcom/tplink/apps/data/advanced/more/led/model/a;", "C", "()Lcom/tplink/apps/data/advanced/more/led/model/a;", "k0", "(Lcom/tplink/apps/data/advanced/more/led/model/a;)V", "customizedButtonCheckInfo", "s", "customizedButtonCheckInfoLiveData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lj4/a;)V", "more_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class LedControlViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f30051c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public c f30052d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f30053e = r.a(LedControlViewModel$ledControlBean$2.f30068a);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f30054f = r.a(LedControlViewModel$ledControlSetEvent$2.f30069a);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LiveData<Boolean> f30055g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final LiveData<Boolean> f30056h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final LiveData<Boolean> f30057i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LiveData<Boolean> f30058j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final LiveData<Boolean> f30059k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final LiveData<Boolean> f30060l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final LiveData<Boolean> f30061m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f30062n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f30063o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f30064p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private b f30065q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private com.tplink.apps.data.advanced.more.led.model.a f30066r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final f0<com.tplink.apps.data.advanced.more.led.model.a> f30067s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public LedControlViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "repository");
        this.f30051c = aVar;
        d0();
        LiveData<Y> b10 = r0.b(H(), new l(this));
        kotlin.jvm.internal.f0.o(b10, "map(ledControlBean) {\n  …ackupLedControlBean\n    }");
        LiveData<Boolean> a10 = r0.a(b10);
        kotlin.jvm.internal.f0.o(a10, "distinctUntilChanged(this)");
        this.f30055g = a10;
        LiveData<Y> b11 = r0.b(H(), new m());
        kotlin.jvm.internal.f0.o(b11, "map(ledControlBean) {\n  …t.isLEDSync == true\n    }");
        LiveData<Boolean> a11 = r0.a(b11);
        kotlin.jvm.internal.f0.o(a11, "distinctUntilChanged(this)");
        this.f30056h = a11;
        LiveData<Y> b12 = r0.b(H(), new n());
        kotlin.jvm.internal.f0.o(b12, "map(ledControlBean) { it.isManual }");
        LiveData<Boolean> a12 = r0.a(b12);
        kotlin.jvm.internal.f0.o(a12, "distinctUntilChanged(this)");
        this.f30057i = a12;
        LiveData<Y> b13 = r0.b(H(), new b());
        kotlin.jvm.internal.f0.o(b13, "map(ledControlBean) { it != null }");
        LiveData<Boolean> a13 = r0.a(b13);
        kotlin.jvm.internal.f0.o(a13, "distinctUntilChanged(this)");
        this.f30058j = a13;
        LiveData<Y> b14 = r0.b(H(), new c());
        kotlin.jvm.internal.f0.o(b14, "map(ledControlBean) { it…Enable || !it.isManual) }");
        LiveData<Boolean> a14 = r0.a(b14);
        kotlin.jvm.internal.f0.o(a14, "distinctUntilChanged(this)");
        this.f30059k = a14;
        LiveData<Y> b15 = r0.b(H(), new d());
        kotlin.jvm.internal.f0.o(b15, "map(ledControlBean) {\n  …le || !it.isManual)\n    }");
        LiveData<Boolean> a15 = r0.a(b15);
        kotlin.jvm.internal.f0.o(a15, "distinctUntilChanged(this)");
        this.f30060l = a15;
        LiveData<Y> b16 = r0.b(H(), new e());
        kotlin.jvm.internal.f0.o(b16, "map(ledControlBean) { it.isEnable }");
        LiveData<Boolean> a16 = r0.a(b16);
        kotlin.jvm.internal.f0.o(a16, "distinctUntilChanged(this)");
        this.f30061m = a16;
        this.f30062n = new f0<>();
        this.f30067s = new f0<>();
    }

    /* access modifiers changed from: private */
    public static final void A(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean Q(c cVar) {
        boolean z10 = true;
        if (!cVar.s()) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    /* access modifiers changed from: private */
    public static final Boolean S(c cVar) {
        return Boolean.valueOf(cVar != null);
    }

    /* access modifiers changed from: private */
    public static final Boolean U(c cVar) {
        return Boolean.valueOf(cVar.v() && (cVar.r() || cVar.q() || !cVar.t()));
    }

    /* access modifiers changed from: private */
    public static final Boolean W(c cVar) {
        return Boolean.valueOf(cVar.v() && (cVar.r() || cVar.q() || !cVar.t()));
    }

    /* access modifiers changed from: private */
    public static final Boolean Z(LedControlViewModel ledControlViewModel, c cVar) {
        kotlin.jvm.internal.f0.p(ledControlViewModel, "this$0");
        c cVar2 = ledControlViewModel.f30052d;
        if (cVar2 == null) {
            kotlin.jvm.internal.f0.S("backupLedControlBean");
            cVar2 = null;
        }
        return Boolean.valueOf(!kotlin.jvm.internal.f0.g(cVar, cVar2));
    }

    /* access modifiers changed from: private */
    public static final Boolean b0(c cVar) {
        return Boolean.valueOf(cVar.t());
    }

    /* access modifiers changed from: private */
    public static final void e0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i0(LedControlViewModel ledControlViewModel, c cVar) {
        kotlin.jvm.internal.f0.p(ledControlViewModel, "this$0");
        kotlin.jvm.internal.f0.p(cVar, "$bean");
        ledControlViewModel.z();
        ledControlViewModel.I().n(new com.tplink.apps.extensions.livedata.a(Boolean.TRUE));
        ledControlViewModel.e(LedAnalysis.CATEGORY_LED_CONTROL, "Save", rd.b.a().z(new LEDControlInfoBean(cVar.q(), cVar.m(), cVar.n(), cVar.u(), cVar.o(), cVar.p(), "success", (String) null, 128, (u) null)));
    }

    /* access modifiers changed from: private */
    public static final void j0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean p0(c cVar) {
        return Boolean.valueOf(cVar.q());
    }

    private final void z() {
        z<com.tplink.apps.data.advanced.more.led.model.a> n10;
        if (M()) {
            b bVar = this.f30065q;
            if (kotlin.jvm.internal.f0.g(bVar != null ? bVar.g() : null, "LED") && (n10 = this.f30051c.n("LED")) != null) {
                n10.subscribe(new j(new LedControlViewModel$customizedButtonCheck$1(this)), new k(new LedControlViewModel$customizedButtonCheck$2(this)));
            }
        }
    }

    @Nullable
    public final com.tplink.apps.data.advanced.more.led.model.a C() {
        return this.f30066r;
    }

    @NotNull
    public final f0<com.tplink.apps.data.advanced.more.led.model.a> D() {
        return this.f30067s;
    }

    @Nullable
    public final b E() {
        return this.f30065q;
    }

    @NotNull
    public final LiveData<b> F() {
        return this.f30051c.j();
    }

    @NotNull
    public final f0<Boolean> G() {
        return this.f30062n;
    }

    @NotNull
    public final f0<c> H() {
        return (f0) this.f30053e.getValue();
    }

    @NotNull
    public final f0<com.tplink.apps.extensions.livedata.a<Boolean>> I() {
        return (f0) this.f30054f.getValue();
    }

    @Nullable
    public final Integer J() {
        int i10;
        if (O() && K() == LEDStatusTipType.ECO_STANDBY_ALWAYS_ON) {
            i10 = c.g.mp_ad_led_eco_always_tip;
        } else if (!O() || K() != LEDStatusTipType.ECO_STANDBY_NOT_ALWAYS_ON) {
            return null;
        } else {
            i10 = c.g.mp_ad_led_eco_schedule_tip;
        }
        return Integer.valueOf(i10);
    }

    @NotNull
    public final LEDStatusTipType K() {
        return this.f30051c.k();
    }

    @NotNull
    public final LiveData<Boolean> L() {
        return this.f30061m;
    }

    public final boolean M() {
        return this.f30051c.g();
    }

    public final boolean N() {
        return this.f30063o;
    }

    public final boolean O() {
        return this.f30051c.i();
    }

    @NotNull
    public final LiveData<Boolean> P() {
        return this.f30056h;
    }

    @NotNull
    public final LiveData<Boolean> R() {
        return this.f30058j;
    }

    @NotNull
    public final LiveData<Boolean> T() {
        return this.f30060l;
    }

    @NotNull
    public final LiveData<Boolean> V() {
        return this.f30059k;
    }

    public final boolean X() {
        return this.f30051c.isReadOnly();
    }

    @NotNull
    public final LiveData<Boolean> Y() {
        return this.f30055g;
    }

    @NotNull
    public final LiveData<Boolean> a0() {
        return this.f30057i;
    }

    public final boolean c0() {
        return this.f30064p;
    }

    public final void d0() {
        z<b> h10;
        this.f30051c.l().subscribe(new a(new LedControlViewModel$ledGet$1(this)), new f(new LedControlViewModel$ledGet$2(this)));
        if (M() && (h10 = this.f30051c.h()) != null) {
            h10.subscribe((g<? super b>) new g(new LedControlViewModel$ledGet$3(this)));
        }
    }

    public final void h0() {
        com.tplink.apps.data.advanced.more.led.model.c f10 = H().f();
        if (f10 != null) {
            this.f30051c.o(f10).L0(new h(this, f10), new i(new LedControlViewModel$ledSet$1$2(this, f10)));
        }
    }

    public final void k0(@Nullable com.tplink.apps.data.advanced.more.led.model.a aVar) {
        this.f30066r = aVar;
    }

    public final void l0(@Nullable b bVar) {
        this.f30065q = bVar;
    }

    public final void m0(boolean z10) {
        this.f30063o = z10;
    }

    public final void n0(boolean z10) {
        f0<com.tplink.apps.data.advanced.more.led.model.c> H = H();
        com.tplink.apps.data.advanced.more.led.model.c f10 = H().f();
        if (f10 != null) {
            f10.C(z10);
        } else {
            f10 = null;
        }
        H.q(f10);
    }

    public final void o0(boolean z10) {
        this.f30064p = z10;
    }

    public final void x() {
        this.f30063o = !this.f30063o;
        this.f30064p = false;
        H().n(H().f());
    }

    public final void y() {
        this.f30063o = false;
        this.f30064p = !this.f30064p;
        H().n(H().f());
    }
}
