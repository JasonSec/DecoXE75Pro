package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.coroutines.RestrictsSuspension;
import kotlin.coroutines.c;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RestrictsSuspension
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lkotlin/sequences/o;", "T", "", "value", "Lkotlin/d1;", "a", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "iterator", "c", "(Ljava/util/Iterator;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "elements", "b", "(Ljava/lang/Iterable;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/sequences/m;", "sequence", "d", "(Lkotlin/sequences/m;Lkotlin/coroutines/c;)Ljava/lang/Object;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public abstract class o<T> {
    @Nullable
    public abstract Object a(T t10, @NotNull c<? super d1> cVar);

    @Nullable
    public final Object b(@NotNull Iterable<? extends T> iterable, @NotNull c<? super d1> cVar) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return d1.f92397a;
        }
        Object c10 = c(iterable.iterator(), cVar);
        return c10 == b.h() ? c10 : d1.f92397a;
    }

    @Nullable
    public abstract Object c(@NotNull Iterator<? extends T> it2, @NotNull c<? super d1> cVar);

    @Nullable
    public final Object d(@NotNull m<? extends T> mVar, @NotNull c<? super d1> cVar) {
        Object c10 = c(mVar.iterator(), cVar);
        return c10 == b.h() ? c10 : d1.f92397a;
    }
}
