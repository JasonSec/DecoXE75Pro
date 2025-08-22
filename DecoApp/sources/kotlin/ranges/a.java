package kotlin.ranges;

import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.internal.c;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0016\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB!\b\u0000\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0013\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lkotlin/ranges/a;", "", "", "Lkotlin/collections/r;", "p", "", "isEmpty", "", "other", "equals", "", "hashCode", "", "toString", "a", "C", "m", "()C", "first", "b", "n", "last", "c", "I", "o", "()I", "step", "start", "endInclusive", "<init>", "(CCI)V", "d", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public class a implements Iterable<Character>, hm.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final C0580a f92650d = new C0580a((u) null);

    /* renamed from: a  reason: collision with root package name */
    private final char f92651a;

    /* renamed from: b  reason: collision with root package name */
    private final char f92652b;

    /* renamed from: c  reason: collision with root package name */
    private final int f92653c;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lkotlin/ranges/a$a;", "", "", "rangeStart", "rangeEnd", "", "step", "Lkotlin/ranges/a;", "a", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    /* renamed from: kotlin.ranges.a$a  reason: collision with other inner class name */
    public static final class C0580a {
        private C0580a() {
        }

        public /* synthetic */ C0580a(u uVar) {
            this();
        }

        @NotNull
        public final a a(char c10, char c11, int i10) {
            return new a(c10, c11, i10);
        }
    }

    public a(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i10 != Integer.MIN_VALUE) {
            this.f92651a = c10;
            this.f92652b = (char) c.c(c10, c11, i10);
            this.f92653c = i10;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (!(this.f92651a == aVar.f92651a && this.f92652b == aVar.f92652b && this.f92653c == aVar.f92653c)) {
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
        return (((this.f92651a * 31) + this.f92652b) * 31) + this.f92653c;
    }

    public boolean isEmpty() {
        if (this.f92653c > 0) {
            if (f0.t(this.f92651a, this.f92652b) > 0) {
                return true;
            }
        } else if (f0.t(this.f92651a, this.f92652b) < 0) {
            return true;
        }
        return false;
    }

    public final char m() {
        return this.f92651a;
    }

    public final char n() {
        return this.f92652b;
    }

    public final int o() {
        return this.f92653c;
    }

    @NotNull
    /* renamed from: p */
    public r iterator() {
        return new b(this.f92651a, this.f92652b, this.f92653c);
    }

    @NotNull
    public String toString() {
        int i10;
        StringBuilder sb2;
        if (this.f92653c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f92651a);
            sb2.append("..");
            sb2.append(this.f92652b);
            sb2.append(" step ");
            i10 = this.f92653c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f92651a);
            sb2.append(" downTo ");
            sb2.append(this.f92652b);
            sb2.append(" step ");
            i10 = -this.f92653c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
