package kotlin.sequences;

import gm.p;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "index", "element", "a", "(ILjava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
final class SequencesKt___SequencesKt$onEachIndexed$1 extends Lambda implements p<Integer, T, T> {
    final /* synthetic */ p<Integer, T, d1> $action;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$onEachIndexed$1(p<? super Integer, ? super T, d1> pVar) {
        super(2);
        this.$action = pVar;
    }

    public final T a(int i10, T t10) {
        this.$action.invoke(Integer.valueOf(i10), t10);
        return t10;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Number) obj).intValue(), obj2);
    }
}
