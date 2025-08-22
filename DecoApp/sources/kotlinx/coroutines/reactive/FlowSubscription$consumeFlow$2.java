package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.d1;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "value", "Lkotlin/d1;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class FlowSubscription$consumeFlow$2<T> implements FlowCollector {
    final /* synthetic */ FlowSubscription<T> this$0;

    FlowSubscription$consumeFlow$2(FlowSubscription<T> flowSubscription) {
        this.this$0 = flowSubscription;
    }

    @Nullable
    public final Object emit(T t10, @NotNull c<? super d1> cVar) {
        this.this$0.subscriber.onNext(t10);
        if (FlowSubscription.requested$FU.decrementAndGet(this.this$0) <= 0) {
            FlowSubscription<T> flowSubscription = this.this$0;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
            cancellableContinuationImpl.initCancellability();
            flowSubscription.producer = cancellableContinuationImpl;
            Object result = cancellableContinuationImpl.getResult();
            if (result == b.h()) {
                e.c(cVar);
            }
            return result == b.h() ? result : d1.f92397a;
        }
        JobKt.ensureActive(this.this$0.getCoroutineContext());
        return d1.f92397a;
    }
}
