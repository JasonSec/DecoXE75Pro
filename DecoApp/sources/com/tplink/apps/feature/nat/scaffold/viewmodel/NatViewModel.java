package com.tplink.apps.feature.nat.scaffold.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import c6.a;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.nat.scaffold.model.b;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.resource.k;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/feature/nat/scaffold/viewmodel/NatViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "l", "", "enable", "m", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/nat/scaffold/model/a;", "j", "Lc6/a;", "c", "Lc6/a;", "natRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "k", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "setNatStatusEvent", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lc6/a;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class NatViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f33032c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f33033d = new SingleLiveEvent<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public NatViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        f0.p(m0Var, "savedStateHandle");
        f0.p(aVar, "natRepository");
        this.f33032c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void n(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final LiveData<k<com.tplink.apps.data.nat.scaffold.model.a>> j() {
        return this.f33032c.c();
    }

    @NotNull
    public final SingleLiveEvent<Boolean> k() {
        return this.f33033d;
    }

    public final void l() {
        this.f33032c.b().subscribe();
    }

    public final void m(boolean z10) {
        com.tplink.apps.data.nat.scaffold.model.a aVar;
        String str = z10 ? "on" : "off";
        k f10 = j().f();
        this.f33032c.a(new b((f10 == null || (aVar = (com.tplink.apps.data.nat.scaffold.model.a) f10.c()) == null) ? null : aVar.e(), str)).doOnSubscribe(new a(new NatViewModel$setNatEnable$1(this))).subscribe(new b(new NatViewModel$setNatEnable$2(this)), new c(new NatViewModel$setNatEnable$3(this)));
    }
}
