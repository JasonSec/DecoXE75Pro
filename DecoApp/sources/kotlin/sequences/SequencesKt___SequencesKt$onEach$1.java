package kotlin.sequences;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SequencesKt___SequencesKt$onEach$1 extends Lambda implements l<T, T> {
    final /* synthetic */ l<T, d1> $action;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$onEach$1(l<? super T, d1> lVar) {
        super(1);
        this.$action = lVar;
    }

    public final T invoke(T t10) {
        this.$action.invoke(t10);
        return t10;
    }
}
