package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "value", "Lkotlin/d1;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class FlowKt__ReduceKt$single$2<T> implements FlowCollector {
    final /* synthetic */ Ref.ObjectRef<Object> $result;

    FlowKt__ReduceKt$single$2(Ref.ObjectRef<Object> objectRef) {
        this.$result = objectRef;
    }

    @Nullable
    public final Object emit(T t10, @NotNull c<? super d1> cVar) {
        Ref.ObjectRef<Object> objectRef = this.$result;
        if (objectRef.element == NullSurrogateKt.NULL) {
            objectRef.element = t10;
            return d1.f92397a;
        }
        throw new IllegalArgumentException("Flow has more than one element".toString());
    }
}
