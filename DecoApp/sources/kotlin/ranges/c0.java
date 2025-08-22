package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.e1;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.l0;
import kotlin.p0;
import kotlin.random.Random;
import kotlin.random.e;
import kotlin.ranges.v;
import kotlin.ranges.y;
import kotlin.t0;
import kotlin.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0016\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007ø\u0001\u0000\u001a\u0011\u0010\t\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007ø\u0001\u0000\u001a\u0016\u0010\n\u001a\u00020\u0001*\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a\u0016\u0010\u000b\u001a\u00020\u0005*\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u0011\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007ø\u0001\u0000\u001a\u0011\u0010\r\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007ø\u0001\u0000\u001a\u0017\u0010\u000f\u001a\u00020\u0001*\u00020\u000eH\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u0005*\u00020\u0011H\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001e\u0010\u0016\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u0018\u001a\u00020\u0005*\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0001*\u00020\u000eH\bø\u0001\u0000\u001a\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005*\u00020\u0011H\bø\u0001\u0000\u001a\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u0001*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000\u001a\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u0005*\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000\u001a!\u0010 \u001a\u00020\u001f*\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\nø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a!\u0010\"\u001a\u00020\u001f*\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\nø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020\u001f*\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u001f*\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010*\u001a\u00020\u001f*\u00020\u00112\u0006\u0010%\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u001f\u0010,\u001a\u00020\u001f*\u00020\u000e2\u0006\u0010%\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010/\u001a\u00020\u001f*\u00020\u000e2\u0006\u0010%\u001a\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u001f\u00101\u001a\u00020\u001f*\u00020\u00112\u0006\u0010%\u001a\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a\u001f\u00104\u001a\u00020\u0000*\u00020$2\u0006\u00103\u001a\u00020$H\u0004ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a\u001f\u00106\u001a\u00020\u0000*\u00020\u00012\u0006\u00103\u001a\u00020\u0001H\u0004ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a\u001f\u00108\u001a\u00020\u0004*\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\u0004ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a\u001f\u0010:\u001a\u00020\u0000*\u00020.2\u0006\u00103\u001a\u00020.H\u0004ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a\u001f\u0010<\u001a\u00020\u000e*\u00020$2\u0006\u00103\u001a\u00020$H\nø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010>\u001a\u00020\u000e*\u00020\u00012\u0006\u00103\u001a\u00020\u0001H\nø\u0001\u0000¢\u0006\u0004\b>\u0010?\u001a\u001f\u0010@\u001a\u00020\u0011*\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\nø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010B\u001a\u00020\u000e*\u00020.2\u0006\u00103\u001a\u00020.H\nø\u0001\u0000¢\u0006\u0004\bB\u0010C\u001a\f\u0010D\u001a\u00020\u0000*\u00020\u0000H\u0007\u001a\f\u0010E\u001a\u00020\u0004*\u00020\u0004H\u0007\u001a\u0015\u0010H\u001a\u00020\u0000*\u00020\u00002\u0006\u0010G\u001a\u00020FH\u0004\u001a\u0015\u0010J\u001a\u00020\u0004*\u00020\u00042\u0006\u0010G\u001a\u00020IH\u0004\u001a\u001f\u0010K\u001a\u00020\u000e*\u00020$2\u0006\u00103\u001a\u00020$H\u0004ø\u0001\u0000¢\u0006\u0004\bK\u0010=\u001a\u001f\u0010L\u001a\u00020\u000e*\u00020\u00012\u0006\u00103\u001a\u00020\u0001H\u0004ø\u0001\u0000¢\u0006\u0004\bL\u0010?\u001a\u001f\u0010M\u001a\u00020\u0011*\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\u0004ø\u0001\u0000¢\u0006\u0004\bM\u0010A\u001a\u001f\u0010N\u001a\u00020\u000e*\u00020.2\u0006\u00103\u001a\u00020.H\u0004ø\u0001\u0000¢\u0006\u0004\bN\u0010C\u001a\u001e\u0010P\u001a\u00020\u0001*\u00020\u00012\u0006\u0010O\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\u001a\u001e\u0010R\u001a\u00020\u0005*\u00020\u00052\u0006\u0010O\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\bR\u0010S\u001a\u001e\u0010T\u001a\u00020$*\u00020$2\u0006\u0010O\u001a\u00020$H\u0007ø\u0001\u0000¢\u0006\u0004\bT\u0010U\u001a\u001e\u0010V\u001a\u00020.*\u00020.2\u0006\u0010O\u001a\u00020.H\u0007ø\u0001\u0000¢\u0006\u0004\bV\u0010W\u001a\u001e\u0010Y\u001a\u00020\u0001*\u00020\u00012\u0006\u0010X\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\bY\u0010Q\u001a\u001e\u0010Z\u001a\u00020\u0005*\u00020\u00052\u0006\u0010X\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\bZ\u0010S\u001a\u001e\u0010[\u001a\u00020$*\u00020$2\u0006\u0010X\u001a\u00020$H\u0007ø\u0001\u0000¢\u0006\u0004\b[\u0010U\u001a\u001e\u0010\\\u001a\u00020.*\u00020.2\u0006\u0010X\u001a\u00020.H\u0007ø\u0001\u0000¢\u0006\u0004\b\\\u0010W\u001a&\u0010]\u001a\u00020\u0001*\u00020\u00012\u0006\u0010O\u001a\u00020\u00012\u0006\u0010X\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b]\u0010^\u001a&\u0010_\u001a\u00020\u0005*\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b_\u0010`\u001a&\u0010a\u001a\u00020$*\u00020$2\u0006\u0010O\u001a\u00020$2\u0006\u0010X\u001a\u00020$H\u0007ø\u0001\u0000¢\u0006\u0004\ba\u0010b\u001a&\u0010c\u001a\u00020.*\u00020.2\u0006\u0010O\u001a\u00020.2\u0006\u0010X\u001a\u00020.H\u0007ø\u0001\u0000¢\u0006\u0004\bc\u0010d\u001a$\u0010g\u001a\u00020\u0001*\u00020\u00012\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00010eH\u0007ø\u0001\u0000¢\u0006\u0004\bg\u0010h\u001a$\u0010i\u001a\u00020\u0005*\u00020\u00052\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00050eH\u0007ø\u0001\u0000¢\u0006\u0004\bi\u0010j\u0002\u0004\n\u0002\b\u0019¨\u0006k"}, d2 = {"Lkotlin/ranges/v;", "Lkotlin/p0;", "A", "(Lkotlin/ranges/v;)I", "Lkotlin/ranges/y;", "Lkotlin/t0;", "B", "(Lkotlin/ranges/y;)J", "C", "D", "E", "F", "G", "H", "Lkotlin/ranges/x;", "I", "(Lkotlin/ranges/x;)I", "Lkotlin/ranges/a0;", "K", "(Lkotlin/ranges/a0;)J", "Lkotlin/random/Random;", "random", "J", "(Lkotlin/ranges/x;Lkotlin/random/Random;)I", "L", "(Lkotlin/ranges/a0;Lkotlin/random/Random;)J", "M", "O", "N", "P", "element", "", "t", "(Lkotlin/ranges/x;Lkotlin/p0;)Z", "p", "(Lkotlin/ranges/a0;Lkotlin/t0;)Z", "Lkotlin/l0;", "value", "o", "(Lkotlin/ranges/x;B)Z", "r", "(Lkotlin/ranges/a0;B)Z", "q", "(Lkotlin/ranges/a0;I)Z", "u", "(Lkotlin/ranges/x;J)Z", "Lkotlin/z0;", "s", "(Lkotlin/ranges/x;S)Z", "v", "(Lkotlin/ranges/a0;S)Z", "to", "y", "(BB)Lkotlin/ranges/v;", "x", "(II)Lkotlin/ranges/v;", "z", "(JJ)Lkotlin/ranges/y;", "w", "(SS)Lkotlin/ranges/v;", "S", "(BB)Lkotlin/ranges/x;", "R", "(II)Lkotlin/ranges/x;", "T", "(JJ)Lkotlin/ranges/a0;", "Q", "(SS)Lkotlin/ranges/x;", "U", "V", "", "step", "W", "", "X", "a0", "Z", "b0", "Y", "minimumValue", "b", "(II)I", "d", "(JJ)J", "c", "(BB)B", "a", "(SS)S", "maximumValue", "f", "h", "g", "e", "k", "(III)I", "m", "(JJJ)J", "l", "(BBB)B", "j", "(SSS)S", "Lkotlin/ranges/g;", "range", "n", "(ILkotlin/ranges/g;)I", "i", "(JLkotlin/ranges/g;)J", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/ranges/URangesKt")
class c0 {
    @SinceKotlin(version = "1.7")
    public static final int A(@NotNull v vVar) {
        f0.p(vVar, "<this>");
        if (!vVar.isEmpty()) {
            return vVar.m();
        }
        throw new NoSuchElementException("Progression " + vVar + " is empty.");
    }

    @SinceKotlin(version = "1.7")
    public static final long B(@NotNull y yVar) {
        f0.p(yVar, "<this>");
        if (!yVar.isEmpty()) {
            return yVar.m();
        }
        throw new NoSuchElementException("Progression " + yVar + " is empty.");
    }

    @SinceKotlin(version = "1.7")
    @Nullable
    public static final p0 C(@NotNull v vVar) {
        f0.p(vVar, "<this>");
        if (vVar.isEmpty()) {
            return null;
        }
        return p0.c(vVar.m());
    }

    @SinceKotlin(version = "1.7")
    @Nullable
    public static final t0 D(@NotNull y yVar) {
        f0.p(yVar, "<this>");
        if (yVar.isEmpty()) {
            return null;
        }
        return t0.c(yVar.m());
    }

    @SinceKotlin(version = "1.7")
    public static final int E(@NotNull v vVar) {
        f0.p(vVar, "<this>");
        if (!vVar.isEmpty()) {
            return vVar.n();
        }
        throw new NoSuchElementException("Progression " + vVar + " is empty.");
    }

    @SinceKotlin(version = "1.7")
    public static final long F(@NotNull y yVar) {
        f0.p(yVar, "<this>");
        if (!yVar.isEmpty()) {
            return yVar.n();
        }
        throw new NoSuchElementException("Progression " + yVar + " is empty.");
    }

    @SinceKotlin(version = "1.7")
    @Nullable
    public static final p0 G(@NotNull v vVar) {
        f0.p(vVar, "<this>");
        if (vVar.isEmpty()) {
            return null;
        }
        return p0.c(vVar.n());
    }

    @SinceKotlin(version = "1.7")
    @Nullable
    public static final t0 H(@NotNull y yVar) {
        f0.p(yVar, "<this>");
        if (yVar.isEmpty()) {
            return null;
        }
        return t0.c(yVar.n());
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final int I(x xVar) {
        f0.p(xVar, "<this>");
        return J(xVar, Random.Default);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int J(@NotNull x xVar, @NotNull Random random) {
        f0.p(xVar, "<this>");
        f0.p(random, "random");
        try {
            return e.h(random, xVar);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final long K(a0 a0Var) {
        f0.p(a0Var, "<this>");
        return L(a0Var, Random.Default);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long L(@NotNull a0 a0Var, @NotNull Random random) {
        f0.p(a0Var, "<this>");
        f0.p(random, "random");
        try {
            return e.l(random, a0Var);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class})
    private static final p0 M(x xVar) {
        f0.p(xVar, "<this>");
        return N(xVar, Random.Default);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class})
    public static final p0 N(@NotNull x xVar, @NotNull Random random) {
        f0.p(xVar, "<this>");
        f0.p(random, "random");
        if (xVar.isEmpty()) {
            return null;
        }
        return p0.c(e.h(random, xVar));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class})
    private static final t0 O(a0 a0Var) {
        f0.p(a0Var, "<this>");
        return P(a0Var, Random.Default);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class, ExperimentalUnsignedTypes.class})
    public static final t0 P(@NotNull a0 a0Var, @NotNull Random random) {
        f0.p(a0Var, "<this>");
        f0.p(random, "random");
        if (a0Var.isEmpty()) {
            return null;
        }
        return t0.c(e.l(random, a0Var));
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalStdlibApi
    @InlineOnly
    private static final x Q(short s10, short s11) {
        return Y(s10, s11);
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalStdlibApi
    @InlineOnly
    private static final x R(int i10, int i11) {
        return Z(i10, i11);
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalStdlibApi
    @InlineOnly
    private static final x S(byte b10, byte b11) {
        return a0(b10, b11);
    }

    @SinceKotlin(version = "1.7")
    @ExperimentalStdlibApi
    @InlineOnly
    private static final a0 T(long j10, long j11) {
        return b0(j10, j11);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final v U(@NotNull v vVar) {
        f0.p(vVar, "<this>");
        return v.f92694d.a(vVar.n(), vVar.m(), -vVar.o());
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final y V(@NotNull y yVar) {
        f0.p(yVar, "<this>");
        return y.f92704d.a(yVar.n(), yVar.m(), -yVar.o());
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final v W(@NotNull v vVar, int i10) {
        f0.p(vVar, "<this>");
        t.a(i10 > 0, Integer.valueOf(i10));
        v.a aVar = v.f92694d;
        int m10 = vVar.m();
        int n10 = vVar.n();
        if (vVar.o() <= 0) {
            i10 = -i10;
        }
        return aVar.a(m10, n10, i10);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final y X(@NotNull y yVar, long j10) {
        f0.p(yVar, "<this>");
        t.a(j10 > 0, Long.valueOf(j10));
        y.a aVar = y.f92704d;
        long m10 = yVar.m();
        long n10 = yVar.n();
        if (yVar.o() <= 0) {
            j10 = -j10;
        }
        return aVar.a(m10, n10, j10);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final x Y(short s10, short s11) {
        short s12 = s11 & z0.f92958d;
        return f0.t(s12, 0) <= 0 ? x.f92702e.a() : new x(p0.l(s10 & z0.f92958d), p0.l(p0.l(s12) - 1), (u) null);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final x Z(int i10, int i11) {
        return e1.c(i11, 0) <= 0 ? x.f92702e.a() : new x(i10, p0.l(i11 - 1), (u) null);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final short a(short s10, short s11) {
        return f0.t(s10 & z0.f92958d, 65535 & s11) < 0 ? s11 : s10;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final x a0(byte b10, byte b11) {
        byte b12 = b11 & 255;
        return f0.t(b12, 0) <= 0 ? x.f92702e.a() : new x(p0.l(b10 & 255), p0.l(p0.l(b12) - 1), (u) null);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int b(int i10, int i11) {
        return e1.c(i10, i11) < 0 ? i11 : i10;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final a0 b0(long j10, long j11) {
        if (e1.g(j11, 0) <= 0) {
            return a0.f92654e.a();
        }
        return new a0(j10, t0.l(j11 - t0.l(((long) 1) & 4294967295L)), (u) null);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final byte c(byte b10, byte b11) {
        return f0.t(b10 & 255, b11 & 255) < 0 ? b11 : b10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long d(long j10, long j11) {
        return e1.g(j10, j11) < 0 ? j11 : j10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final short e(short s10, short s11) {
        return f0.t(s10 & z0.f92958d, 65535 & s11) > 0 ? s11 : s10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int f(int i10, int i11) {
        return e1.c(i10, i11) > 0 ? i11 : i10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final byte g(byte b10, byte b11) {
        return f0.t(b10 & 255, b11 & 255) > 0 ? b11 : b10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long h(long j10, long j11) {
        return e1.g(j10, j11) > 0 ? j11 : j10;
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [kotlin.ranges.g<kotlin.t0>, kotlin.ranges.g, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.SinceKotlin(version = "1.5")
    @kotlin.WasExperimental(markerClass = {kotlin.ExperimentalUnsignedTypes.class})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long i(long r2, @org.jetbrains.annotations.NotNull kotlin.ranges.g<kotlin.t0> r4) {
        /*
            java.lang.String r0 = "range"
            kotlin.jvm.internal.f0.p(r4, r0)
            boolean r0 = r4 instanceof kotlin.ranges.f
            if (r0 == 0) goto L_0x001a
            kotlin.t0 r2 = kotlin.t0.c(r2)
            kotlin.ranges.f r4 = (kotlin.ranges.f) r4
            java.lang.Comparable r2 = kotlin.ranges.u.N(r2, r4)
            kotlin.t0 r2 = (kotlin.t0) r2
            long r2 = r2.m0()
            return r2
        L_0x001a:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L_0x0051
            java.lang.Comparable r0 = r4.c()
            kotlin.t0 r0 = (kotlin.t0) r0
            long r0 = r0.m0()
            int r0 = kotlin.e1.g(r2, r0)
            if (r0 >= 0) goto L_0x003b
            java.lang.Comparable r2 = r4.c()
        L_0x0034:
            kotlin.t0 r2 = (kotlin.t0) r2
            long r2 = r2.m0()
            goto L_0x0050
        L_0x003b:
            java.lang.Comparable r0 = r4.f()
            kotlin.t0 r0 = (kotlin.t0) r0
            long r0 = r0.m0()
            int r0 = kotlin.e1.g(r2, r0)
            if (r0 <= 0) goto L_0x0050
            java.lang.Comparable r2 = r4.f()
            goto L_0x0034
        L_0x0050:
            return r2
        L_0x0051:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = "Cannot coerce value to an empty range: "
            r3.append(r0)
            r3.append(r4)
            r4 = 46
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ranges.c0.i(long, kotlin.ranges.g):long");
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final short j(short s10, short s11, short s12) {
        short s13 = s11 & z0.f92958d;
        short s14 = s12 & z0.f92958d;
        if (f0.t(s13, s14) <= 0) {
            short s15 = 65535 & s10;
            return f0.t(s15, s13) < 0 ? s11 : f0.t(s15, s14) > 0 ? s12 : s10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + z0.f0(s12) + " is less than minimum " + z0.f0(s11) + '.');
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int k(int i10, int i11, int i12) {
        if (e1.c(i11, i12) <= 0) {
            return e1.c(i10, i11) < 0 ? i11 : e1.c(i10, i12) > 0 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + p0.h0(i12) + " is less than minimum " + p0.h0(i11) + '.');
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final byte l(byte b10, byte b11, byte b12) {
        byte b13 = b11 & 255;
        byte b14 = b12 & 255;
        if (f0.t(b13, b14) <= 0) {
            byte b15 = b10 & 255;
            return f0.t(b15, b13) < 0 ? b11 : f0.t(b15, b14) > 0 ? b12 : b10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + l0.f0(b12) + " is less than minimum " + l0.f0(b11) + '.');
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long m(long j10, long j11, long j12) {
        if (e1.g(j11, j12) <= 0) {
            return e1.g(j10, j11) < 0 ? j11 : e1.g(j10, j12) > 0 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t0.h0(j12) + " is less than minimum " + t0.h0(j11) + '.');
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [kotlin.ranges.g<kotlin.p0>, kotlin.ranges.g, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.SinceKotlin(version = "1.5")
    @kotlin.WasExperimental(markerClass = {kotlin.ExperimentalUnsignedTypes.class})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int n(int r2, @org.jetbrains.annotations.NotNull kotlin.ranges.g<kotlin.p0> r3) {
        /*
            java.lang.String r0 = "range"
            kotlin.jvm.internal.f0.p(r3, r0)
            boolean r0 = r3 instanceof kotlin.ranges.f
            if (r0 == 0) goto L_0x001a
            kotlin.p0 r2 = kotlin.p0.c(r2)
            kotlin.ranges.f r3 = (kotlin.ranges.f) r3
            java.lang.Comparable r2 = kotlin.ranges.u.N(r2, r3)
            kotlin.p0 r2 = (kotlin.p0) r2
            int r2 = r2.m0()
            return r2
        L_0x001a:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x0051
            java.lang.Comparable r0 = r3.c()
            kotlin.p0 r0 = (kotlin.p0) r0
            int r0 = r0.m0()
            int r0 = kotlin.e1.c(r2, r0)
            if (r0 >= 0) goto L_0x003b
            java.lang.Comparable r2 = r3.c()
        L_0x0034:
            kotlin.p0 r2 = (kotlin.p0) r2
            int r2 = r2.m0()
            goto L_0x0050
        L_0x003b:
            java.lang.Comparable r0 = r3.f()
            kotlin.p0 r0 = (kotlin.p0) r0
            int r0 = r0.m0()
            int r0 = kotlin.e1.c(r2, r0)
            if (r0 <= 0) goto L_0x0050
            java.lang.Comparable r2 = r3.f()
            goto L_0x0034
        L_0x0050:
            return r2
        L_0x0051:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Cannot coerce value to an empty range: "
            r0.append(r1)
            r0.append(r3)
            r3 = 46
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ranges.c0.n(int, kotlin.ranges.g):int");
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final boolean o(@NotNull x xVar, byte b10) {
        f0.p(xVar, "$this$contains");
        return xVar.s(p0.l(b10 & 255));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final boolean p(a0 a0Var, t0 t0Var) {
        f0.p(a0Var, "$this$contains");
        return t0Var != null && a0Var.s(t0Var.m0());
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final boolean q(@NotNull a0 a0Var, int i10) {
        f0.p(a0Var, "$this$contains");
        return a0Var.s(t0.l(((long) i10) & 4294967295L));
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final boolean r(@NotNull a0 a0Var, byte b10) {
        f0.p(a0Var, "$this$contains");
        return a0Var.s(t0.l(((long) b10) & 255));
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final boolean s(@NotNull x xVar, short s10) {
        f0.p(xVar, "$this$contains");
        return xVar.s(p0.l(s10 & z0.f92958d));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final boolean t(x xVar, p0 p0Var) {
        f0.p(xVar, "$this$contains");
        return p0Var != null && xVar.s(p0Var.m0());
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final boolean u(@NotNull x xVar, long j10) {
        f0.p(xVar, "$this$contains");
        return t0.l(j10 >>> 32) == 0 && xVar.s(p0.l((int) j10));
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final boolean v(@NotNull a0 a0Var, short s10) {
        f0.p(a0Var, "$this$contains");
        return a0Var.s(t0.l(((long) s10) & 65535));
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final v w(short s10, short s11) {
        return v.f92694d.a(p0.l(s10 & z0.f92958d), p0.l(s11 & z0.f92958d), -1);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final v x(int i10, int i11) {
        return v.f92694d.a(i10, i11, -1);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final v y(byte b10, byte b11) {
        return v.f92694d.a(p0.l(b10 & 255), p0.l(b11 & 255), -1);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final y z(long j10, long j11) {
        return y.f92704d.a(j10, j11, -1);
    }
}
