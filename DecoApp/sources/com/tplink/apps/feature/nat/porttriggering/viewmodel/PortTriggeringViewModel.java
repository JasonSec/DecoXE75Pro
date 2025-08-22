package com.tplink.apps.feature.nat.porttriggering.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.nat.porttriggering.model.PortTriggeringInfo;
import com.tplink.apps.data.nat.porttriggering.model.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.nat.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0019\b\u0007\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b+\u0010,J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0006\u0010\f\u001a\u00020\u0002R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR'\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006/"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "A", "Lkotlin/d1;", "u", "Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "portTriggeringInfo", "n", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/nat/porttriggering/model/c;", "y", "z", "Lb6/a;", "c", "Lb6/a;", "portTriggeringRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "t", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "portTriggeringGetEvent", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "e", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "s", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "portTriggeringDeleteEvent", "Ljava/util/ArrayList;", "Le8/a;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "r", "()Ljava/util/ArrayList;", "portList", "g", "Lcom/tplink/apps/data/nat/porttriggering/model/c;", "portTriggeringInfoList", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lb6/a;)V", "h", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PortTriggeringViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f33000h = new a((u) null);

    /* renamed from: i  reason: collision with root package name */
    private static final int f33001i = 16;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b6.a f33002c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f33003d = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f33004e = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<e8.a> f33005f = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public c f33006g = new c((Integer) null, (ArrayList) null, 3, (u) null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/nat/porttriggering/viewmodel/PortTriggeringViewModel$a;", "", "", "DEFAULT_MAX_COUNT", "I", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PortTriggeringViewModel(@NotNull m0 m0Var, @NotNull b6.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "portTriggeringRepository");
        this.f33002c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void o(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p(PortTriggeringViewModel portTriggeringViewModel) {
        f0.p(portTriggeringViewModel, "this$0");
        portTriggeringViewModel.f33004e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final int A() {
        return c.e.mp_wl_port_triggering;
    }

    public final void n(@NotNull PortTriggeringInfo portTriggeringInfo) {
        f0.p(portTriggeringInfo, "portTriggeringInfo");
        String portTriggeringId = portTriggeringInfo.getPortTriggeringId();
        if (portTriggeringId != null) {
            this.f33002c.d(portTriggeringId).R(new n(new PortTriggeringViewModel$deletePortTriggeringItem$1$1(this))).L0(new o(this), new p(new PortTriggeringViewModel$deletePortTriggeringItem$1$3(this)));
        }
    }

    @NotNull
    public final ArrayList<e8.a> r() {
        return this.f33005f;
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> s() {
        return this.f33004e;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> t() {
        return this.f33003d;
    }

    public final void u() {
        this.f33002c.a().doOnSubscribe(new k(new PortTriggeringViewModel$getPortTriggeringList$1(this))).subscribe(new l(new PortTriggeringViewModel$getPortTriggeringList$2(this)), new m(new PortTriggeringViewModel$getPortTriggeringList$3(this)));
    }

    @NotNull
    public final LiveData<com.tplink.apps.data.nat.porttriggering.model.c> y() {
        return this.f33002c.f();
    }

    public final int z() {
        Integer e10;
        com.tplink.apps.data.nat.porttriggering.model.c f10 = y().f();
        if (f10 == null || (e10 = f10.e()) == null) {
            return 16;
        }
        return e10.intValue();
    }
}
