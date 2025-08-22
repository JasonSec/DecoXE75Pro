package kotlin.ranges;

import java.util.Iterator;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.e1;
import kotlin.internal.d;
import kotlin.jvm.internal.u;
import kotlin.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\t\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB$\b\u0000\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002ø\u0001\u0000J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0013\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u001d\u0010\u0012\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0015\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0019\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u001f"}, d2 = {"Lkotlin/ranges/y;", "", "Lkotlin/t0;", "", "iterator", "", "isEmpty", "", "other", "equals", "", "hashCode", "", "toString", "a", "J", "m", "()J", "first", "b", "n", "last", "", "c", "o", "step", "start", "endInclusive", "<init>", "(JJJLkotlin/jvm/internal/u;)V", "d", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public class y implements Iterable<t0>, hm.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f92704d = new a((u) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f92705a;

    /* renamed from: b  reason: collision with root package name */
    private final long f92706b;

    /* renamed from: c  reason: collision with root package name */
    private final long f92707c;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lkotlin/ranges/y$a;", "", "Lkotlin/t0;", "rangeStart", "rangeEnd", "", "step", "Lkotlin/ranges/y;", "a", "(JJJ)Lkotlin/ranges/y;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final y a(long j10, long j11, long j12) {
            return new y(j10, j11, j12, (u) null);
        }
    }

    private y(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j12 != Long.MIN_VALUE) {
            this.f92705a = j10;
            this.f92706b = d.c(j10, j11, j12);
            this.f92707c = j12;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public /* synthetic */ y(long j10, long j11, long j12, u uVar) {
        this(j10, j11, j12);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof y) {
            if (!isEmpty() || !((y) obj).isEmpty()) {
                y yVar = (y) obj;
                if (!(this.f92705a == yVar.f92705a && this.f92706b == yVar.f92706b && this.f92707c == yVar.f92707c)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = this.f92705a;
        long j11 = this.f92706b;
        long j12 = this.f92707c;
        return (((((int) t0.l(j10 ^ t0.l(j10 >>> 32))) * 31) + ((int) t0.l(j11 ^ t0.l(j11 >>> 32)))) * 31) + ((int) ((j12 >>> 32) ^ j12));
    }

    public boolean isEmpty() {
        int i10 = (this.f92707c > 0 ? 1 : (this.f92707c == 0 ? 0 : -1));
        long j10 = this.f92705a;
        long j11 = this.f92706b;
        if (i10 > 0) {
            if (e1.g(j10, j11) > 0) {
                return true;
            }
        } else if (e1.g(j10, j11) < 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Iterator<t0> iterator() {
        return new z(this.f92705a, this.f92706b, this.f92707c, (u) null);
    }

    public final long m() {
        return this.f92705a;
    }

    public final long n() {
        return this.f92706b;
    }

    public final long o() {
        return this.f92707c;
    }

    @NotNull
    public String toString() {
        long j10;
        StringBuilder sb2;
        if (this.f92707c > 0) {
            sb2 = new StringBuilder();
            sb2.append(t0.h0(this.f92705a));
            sb2.append("..");
            sb2.append(t0.h0(this.f92706b));
            sb2.append(" step ");
            j10 = this.f92707c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(t0.h0(this.f92705a));
            sb2.append(" downTo ");
            sb2.append(t0.h0(this.f92706b));
            sb2.append(" step ");
            j10 = -this.f92707c;
        }
        sb2.append(j10);
        return sb2.toString();
    }
}
