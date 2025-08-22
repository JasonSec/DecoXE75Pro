package wp;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000\u001a&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0006\"\u0004\b\u0000\u0010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¨\u0006\b"}, d2 = {"Lkotlin/Function0;", "Lkotlin/d1;", "code", "", "b", "T", "Lkotlin/Pair;", "a", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class a {
    @NotNull
    public static final <T> Pair<T, Double> a(@NotNull gm.a<? extends T> aVar) {
        f0.q(aVar, e.f17505f);
        return new Pair<>(aVar.invoke(), Double.valueOf(((double) (System.nanoTime() - System.nanoTime())) / 1000000.0d));
    }

    public static final double b(@NotNull gm.a<d1> aVar) {
        f0.q(aVar, e.f17505f);
        long nanoTime = System.nanoTime();
        aVar.invoke();
        return ((double) (System.nanoTime() - nanoTime)) / 1000000.0d;
    }
}
