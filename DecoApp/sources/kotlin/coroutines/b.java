package kotlin.coroutines;

import gm.l;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext.a;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00028\u00002\b\u0012\u0004\u0012\u00028\u00010\u0004B:\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\r\u001a\u00020\n2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fR1\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lkotlin/coroutines/b;", "Lkotlin/coroutines/CoroutineContext$a;", "B", "E", "Lkotlin/coroutines/CoroutineContext$b;", "element", "tryCast$kotlin_stdlib", "(Lkotlin/coroutines/CoroutineContext$a;)Lkotlin/coroutines/CoroutineContext$a;", "tryCast", "key", "", "isSubKey$kotlin_stdlib", "(Lkotlin/coroutines/CoroutineContext$b;)Z", "isSubKey", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "safeCast", "Lgm/l;", "topmostKey", "Lkotlin/coroutines/CoroutineContext$b;", "baseKey", "<init>", "(Lkotlin/coroutines/CoroutineContext$b;Lgm/l;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@ExperimentalStdlibApi
public abstract class b<B extends CoroutineContext.a, E extends B> implements CoroutineContext.b<E> {
    @NotNull
    private final l<CoroutineContext.a, E> safeCast;
    @NotNull
    private final CoroutineContext.b<?> topmostKey;

    public b(@NotNull CoroutineContext.b<B> bVar, @NotNull l<? super CoroutineContext.a, ? extends E> lVar) {
        f0.p(bVar, "baseKey");
        f0.p(lVar, "safeCast");
        this.safeCast = lVar;
        this.topmostKey = bVar instanceof b ? ((b) bVar).topmostKey : bVar;
    }

    public final boolean isSubKey$kotlin_stdlib(@NotNull CoroutineContext.b<?> bVar) {
        f0.p(bVar, "key");
        return bVar == this || this.topmostKey == bVar;
    }

    @Nullable
    public final E tryCast$kotlin_stdlib(@NotNull CoroutineContext.a aVar) {
        f0.p(aVar, "element");
        return (CoroutineContext.a) this.safeCast.invoke(aVar);
    }
}
