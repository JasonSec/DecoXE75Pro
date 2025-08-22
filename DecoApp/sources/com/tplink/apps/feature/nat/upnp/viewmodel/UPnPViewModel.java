package com.tplink.apps.feature.nat.upnp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import com.tplink.apps.feature.nat.upnp.bean.analysis.UPnPAnalysis;
import com.tplink.apps.feature.nat.upnp.bean.analysis.UPnPSaveInfoReportBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import e6.a;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b)\u0010*J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003J\u0006\u0010\t\u001a\u00020\u0003J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0003R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R*\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/nat/upnp/viewmodel/UPnPViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Landroidx/lifecycle/LiveData;", "", "o", "Lkotlin/d1;", "s", "enable", "C", "A", "p", "B", "Le6/a;", "c", "Le6/a;", "upnpRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "y", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "upnpStatusGetEvent", "e", "z", "upnpStatusSetEvent", "Landroidx/lifecycle/f0;", "f", "Landroidx/lifecycle/f0;", "x", "()Landroidx/lifecycle/f0;", "G", "(Landroidx/lifecycle/f0;)V", "upnpStatus", "", "Ld6/a;", "g", "w", "F", "upnpClientListLiveData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Le6/a;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class UPnPViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f33051c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f33052d = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f33053e = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private f0<Boolean> f33054f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private f0<List<d6.a>> f33055g = new f0<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public UPnPViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "upnpRepository");
        this.f33051c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void D(UPnPViewModel uPnPViewModel, boolean z10) {
        kotlin.jvm.internal.f0.p(uPnPViewModel, "this$0");
        uPnPViewModel.f33054f.n(Boolean.valueOf(z10));
        uPnPViewModel.f33053e.n(Boolean.TRUE);
        uPnPViewModel.e(UPnPAnalysis.CATEGORY_UPNP, "Save", b.a().z(new UPnPSaveInfoReportBean(z10, SaveResult.SUCCESS, (String) null)));
    }

    /* access modifiers changed from: private */
    public static final void E(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final boolean A() {
        return this.f33051c.m();
    }

    public final boolean B() {
        return this.f33051c.n();
    }

    public final void C(boolean z10) {
        this.f33051c.j(z10).L0(new c(this, z10), new d(new UPnPViewModel$setUPnPStatus$2(this, z10)));
    }

    public final void F(@NotNull f0<List<d6.a>> f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "<set-?>");
        this.f33055g = f0Var;
    }

    public final void G(@NotNull f0<Boolean> f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "<set-?>");
        this.f33054f = f0Var;
    }

    @NotNull
    public final LiveData<Boolean> o() {
        return this.f33051c.c();
    }

    public final void p() {
        this.f33051c.g().subscribe(new a(new UPnPViewModel$getUPnPPortMapTable$1(this)), new b(new UPnPViewModel$getUPnPPortMapTable$2(this)));
    }

    public final void s() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f33051c.h().doOnSubscribe(new e(new UPnPViewModel$getUPnPStatus$1(this))).doOnNext(new f(new UPnPViewModel$getUPnPStatus$2(this))).doOnError(new g(new UPnPViewModel$getUPnPStatus$3(this))));
        if (this.f33051c.d()) {
            arrayList.add(this.f33051c.b());
        }
        z.mergeDelayError(arrayList).subscribe();
    }

    @NotNull
    public final f0<List<d6.a>> w() {
        return this.f33055g;
    }

    @NotNull
    public final f0<Boolean> x() {
        return this.f33054f;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> y() {
        return this.f33052d;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> z() {
        return this.f33053e;
    }
}
