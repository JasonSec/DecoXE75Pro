package kotlin.ranges;

import kotlin.Deprecated;
import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.e1;
import kotlin.jvm.internal.u;
import kotlin.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001c2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u001dB\u001a\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0006H\u0016J\u0013\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u001a\u0010\u0013\u001a\u00020\u00038VX\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00038VX\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R \u0010\u0019\u001a\u00020\u00038VX\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0012ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u001e"}, d2 = {"Lkotlin/ranges/a0;", "Lkotlin/ranges/y;", "Lkotlin/ranges/g;", "Lkotlin/t0;", "Lkotlin/ranges/r;", "value", "", "s", "(J)Z", "isEmpty", "", "other", "equals", "", "hashCode", "", "toString", "w", "()J", "start", "v", "endInclusive", "t", "getEndExclusive-s-VKNKU$annotations", "()V", "endExclusive", "<init>", "(JJLkotlin/jvm/internal/u;)V", "e", "a", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class a0 extends y implements g<t0>, r<t0> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f92654e = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a0 f92655f = new a0(-1, 0, (u) null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lkotlin/ranges/a0$a;", "", "Lkotlin/ranges/a0;", "EMPTY", "Lkotlin/ranges/a0;", "a", "()Lkotlin/ranges/a0;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final a0 a() {
            return a0.f92655f;
        }
    }

    private a0(long j10, long j11) {
        super(j10, j11, 1, (u) null);
    }

    public /* synthetic */ a0(long j10, long j11, u uVar) {
        this(j10, j11);
    }

    @Deprecated(message = "Can throw an exception when it's impossible to represent the value with ULong type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    @SinceKotlin(version = "1.7")
    @ExperimentalStdlibApi
    public static /* synthetic */ void u() {
    }

    public /* bridge */ /* synthetic */ boolean b(Comparable comparable) {
        return s(((t0) comparable).m0());
    }

    public /* bridge */ /* synthetic */ Comparable c() {
        return t0.c(w());
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof a0) {
            if (!isEmpty() || !((a0) obj).isEmpty()) {
                a0 a0Var = (a0) obj;
                if (!(m() == a0Var.m() && n() == a0Var.n())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public /* bridge */ /* synthetic */ Comparable f() {
        return t0.c(v());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((int) t0.l(m() ^ t0.l(m() >>> 32))) * 31) + ((int) t0.l(n() ^ t0.l(n() >>> 32)));
    }

    public boolean isEmpty() {
        return e1.g(m(), n()) > 0;
    }

    public /* bridge */ /* synthetic */ Comparable k() {
        return t0.c(t());
    }

    public boolean s(long j10) {
        return e1.g(m(), j10) <= 0 && e1.g(j10, n()) <= 0;
    }

    public long t() {
        if (n() != -1) {
            return t0.l(n() + t0.l(((long) 1) & 4294967295L));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
    }

    @NotNull
    public String toString() {
        return t0.h0(m()) + ".." + t0.h0(n());
    }

    public long v() {
        return n();
    }

    public long w() {
        return m();
    }
}
