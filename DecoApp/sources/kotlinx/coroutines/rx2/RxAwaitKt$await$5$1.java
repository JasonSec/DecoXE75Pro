package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import io.reactivex.l0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d0;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"kotlinx/coroutines/rx2/RxAwaitKt$await$5$1", "Lio/reactivex/l0;", "Lio/reactivex/disposables/b;", "d", "Lkotlin/d1;", "onSubscribe", "t", "onSuccess", "(Ljava/lang/Object;)V", "", "error", "onError", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 6, 0})
public final class RxAwaitKt$await$5$1 implements l0<T> {
    final /* synthetic */ CancellableContinuation<T> $cont;

    RxAwaitKt$await$5$1(CancellableContinuation<? super T> cancellableContinuation) {
        this.$cont = cancellableContinuation;
    }

    public void onError(@NotNull Throwable th2) {
        CancellableContinuation<T> cancellableContinuation = this.$cont;
        Result.a aVar = Result.Companion;
        cancellableContinuation.resumeWith(Result.m3constructorimpl(d0.a(th2)));
    }

    public void onSubscribe(@NotNull b bVar) {
        RxAwaitKt.disposeOnCancellation(this.$cont, bVar);
    }

    public void onSuccess(T t10) {
        CancellableContinuation<T> cancellableContinuation = this.$cont;
        Result.a aVar = Result.Companion;
        cancellableContinuation.resumeWith(Result.m3constructorimpl(t10));
    }
}
