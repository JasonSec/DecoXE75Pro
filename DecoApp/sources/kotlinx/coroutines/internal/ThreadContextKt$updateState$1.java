package kotlinx.coroutines.internal;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ThreadContextElement;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/internal/ThreadState;", "state", "Lkotlin/coroutines/CoroutineContext$a;", "element", "invoke", "(Lkotlinx/coroutines/internal/ThreadState;Lkotlin/coroutines/CoroutineContext$a;)Lkotlinx/coroutines/internal/ThreadState;", "<no name provided>"}, k = 3, mv = {1, 6, 0})
final class ThreadContextKt$updateState$1 extends Lambda implements p<ThreadState, CoroutineContext.a, ThreadState> {
    public static final ThreadContextKt$updateState$1 INSTANCE = new ThreadContextKt$updateState$1();

    ThreadContextKt$updateState$1() {
        super(2);
    }

    @NotNull
    public final ThreadState invoke(@NotNull ThreadState threadState, @NotNull CoroutineContext.a aVar) {
        if (aVar instanceof ThreadContextElement) {
            ThreadContextElement threadContextElement = (ThreadContextElement) aVar;
            threadState.append(threadContextElement, threadContextElement.updateThreadContext(threadState.context));
        }
        return threadState;
    }
}
