package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001a\u0012\u0006\u0010\b\u001a\u00028\u0000\u0012\u0006\u0010\t\u001a\u00020\u0005ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0003\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0006\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\b\u001a\u00028\u00002\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003R\u0017\u0010\b\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001d\u0010\t\u001a\u00020\u00058\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lkotlin/time/r;", "T", "", "a", "()Ljava/lang/Object;", "Lkotlin/time/d;", "b", "()J", "value", "duration", "c", "(Ljava/lang/Object;J)Lkotlin/time/r;", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/Object;", "f", "J", "e", "<init>", "(Ljava/lang/Object;JLkotlin/jvm/internal/u;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@ExperimentalTime
public final class r<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f92950a;

    /* renamed from: b  reason: collision with root package name */
    private final long f92951b;

    private r(T t10, long j10) {
        this.f92950a = t10;
        this.f92951b = j10;
    }

    public /* synthetic */ r(Object obj, long j10, u uVar) {
        this(obj, j10);
    }

    public static /* synthetic */ r d(r rVar, T t10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            t10 = rVar.f92950a;
        }
        if ((i10 & 2) != 0) {
            j10 = rVar.f92951b;
        }
        return rVar.c(t10, j10);
    }

    public final T a() {
        return this.f92950a;
    }

    public final long b() {
        return this.f92951b;
    }

    @NotNull
    public final r<T> c(T t10, long j10) {
        return new r<>(t10, j10, (u) null);
    }

    public final long e() {
        return this.f92951b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return f0.g(this.f92950a, rVar.f92950a) && d.t(this.f92951b, rVar.f92951b);
    }

    public final T f() {
        return this.f92950a;
    }

    public int hashCode() {
        T t10 = this.f92950a;
        return ((t10 == null ? 0 : t10.hashCode()) * 31) + d.b0(this.f92951b);
    }

    @NotNull
    public String toString() {
        return "TimedValue(value=" + this.f92950a + ", duration=" + d.w0(this.f92951b) + ')';
    }
}
