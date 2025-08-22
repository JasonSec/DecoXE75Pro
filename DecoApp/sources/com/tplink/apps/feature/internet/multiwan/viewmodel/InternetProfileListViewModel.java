package com.tplink.apps.feature.internet.multiwan.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010&\u001a\u00020%\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b'\u0010(J\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004J\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004J\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004J\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004J\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0010J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010$\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/apps/feature/internet/multiwan/viewmodel/InternetProfileListViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lcom/tplink/apps/data/internet/wan/model/e;", "w", "Landroidx/lifecycle/LiveData;", "t", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "u", "s", "", "r", "z", "", "y", "q", "Lkotlin/d1;", "v", "x", "enable", "", "profileId", "E", "A", "Lu4/a;", "c", "Lu4/a;", "internetMultiWanRepository", "Landroidx/lifecycle/f0;", "d", "Landroidx/lifecycle/f0;", "mConnectionInfoSetEvent", "e", "mRemoveProfileEvent", "f", "I", "mConnectionInfoSetErrorCode", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lu4/a;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class InternetProfileListViewModel extends BaseSavedStateViewModel {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final u4.a f31318c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final f0<Boolean> f31319d = new SingleLiveEvent();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final f0<Boolean> f31320e = new SingleLiveEvent();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f31321f = 1;

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<I, O> implements m.a {
        public final List<? extends InternetMultiWanProfile> apply(List<? extends InternetMultiWanProfile> list) {
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                ProfileInfo profileInfo = ((InternetMultiWanProfile) next).getProfileInfo();
                if (kotlin.jvm.internal.f0.g(profileInfo != null ? profileInfo.getIspType() : null, "custom")) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {
        public final List<? extends InternetMultiWanProfile> apply(List<? extends InternetMultiWanProfile> list) {
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                ProfileInfo profileInfo = ((InternetMultiWanProfile) next).getProfileInfo();
                if (kotlin.jvm.internal.f0.g(profileInfo != null ? profileInfo.getIspType() : null, "isp")) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public InternetProfileListViewModel(@NotNull m0 m0Var, @NotNull @Named("internet") u4.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "internetMultiWanRepository");
        this.f31318c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void B(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C(InternetProfileListViewModel internetProfileListViewModel) {
        kotlin.jvm.internal.f0.p(internetProfileListViewModel, "this$0");
        internetProfileListViewModel.f31320e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void D(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G(InternetProfileListViewModel internetProfileListViewModel) {
        kotlin.jvm.internal.f0.p(internetProfileListViewModel, "this$0");
        internetProfileListViewModel.f31319d.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void A(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        this.f31318c.M(str).R(new h(new InternetProfileListViewModel$removeProfile$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new i(this), new j(new InternetProfileListViewModel$removeProfile$3(this)));
    }

    public final void E(boolean z10, @Nullable String str) {
        this.f31318c.n(z10, str).R(new e(new InternetProfileListViewModel$setInternetMultiWanInfo$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new f(this), new g(new InternetProfileListViewModel$setInternetMultiWanInfo$3(this)));
    }

    public final int q() {
        return this.f31321f;
    }

    @NotNull
    public final LiveData<Boolean> r() {
        return this.f31319d;
    }

    @NotNull
    public final LiveData<List<InternetMultiWanProfile>> s() {
        LiveData<List<InternetMultiWanProfile>> b10 = r0.b(this.f31318c.O(), new a());
        kotlin.jvm.internal.f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public final LiveData<e> t() {
        return this.f31318c.m();
    }

    @NotNull
    public final LiveData<List<InternetMultiWanProfile>> u() {
        LiveData<List<InternetMultiWanProfile>> b10 = r0.b(this.f31318c.O(), new b());
        kotlin.jvm.internal.f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public final void v() {
        z.mergeDelayError(this.f31318c.C(), (z<e>) this.f31318c.g()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final e w() {
        e H = this.f31318c.H("internet");
        return H == null ? new e(false, (List) null, (List) null, (InternetMultiWanProfile) null, false, (Integer) null, 63, (u) null) : H;
    }

    public final void x() {
        this.f31318c.g().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final int y() {
        return this.f31318c.j();
    }

    @NotNull
    public final LiveData<Boolean> z() {
        return this.f31320e;
    }
}
