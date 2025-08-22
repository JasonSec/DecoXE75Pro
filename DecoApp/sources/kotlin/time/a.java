package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.time.o;
import org.jetbrains.annotations.NotNull;

@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H$J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u001a\u0010\n\u001a\u00020\u00068\u0004X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\r"}, d2 = {"Lkotlin/time/a;", "Lkotlin/time/p;", "", "c", "Lkotlin/time/o;", "a", "Lkotlin/time/DurationUnit;", "b", "Lkotlin/time/DurationUnit;", "()Lkotlin/time/DurationUnit;", "unit", "<init>", "(Lkotlin/time/DurationUnit;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@ExperimentalTime
public abstract class a implements p {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final DurationUnit f92920b;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u0002ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lkotlin/time/a$a;", "Lkotlin/time/o;", "Lkotlin/time/d;", "a", "()J", "duration", "b", "(J)Lkotlin/time/o;", "", "D", "startedAt", "Lkotlin/time/a;", "Lkotlin/time/a;", "timeSource", "c", "J", "offset", "<init>", "(DLkotlin/time/a;JLkotlin/jvm/internal/u;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    /* renamed from: kotlin.time.a$a  reason: collision with other inner class name */
    private static final class C0582a implements o {

        /* renamed from: a  reason: collision with root package name */
        private final double f92921a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final a f92922b;

        /* renamed from: c  reason: collision with root package name */
        private final long f92923c;

        private C0582a(double d10, a aVar, long j10) {
            this.f92921a = d10;
            this.f92922b = aVar;
            this.f92923c = j10;
        }

        public /* synthetic */ C0582a(double d10, a aVar, long j10, u uVar) {
            this(d10, aVar, j10);
        }

        public long a() {
            return d.i0(f.l0(this.f92922b.c() - this.f92921a, this.f92922b.b()), this.f92923c);
        }

        @NotNull
        public o b(long j10) {
            return new C0582a(this.f92921a, this.f92922b, d.j0(this.f92923c, j10), (u) null);
        }

        public boolean c() {
            return o.a.b(this);
        }

        @NotNull
        public o d(long j10) {
            return o.a.c(this, j10);
        }

        public boolean e() {
            return o.a.a(this);
        }
    }

    public a(@NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        this.f92920b = durationUnit;
    }

    @NotNull
    public o a() {
        return new C0582a(c(), this, d.f92930b.W(), (u) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final DurationUnit b() {
        return this.f92920b;
    }

    /* access modifiers changed from: protected */
    public abstract double c();
}
