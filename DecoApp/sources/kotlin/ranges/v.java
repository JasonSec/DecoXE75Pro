package kotlin.ranges;

import java.util.Iterator;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.e1;
import kotlin.internal.d;
import kotlin.jvm.internal.u;
import kotlin.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0017\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB$\b\u0000\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002ø\u0001\u0000J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0013\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u001d\u0010\u0012\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0015\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u001e"}, d2 = {"Lkotlin/ranges/v;", "", "Lkotlin/p0;", "", "iterator", "", "isEmpty", "", "other", "equals", "", "hashCode", "", "toString", "a", "I", "m", "()I", "first", "b", "n", "last", "c", "o", "step", "start", "endInclusive", "<init>", "(IIILkotlin/jvm/internal/u;)V", "d", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public class v implements Iterable<p0>, hm.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f92694d = new a((u) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f92695a;

    /* renamed from: b  reason: collision with root package name */
    private final int f92696b;

    /* renamed from: c  reason: collision with root package name */
    private final int f92697c;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lkotlin/ranges/v$a;", "", "Lkotlin/p0;", "rangeStart", "rangeEnd", "", "step", "Lkotlin/ranges/v;", "a", "(III)Lkotlin/ranges/v;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final v a(int i10, int i11, int i12) {
            return new v(i10, i11, i12, (u) null);
        }
    }

    private v(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i12 != Integer.MIN_VALUE) {
            this.f92695a = i10;
            this.f92696b = d.d(i10, i11, i12);
            this.f92697c = i12;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public /* synthetic */ v(int i10, int i11, int i12, u uVar) {
        this(i10, i11, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof v) {
            if (!isEmpty() || !((v) obj).isEmpty()) {
                v vVar = (v) obj;
                if (!(this.f92695a == vVar.f92695a && this.f92696b == vVar.f92696b && this.f92697c == vVar.f92697c)) {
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
        return (((this.f92695a * 31) + this.f92696b) * 31) + this.f92697c;
    }

    public boolean isEmpty() {
        if (this.f92697c > 0) {
            if (e1.c(this.f92695a, this.f92696b) > 0) {
                return true;
            }
        } else if (e1.c(this.f92695a, this.f92696b) < 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Iterator<p0> iterator() {
        return new w(this.f92695a, this.f92696b, this.f92697c, (u) null);
    }

    public final int m() {
        return this.f92695a;
    }

    public final int n() {
        return this.f92696b;
    }

    public final int o() {
        return this.f92697c;
    }

    @NotNull
    public String toString() {
        int i10;
        StringBuilder sb2;
        if (this.f92697c > 0) {
            sb2 = new StringBuilder();
            sb2.append(p0.h0(this.f92695a));
            sb2.append("..");
            sb2.append(p0.h0(this.f92696b));
            sb2.append(" step ");
            i10 = this.f92697c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(p0.h0(this.f92695a));
            sb2.append(" downTo ");
            sb2.append(p0.h0(this.f92696b));
            sb2.append(" step ");
            i10 = -this.f92697c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
