package kotlin.coroutines;

import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0018\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0007¨\u0006\b"}, d2 = {"Lkotlin/coroutines/CoroutineContext$a;", "E", "Lkotlin/coroutines/CoroutineContext$b;", "key", "a", "(Lkotlin/coroutines/CoroutineContext$a;Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext$a;", "Lkotlin/coroutines/CoroutineContext;", "b", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class f {
    @SinceKotlin(version = "1.3")
    @Nullable
    @ExperimentalStdlibApi
    public static final <E extends CoroutineContext.a> E a(@NotNull CoroutineContext.a aVar, @NotNull CoroutineContext.b<E> bVar) {
        f0.p(aVar, "<this>");
        f0.p(bVar, "key");
        if (bVar instanceof b) {
            b bVar2 = (b) bVar;
            if (!bVar2.isSubKey$kotlin_stdlib(aVar.getKey())) {
                return null;
            }
            E tryCast$kotlin_stdlib = bVar2.tryCast$kotlin_stdlib(aVar);
            if (tryCast$kotlin_stdlib instanceof CoroutineContext.a) {
                return tryCast$kotlin_stdlib;
            }
            return null;
        } else if (aVar.getKey() == bVar) {
            return aVar;
        } else {
            return null;
        }
    }

    @SinceKotlin(version = "1.3")
    @NotNull
    @ExperimentalStdlibApi
    public static final CoroutineContext b(@NotNull CoroutineContext.a aVar, @NotNull CoroutineContext.b<?> bVar) {
        f0.p(aVar, "<this>");
        f0.p(bVar, "key");
        if (!(bVar instanceof b)) {
            return aVar.getKey() == bVar ? EmptyCoroutineContext.INSTANCE : aVar;
        }
        b bVar2 = (b) bVar;
        return (!bVar2.isSubKey$kotlin_stdlib(aVar.getKey()) || bVar2.tryCast$kotlin_stdlib(aVar) == null) ? aVar : EmptyCoroutineContext.INSTANCE;
    }
}
