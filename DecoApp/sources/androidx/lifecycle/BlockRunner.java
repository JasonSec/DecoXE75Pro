package androidx.lifecycle;

import androidx.annotation.MainThread;
import gm.a;
import gm.p;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Be\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012-\u0010\u0010\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n¢\u0006\u0002\b\r\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0007J\b\u0010\u0005\u001a\u00020\u0003H\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR>\u0010\u0010\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n¢\u0006\u0002\b\r8\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Landroidx/lifecycle/BlockRunner;", "T", "", "Lkotlin/d1;", "h", "g", "Landroidx/lifecycle/CoroutineLiveData;", "a", "Landroidx/lifecycle/CoroutineLiveData;", "liveData", "Lkotlin/Function2;", "Landroidx/lifecycle/c0;", "Lkotlin/coroutines/c;", "Lkotlin/ExtensionFunctionType;", "b", "Lgm/p;", "block", "", "c", "J", "timeoutInMs", "Lkotlinx/coroutines/CoroutineScope;", "d", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "e", "Lgm/a;", "onDone", "Lkotlinx/coroutines/Job;", "f", "Lkotlinx/coroutines/Job;", "runningJob", "cancellationJob", "<init>", "(Landroidx/lifecycle/CoroutineLiveData;Lgm/p;JLkotlinx/coroutines/CoroutineScope;Lgm/a;)V", "lifecycle-livedata-ktx_release"}, k = 1, mv = {1, 6, 0})
public final class BlockRunner<T> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineLiveData<T> f11862a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final p<c0<T>, c<? super d1>, Object> f11863b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final long f11864c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final CoroutineScope f11865d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final a<d1> f11866e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Job f11867f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Job f11868g;

    public BlockRunner(@NotNull CoroutineLiveData<T> coroutineLiveData, @NotNull p<? super c0<T>, ? super c<? super d1>, ? extends Object> pVar, long j10, @NotNull CoroutineScope coroutineScope, @NotNull a<d1> aVar) {
        f0.p(coroutineLiveData, "liveData");
        f0.p(pVar, "block");
        f0.p(coroutineScope, e.f17504e);
        f0.p(aVar, "onDone");
        this.f11862a = coroutineLiveData;
        this.f11863b = pVar;
        this.f11864c = j10;
        this.f11865d = coroutineScope;
        this.f11866e = aVar;
    }

    @MainThread
    public final void g() {
        if (this.f11868g == null) {
            this.f11868g = BuildersKt__Builders_commonKt.launch$default(this.f11865d, Dispatchers.getMain().getImmediate(), (CoroutineStart) null, new BlockRunner$cancel$1(this, (c<? super BlockRunner$cancel$1>) null), 2, (Object) null);
            return;
        }
        throw new IllegalStateException("Cancel call cannot happen without a maybeRun".toString());
    }

    @MainThread
    public final void h() {
        Job job = this.f11868g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f11868g = null;
        if (this.f11867f == null) {
            this.f11867f = BuildersKt__Builders_commonKt.launch$default(this.f11865d, (CoroutineContext) null, (CoroutineStart) null, new BlockRunner$maybeRun$1(this, (c<? super BlockRunner$maybeRun$1>) null), 3, (Object) null);
        }
    }
}
