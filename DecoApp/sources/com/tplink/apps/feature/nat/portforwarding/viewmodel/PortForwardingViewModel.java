package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import a6.a;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import c8.b;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import com.tplink.apps.data.nat.portforwarding.model.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.portforwarding.bean.analysis.PortForwardingAnalysis;
import com.tplink.apps.feature.nat.portforwarding.bean.analysis.PortForwardingModifyReportBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b+\u0010,J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0006\u0010\f\u001a\u00020\u0002J\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fJ\u0006\u0010\u0012\u001a\u00020\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR'\u0010%\u001a\u0012\u0012\u0004\u0012\u00020 0\rj\b\u0012\u0004\u0012\u00020 `\u000f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R'\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0\rj\b\u0012\u0004\u0012\u00020 `\u000f8\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$¨\u0006-"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "C", "Lkotlin/d1;", "w", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "portForwardingInfo", "n", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/nat/portforwarding/model/c;", "A", "B", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "r", "", "D", "La6/a;", "c", "La6/a;", "portForwardingRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "v", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "portForwardingGetEvent", "e", "u", "portForwardingDeleteEvent", "Lc8/b;", "f", "Ljava/util/ArrayList;", "t", "()Ljava/util/ArrayList;", "enablePortList", "g", "s", "disablePortList", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;La6/a;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PortForwardingViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f32881c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f32882d = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<String> f32883e = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<b> f32884f = new ArrayList<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<b> f32885g = new ArrayList<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PortForwardingViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "portForwardingRepository");
        this.f32881c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void o(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p(PortForwardingInfo portForwardingInfo, PortForwardingViewModel portForwardingViewModel) {
        f0.p(portForwardingInfo, "$portForwardingInfo");
        f0.p(portForwardingViewModel, "this$0");
        portForwardingViewModel.e(PortForwardingAnalysis.CATEGORY_VIRTUAL_SERVER, PortForwardingAnalysis.Action.ACTION_DELETE_VIRTUAL_SERVER, rd.b.a().z(new PortForwardingModifyReportBean(portForwardingInfo, SaveResult.SUCCESS, (String) null)));
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final LiveData<c> A() {
        return this.f32881c.k();
    }

    public final int B() {
        Integer h10;
        c f10 = A().f();
        if (f10 == null || (h10 = f10.h()) == null) {
            return 16;
        }
        return h10.intValue();
    }

    public final int C() {
        return this.f32881c.d() ? c.e.mp_wl_port_forwarding : c.e.mp_wl_port_forwarding_virtual_server;
    }

    public final boolean D() {
        return this.f32881c.j();
    }

    public final void n(@NotNull PortForwardingInfo portForwardingInfo) {
        f0.p(portForwardingInfo, "portForwardingInfo");
        String portForwardingId = portForwardingInfo.getPortForwardingId();
        if (portForwardingId != null) {
            this.f32881c.i(portForwardingId).R(new k(new PortForwardingViewModel$deletePortForwardingItem$1$1(this, portForwardingInfo))).L0(new l(portForwardingInfo, this), new m(new PortForwardingViewModel$deletePortForwardingItem$1$3(portForwardingInfo, this)));
        }
    }

    @Nullable
    public final ArrayList<String> r() {
        com.tplink.apps.data.nat.portforwarding.model.c f10 = A().f();
        if (f10 != null) {
            return f10.j();
        }
        return null;
    }

    @NotNull
    public final ArrayList<b> s() {
        return this.f32885g;
    }

    @NotNull
    public final ArrayList<b> t() {
        return this.f32884f;
    }

    @NotNull
    public final SingleLiveEvent<String> u() {
        return this.f32883e;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> v() {
        return this.f32882d;
    }

    public final void w() {
        this.f32881c.h().doOnSubscribe(new n(new PortForwardingViewModel$getPortForwardingList$1(this))).subscribe(new o(new PortForwardingViewModel$getPortForwardingList$2(this)), new p(new PortForwardingViewModel$getPortForwardingList$3(this)));
    }
}
