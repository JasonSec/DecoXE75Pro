package kotlin.time;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.time.o;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u000b\u001a\u00020\u0001\u0012\u0006\u0010\u000e\u001a\u00020\u0002ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u0004\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lkotlin/time/c;", "Lkotlin/time/o;", "Lkotlin/time/d;", "a", "()J", "duration", "b", "(J)Lkotlin/time/o;", "Lkotlin/time/o;", "g", "()Lkotlin/time/o;", "mark", "J", "f", "adjustment", "<init>", "(Lkotlin/time/o;JLkotlin/jvm/internal/u;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@ExperimentalTime
final class c implements o {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final o f92928a;

    /* renamed from: b  reason: collision with root package name */
    private final long f92929b;

    private c(o oVar, long j10) {
        this.f92928a = oVar;
        this.f92929b = j10;
    }

    public /* synthetic */ c(o oVar, long j10, u uVar) {
        this(oVar, j10);
    }

    public long a() {
        return d.i0(this.f92928a.a(), this.f92929b);
    }

    @NotNull
    public o b(long j10) {
        return new c(this.f92928a, d.j0(this.f92929b, j10), (u) null);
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

    public final long f() {
        return this.f92929b;
    }

    @NotNull
    public final o g() {
        return this.f92928a;
    }
}
