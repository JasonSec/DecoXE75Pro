package kotlin.comparisons;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.a1;
import kotlin.e1;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import kotlin.m0;
import kotlin.q0;
import kotlin.u0;
import kotlin.z0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\"\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\"\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u000b\u001a+\u0010\f\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\nH\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a&\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0015\u001a\u00020\u0014\"\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a&\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\n\u0010\u0015\u001a\u00020\u0018\"\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a&\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\n\u0010\u0015\u001a\u00020\u001b\"\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a&\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\n\u0010\u0015\u001a\u00020\u001e\"\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\"\u0010!\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0003\u001a\"\u0010\"\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0006\u001a\"\u0010#\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010\t\u001a\"\u0010$\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010\u000b\u001a+\u0010%\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b%\u0010\r\u001a+\u0010&\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\bø\u0001\u0000¢\u0006\u0004\b&\u0010\u000f\u001a+\u0010'\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\bø\u0001\u0000¢\u0006\u0004\b'\u0010\u0011\u001a+\u0010(\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\nH\bø\u0001\u0000¢\u0006\u0004\b(\u0010\u0013\u001a&\u0010)\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0015\u001a\u00020\u0014\"\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010\u0017\u001a&\u0010*\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\n\u0010\u0015\u001a\u00020\u0018\"\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010\u001a\u001a&\u0010+\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\n\u0010\u0015\u001a\u00020\u001b\"\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010\u001d\u001a&\u0010,\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\n\u0010\u0015\u001a\u00020\u001e\"\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010 \u0002\u0004\n\u0002\b\u0019¨\u0006-"}, d2 = {"Lkotlin/p0;", "a", "b", "(II)I", "Lkotlin/t0;", "j", "(JJ)J", "Lkotlin/l0;", "c", "(BB)B", "Lkotlin/z0;", "(SS)S", "g", "(III)I", "k", "(JJJ)J", "i", "(BBB)B", "f", "(SSS)S", "Lkotlin/q0;", "other", "d", "(I[I)I", "Lkotlin/u0;", "e", "(J[J)J", "Lkotlin/m0;", "h", "(B[B)B", "Lkotlin/a1;", "l", "(S[S)S", "n", "v", "o", "m", "s", "w", "u", "r", "p", "q", "t", "x", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/comparisons/UComparisonsKt")
class i {
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final short a(short s10, short s11) {
        return f0.t(s10 & z0.f92958d, 65535 & s11) >= 0 ? s10 : s11;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static int b(int i10, int i11) {
        return e1.c(i10, i11) >= 0 ? i10 : i11;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final byte c(byte b10, byte b11) {
        return f0.t(b10 & 255, b11 & 255) >= 0 ? b10 : b11;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final int d(int i10, @NotNull int... iArr) {
        f0.p(iArr, "other");
        int u10 = q0.u(iArr);
        for (int i11 = 0; i11 < u10; i11++) {
            i10 = b(i10, q0.s(iArr, i11));
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final long e(long j10, @NotNull long... jArr) {
        f0.p(jArr, "other");
        int u10 = u0.u(jArr);
        for (int i10 = 0; i10 < u10; i10++) {
            j10 = j(j10, u0.s(jArr, i10));
        }
        return j10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final short f(short s10, short s11, short s12) {
        return a(s10, a(s11, s12));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final int g(int i10, int i11, int i12) {
        return b(i10, b(i11, i12));
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final byte h(byte b10, @NotNull byte... bArr) {
        f0.p(bArr, "other");
        int u10 = m0.u(bArr);
        for (int i10 = 0; i10 < u10; i10++) {
            b10 = c(b10, m0.s(bArr, i10));
        }
        return b10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final byte i(byte b10, byte b11, byte b12) {
        return c(b10, c(b11, b12));
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static long j(long j10, long j11) {
        return e1.g(j10, j11) >= 0 ? j10 : j11;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final long k(long j10, long j11, long j12) {
        return j(j10, j(j11, j12));
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final short l(short s10, @NotNull short... sArr) {
        f0.p(sArr, "other");
        int u10 = a1.u(sArr);
        for (int i10 = 0; i10 < u10; i10++) {
            s10 = a(s10, a1.s(sArr, i10));
        }
        return s10;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final short m(short s10, short s11) {
        return f0.t(s10 & z0.f92958d, 65535 & s11) <= 0 ? s10 : s11;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static int n(int i10, int i11) {
        return e1.c(i10, i11) <= 0 ? i10 : i11;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final byte o(byte b10, byte b11) {
        return f0.t(b10 & 255, b11 & 255) <= 0 ? b10 : b11;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final int p(int i10, @NotNull int... iArr) {
        f0.p(iArr, "other");
        int u10 = q0.u(iArr);
        for (int i11 = 0; i11 < u10; i11++) {
            i10 = n(i10, q0.s(iArr, i11));
        }
        return i10;
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final long q(long j10, @NotNull long... jArr) {
        f0.p(jArr, "other");
        int u10 = u0.u(jArr);
        for (int i10 = 0; i10 < u10; i10++) {
            j10 = v(j10, u0.s(jArr, i10));
        }
        return j10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final short r(short s10, short s11, short s12) {
        return m(s10, m(s11, s12));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final int s(int i10, int i11, int i12) {
        return n(i10, n(i11, i12));
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final byte t(byte b10, @NotNull byte... bArr) {
        f0.p(bArr, "other");
        int u10 = m0.u(bArr);
        for (int i10 = 0; i10 < u10; i10++) {
            b10 = o(b10, m0.s(bArr, i10));
        }
        return b10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final byte u(byte b10, byte b11, byte b12) {
        return o(b10, o(b11, b12));
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static long v(long j10, long j11) {
        return e1.g(j10, j11) <= 0 ? j10 : j11;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    private static final long w(long j10, long j11, long j12) {
        return v(j10, v(j11, j12));
    }

    @ExperimentalUnsignedTypes
    @SinceKotlin(version = "1.4")
    public static final short x(short s10, @NotNull short... sArr) {
        f0.p(sArr, "other");
        int u10 = a1.u(sArr);
        for (int i10 = 0; i10 < u10; i10++) {
            s10 = m(s10, a1.s(sArr, i10));
        }
        return s10;
    }
}
