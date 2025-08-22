package kotlin.time;

import gm.a;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.time.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\bø\u0001\u0000ø\u0001\u0001\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\bø\u0001\u0000ø\u0001\u0001\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\n\u001a\u00020\u0003*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\bø\u0001\u0000ø\u0001\u0001\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\f*\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a7\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\f*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u0002\u000b\n\u0005\b20\u0001\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lkotlin/Function0;", "Lkotlin/d1;", "block", "Lkotlin/time/d;", "a", "(Lgm/a;)J", "Lkotlin/time/p;", "c", "(Lkotlin/time/p;Lgm/a;)J", "Lkotlin/time/p$b;", "b", "(Lkotlin/time/p$b;Lgm/a;)J", "T", "Lkotlin/time/r;", "d", "f", "e", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class k {
    @SinceKotlin(version = "1.3")
    @ExperimentalTime
    public static final long a(@NotNull a<d1> aVar) {
        f0.p(aVar, "block");
        long b10 = p.b.f92948b.b();
        aVar.invoke();
        return p.b.a.h(b10);
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalTime
    public static final long b(@NotNull p.b bVar, @NotNull a<d1> aVar) {
        f0.p(bVar, "<this>");
        f0.p(aVar, "block");
        long b10 = bVar.b();
        aVar.invoke();
        return p.b.a.h(b10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalTime
    public static final long c(@NotNull p pVar, @NotNull a<d1> aVar) {
        f0.p(pVar, "<this>");
        f0.p(aVar, "block");
        o a10 = pVar.a();
        aVar.invoke();
        return a10.a();
    }

    @SinceKotlin(version = "1.3")
    @NotNull
    @ExperimentalTime
    public static final <T> r<T> d(@NotNull a<? extends T> aVar) {
        f0.p(aVar, "block");
        return new r<>(aVar.invoke(), p.b.a.h(p.b.f92948b.b()), (u) null);
    }

    @SinceKotlin(version = "1.7")
    @NotNull
    @ExperimentalTime
    public static final <T> r<T> e(@NotNull p.b bVar, @NotNull a<? extends T> aVar) {
        f0.p(bVar, "<this>");
        f0.p(aVar, "block");
        return new r<>(aVar.invoke(), p.b.a.h(bVar.b()), (u) null);
    }

    @SinceKotlin(version = "1.3")
    @NotNull
    @ExperimentalTime
    public static final <T> r<T> f(@NotNull p pVar, @NotNull a<? extends T> aVar) {
        f0.p(pVar, "<this>");
        f0.p(aVar, "block");
        return new r<>(aVar.invoke(), pVar.a().a(), (u) null);
    }
}
