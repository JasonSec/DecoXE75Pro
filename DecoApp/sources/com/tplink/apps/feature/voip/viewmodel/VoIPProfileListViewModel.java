package com.tplink.apps.feature.voip.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Info;
import com.tplink.apps.data.internet.wan.model.IPv4Lan;
import com.tplink.apps.data.internet.wan.model.IPv4Wan;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.ServiceInfo;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z6.a;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\b\b\u0001\u0010%\u001a\u00020\"¢\u0006\u0004\b9\u0010:J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0007J\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0007J\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007J\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018J\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0002J\u0006\u0010\u001d\u001a\u00020\u0002R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010(R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00103¨\u0006;"}, d2 = {"Lcom/tplink/apps/feature/voip/viewmodel/VoIPProfileListViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "F", "E", "Lcom/tplink/apps/data/voip/model/a;", "x", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/internet/wan/model/e;", "v", "A", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "C", "w", "B", "u", "z", "", "y", "Lkotlin/d1;", "D", "profileBean", "O", "", "profileId", "H", "enable", "L", "G", "Lz6/a;", "c", "Lz6/a;", "voipProfileRepository", "Lu4/a;", "d", "Lu4/a;", "internetMultiWanRepository", "Landroidx/lifecycle/f0;", "e", "Landroidx/lifecycle/f0;", "mVoIPMultiWanInfoSetEvent", "f", "mRemoveProfileEvent", "g", "ipv4SettingStatusLiveData", "Lio/reactivex/disposables/b;", "h", "Lio/reactivex/disposables/b;", "ipv4WanSetDisposable", "i", "Z", "mProfileUsedForInternet", "j", "mProfileUsedForIPTV", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lz6/a;Lu4/a;)V", "voip_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class VoIPProfileListViewModel extends BaseSavedStateViewModel {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final a f43591c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final u4.a f43592d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final f0<Boolean> f43593e = new SingleLiveEvent();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<Boolean> f43594f = new SingleLiveEvent();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final f0<Boolean> f43595g = new f0<>();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private b f43596h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f43597i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f43598j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public VoIPProfileListViewModel(@NotNull m0 m0Var, @NotNull a aVar, @NotNull @Named("voip") u4.a aVar2) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "voipProfileRepository");
        kotlin.jvm.internal.f0.p(aVar2, "internetMultiWanRepository");
        this.f43591c = aVar;
        this.f43592d = aVar2;
    }

    /* access modifiers changed from: private */
    public static final void I(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J(VoIPProfileListViewModel voIPProfileListViewModel) {
        kotlin.jvm.internal.f0.p(voIPProfileListViewModel, "this$0");
        voIPProfileListViewModel.f43594f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void K(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M(VoIPProfileListViewModel voIPProfileListViewModel) {
        kotlin.jvm.internal.f0.p(voIPProfileListViewModel, "this$0");
        voIPProfileListViewModel.f43595g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void N(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q(VoIPProfileListViewModel voIPProfileListViewModel) {
        kotlin.jvm.internal.f0.p(voIPProfileListViewModel, "this$0");
        voIPProfileListViewModel.f43593e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void R(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final LiveData<com.tplink.apps.data.voip.model.a> A() {
        return this.f43591c.e();
    }

    @NotNull
    public final LiveData<Boolean> B() {
        return this.f43593e;
    }

    @NotNull
    public final LiveData<List<InternetMultiWanProfile>> C() {
        return this.f43591c.b();
    }

    public final void D() {
        z.mergeDelayError(this.f43591c.c(), (z<com.tplink.apps.data.voip.model.a>) this.f43591c.h(), (z<com.tplink.apps.data.voip.model.a>) this.f43592d.g()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final boolean E() {
        return this.f43598j;
    }

    public final boolean F() {
        return this.f43597i;
    }

    public final boolean G() {
        return this.f43591c.d();
    }

    public final void H(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        this.f43592d.M(str).R(new a(new VoIPProfileListViewModel$removeProfile$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new b(this), new c(new VoIPProfileListViewModel$removeProfile$3(this)));
    }

    public final void L(boolean z10) {
        b bVar = this.f43596h;
        if (bVar != null) {
            kotlin.jvm.internal.f0.m(bVar);
            if (!bVar.isDisposed()) {
                b bVar2 = this.f43596h;
                kotlin.jvm.internal.f0.m(bVar2);
                bVar2.dispose();
            }
        }
        InternetMultiWanProfile e10 = this.f43591c.a().e();
        if (e10 != null) {
            ProfileInfo profileInfo = e10.getProfileInfo();
            if (kotlin.jvm.internal.f0.g(profileInfo != null ? profileInfo.getProfileType() : null, "voip")) {
                this.f43596h = this.f43592d.t(new InternetMultiWanProfile(e10.getProfileInfo(), (VlanInfo) null, (MacClone) null, new IPv4Info(new IPv4Wan((String) null, (IPInfo) null, Boolean.valueOf(z10), (Boolean) null, (UserInfo) null, (ServiceInfo) null, (String) null, (IPInfo) null, (IPInfo) null, (IPInfo) null, (String) null, (String) null, (Boolean) null, (Integer) null, 16379, (u) null), (IPv4Lan) null, 2, (u) null), (IPv6Info) null, (IPTVInfo) null, 54, (u) null)).N0(io.reactivex.schedulers.b.d()).L0(new d(this), new e(new VoIPProfileListViewModel$setMultiWanIPv4PingInfo$1$2(this)));
            }
        }
    }

    public final void O(@NotNull com.tplink.apps.data.voip.model.a aVar) {
        kotlin.jvm.internal.f0.p(aVar, "profileBean");
        this.f43591c.i(aVar).R(new f(new VoIPProfileListViewModel$setVoIPMultiWanInfo$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new g(this), new h(new VoIPProfileListViewModel$setVoIPMultiWanInfo$3(this)));
    }

    @NotNull
    public final LiveData<Boolean> u() {
        return this.f43595g;
    }

    @NotNull
    public final LiveData<e> v() {
        return this.f43592d.m();
    }

    @NotNull
    public final LiveData<List<InternetMultiWanProfile>> w() {
        return this.f43592d.O();
    }

    @NotNull
    public final com.tplink.apps.data.voip.model.a x() {
        return this.f43591c.a();
    }

    public final int y() {
        return this.f43592d.j();
    }

    @NotNull
    public final LiveData<Boolean> z() {
        return this.f43594f;
    }
}
