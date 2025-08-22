package kotlinx.coroutines.flow;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "value", "Lkotlin/d1;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class FlowKt__CollectKt$collect$3 implements FlowCollector<T> {
    final /* synthetic */ p<T, c<? super d1>, Object> $action;

    public FlowKt__CollectKt$collect$3(p<? super T, ? super c<? super d1>, ? extends Object> pVar) {
        this.$action = pVar;
    }

    @Nullable
    public Object emit(T t10, @NotNull c<? super d1> cVar) {
        Object invoke = this.$action.invoke(t10, cVar);
        return invoke == b.h() ? invoke : d1.f92397a;
    }

    @Nullable
    public Object emit$$forInline(T t10, @NotNull c<? super d1> cVar) {
        c0.e(4);
        new FlowKt__CollectKt$collect$3$emit$1(this, cVar);
        c0.e(5);
        this.$action.invoke(t10, cVar);
        return d1.f92397a;
    }
}
