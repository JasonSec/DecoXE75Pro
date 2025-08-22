package com.tplink.apps.feature.qos.dpi.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.qos.dpi.model.b;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import gm.l;
import io.reactivex.z;
import java.util.List;
import k6.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bJ\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\bJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0004J\u0006\u0010\u0011\u001a\u00020\nR\u001a\u0010\u0017\u001a\u00020\u00128\u0004X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00188\u0004X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001e8\u0004X\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosBaseViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "id", "Lcom/tplink/apps/data/qos/dpi/model/c;", "k", "Lcom/tplink/apps/data/qos/dpi/model/b;", "j", "Landroidx/lifecycle/LiveData;", "m", "", "l", "Lcom/tplink/apps/data/qos/dpi/model/d;", "params", "Lio/reactivex/z;", "Lcom/tplink/apps/data/qos/dpi/model/a;", "r", "q", "Lk6/a;", "c", "Lk6/a;", "p", "()Lk6/a;", "mDpiQosRepository", "Landroidx/lifecycle/d0;", "d", "Landroidx/lifecycle/d0;", "o", "()Landroidx/lifecycle/d0;", "mDpiQosOverviewInfoData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "e", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "n", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "mDpiQosModifyEvent", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lk6/a;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public abstract class DpiQosBaseViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f38691c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d0<b> f38692d = new d0<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f38693e = new SingleLiveEvent2<>((Object) null, 1, (u) null);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DpiQosBaseViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "mDpiQosRepository");
        this.f38691c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Nullable
    public final b j() {
        return this.f38691c.g();
    }

    @Nullable
    public final c k(@NotNull String str) {
        List<c> list;
        f0.p(str, "id");
        b g10 = this.f38691c.g();
        if (g10 == null || (list = g10.a()) == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        for (c next : list) {
            if (f0.g(next.x(), str)) {
                return next;
            }
        }
        return null;
    }

    @NotNull
    public final LiveData<Boolean> l() {
        return this.f38693e;
    }

    @NotNull
    public final LiveData<b> m() {
        return this.f38692d;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final SingleLiveEvent2<Boolean> n() {
        return this.f38693e;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final d0<b> o() {
        return this.f38692d;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final a p() {
        return this.f38691c;
    }

    public final boolean q() {
        return this.f38691c.o();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final z<com.tplink.apps.data.qos.dpi.model.a> r(@NotNull d dVar) {
        f0.p(dVar, "params");
        z<com.tplink.apps.data.qos.dpi.model.a> doOnError = this.f38691c.b(dVar).doOnSubscribe(new f(new DpiQosBaseViewModel$setDpiQosInfo$1(this))).doOnNext(new g(new DpiQosBaseViewModel$setDpiQosInfo$2(this))).doOnError(new h(new DpiQosBaseViewModel$setDpiQosInfo$3(this)));
        f0.o(doOnError, "protected fun setDpiQosI….postValue(false) }\n    }");
        return doOnError;
    }
}
