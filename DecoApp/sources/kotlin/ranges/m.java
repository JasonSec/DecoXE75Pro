package kotlin.ranges;

import kotlin.Metadata;
import kotlin.collections.n0;
import kotlin.internal.c;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0016\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB!\b\u0000\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0013\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u001e"}, d2 = {"Lkotlin/ranges/m;", "", "", "Lkotlin/collections/n0;", "p", "", "isEmpty", "", "other", "equals", "", "hashCode", "", "toString", "a", "J", "m", "()J", "first", "b", "n", "last", "c", "o", "step", "start", "endInclusive", "<init>", "(JJJ)V", "d", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public class m implements Iterable<Long>, hm.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f92680d = new a((u) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f92681a;

    /* renamed from: b  reason: collision with root package name */
    private final long f92682b;

    /* renamed from: c  reason: collision with root package name */
    private final long f92683c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¨\u0006\n"}, d2 = {"Lkotlin/ranges/m$a;", "", "", "rangeStart", "rangeEnd", "step", "Lkotlin/ranges/m;", "a", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final m a(long j10, long j11, long j12) {
            return new m(j10, j11, j12);
        }
    }

    public m(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j12 != Long.MIN_VALUE) {
            this.f92681a = j10;
            this.f92682b = c.d(j10, j11, j12);
            this.f92683c = j12;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof m) {
            if (!isEmpty() || !((m) obj).isEmpty()) {
                m mVar = (m) obj;
                if (!(this.f92681a == mVar.f92681a && this.f92682b == mVar.f92682b && this.f92683c == mVar.f92683c)) {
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
        long j10 = (long) 31;
        long j11 = this.f92681a;
        long j12 = this.f92682b;
        long j13 = j10 * (((j11 ^ (j11 >>> 32)) * j10) + (j12 ^ (j12 >>> 32)));
        long j14 = this.f92683c;
        return (int) (j13 + (j14 ^ (j14 >>> 32)));
    }

    public boolean isEmpty() {
        int i10 = (this.f92683c > 0 ? 1 : (this.f92683c == 0 ? 0 : -1));
        long j10 = this.f92681a;
        long j11 = this.f92682b;
        if (i10 > 0) {
            if (j10 > j11) {
                return true;
            }
        } else if (j10 < j11) {
            return true;
        }
        return false;
    }

    public final long m() {
        return this.f92681a;
    }

    public final long n() {
        return this.f92682b;
    }

    public final long o() {
        return this.f92683c;
    }

    @NotNull
    /* renamed from: p */
    public n0 iterator() {
        return new n(this.f92681a, this.f92682b, this.f92683c);
    }

    @NotNull
    public String toString() {
        long j10;
        StringBuilder sb2;
        if (this.f92683c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f92681a);
            sb2.append("..");
            sb2.append(this.f92682b);
            sb2.append(" step ");
            j10 = this.f92683c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f92681a);
            sb2.append(" downTo ");
            sb2.append(this.f92682b);
            sb2.append(" step ");
            j10 = -this.f92683c;
        }
        sb2.append(j10);
        return sb2.toString();
    }
}
