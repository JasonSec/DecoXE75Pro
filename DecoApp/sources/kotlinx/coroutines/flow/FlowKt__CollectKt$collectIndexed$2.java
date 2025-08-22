package kotlinx.coroutines.flow;

import gm.q;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d1;
import kotlin.jvm.internal.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2", "Lkotlinx/coroutines/flow/FlowCollector;", "value", "Lkotlin/d1;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "index", "I", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class FlowKt__CollectKt$collectIndexed$2 implements FlowCollector<T> {
    final /* synthetic */ q<Integer, T, c<? super d1>, Object> $action;
    private int index;

    public FlowKt__CollectKt$collectIndexed$2(q<? super Integer, ? super T, ? super c<? super d1>, ? extends Object> qVar) {
        this.$action = qVar;
    }

    @Nullable
    public Object emit(T t10, @NotNull c<? super d1> cVar) {
        q<Integer, T, c<? super d1>, Object> qVar = this.$action;
        int i10 = this.index;
        this.index = i10 + 1;
        if (i10 >= 0) {
            Object invoke = qVar.invoke(a.f(i10), t10, cVar);
            return invoke == b.h() ? invoke : d1.f92397a;
        }
        throw new ArithmeticException("Index overflow has happened");
    }

    @Nullable
    public Object emit$$forInline(T t10, @NotNull c<? super d1> cVar) {
        c0.e(4);
        new FlowKt__CollectKt$collectIndexed$2$emit$1(this, cVar);
        c0.e(5);
        q<Integer, T, c<? super d1>, Object> qVar = this.$action;
        int i10 = this.index;
        this.index = i10 + 1;
        if (i10 >= 0) {
            qVar.invoke(Integer.valueOf(i10), t10, cVar);
            return d1.f92397a;
        }
        throw new ArithmeticException("Index overflow has happened");
    }
}
