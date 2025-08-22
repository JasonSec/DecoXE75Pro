package kotlin.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.e1;
import kotlin.p0;
import kotlin.t0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a*\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0004\u001a*\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0006\u001a*\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0004\u001a*\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\fH\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lkotlin/p0;", "a", "b", "c", "(III)I", "Lkotlin/t0;", "(JJJ)J", "start", "end", "", "step", "d", "", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class d {
    private static final int a(int i10, int i11, int i12) {
        int e10 = e1.e(i10, i12);
        int e11 = e1.e(i11, i12);
        int c10 = e1.c(e10, e11);
        int l10 = p0.l(e10 - e11);
        return c10 >= 0 ? l10 : p0.l(l10 + i12);
    }

    private static final long b(long j10, long j11, long j12) {
        long i10 = e1.i(j10, j12);
        long i11 = e1.i(j11, j12);
        int g10 = e1.g(i10, i11);
        long l10 = t0.l(i10 - i11);
        return g10 >= 0 ? l10 : t0.l(l10 + j12);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static final long c(long j10, long j11, long j12) {
        long b10;
        int i10 = (j12 > 0 ? 1 : (j12 == 0 ? 0 : -1));
        if (i10 > 0) {
            if (e1.g(j10, j11) >= 0) {
                return j11;
            }
            b10 = j11 - b(j11, j10, t0.l(j12));
        } else if (i10 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else if (e1.g(j10, j11) <= 0) {
            return j11;
        } else {
            b10 = j11 + b(j10, j11, t0.l(-j12));
        }
        return t0.l(b10);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static final int d(int i10, int i11, int i12) {
        int a10;
        if (i12 > 0) {
            if (e1.c(i10, i11) >= 0) {
                return i11;
            }
            a10 = i11 - a(i11, i10, p0.l(i12));
        } else if (i12 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else if (e1.c(i10, i11) <= 0) {
            return i11;
        } else {
            a10 = i11 + a(i10, i11, p0.l(-i12));
        }
        return p0.l(a10);
    }
}
