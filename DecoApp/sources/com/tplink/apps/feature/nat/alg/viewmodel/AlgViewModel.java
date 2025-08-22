package com.tplink.apps.feature.nat.alg.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.nat.alg.bean.analysis.ALGAnalysis;
import com.tplink.apps.feature.nat.alg.bean.analysis.ALGSaveReportBean;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u5.b;
import v5.a;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b6\u00107J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0006\u0010\u0005\u001a\u00020\u0003J\u0006\u0010\u0007\u001a\u00020\u0006JF\u0010\u0010\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003JF\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0003R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0$8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00068"}, d2 = {"Lcom/tplink/apps/feature/nat/alg/viewmodel/AlgViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Landroidx/lifecycle/LiveData;", "", "w", "u", "Lkotlin/d1;", "z", "pptpEnable", "l2tpEnable", "ipsecEnable", "ftpEnable", "tftpEnable", "h323Enable", "rtspEnable", "sipEnable", "G", "y", "x", "Lv5/a;", "c", "Lv5/a;", "algRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "r", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "algGetEvent", "e", "t", "algSetEvent", "Lu5/b;", "f", "Lu5/b;", "dialingRestrictionBean", "Landroidx/lifecycle/f0;", "g", "Landroidx/lifecycle/f0;", "v", "()Landroidx/lifecycle/f0;", "L", "(Landroidx/lifecycle/f0;)V", "dialingRestrictionLiveData", "Lu5/a;", "h", "Lu5/a;", "s", "()Lu5/a;", "K", "(Lu5/a;)V", "algInfoBean", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lv5/a;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class AlgViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f32470c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f32471d = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f32472e = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public b f32473f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private f0<b> f32474g = new SingleLiveEvent();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private u5.a f32475h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public AlgViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "algRepository");
        this.f32470c = aVar;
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
    public static final void C(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void E(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I(AlgViewModel algViewModel, u5.a aVar) {
        kotlin.jvm.internal.f0.p(algViewModel, "this$0");
        kotlin.jvm.internal.f0.p(aVar, "$algInfo");
        algViewModel.f32475h = aVar;
        algViewModel.f32472e.n(Boolean.TRUE);
        algViewModel.e(ALGAnalysis.CATEGORY_ALG, "Save", rd.b.a().z(new ALGSaveReportBean(aVar, SaveResult.SUCCESS, (String) null)));
    }

    /* access modifiers changed from: private */
    public static final void J(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void G(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        u5.a aVar = new u5.a(z10, z11, z12, z13, z14, z15, z16, z17);
        this.f32470c.n(aVar).R(new a(new AlgViewModel$setALGInfo$1(this))).M(new b(this, aVar)).O(new c(new AlgViewModel$setALGInfo$3(this, aVar))).J0();
    }

    public final void K(@Nullable u5.a aVar) {
        this.f32475h = aVar;
    }

    public final void L(@NotNull f0<b> f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "<set-?>");
        this.f32474g = f0Var;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> r() {
        return this.f32471d;
    }

    @Nullable
    public final u5.a s() {
        return this.f32475h;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> t() {
        return this.f32472e;
    }

    public final boolean u() {
        return this.f32470c.p();
    }

    @NotNull
    public final f0<b> v() {
        return this.f32474g;
    }

    @NotNull
    public final LiveData<Boolean> w() {
        return this.f32470c.c();
    }

    public final boolean x() {
        return this.f32470c.k();
    }

    public final boolean y(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        u5.a aVar = this.f32475h;
        if (!(aVar != null && z10 == aVar.o())) {
            return true;
        }
        u5.a aVar2 = this.f32475h;
        if (!(aVar2 != null && z11 == aVar2.n())) {
            return true;
        }
        u5.a aVar3 = this.f32475h;
        if (!(aVar3 != null && z12 == aVar3.m())) {
            return true;
        }
        u5.a aVar4 = this.f32475h;
        if (!(aVar4 != null && z13 == aVar4.k())) {
            return true;
        }
        u5.a aVar5 = this.f32475h;
        if (!(aVar5 != null && z14 == aVar5.r())) {
            return true;
        }
        u5.a aVar6 = this.f32475h;
        if (!(aVar6 != null && z15 == aVar6.l())) {
            return true;
        }
        u5.a aVar7 = this.f32475h;
        if (!(aVar7 != null && z16 == aVar7.p())) {
            return true;
        }
        u5.a aVar8 = this.f32475h;
        return !(aVar8 != null && z17 == aVar8.q());
    }

    public final void z() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f32470c.e().doOnSubscribe(new d(new AlgViewModel$requestData$1(this))).doOnNext(new e(new AlgViewModel$requestData$2(this))).doOnError(new f(new AlgViewModel$requestData$3(this))));
        if (this.f32470c.d()) {
            arrayList.add(this.f32470c.b());
        }
        if (this.f32470c.m()) {
            arrayList.add(this.f32470c.i().doOnSubscribe(new g(new AlgViewModel$requestData$4(this))).doOnNext(new h(new AlgViewModel$requestData$5(this))).doOnError(new i(new AlgViewModel$requestData$6(this))));
        }
        z.mergeDelayError(arrayList).subscribe();
    }
}
