package kotlin;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0018\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001\u001a\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0004H\u0001\u001a\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\"\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\"\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\f\u001a\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001a\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0000H\u0001\u001a\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0001\u001a\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0000H\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"", "v1", "v2", "c", "", "g", "Lkotlin/p0;", "d", "(II)I", "e", "Lkotlin/t0;", "h", "(JJ)J", "i", "", "v", "a", "(D)I", "b", "(D)J", "f", "j", "", "k", "base", "l", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
@JvmName(name = "UnsignedKt")
public final class e1 {
    @PublishedApi
    public static final int a(double d10) {
        if (Double.isNaN(d10) || d10 <= f(0)) {
            return 0;
        }
        if (d10 >= f(-1)) {
            return -1;
        }
        return p0.l(d10 <= 2.147483647E9d ? (int) d10 : p0.l((int) (d10 - ((double) Integer.MAX_VALUE))) + p0.l(Integer.MAX_VALUE));
    }

    @PublishedApi
    public static final long b(double d10) {
        if (Double.isNaN(d10) || d10 <= j(0)) {
            return 0;
        }
        if (d10 >= j(-1)) {
            return -1;
        }
        return t0.l(d10 < 9.223372036854776E18d ? (long) d10 : t0.l((long) (d10 - 9.223372036854776E18d)) - Long.MIN_VALUE);
    }

    @PublishedApi
    public static final int c(int i10, int i11) {
        return f0.t(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    @PublishedApi
    public static final int d(int i10, int i11) {
        return p0.l((int) ((((long) i10) & 4294967295L) / (((long) i11) & 4294967295L)));
    }

    @PublishedApi
    public static final int e(int i10, int i11) {
        return p0.l((int) ((((long) i10) & 4294967295L) % (((long) i11) & 4294967295L)));
    }

    @PublishedApi
    public static final double f(int i10) {
        return ((double) (Integer.MAX_VALUE & i10)) + (((double) ((i10 >>> 31) << 30)) * ((double) 2));
    }

    @PublishedApi
    public static final int g(long j10, long j11) {
        return f0.u(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    @PublishedApi
    public static final long h(long j10, long j11) {
        if (j11 < 0) {
            return g(j10, j11) < 0 ? t0.l(0) : t0.l(1);
        }
        if (j10 >= 0) {
            return t0.l(j10 / j11);
        }
        int i10 = 1;
        long j12 = ((j10 >>> 1) / j11) << 1;
        if (g(t0.l(j10 - (j12 * j11)), t0.l(j11)) < 0) {
            i10 = 0;
        }
        return t0.l(j12 + ((long) i10));
    }

    @PublishedApi
    public static final long i(long j10, long j11) {
        long j12;
        if (j11 < 0) {
            return g(j10, j11) < 0 ? j10 : t0.l(j10 - j11);
        }
        if (j10 >= 0) {
            j12 = j10 % j11;
        } else {
            long j13 = j10 - ((((j10 >>> 1) / j11) << 1) * j11);
            if (g(t0.l(j13), t0.l(j11)) < 0) {
                j11 = 0;
            }
            j12 = j13 - j11;
        }
        return t0.l(j12);
    }

    @PublishedApi
    public static final double j(long j10) {
        return (((double) (j10 >>> 11)) * ((double) 2048)) + ((double) (j10 & 2047));
    }

    @NotNull
    public static final String k(long j10) {
        return l(j10, 10);
    }

    @NotNull
    public static final String l(long j10, int i10) {
        if (j10 >= 0) {
            String l10 = Long.toString(j10, b.a(i10));
            f0.o(l10, "toString(this, checkRadix(radix))");
            return l10;
        }
        long j11 = (long) i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        StringBuilder sb2 = new StringBuilder();
        String l11 = Long.toString(j12, b.a(i10));
        f0.o(l11, "toString(this, checkRadix(radix))");
        sb2.append(l11);
        String l12 = Long.toString(j13, b.a(i10));
        f0.o(l12, "toString(this, checkRadix(radix))");
        sb2.append(l12);
        return sb2.toString();
    }
}
