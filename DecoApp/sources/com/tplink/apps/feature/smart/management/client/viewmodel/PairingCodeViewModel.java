package com.tplink.apps.feature.smart.management.client.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0019\b\u0007\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\nH\u0014R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006&"}, d2 = {"Lcom/tplink/apps/feature/smart/management/client/viewmodel/PairingCodeViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "expiredTime", "o", "Landroidx/lifecycle/LiveData;", "Lh5/a;", "n", "m", "iotClientId", "Lkotlin/d1;", "p", "nodeId", "s", "u", "onCleared", "Lk5/a;", "c", "Lk5/a;", "mMeshMatterRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "mPairCodesLiveData", "e", "mCountDownLiveData", "Lio/reactivex/disposables/b;", "f", "Lio/reactivex/disposables/b;", "mPairingCodeDispose", "g", "mCountDownDispose", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lk5/a;)V", "h", "a", "management_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PairingCodeViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f40366h = new a((u) null);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public static final String f40367i = n0.d(PairingCodeViewModel.class).t();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final k5.a f40368c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public SingleLiveEvent<h5.a> f40369d = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public SingleLiveEvent<Long> f40370e = new SingleLiveEvent<>();
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private b f40371f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private b f40372g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/smart/management/client/viewmodel/PairingCodeViewModel$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "management_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PairingCodeViewModel(@NotNull m0 m0Var, @NotNull k5.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "mMeshMatterRepository");
        this.f40368c = aVar;
    }

    private final long o(long j10) {
        long currentTimeMillis = (j10 - System.currentTimeMillis()) / ((long) 1000);
        if (currentTimeMillis > 0) {
            return (currentTimeMillis / ((long) 60)) + 1;
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final LiveData<Long> m() {
        return this.f40370e;
    }

    @NotNull
    public final LiveData<h5.a> n() {
        return this.f40369d;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f40371f;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        u();
    }

    public final void p(long j10) {
        b bVar = this.f40371f;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
        this.f40371f = this.f40368c.v(j10).doOnNext(new a(new PairingCodeViewModel$requestPairingCode$2(this))).doOnError(new b(new PairingCodeViewModel$requestPairingCode$3(this))).subscribe();
    }

    public final void s(long j10) {
        u();
        long d10 = this.f40368c.d(j10);
        long o10 = o(d10);
        this.f40370e.n(Long.valueOf(o10));
        String str = f40367i;
        td.a.l(str, "change show time: " + o10);
        this.f40372g = z.intervalRange(0, o10, (d10 - System.currentTimeMillis()) % ((long) 60000), 60000, TimeUnit.MILLISECONDS).doOnNext(new c(new PairingCodeViewModel$startTimer$1(this))).subscribe();
    }

    public final void u() {
        b bVar = this.f40372g;
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
    }
}
