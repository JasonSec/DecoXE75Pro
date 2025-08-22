package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\b\u001a\u00020\u0007H\u0014J\u001b\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0006R\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\n\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lkotlin/time/n;", "Lkotlin/time/b;", "Lkotlin/time/d;", "duration", "Lkotlin/d1;", "d", "(J)V", "", "c", "e", "J", "reading", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@SinceKotlin(version = "1.3")
@ExperimentalTime
public final class n extends b {

    /* renamed from: c  reason: collision with root package name */
    private long f92945c;

    public n() {
        super(DurationUnit.NANOSECONDS);
    }

    private final void d(long j10) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.f92945c + "ns is advanced by " + d.w0(j10) + '.');
    }

    /* access modifiers changed from: protected */
    public long c() {
        return this.f92945c;
    }

    public final void e(long j10) {
        long j11;
        long t02 = d.t0(j10, b());
        if (t02 == Long.MIN_VALUE || t02 == Long.MAX_VALUE) {
            double q02 = ((double) this.f92945c) + d.q0(j10, b());
            if (q02 > 9.223372036854776E18d || q02 < -9.223372036854776E18d) {
                d(j10);
            }
            j11 = (long) q02;
        } else {
            long j12 = this.f92945c;
            j11 = j12 + t02;
            if ((t02 ^ j12) >= 0 && (j12 ^ j11) < 0) {
                d(j10);
            }
        }
        this.f92945c = j11;
    }
}
