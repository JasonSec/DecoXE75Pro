package com.tplink.apps.feature.internet.wan.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.internet.wan.model.b;
import com.tplink.apps.data.internet.wan.model.d;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bJ\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv4HomeViewModel;", "Lcom/tplink/apps/feature/internet/wan/viewmodel/a;", "Lcom/tplink/apps/data/internet/wan/model/b;", "", "enablePing", "Lkotlin/d1;", "A", "z", "Landroidx/lifecycle/LiveData;", "y", "F", "G", "Lv4/a;", "e", "Lv4/a;", "internetConnectionRepository", "Landroidx/lifecycle/f0;", "f", "Landroidx/lifecycle/f0;", "ipv4SettingStatusLiveData", "Lio/reactivex/disposables/b;", "g", "Lio/reactivex/disposables/b;", "ipv4WanSetDisposable", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lv4/a;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class InternetIPv4HomeViewModel extends a<b> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final a f31612e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<Boolean> f31613f = new f0<>();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private io.reactivex.disposables.b f31614g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public InternetIPv4HomeViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var, aVar);
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(aVar, "internetConnectionRepository");
        this.f31612e = aVar;
        g().r(aVar.p(), new b(new l<d, d1>(this) {
            final /* synthetic */ InternetIPv4HomeViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(d dVar) {
                this.this$0.g().n(dVar != null ? dVar.f() : null);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((d) obj);
                return d1.f92397a;
            }
        }));
    }

    private final void A(boolean z10) {
        io.reactivex.disposables.b bVar = this.f31614g;
        if (bVar != null) {
            kotlin.jvm.internal.f0.m(bVar);
            if (!bVar.isDisposed()) {
                io.reactivex.disposables.b bVar2 = this.f31614g;
                kotlin.jvm.internal.f0.m(bVar2);
                bVar2.dispose();
            }
        }
        this.f31614g = this.f31612e.i(z10).R(new c(new InternetIPv4HomeViewModel$setMultiWanIPv4PingInfo$1(this))).L(new d(this)).N0(io.reactivex.schedulers.b.d()).L0(new e(this), new f(new InternetIPv4HomeViewModel$setMultiWanIPv4PingInfo$4(this)));
    }

    /* access modifiers changed from: private */
    public static final void B(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C(InternetIPv4HomeViewModel internetIPv4HomeViewModel) {
        kotlin.jvm.internal.f0.p(internetIPv4HomeViewModel, "this$0");
        internetIPv4HomeViewModel.F();
    }

    /* access modifiers changed from: private */
    public static final void D(InternetIPv4HomeViewModel internetIPv4HomeViewModel) {
        kotlin.jvm.internal.f0.p(internetIPv4HomeViewModel, "this$0");
        internetIPv4HomeViewModel.f31613f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void E(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void F() {
        G();
        this.f31612e.L();
    }

    public final void G() {
        this.f31612e.T();
    }

    @NotNull
    public final LiveData<Boolean> y() {
        return this.f31613f;
    }

    public final void z(boolean z10) {
        if (p()) {
            A(z10);
        }
    }
}
