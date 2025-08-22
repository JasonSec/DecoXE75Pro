package com.tplink.apps.feature.iptv.multiwan.viewmodel;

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
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002J\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002J\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanProfileViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/internet/wan/model/e;", "l", "", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "n", "k", "m", "", "p", "", "o", "Lkotlin/d1;", "q", "", "profileId", "r", "Lu4/a;", "c", "Lu4/a;", "iptvMultiWanRepository", "Landroidx/lifecycle/f0;", "d", "Landroidx/lifecycle/f0;", "mRemoveProfileEvent", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lu4/a;)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class IPTVMultiWanProfileViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final u4.a f31817c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final f0<Boolean> f31818d = new SingleLiveEvent();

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

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IPTVMultiWanProfileViewModel f31819a;

        public b(IPTVMultiWanProfileViewModel iPTVMultiWanProfileViewModel) {
            this.f31819a = iPTVMultiWanProfileViewModel;
        }

        public final List<? extends InternetMultiWanProfile> apply(List<? extends InternetMultiWanProfile> list) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f31819a.m());
            ArrayList arrayList2 = new ArrayList();
            for (Object next : list) {
                ProfileInfo profileInfo = ((InternetMultiWanProfile) next).getProfileInfo();
                if (kotlin.jvm.internal.f0.g(profileInfo != null ? profileInfo.getIspType() : null, "isp")) {
                    arrayList2.add(next);
                }
            }
            arrayList.addAll(arrayList2);
            return arrayList;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public IPTVMultiWanProfileViewModel(@NotNull m0 m0Var, @NotNull @Named("iptv") u4.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "iptvMultiWanRepository");
        this.f31817c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t(IPTVMultiWanProfileViewModel iPTVMultiWanProfileViewModel) {
        kotlin.jvm.internal.f0.p(iPTVMultiWanProfileViewModel, "this$0");
        iPTVMultiWanProfileViewModel.f31818d.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final LiveData<List<InternetMultiWanProfile>> k() {
        LiveData<List<InternetMultiWanProfile>> b10 = r0.b(this.f31817c.O(), new a());
        kotlin.jvm.internal.f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public final LiveData<e> l() {
        return this.f31817c.m();
    }

    @NotNull
    public final List<InternetMultiWanProfile> m() {
        return this.f31817c.y();
    }

    @NotNull
    public final LiveData<List<InternetMultiWanProfile>> n() {
        LiveData<List<InternetMultiWanProfile>> b10 = r0.b(this.f31817c.O(), new b(this));
        kotlin.jvm.internal.f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    public final int o() {
        return this.f31817c.j();
    }

    @NotNull
    public final LiveData<Boolean> p() {
        return this.f31818d;
    }

    public final void q() {
        this.f31817c.g().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final void r(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "profileId");
        this.f31817c.M(str).R(new d(new IPTVMultiWanProfileViewModel$removeProfile$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new e(this), new f(new IPTVMultiWanProfileViewModel$removeProfile$3(this)));
    }
}
