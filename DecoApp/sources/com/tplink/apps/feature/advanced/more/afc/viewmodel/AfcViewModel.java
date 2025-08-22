package com.tplink.apps.feature.advanced.more.afc.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.advanced.more.afc.model.b;
import com.tplink.apps.data.advanced.more.afc.model.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.e0;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001>B\u0019\b\u0007\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b;\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0006\u0010\u0005\u001a\u00020\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006J\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0004J\u0016\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010J\u0006\u0010\u0014\u001a\u00020\nJ\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\u0017J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0011J\u0006\u0010\u001e\u001a\u00020\nJ\u0006\u0010\u001f\u001a\u00020\u0004J\u0006\u0010 \u001a\u00020\u0004J\u0006\u0010!\u001a\u00020\u0004R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010\fR\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R!\u00105\u001a\b\u0012\u0004\u0012\u00020\u0004008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R#\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n008BX\u0002¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104¨\u0006?"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "onCleared", "", "J", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/advanced/more/afc/model/b;", "z", "B", "", "x", "Z", "V", "enable", "M", "", "", "list", "a0", "G", "H", "F", "Lcom/tplink/apps/data/advanced/more/afc/model/c;", "D", "auto", "channel", "Q", "(ZLjava/lang/Integer;)V", "A", "E", "K", "L", "I", "Lg4/a;", "c", "Lg4/a;", "afcRepository", "d", "isSwitchingAfcChannel", "Lio/reactivex/disposables/a;", "e", "Lio/reactivex/disposables/a;", "compositeDisposable", "Landroidx/lifecycle/d0;", "f", "Landroidx/lifecycle/d0;", "afcStatusData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "g", "Lkotlin/p;", "C", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "afcTurnOnEvent", "h", "y", "afcRefreshEvent", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lg4/a;)V", "i", "a", "more_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class AfcViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f29929i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    public static final long f29930j = 5;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g4.a f29931c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f29932d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final io.reactivex.disposables.a f29933e = new io.reactivex.disposables.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final d0<b> f29934f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f29935g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f29936h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/viewmodel/AfcViewModel$a;", "", "", "REPEAT_TIME", "J", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public AfcViewModel(@NotNull m0 m0Var, @NotNull g4.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "afcRepository");
        this.f29931c = aVar;
        d0<b> d0Var = new d0<>();
        this.f29934f = d0Var;
        this.f29935g = r.a(AfcViewModel$afcTurnOnEvent$2.f29938a);
        this.f29936h = r.a(AfcViewModel$afcRefreshEvent$2.f29937a);
        d0Var.r(aVar.k(), new k(new l<b, d1>(this) {
            final /* synthetic */ AfcViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(b bVar) {
                List<com.tplink.apps.data.advanced.more.afc.model.a> f10 = bVar.f();
                if (f10 != null) {
                    y.k0(f10);
                }
                this.this$0.f29934f.n(bVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((b) obj);
                return d1.f92397a;
            }
        }));
    }

    /* access modifiers changed from: private */
    public final SingleLiveEvent<Boolean> C() {
        return (SingleLiveEvent) this.f29935g.getValue();
    }

    /* access modifiers changed from: private */
    public static final void N(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O(boolean z10, AfcViewModel afcViewModel) {
        f0.p(afcViewModel, "this$0");
        if (z10) {
            afcViewModel.V();
        }
    }

    /* access modifiers changed from: private */
    public static final void P(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void R(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T(AfcViewModel afcViewModel) {
        f0.p(afcViewModel, "this$0");
        afcViewModel.V();
    }

    /* access modifiers changed from: private */
    public static final void U(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 W(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 X(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c0(AfcViewModel afcViewModel) {
        f0.p(afcViewModel, "this$0");
        afcViewModel.V();
    }

    /* access modifiers changed from: private */
    public static final void t(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final SingleLiveEvent<Integer> y() {
        return (SingleLiveEvent) this.f29936h.getValue();
    }

    @NotNull
    public final String A() {
        return this.f29931c.f();
    }

    @NotNull
    public final LiveData<Boolean> B() {
        return C();
    }

    @NotNull
    public final c D() {
        return this.f29931c.h();
    }

    public final int E() {
        return this.f29931c.e();
    }

    public final int F() {
        return this.f29931c.h().i();
    }

    public final int G() {
        return this.f29931c.b();
    }

    public final boolean H() {
        return this.f29931c.g();
    }

    public final boolean I() {
        return this.f29931c.a();
    }

    public final boolean J() {
        return this.f29932d;
    }

    public final boolean K() {
        if (H()) {
            return false;
        }
        return f0.g(this.f29931c.d(), "gw");
    }

    public final boolean L() {
        if (H()) {
            return false;
        }
        return f0.g(this.f29931c.d(), "re");
    }

    public final void M(boolean z10) {
        this.f29931c.n(z10).R(new a(new AfcViewModel$setAfcSettingInfo$1(this))).M(new e(z10, this)).O(new f(new AfcViewModel$setAfcSettingInfo$3(z10, this))).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public final void Q(boolean z10, @Nullable Integer num) {
        this.f29932d = num != null && D().g().contains(num);
        this.f29931c.j(z10, num).doOnSubscribe(new g(new AfcViewModel$setChannelInfo$1(this))).doOnNext(new h(new AfcViewModel$setChannelInfo$2(this))).doOnError(new i(new AfcViewModel$setChannelInfo$3(this))).doFinally(new j(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final void V() {
        Z();
        this.f29933e.b(this.f29931c.m().flatMap(new l(AfcViewModel$startAfcStatusRefresh$1.f29939a)).repeatWhen(new m(AfcViewModel$startAfcStatusRefresh$2.f29940a)).retryWhen(new b(AfcViewModel$startAfcStatusRefresh$3.f29941a)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public final void Z() {
        this.f29933e.e();
    }

    public final void a0(@Nullable List<String> list) {
        this.f29931c.c(list).R(new c(new AfcViewModel$updateAfcDeviceInfo$1(this))).L(new d(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        Z();
    }

    @NotNull
    public final LiveData<Integer> x() {
        return y();
    }

    @NotNull
    public final LiveData<b> z() {
        return this.f29934f;
    }
}
