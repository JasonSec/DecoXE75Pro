package kotlin.random;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.e1;
import kotlin.jvm.internal.f0;
import kotlin.m0;
import kotlin.p0;
import kotlin.ranges.a0;
import kotlin.ranges.x;
import kotlin.t0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001e\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a&\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001e\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0016\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001e\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a&\u0010\u0013\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001e\u0010\u0016\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0015H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u001a\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001e\u0010\u001e\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a2\u0010\"\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\"\u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\"\u0010'\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lkotlin/random/Random;", "Lkotlin/p0;", "g", "(Lkotlin/random/Random;)I", "until", "j", "(Lkotlin/random/Random;I)I", "from", "i", "(Lkotlin/random/Random;II)I", "Lkotlin/ranges/x;", "range", "h", "(Lkotlin/random/Random;Lkotlin/ranges/x;)I", "Lkotlin/t0;", "k", "(Lkotlin/random/Random;)J", "m", "(Lkotlin/random/Random;J)J", "n", "(Lkotlin/random/Random;JJ)J", "Lkotlin/ranges/a0;", "l", "(Lkotlin/random/Random;Lkotlin/ranges/a0;)J", "Lkotlin/m0;", "array", "d", "(Lkotlin/random/Random;[B)[B", "", "size", "c", "(Lkotlin/random/Random;I)[B", "fromIndex", "toIndex", "e", "(Lkotlin/random/Random;[BII)[B", "Lkotlin/d1;", "a", "(II)V", "b", "(JJ)V", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class e {
    public static final void a(int i10, int i11) {
        if (!(e1.c(i11, i10) > 0)) {
            throw new IllegalArgumentException(d.c(p0.c(i10), p0.c(i11)).toString());
        }
    }

    public static final void b(long j10, long j11) {
        if (!(e1.g(j11, j10) > 0)) {
            throw new IllegalArgumentException(d.c(t0.c(j10), t0.c(j11)).toString());
        }
    }

    @ExperimentalUnsignedTypes
    @NotNull
    @SinceKotlin(version = "1.3")
    public static final byte[] c(@NotNull Random random, int i10) {
        f0.p(random, "<this>");
        return m0.f(random.nextBytes(i10));
    }

    @ExperimentalUnsignedTypes
    @NotNull
    @SinceKotlin(version = "1.3")
    public static final byte[] d(@NotNull Random random, @NotNull byte[] bArr) {
        f0.p(random, "$this$nextUBytes");
        f0.p(bArr, "array");
        random.nextBytes(bArr);
        return bArr;
    }

    @ExperimentalUnsignedTypes
    @NotNull
    @SinceKotlin(version = "1.3")
    public static final byte[] e(@NotNull Random random, @NotNull byte[] bArr, int i10, int i11) {
        f0.p(random, "$this$nextUBytes");
        f0.p(bArr, "array");
        random.nextBytes(bArr, i10, i11);
        return bArr;
    }

    public static /* synthetic */ byte[] f(Random random, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = m0.u(bArr);
        }
        return e(random, bArr, i10, i11);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int g(@NotNull Random random) {
        f0.p(random, "<this>");
        return p0.l(random.nextInt());
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int h(@NotNull Random random, @NotNull x xVar) {
        f0.p(random, "<this>");
        f0.p(xVar, "range");
        if (!xVar.isEmpty()) {
            return e1.c(xVar.n(), -1) < 0 ? i(random, xVar.m(), p0.l(xVar.n() + 1)) : e1.c(xVar.m(), 0) > 0 ? p0.l(i(random, p0.l(xVar.m() - 1), xVar.n()) + 1) : g(random);
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + xVar);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int i(@NotNull Random random, int i10, int i11) {
        f0.p(random, "$this$nextUInt");
        a(i10, i11);
        return p0.l(random.nextInt(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) ^ Integer.MIN_VALUE);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int j(@NotNull Random random, int i10) {
        f0.p(random, "$this$nextUInt");
        return i(random, 0, i10);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long k(@NotNull Random random) {
        f0.p(random, "<this>");
        return t0.l(random.nextLong());
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long l(@NotNull Random random, @NotNull a0 a0Var) {
        f0.p(random, "<this>");
        f0.p(a0Var, "range");
        if (!a0Var.isEmpty()) {
            int g10 = e1.g(a0Var.n(), -1);
            long m10 = a0Var.m();
            if (g10 < 0) {
                return n(random, m10, t0.l(a0Var.n() + t0.l(((long) 1) & 4294967295L)));
            }
            if (e1.g(m10, 0) <= 0) {
                return k(random);
            }
            long j10 = ((long) 1) & 4294967295L;
            return t0.l(n(random, t0.l(a0Var.m() - t0.l(j10)), a0Var.n()) + t0.l(j10));
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + a0Var);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long m(@NotNull Random random, long j10) {
        f0.p(random, "$this$nextULong");
        return n(random, 0, j10);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long n(@NotNull Random random, long j10, long j11) {
        f0.p(random, "$this$nextULong");
        b(j10, j11);
        return t0.l(random.nextLong(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) ^ Long.MIN_VALUE);
    }
}
