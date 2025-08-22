package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.time.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0015\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lkotlin/time/m;", "Lkotlin/time/p;", "", "e", "", "toString", "Lkotlin/time/p$b$a;", "d", "()J", "timeMark", "Lkotlin/time/d;", "c", "(J)J", "duration", "b", "(JJ)J", "J", "zero", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@SinceKotlin(version = "1.3")
@ExperimentalTime
public final class m implements p {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final m f92943b = new m();

    /* renamed from: c  reason: collision with root package name */
    private static final long f92944c = System.nanoTime();

    private m() {
    }

    private final long e() {
        return System.nanoTime() - f92944c;
    }

    public /* bridge */ /* synthetic */ o a() {
        return p.b.a.f(d());
    }

    public final long b(long j10, long j11) {
        return p.b.a.g(j.b(j10, j11));
    }

    public final long c(long j10) {
        return j.d(e(), j10);
    }

    public long d() {
        return p.b.a.g(e());
    }

    @NotNull
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
