package androidx.concurrent.futures;

import e3.a;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d0;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0006\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/concurrent/futures/c;", "T", "Ljava/lang/Runnable;", "Lkotlin/d1;", "run", "Le3/a;", "a", "Le3/a;", "b", "()Le3/a;", "futureToObserve", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/CancellableContinuation;", "()Lkotlinx/coroutines/CancellableContinuation;", "continuation", "<init>", "(Le3/a;Lkotlinx/coroutines/CancellableContinuation;)V", "concurrent-futures-ktx"}, k = 1, mv = {1, 4, 0})
final class c<T> implements Runnable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a<T> f5522a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CancellableContinuation<T> f5523b;

    public c(@NotNull a<T> aVar, @NotNull CancellableContinuation<? super T> cancellableContinuation) {
        f0.q(aVar, "futureToObserve");
        f0.q(cancellableContinuation, "continuation");
        this.f5522a = aVar;
        this.f5523b = cancellableContinuation;
    }

    @NotNull
    public final CancellableContinuation<T> a() {
        return this.f5523b;
    }

    @NotNull
    public final a<T> b() {
        return this.f5522a;
    }

    public void run() {
        if (this.f5522a.isCancelled()) {
            CancellableContinuation.DefaultImpls.cancel$default(this.f5523b, (Throwable) null, 1, (Object) null);
            return;
        }
        try {
            CancellableContinuation<T> cancellableContinuation = this.f5523b;
            Result.a aVar = Result.Companion;
            cancellableContinuation.resumeWith(Result.m3constructorimpl(AbstractResolvableFuture.getUninterruptibly(this.f5522a)));
        } catch (ExecutionException e10) {
            CancellableContinuation<T> cancellableContinuation2 = this.f5523b;
            Throwable a10 = ListenableFutureKt.c(e10);
            Result.a aVar2 = Result.Companion;
            cancellableContinuation2.resumeWith(Result.m3constructorimpl(d0.a(a10)));
        }
    }
}
