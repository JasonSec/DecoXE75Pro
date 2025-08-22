package kotlin.ranges;

import kotlin.Metadata;
import kotlin.collections.m0;
import kotlin.internal.c;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0016\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB!\b\u0000\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0013\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u001d"}, d2 = {"Lkotlin/ranges/j;", "", "", "Lkotlin/collections/m0;", "p", "", "isEmpty", "", "other", "equals", "hashCode", "", "toString", "a", "I", "m", "()I", "first", "b", "n", "last", "c", "o", "step", "start", "endInclusive", "<init>", "(III)V", "d", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public class j implements Iterable<Integer>, hm.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f92670d = new a((u) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f92671a;

    /* renamed from: b  reason: collision with root package name */
    private final int f92672b;

    /* renamed from: c  reason: collision with root package name */
    private final int f92673c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¨\u0006\n"}, d2 = {"Lkotlin/ranges/j$a;", "", "", "rangeStart", "rangeEnd", "step", "Lkotlin/ranges/j;", "a", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final j a(int i10, int i11, int i12) {
            return new j(i10, i11, i12);
        }
    }

    public j(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i12 != Integer.MIN_VALUE) {
            this.f92671a = i10;
            this.f92672b = c.c(i10, i11, i12);
            this.f92673c = i12;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof j) {
            if (!isEmpty() || !((j) obj).isEmpty()) {
                j jVar = (j) obj;
                if (!(this.f92671a == jVar.f92671a && this.f92672b == jVar.f92672b && this.f92673c == jVar.f92673c)) {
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
        return (((this.f92671a * 31) + this.f92672b) * 31) + this.f92673c;
    }

    public boolean isEmpty() {
        if (this.f92673c > 0) {
            if (this.f92671a > this.f92672b) {
                return true;
            }
        } else if (this.f92671a < this.f92672b) {
            return true;
        }
        return false;
    }

    public final int m() {
        return this.f92671a;
    }

    public final int n() {
        return this.f92672b;
    }

    public final int o() {
        return this.f92673c;
    }

    @NotNull
    /* renamed from: p */
    public m0 iterator() {
        return new k(this.f92671a, this.f92672b, this.f92673c);
    }

    @NotNull
    public String toString() {
        int i10;
        StringBuilder sb2;
        if (this.f92673c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f92671a);
            sb2.append("..");
            sb2.append(this.f92672b);
            sb2.append(" step ");
            i10 = this.f92673c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f92671a);
            sb2.append(" downTo ");
            sb2.append(this.f92672b);
            sb2.append(" step ");
            i10 = -this.f92673c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
