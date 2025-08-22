package kotlinx.coroutines.flow.internal;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "Lkotlin/d1;", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/c;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class SafeCollector_commonKt$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ p<FlowCollector<? super T>, c<? super d1>, Object> $block;

    public SafeCollector_commonKt$unsafeFlow$1(p<? super FlowCollector<? super T>, ? super c<? super d1>, ? extends Object> pVar) {
        this.$block = pVar;
    }

    @Nullable
    public Object collect(@NotNull FlowCollector<? super T> flowCollector, @NotNull c<? super d1> cVar) {
        Object invoke = this.$block.invoke(flowCollector, cVar);
        return invoke == b.h() ? invoke : d1.f92397a;
    }

    @Nullable
    public Object collect$$forInline(@NotNull FlowCollector<? super T> flowCollector, @NotNull c<? super d1> cVar) {
        c0.e(4);
        new SafeCollector_commonKt$unsafeFlow$1$collect$1(this, cVar);
        c0.e(5);
        this.$block.invoke(flowCollector, cVar);
        return d1.f92397a;
    }
}
