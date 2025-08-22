package androidx.datastore.rxjava2;

import androidx.annotation.RestrictTo;
import androidx.datastore.core.d;
import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.j;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.rx2.RxCompletableKt;
import kotlinx.coroutines.rx2.RxConvertKt;
import ol.o;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0011B\u001f\b\u0002\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0007J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\fH\u0007R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/datastore/rxjava2/RxDataStore;", "", "T", "Lio/reactivex/disposables/b;", "Lkotlin/d1;", "dispose", "", "isDisposed", "Lio/reactivex/a;", "d", "Lio/reactivex/j;", "c", "Lol/o;", "Lio/reactivex/i0;", "transform", "e", "Landroidx/datastore/core/d;", "a", "Landroidx/datastore/core/d;", "delegateDs", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Landroidx/datastore/core/d;Lkotlinx/coroutines/CoroutineScope;)V", "datastore-rxjava2_release"}, k = 1, mv = {1, 5, 1})
public final class RxDataStore<T> implements b {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f10967c = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final d<T> f10968a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final CoroutineScope f10969b;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ,\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Landroidx/datastore/rxjava2/RxDataStore$a;", "", "T", "Landroidx/datastore/core/d;", "delegateDs", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Landroidx/datastore/rxjava2/RxDataStore;", "a", "<init>", "()V", "datastore-rxjava2_release"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final <T> RxDataStore<T> a(@NotNull d<T> dVar, @NotNull CoroutineScope coroutineScope) {
            f0.p(dVar, "delegateDs");
            f0.p(coroutineScope, e.f17504e);
            return new RxDataStore<>(dVar, coroutineScope, (u) null);
        }
    }

    private RxDataStore(d<T> dVar, CoroutineScope coroutineScope) {
        this.f10968a = dVar;
        this.f10969b = coroutineScope;
    }

    public /* synthetic */ RxDataStore(d dVar, CoroutineScope coroutineScope, u uVar) {
        this(dVar, coroutineScope);
    }

    @NotNull
    @ExperimentalCoroutinesApi
    public final j<T> c() {
        return RxConvertKt.asFlowable(this.f10968a.getData(), this.f10969b.getCoroutineContext());
    }

    @NotNull
    public final io.reactivex.a d() {
        return RxCompletableKt.rxCompletable(this.f10969b.getCoroutineContext().minusKey(Job.Key), new RxDataStore$shutdownComplete$1(this, (c<? super RxDataStore$shutdownComplete$1>) null));
    }

    public void dispose() {
        Job.DefaultImpls.cancel$default(JobKt.getJob(this.f10969b.getCoroutineContext()), (CancellationException) null, 1, (Object) null);
    }

    @NotNull
    @ExperimentalCoroutinesApi
    public final i0<T> e(@NotNull o<T, i0<T>> oVar) {
        f0.p(oVar, "transform");
        return RxConvertKt.asSingle(BuildersKt__Builders_commonKt.async$default(this.f10969b, SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null), (CoroutineStart) null, new RxDataStore$updateDataAsync$1(this, oVar, (c<? super RxDataStore$updateDataAsync$1>) null), 2, (Object) null), this.f10969b.getCoroutineContext().minusKey(Job.Key));
    }

    public boolean isDisposed() {
        return JobKt.getJob(this.f10969b.getCoroutineContext()).isActive();
    }
}
