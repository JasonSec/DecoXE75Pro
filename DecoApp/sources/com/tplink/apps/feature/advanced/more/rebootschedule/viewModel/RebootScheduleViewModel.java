package com.tplink.apps.feature.advanced.more.rebootschedule.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine;
import com.tplink.apps.feature.advanced.more.rebootschedule.bean.analysis.RebootScheduleAnalysis;
import com.tplink.apps.feature.advanced.more.rebootschedule.bean.analysis.RebootScheduleSetResult;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\bN\u0010OJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\f\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f8FX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R!\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8FX\u0002¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\"\u0010.\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010#R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u0010#R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8\u0006¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b7\u0010#R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8\u0006¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b:\u0010#R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f8\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b=\u0010#R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\f0?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR'\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0E0\u001f8FX\u0002¢\u0006\f\n\u0004\bF\u0010!\u001a\u0004\bG\u0010#R'\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110E0\u001f8FX\u0002¢\u0006\f\n\u0004\bI\u0010!\u001a\u0004\bJ\u0010#¨\u0006P"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/rebootschedule/viewModel/RebootScheduleViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "I", "Lio/reactivex/z;", "T", "q", "V", "D", "S", "F", "R", "", "time", "P", "detail", "O", "", "isChecked", "N", "Ln4/b;", "repeatRule", "t", "Lo4/a;", "c", "Lo4/a;", "repository", "Ln4/a;", "d", "Ln4/a;", "backupRebootScheduleBean", "Landroidx/lifecycle/f0;", "e", "Lkotlin/p;", "w", "()Landroidx/lifecycle/f0;", "rebootScheduleBean", "f", "s", "getRebootScheduleBeanLiveData", "g", "Z", "C", "()Z", "Q", "(Z)V", "isSystemTimeSupportRebootSchedule", "h", "Landroidx/lifecycle/f0;", "B", "isSaveEnable", "i", "y", "rebootScheduleIsCheck", "j", "r", "dayIsCheck", "k", "A", "weekIsCheck", "l", "u", "monthIsCheck", "Landroidx/lifecycle/LiveData;", "m", "Landroidx/lifecycle/LiveData;", "v", "()Landroidx/lifecycle/LiveData;", "position", "Lcom/tplink/apps/extensions/livedata/a;", "n", "z", "rebootTimeDialogEvent", "o", "x", "rebootScheduleEvent", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lo4/a;)V", "more_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class RebootScheduleViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final o4.a f30247c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public n4.a f30248d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f30249e = r.a(RebootScheduleViewModel$rebootScheduleBean$2.f30262a);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f30250f = r.a(RebootScheduleViewModel$getRebootScheduleBeanLiveData$2.f30261a);

    /* renamed from: g  reason: collision with root package name */
    private boolean f30251g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f30252h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f30253i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f30254j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final f0<Boolean> f30255k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f30256l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final LiveData<Integer> f30257m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final p f30258n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30259o;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30260a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine$RepeatRuleMode[] r0 = com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine.RepeatRuleMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine$RepeatRuleMode r1 = com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine.RepeatRuleMode.EVERY_WEEK     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine$RepeatRuleMode r1 = com.tplink.apps.data.advanced.more.rebootschedule.model.RebootScheduleDefine.RepeatRuleMode.EVERY_MONTH     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f30260a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.rebootschedule.viewModel.RebootScheduleViewModel.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public RebootScheduleViewModel(@NotNull m0 m0Var, @NotNull o4.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(aVar, "repository");
        this.f30247c = aVar;
        I();
        this.f30251g = true;
        this.f30252h = new f0<>();
        this.f30253i = new f0<>();
        this.f30254j = new f0<>();
        this.f30255k = new f0<>();
        this.f30256l = new f0<>();
        LiveData<Y> b10 = r0.b(w(), new c());
        kotlin.jvm.internal.f0.o(b10, "map(rebootScheduleBean) …odeDetail\n        }\n    }");
        LiveData<Integer> a10 = r0.a(b10);
        kotlin.jvm.internal.f0.o(a10, "distinctUntilChanged(this)");
        this.f30257m = a10;
        this.f30258n = r.a(RebootScheduleViewModel$rebootTimeDialogEvent$2.f30264a);
        this.f30259o = r.a(RebootScheduleViewModel$rebootScheduleEvent$2.f30263a);
    }

    /* access modifiers changed from: private */
    public static final Integer E(n4.a aVar) {
        int i10;
        int i11 = a.f30260a[aVar.g().e().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                i10 = aVar.g().f() - 1;
                return Integer.valueOf(i10);
            }
        } else if (aVar.g().f() == 7) {
            i10 = 0;
            return Integer.valueOf(i10);
        }
        i10 = aVar.g().f();
        return Integer.valueOf(i10);
    }

    /* access modifiers changed from: private */
    public static final void G(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H(RebootScheduleViewModel rebootScheduleViewModel, n4.a aVar) {
        kotlin.jvm.internal.f0.p(rebootScheduleViewModel, "this$0");
        kotlin.jvm.internal.f0.p(aVar, "$bean");
        rebootScheduleViewModel.x().n(new com.tplink.apps.extensions.livedata.a(Boolean.TRUE));
        rebootScheduleViewModel.e(RebootScheduleAnalysis.CATEGORY_REBOOT_SCHEDULE, "Save", b.a().z(new RebootScheduleSetResult(aVar.h(), aVar.f(), aVar.g(), "success", (String) null, 16, (u) null)));
    }

    private final void I() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f30247c.c().map(new d(new RebootScheduleViewModel$requestInfo$1(this))));
        arrayList.add(T());
        z.zip(arrayList, new e(RebootScheduleViewModel$requestInfo$2.f30266a)).subscribe(new f(new RebootScheduleViewModel$requestInfo$3(this)), new g(new RebootScheduleViewModel$requestInfo$4(this)));
    }

    /* access modifiers changed from: private */
    public static final d1 J(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean K(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<?> T() {
        z<R> map = this.f30247c.b().map(new h(new RebootScheduleViewModel$systemTimeTypeSupportEnableScheduleGet$1(this)));
        kotlin.jvm.internal.f0.o(map, "private fun systemTimeTy…dule = it\n        }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final d1 U(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    @NotNull
    public final f0<Boolean> A() {
        return this.f30255k;
    }

    @NotNull
    public final f0<Boolean> B() {
        return this.f30252h;
    }

    public final boolean C() {
        return this.f30251g;
    }

    public final void D() {
        f0<Boolean> f0Var = this.f30254j;
        Boolean bool = Boolean.FALSE;
        f0Var.n(bool);
        this.f30255k.n(bool);
        this.f30256l.n(Boolean.TRUE);
        f0<n4.a> w10 = w();
        n4.a f10 = w().f();
        if (f10 != null) {
            f10.g().g(RebootScheduleDefine.RepeatRuleMode.EVERY_MONTH);
            f10.g().h(1);
        } else {
            f10 = null;
        }
        w10.q(f10);
        if (w().f() != null && this.f30248d != null) {
            this.f30252h.n(Boolean.valueOf(!kotlin.jvm.internal.f0.g(w().f(), this.f30248d)));
        }
    }

    public final void F() {
        n4.a f10 = w().f();
        if (f10 != null) {
            this.f30247c.d(f10).L0(new a(this, f10), new b(new RebootScheduleViewModel$rebootScheduleSet$1$2(this, f10)));
        }
    }

    public final void N(boolean z10) {
        this.f30253i.n(Boolean.valueOf(z10));
        f0<n4.a> w10 = w();
        n4.a f10 = w().f();
        if (f10 != null) {
            f10.i(z10);
        } else {
            f10 = null;
        }
        w10.q(f10);
        f0<Boolean> f0Var = this.f30252h;
        n4.a aVar = this.f30248d;
        boolean z11 = false;
        if (aVar != null && z10 == aVar.h()) {
            z11 = true;
        }
        f0Var.n(Boolean.valueOf(!z11));
    }

    public final void O(int i10) {
        f0<n4.a> w10 = w();
        n4.a f10 = w().f();
        if (f10 != null) {
            n4.b g10 = f10.g();
            int i11 = a.f30260a[f10.g().e().ordinal()];
            if (i11 != 1) {
                i10 = i11 != 2 ? 0 : i10 + 1;
            } else if (i10 == 0) {
                i10 = 7;
            }
            g10.h(i10);
        } else {
            f10 = null;
        }
        w10.q(f10);
        if (w().f() != null && this.f30248d != null) {
            this.f30252h.n(Boolean.valueOf(!kotlin.jvm.internal.f0.g(w().f(), this.f30248d)));
        }
    }

    public final void P(int i10) {
        f0<n4.a> w10 = w();
        n4.a f10 = w().f();
        if (f10 != null) {
            f10.j(i10);
        } else {
            f10 = null;
        }
        w10.q(f10);
        if (w().f() != null && this.f30248d != null) {
            this.f30252h.n(Boolean.valueOf(!kotlin.jvm.internal.f0.g(w().f(), this.f30248d)));
        }
    }

    public final void Q(boolean z10) {
        this.f30251g = z10;
    }

    public final void R() {
        n4.a f10 = w().f();
        if (f10 != null) {
            z().n(new com.tplink.apps.extensions.livedata.a(Integer.valueOf(f10.f())));
        }
    }

    public final void S() {
        T().subscribe();
    }

    public final void V() {
        f0<Boolean> f0Var = this.f30254j;
        Boolean bool = Boolean.FALSE;
        f0Var.n(bool);
        this.f30255k.n(Boolean.TRUE);
        this.f30256l.n(bool);
        f0<n4.a> w10 = w();
        n4.a f10 = w().f();
        if (f10 != null) {
            f10.g().g(RebootScheduleDefine.RepeatRuleMode.EVERY_WEEK);
            f10.g().h(7);
        } else {
            f10 = null;
        }
        w10.q(f10);
        if (w().f() != null && this.f30248d != null) {
            this.f30252h.n(Boolean.valueOf(!kotlin.jvm.internal.f0.g(w().f(), this.f30248d)));
        }
    }

    public final void q() {
        this.f30254j.n(Boolean.TRUE);
        f0<Boolean> f0Var = this.f30255k;
        Boolean bool = Boolean.FALSE;
        f0Var.n(bool);
        this.f30256l.n(bool);
        f0<n4.a> w10 = w();
        n4.a f10 = w().f();
        if (f10 != null) {
            f10.g().g(RebootScheduleDefine.RepeatRuleMode.EVERY_DAY);
            f10.g().h(0);
        } else {
            f10 = null;
        }
        w10.q(f10);
        if (w().f() != null && this.f30248d != null) {
            this.f30252h.n(Boolean.valueOf(!kotlin.jvm.internal.f0.g(w().f(), this.f30248d)));
        }
    }

    @NotNull
    public final f0<Boolean> r() {
        return this.f30254j;
    }

    @NotNull
    public final f0<Boolean> s() {
        return (f0) this.f30250f.getValue();
    }

    public final int t(@NotNull n4.b bVar) {
        kotlin.jvm.internal.f0.p(bVar, "repeatRule");
        int i10 = a.f30260a[bVar.e().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return bVar.f() - 1;
            }
        } else if (bVar.f() == 7) {
            return 0;
        }
        return bVar.f();
    }

    @NotNull
    public final f0<Boolean> u() {
        return this.f30256l;
    }

    @NotNull
    public final LiveData<Integer> v() {
        return this.f30257m;
    }

    @NotNull
    public final f0<n4.a> w() {
        return (f0) this.f30249e.getValue();
    }

    @NotNull
    public final f0<com.tplink.apps.extensions.livedata.a<Boolean>> x() {
        return (f0) this.f30259o.getValue();
    }

    @NotNull
    public final f0<Boolean> y() {
        return this.f30253i;
    }

    @NotNull
    public final f0<com.tplink.apps.extensions.livedata.a<Integer>> z() {
        return (f0) this.f30258n.getValue();
    }
}
