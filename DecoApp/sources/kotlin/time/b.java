package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.time.o;
import org.jetbrains.annotations.NotNull;

@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H$J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u001a\u0010\n\u001a\u00020\u00068\u0004X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\r"}, d2 = {"Lkotlin/time/b;", "Lkotlin/time/p;", "", "c", "Lkotlin/time/o;", "a", "Lkotlin/time/DurationUnit;", "b", "Lkotlin/time/DurationUnit;", "()Lkotlin/time/DurationUnit;", "unit", "<init>", "(Lkotlin/time/DurationUnit;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@ExperimentalTime
public abstract class b implements p {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final DurationUnit f92924b;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0002ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u001a\u0010\u000f\u001a\u00020\u00028\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\t\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lkotlin/time/b$a;", "Lkotlin/time/o;", "Lkotlin/time/d;", "a", "()J", "duration", "b", "(J)Lkotlin/time/o;", "", "J", "startedAt", "Lkotlin/time/b;", "Lkotlin/time/b;", "timeSource", "c", "offset", "<init>", "(JLkotlin/time/b;JLkotlin/jvm/internal/u;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    private static final class a implements o {

        /* renamed from: a  reason: collision with root package name */
        private final long f92925a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final b f92926b;

        /* renamed from: c  reason: collision with root package name */
        private final long f92927c;

        private a(long j10, b bVar, long j11) {
            this.f92925a = j10;
            this.f92926b = bVar;
            this.f92927c = j11;
        }

        public /* synthetic */ a(long j10, b bVar, long j11, u uVar) {
            this(j10, bVar, j11);
        }

        public long a() {
            return d.i0(f.n0(this.f92926b.c() - this.f92925a, this.f92926b.b()), this.f92927c);
        }

        @NotNull
        public o b(long j10) {
            return new a(this.f92925a, this.f92926b, d.j0(this.f92927c, j10), (u) null);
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

    public b(@NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        this.f92924b = durationUnit;
    }

    @NotNull
    public o a() {
        return new a(c(), this, d.f92930b.W(), (u) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final DurationUnit b() {
        return this.f92924b;
    }

    /* access modifiers changed from: protected */
    public abstract long c();
}
