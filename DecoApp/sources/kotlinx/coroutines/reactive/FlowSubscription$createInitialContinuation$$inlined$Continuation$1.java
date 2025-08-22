package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlinx.coroutines.intrinsics.CancellableKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J \u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b¸\u0006\u0000"}, d2 = {"kotlin/coroutines/e$a", "Lkotlin/coroutines/c;", "Lkotlin/Result;", "result", "Lkotlin/d1;", "resumeWith", "(Ljava/lang/Object;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlin-stdlib"}, k = 1, mv = {1, 6, 0})
public final class FlowSubscription$createInitialContinuation$$inlined$Continuation$1 implements c<d1> {
    final /* synthetic */ CoroutineContext $context;
    final /* synthetic */ FlowSubscription this$0;

    public FlowSubscription$createInitialContinuation$$inlined$Continuation$1(CoroutineContext coroutineContext, FlowSubscription flowSubscription) {
        this.$context = coroutineContext;
        this.this$0 = flowSubscription;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.$context;
    }

    public void resumeWith(@NotNull Object obj) {
        CancellableKt.startCoroutineCancellable(new FlowSubscription$createInitialContinuation$1$1(this.this$0), this.this$0);
    }
}
