package kotlinx.coroutines;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "result", "Lkotlin/coroutines/CoroutineContext$a;", "element", "invoke", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext$a;)Lkotlin/coroutines/CoroutineContext;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class CoroutineContextKt$foldCopies$folded$1 extends Lambda implements p<CoroutineContext, CoroutineContext.a, CoroutineContext> {
    final /* synthetic */ boolean $isNewCoroutine;
    final /* synthetic */ Ref.ObjectRef<CoroutineContext> $leftoverContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CoroutineContextKt$foldCopies$folded$1(Ref.ObjectRef<CoroutineContext> objectRef, boolean z10) {
        super(2);
        this.$leftoverContext = objectRef;
        this.$isNewCoroutine = z10;
    }

    @NotNull
    public final CoroutineContext invoke(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext.a aVar) {
        if (!(aVar instanceof CopyableThreadContextElement)) {
            return coroutineContext.plus(aVar);
        }
        CoroutineContext.a aVar2 = ((CoroutineContext) this.$leftoverContext.element).get(aVar.getKey());
        if (aVar2 == null) {
            CopyableThreadContextElement copyableThreadContextElement = (CopyableThreadContextElement) aVar;
            if (this.$isNewCoroutine) {
                copyableThreadContextElement = copyableThreadContextElement.copyForChild();
            }
            return coroutineContext.plus(copyableThreadContextElement);
        }
        Ref.ObjectRef<CoroutineContext> objectRef = this.$leftoverContext;
        objectRef.element = ((CoroutineContext) objectRef.element).minusKey(aVar.getKey());
        return coroutineContext.plus(((CopyableThreadContextElement) aVar).mergeForChild(aVar2));
    }
}
