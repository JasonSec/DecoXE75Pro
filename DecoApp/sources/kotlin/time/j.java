package kotlin.time;

import kotlin.Metadata;
import kotlin.time.d;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\"\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\"\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0005\u001a\"\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"", "longNs", "Lkotlin/time/d;", "duration", "b", "(JJ)J", "durationNs", "a", "(JJJ)J", "c", "valueNs", "originNs", "d", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class j {
    private static final long a(long j10, long j11, long j12) {
        if (!d.f0(j11) || (j10 ^ j12) >= 0) {
            return j10;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    public static final long b(long j10, long j11) {
        long Q = d.Q(j11);
        if (((j10 - 1) | 1) == Long.MAX_VALUE) {
            return a(j10, j11, Q);
        }
        if ((1 | (Q - 1)) == Long.MAX_VALUE) {
            return c(j10, j11);
        }
        long j12 = j10 + Q;
        return ((j10 ^ j12) & (Q ^ j12)) < 0 ? j10 < 0 ? Long.MIN_VALUE : Long.MAX_VALUE : j12;
    }

    private static final long c(long j10, long j11) {
        long r10 = d.r(j11, 2);
        return ((d.Q(r10) - 1) | 1) == Long.MAX_VALUE ? (long) (((double) j10) + d.q0(j11, DurationUnit.NANOSECONDS)) : b(b(j10, r10), r10);
    }

    public static final long d(long j10, long j11) {
        if ((1 | (j11 - 1)) == Long.MAX_VALUE) {
            return d.z0(f.n0(j11, DurationUnit.DAYS));
        }
        long j12 = j10 - j11;
        if (((j12 ^ j10) & (~(j12 ^ j11))) < 0) {
            long j13 = (long) f.f92937a;
            long j14 = (j10 % j13) - (j11 % j13);
            d.a aVar = d.f92930b;
            return d.j0(f.n0((j10 / j13) - (j11 / j13), DurationUnit.MILLISECONDS), f.n0(j14, DurationUnit.NANOSECONDS));
        }
        d.a aVar2 = d.f92930b;
        return f.n0(j12, DurationUnit.NANOSECONDS);
    }
}
