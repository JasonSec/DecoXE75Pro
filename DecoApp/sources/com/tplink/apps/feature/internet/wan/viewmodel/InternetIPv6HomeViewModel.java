package com.tplink.apps.feature.internet.wan.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.internet.wan.model.c;
import com.tplink.apps.data.internet.wan.model.d;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.disposables.b;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v4.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetIPv6HomeViewModel;", "Lcom/tplink/apps/feature/internet/wan/viewmodel/a;", "Lcom/tplink/apps/data/internet/wan/model/c;", "Landroidx/lifecycle/LiveData;", "", "y", "Lkotlin/d1;", "E", "F", "enable", "z", "Lv4/a;", "e", "Lv4/a;", "internetConnectionRepository", "Landroidx/lifecycle/f0;", "f", "Landroidx/lifecycle/f0;", "ipv6SettingStatusLiveData", "Lio/reactivex/disposables/b;", "g", "Lio/reactivex/disposables/b;", "ipv6OpenDisposable", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lv4/a;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class InternetIPv6HomeViewModel extends a<c> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final a f31615e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<Boolean> f31616f = new f0<>();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private b f31617g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public InternetIPv6HomeViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var, aVar);
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(aVar, "internetConnectionRepository");
        this.f31615e = aVar;
        g().r(aVar.p(), new j(new l<d, d1>(this) {
            final /* synthetic */ InternetIPv6HomeViewModel this$0;

            {
                this.this$0 = r1;
            }

            public final void a(d dVar) {
                this.this$0.g().n(dVar.e());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((d) obj);
                return d1.f92397a;
            }
        }));
    }

    /* access modifiers changed from: private */
    public static final void A(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B(InternetIPv6HomeViewModel internetIPv6HomeViewModel) {
        kotlin.jvm.internal.f0.p(internetIPv6HomeViewModel, "this$0");
        internetIPv6HomeViewModel.E();
    }

    /* access modifiers changed from: private */
    public static final void C(InternetIPv6HomeViewModel internetIPv6HomeViewModel) {
        kotlin.jvm.internal.f0.p(internetIPv6HomeViewModel, "this$0");
        internetIPv6HomeViewModel.f31616f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void D(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void E() {
        F();
        this.f31615e.L();
    }

    public final void F() {
        this.f31615e.T();
    }

    @NotNull
    public final LiveData<Boolean> y() {
        return this.f31616f;
    }

    public final void z(boolean z10) {
        b bVar = this.f31617g;
        if (bVar != null) {
            kotlin.jvm.internal.f0.m(bVar);
            if (!bVar.isDisposed()) {
                b bVar2 = this.f31617g;
                kotlin.jvm.internal.f0.m(bVar2);
                bVar2.dispose();
            }
        }
        this.f31617g = this.f31615e.r(z10).R(new k(new InternetIPv6HomeViewModel$openMultiWanIPv6$1(this))).L(new l(this)).N0(io.reactivex.schedulers.b.d()).L0(new m(this), new n(new InternetIPv6HomeViewModel$openMultiWanIPv6$4(this)));
    }
}
