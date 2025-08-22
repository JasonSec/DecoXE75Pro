package kotlin.ranges;

import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\n*\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\u0002\u001a\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0006*\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\u0002\u001a\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n*\u00020\r2\u0006\u0010\u0002\u001a\u00020\rH\u0002\u001a\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006*\u00020\r2\u0006\u0010\u0002\u001a\u00020\rH\u0002\u001aB\u0010\u0015\u001a\u00020\u0014\"\b\b\u0000\u0010\u0001*\u00020\u0010\"\u0018\b\u0001\u0010\u0012*\b\u0012\u0004\u0012\u00028\u00000\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0011*\u00028\u00012\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\n¢\u0006\u0004\b\u0015\u0010\u0016\u001aB\u0010\u0017\u001a\u00020\u0014\"\b\b\u0000\u0010\u0001*\u00020\u0010\"\u0018\b\u0001\u0010\u0012*\b\u0012\u0004\u0012\u00028\u00000\u0006*\b\u0012\u0004\u0012\u00028\u00000\u0011*\u00028\u00012\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\n¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¨\u0006\u001e"}, d2 = {"", "T", "that", "Lkotlin/ranges/g;", "f", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lkotlin/ranges/g;", "Lkotlin/ranges/r;", "i", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lkotlin/ranges/r;", "", "Lkotlin/ranges/f;", "d", "g", "", "e", "h", "", "", "R", "element", "", "b", "(Lkotlin/ranges/g;Ljava/lang/Object;)Z", "c", "(Lkotlin/ranges/r;Ljava/lang/Object;)Z", "isPositive", "", "step", "Lkotlin/d1;", "a", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/ranges/RangesKt")
class t {
    public static final void a(boolean z10, @NotNull Number number) {
        f0.p(number, "step");
        if (!z10) {
            throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
        }
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <T, R extends g<T> & Iterable<? extends T>> boolean b(R r10, T t10) {
        f0.p(r10, "<this>");
        return t10 != null && r10.b((Comparable) t10);
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalStdlibApi
    @InlineOnly
    private static final <T, R extends r<T> & Iterable<? extends T>> boolean c(R r10, T t10) {
        f0.p(r10, "<this>");
        return t10 != null && r10.b((Comparable) t10);
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static f<Double> d(double d10, double d11) {
        return new d(d10, d11);
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final f<Float> e(float f10, float f11) {
        return new e(f10, f11);
    }

    @NotNull
    public static final <T extends Comparable<? super T>> g<T> f(@NotNull T t10, @NotNull T t11) {
        f0.p(t10, "<this>");
        f0.p(t11, "that");
        return new i(t10, t11);
    }

    @SinceKotlin(version = "1.7")
    @NotNull
    @ExperimentalStdlibApi
    public static final r<Double> g(double d10, double d11) {
        return new p(d10, d11);
    }

    @SinceKotlin(version = "1.7")
    @NotNull
    @ExperimentalStdlibApi
    public static final r<Float> h(float f10, float f11) {
        return new q(f10, f11);
    }

    @SinceKotlin(version = "1.7")
    @NotNull
    @ExperimentalStdlibApi
    public static final <T extends Comparable<? super T>> r<T> i(@NotNull T t10, @NotNull T t11) {
        f0.p(t10, "<this>");
        f0.p(t11, "that");
        return new h(t10, t11);
    }
}
