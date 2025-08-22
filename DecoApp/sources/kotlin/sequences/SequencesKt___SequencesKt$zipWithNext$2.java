package kotlin.sequences;

import gm.p;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.d0;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H@"}, d2 = {"T", "R", "Lkotlin/sequences/o;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", f = "_Sequences.kt", i = {0, 0, 0}, l = {2864}, m = "invokeSuspend", n = {"$this$result", "iterator", "next"}, s = {"L$0", "L$1", "L$2"})
final class SequencesKt___SequencesKt$zipWithNext$2 extends RestrictedSuspendLambda implements p<o<? super R>, c<? super d1>, Object> {
    final /* synthetic */ m<T> $this_zipWithNext;
    final /* synthetic */ p<T, T, R> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$zipWithNext$2(m<? extends T> mVar, p<? super T, ? super T, ? extends R> pVar, c<? super SequencesKt___SequencesKt$zipWithNext$2> cVar) {
        super(2, cVar);
        this.$this_zipWithNext = mVar;
        this.$transform = pVar;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        SequencesKt___SequencesKt$zipWithNext$2 sequencesKt___SequencesKt$zipWithNext$2 = new SequencesKt___SequencesKt$zipWithNext$2(this.$this_zipWithNext, this.$transform, cVar);
        sequencesKt___SequencesKt$zipWithNext$2.L$0 = obj;
        return sequencesKt___SequencesKt$zipWithNext$2;
    }

    @Nullable
    public final Object invoke(@NotNull o<? super R> oVar, @Nullable c<? super d1> cVar) {
        return ((SequencesKt___SequencesKt$zipWithNext$2) create(oVar, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        T t10;
        o oVar;
        Iterator<T> it2;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            o oVar2 = (o) this.L$0;
            Iterator<T> it3 = this.$this_zipWithNext.iterator();
            if (!it3.hasNext()) {
                return d1.f92397a;
            }
            oVar = oVar2;
            t10 = it3.next();
            it2 = it3;
        } else if (i10 == 1) {
            T t11 = this.L$2;
            it2 = (Iterator) this.L$1;
            oVar = (o) this.L$0;
            d0.n(obj);
            t10 = t11;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it2.hasNext()) {
            T next = it2.next();
            R invoke = this.$transform.invoke(t10, next);
            this.L$0 = oVar;
            this.L$1 = it2;
            this.L$2 = next;
            this.label = 1;
            if (oVar.a(invoke, this) == h10) {
                return h10;
            }
            t10 = next;
        }
        return d1.f92397a;
    }
}
