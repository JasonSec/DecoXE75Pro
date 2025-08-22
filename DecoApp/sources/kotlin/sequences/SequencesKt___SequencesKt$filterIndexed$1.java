package kotlin.sequences;

import gm.l;
import gm.p;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/collections/j0;", "it", "", "a", "(Lkotlin/collections/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class SequencesKt___SequencesKt$filterIndexed$1 extends Lambda implements l<j0<? extends T>, Boolean> {
    final /* synthetic */ p<Integer, T, Boolean> $predicate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$filterIndexed$1(p<? super Integer, ? super T, Boolean> pVar) {
        super(1);
        this.$predicate = pVar;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull j0<? extends T> j0Var) {
        f0.p(j0Var, "it");
        return this.$predicate.invoke(Integer.valueOf(j0Var.e()), j0Var.f());
    }
}
