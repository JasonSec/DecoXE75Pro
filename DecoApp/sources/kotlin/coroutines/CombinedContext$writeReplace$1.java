package kotlin.coroutines;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/d1;", "<anonymous parameter 0>", "Lkotlin/coroutines/CoroutineContext$a;", "element", "a", "(Lkotlin/d1;Lkotlin/coroutines/CoroutineContext$a;)V"}, k = 3, mv = {1, 7, 1})
final class CombinedContext$writeReplace$1 extends Lambda implements p<d1, CoroutineContext.a, d1> {
    final /* synthetic */ CoroutineContext[] $elements;
    final /* synthetic */ Ref.IntRef $index;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CombinedContext$writeReplace$1(CoroutineContext[] coroutineContextArr, Ref.IntRef intRef) {
        super(2);
        this.$elements = coroutineContextArr;
        this.$index = intRef;
    }

    public final void a(@NotNull d1 d1Var, @NotNull CoroutineContext.a aVar) {
        f0.p(d1Var, "<anonymous parameter 0>");
        f0.p(aVar, "element");
        CoroutineContext[] coroutineContextArr = this.$elements;
        Ref.IntRef intRef = this.$index;
        int i10 = intRef.element;
        intRef.element = i10 + 1;
        coroutineContextArr[i10] = aVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((d1) obj, (CoroutineContext.a) obj2);
        return d1.f92397a;
    }
}
