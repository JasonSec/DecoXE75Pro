package kotlinx.coroutines.rx2;

import io.reactivex.d;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"kotlinx/coroutines/rx2/RxAwaitKt$await$2$1", "Lio/reactivex/d;", "Lio/reactivex/disposables/b;", "d", "Lkotlin/d1;", "onSubscribe", "onComplete", "", "e", "onError", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 6, 0})
public final class RxAwaitKt$await$2$1 implements d {
    final /* synthetic */ CancellableContinuation<d1> $cont;

    RxAwaitKt$await$2$1(CancellableContinuation<? super d1> cancellableContinuation) {
        this.$cont = cancellableContinuation;
    }

    public void onComplete() {
        CancellableContinuation<d1> cancellableContinuation = this.$cont;
        Result.a aVar = Result.Companion;
        cancellableContinuation.resumeWith(Result.m3constructorimpl(d1.f92397a));
    }

    public void onError(@NotNull Throwable th2) {
        CancellableContinuation<d1> cancellableContinuation = this.$cont;
        Result.a aVar = Result.Companion;
        cancellableContinuation.resumeWith(Result.m3constructorimpl(d0.a(th2)));
    }

    public void onSubscribe(@NotNull b bVar) {
        RxAwaitKt.disposeOnCancellation(this.$cont, bVar);
    }
}
