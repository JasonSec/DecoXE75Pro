package com.tplink.apps.feature.advanced.more.firewall.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import i4.a;
import io.reactivex.disposables.b;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004J\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/advanced/more/firewall/viewmodel/FirewallViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "onCleared", "Landroidx/lifecycle/LiveData;", "Lh4/a;", "n", "", "k", "l", "firewallBean", "o", "Li4/a;", "c", "Li4/a;", "firewallRepository", "Landroidx/lifecycle/f0;", "d", "Landroidx/lifecycle/f0;", "mFirewallFailEvent", "e", "Lh4/a;", "j", "()Lh4/a;", "Lio/reactivex/disposables/b;", "f", "Lio/reactivex/disposables/b;", "mFirewallDisposable", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Li4/a;)V", "more_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class FirewallViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f30005c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final f0<Boolean> f30006d = new f0<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h4.a f30007e = new h4.a(false, false, false, 7, (u) null);
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private b f30008f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public FirewallViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "firewallRepository");
        this.f30005c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void m(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final h4.a j() {
        return this.f30007e;
    }

    @NotNull
    public final LiveData<Boolean> k() {
        return this.f30006d;
    }

    public final void l() {
        b bVar = this.f30008f;
        if (bVar != null) {
            if (bVar != null) {
                bVar.dispose();
            }
            this.f30008f = null;
        }
        this.f30008f = this.f30005c.a().doOnError(new a(new FirewallViewModel$getFirewallInfo$1(this))).subscribe();
    }

    @NotNull
    public final LiveData<h4.a> n() {
        return this.f30005c.b();
    }

    public final void o(@NotNull h4.a aVar) {
        kotlin.jvm.internal.f0.p(aVar, "firewallBean");
        this.f30005c.c(aVar).O(new b(new FirewallViewModel$setFirewallInfo$1(this))).J0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f30008f;
        if (bVar != null) {
            if (bVar != null) {
                bVar.dispose();
            }
            this.f30008f = null;
        }
    }
}
