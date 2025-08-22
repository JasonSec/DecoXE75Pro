package androidx.concurrent.futures;

import e3.a;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a#\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\f\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"T", "Le3/a;", "b", "(Le3/a;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ljava/util/concurrent/ExecutionException;", "", "c", "concurrent-futures-ktx"}, k = 2, mv = {1, 4, 0})
public final class ListenableFutureKt {
    @Nullable
    public static final <T> Object b(@NotNull a<T> aVar, @NotNull c<? super T> cVar) {
        try {
            if (aVar.isDone()) {
                return AbstractResolvableFuture.getUninterruptibly(aVar);
            }
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
            aVar.addListener(new c(aVar, cancellableContinuationImpl), DirectExecutor.INSTANCE);
            cancellableContinuationImpl.invokeOnCancellation(new ListenableFutureKt$await$$inlined$suspendCancellableCoroutine$lambda$1(aVar));
            Object result = cancellableContinuationImpl.getResult();
            if (result == b.h()) {
                e.c(cVar);
            }
            return result;
        } catch (ExecutionException e10) {
            throw c(e10);
        }
    }

    /* access modifiers changed from: private */
    public static final Throwable c(@NotNull ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        if (cause == null) {
            f0.L();
        }
        return cause;
    }
}
