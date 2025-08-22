package kotlin.comparisons;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0010\u000f\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0017\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0017\u001a/\u0010\u0004\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\b\u001a\u0019\u0010\t\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\b\u001a\u0019\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\b\u001a\u0019\u0010\r\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\b\u001a\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000eH\b\u001a\u0019\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010H\b\u001a7\u0010\u0013\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\b\u001a!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\b\u001a!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\b\u001a!\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\b\u001a!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\b\u001a!\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\b\u001a;\u0010\u001d\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001b\"\u00028\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010 \u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010\u001c\u001a\u00020\u001f\"\u00020\u0006H\u0007\u001a\u001c\u0010\u0001\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\n\u0010\u001c\u001a\u00020!\"\u00020\bH\u0007\u001a\u001c\u0010#\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\n\u0010\u001c\u001a\u00020\"\"\u00020\nH\u0007\u001a\u001c\u0010%\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\n\u0010\u001c\u001a\u00020$\"\u00020\fH\u0007\u001a\u001c\u0010'\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\n\u0010\u001c\u001a\u00020&\"\u00020\u000eH\u0007\u001a\u001c\u0010)\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00102\n\u0010\u001c\u001a\u00020(\"\u00020\u0010H\u0007\u001a/\u0010*\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b*\u0010\u0005\u001a\u0019\u0010+\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\b\u001a\u0019\u0010,\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\b\u001a\u0019\u0010-\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\b\u001a\u0019\u0010.\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\b\u001a\u0019\u0010/\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000eH\b\u001a\u0019\u00100\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010H\b\u001a7\u00101\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000H\u0007¢\u0006\u0004\b1\u0010\u0014\u001a!\u00102\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\b\u001a!\u00103\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\b\u001a!\u00104\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\b\u001a!\u00105\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\b\u001a!\u00106\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\b\u001a!\u00107\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\b\u001a;\u00108\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001b\"\u00028\u0000H\u0007¢\u0006\u0004\b8\u0010\u001e\u001a\u001c\u00109\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010\u001c\u001a\u00020\u001f\"\u00020\u0006H\u0007\u001a\u001c\u0010:\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\n\u0010\u001c\u001a\u00020!\"\u00020\bH\u0007\u001a\u001c\u0010;\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\n\u0010\u001c\u001a\u00020\"\"\u00020\nH\u0007\u001a\u001c\u0010<\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\n\u0010\u001c\u001a\u00020$\"\u00020\fH\u0007\u001a\u001c\u0010=\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\n\u0010\u001c\u001a\u00020&\"\u00020\u000eH\u0007\u001a\u001c\u0010>\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00102\n\u0010\u001c\u001a\u00020(\"\u00020\u0010H\u0007¨\u0006?"}, d2 = {"", "T", "a", "b", "O", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "z", "", "R", "", "I", "", "L", "", "F", "", "C", "c", "P", "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "A", "S", "J", "M", "G", "D", "", "other", "Q", "(Ljava/lang/Comparable;[Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "B", "", "", "K", "", "N", "", "H", "", "E", "j0", "U", "m0", "d0", "g0", "a0", "X", "k0", "V", "n0", "e0", "h0", "b0", "Y", "l0", "W", "o0", "f0", "i0", "c0", "Z", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/comparisons/ComparisonsKt")
class c extends b {
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte A(byte b10, byte b11, byte b12) {
        return (byte) Math.max(b10, Math.max(b11, b12));
    }

    @SinceKotlin(version = "1.4")
    public static final byte B(byte b10, @NotNull byte... bArr) {
        f0.p(bArr, "other");
        for (byte max : bArr) {
            b10 = (byte) Math.max(b10, max);
        }
        return b10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double C(double d10, double d11) {
        return Math.max(d10, d11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double D(double d10, double d11, double d12) {
        return Math.max(d10, Math.max(d11, d12));
    }

    @SinceKotlin(version = "1.4")
    public static final double E(double d10, @NotNull double... dArr) {
        f0.p(dArr, "other");
        for (double max : dArr) {
            d10 = Math.max(d10, max);
        }
        return d10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float F(float f10, float f11) {
        return Math.max(f10, f11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float G(float f10, float f11, float f12) {
        return Math.max(f10, Math.max(f11, f12));
    }

    @SinceKotlin(version = "1.4")
    public static final float H(float f10, @NotNull float... fArr) {
        f0.p(fArr, "other");
        for (float max : fArr) {
            f10 = Math.max(f10, max);
        }
        return f10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int I(int i10, int i11) {
        return Math.max(i10, i11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int J(int i10, int i11, int i12) {
        return Math.max(i10, Math.max(i11, i12));
    }

    @SinceKotlin(version = "1.4")
    public static final int K(int i10, @NotNull int... iArr) {
        f0.p(iArr, "other");
        for (int max : iArr) {
            i10 = Math.max(i10, max);
        }
        return i10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long L(long j10, long j11) {
        return Math.max(j10, j11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long M(long j10, long j11, long j12) {
        return Math.max(j10, Math.max(j11, j12));
    }

    @SinceKotlin(version = "1.4")
    public static final long N(long j10, @NotNull long... jArr) {
        f0.p(jArr, "other");
        for (long max : jArr) {
            j10 = Math.max(j10, max);
        }
        return j10;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static <T extends Comparable<? super T>> T O(@NotNull T t10, @NotNull T t11) {
        f0.p(t10, "a");
        f0.p(t11, "b");
        return t10.compareTo(t11) >= 0 ? t10 : t11;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T extends Comparable<? super T>> T P(@NotNull T t10, @NotNull T t11, @NotNull T t12) {
        f0.p(t10, "a");
        f0.p(t11, "b");
        f0.p(t12, "c");
        return O(t10, O(t11, t12));
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    public static final <T extends Comparable<? super T>> T Q(@NotNull T t10, @NotNull T... tArr) {
        f0.p(t10, "a");
        f0.p(tArr, "other");
        for (T O : tArr) {
            t10 = O(t10, O);
        }
        return t10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short R(short s10, short s11) {
        return (short) Math.max(s10, s11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short S(short s10, short s11, short s12) {
        return (short) Math.max(s10, Math.max(s11, s12));
    }

    @SinceKotlin(version = "1.4")
    public static final short T(short s10, @NotNull short... sArr) {
        f0.p(sArr, "other");
        for (short max : sArr) {
            s10 = (short) Math.max(s10, max);
        }
        return s10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte U(byte b10, byte b11) {
        return (byte) Math.min(b10, b11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte V(byte b10, byte b11, byte b12) {
        return (byte) Math.min(b10, Math.min(b11, b12));
    }

    @SinceKotlin(version = "1.4")
    public static final byte W(byte b10, @NotNull byte... bArr) {
        f0.p(bArr, "other");
        for (byte min : bArr) {
            b10 = (byte) Math.min(b10, min);
        }
        return b10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double X(double d10, double d11) {
        return Math.min(d10, d11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double Y(double d10, double d11, double d12) {
        return Math.min(d10, Math.min(d11, d12));
    }

    @SinceKotlin(version = "1.4")
    public static final double Z(double d10, @NotNull double... dArr) {
        f0.p(dArr, "other");
        for (double min : dArr) {
            d10 = Math.min(d10, min);
        }
        return d10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float a0(float f10, float f11) {
        return Math.min(f10, f11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float b0(float f10, float f11, float f12) {
        return Math.min(f10, Math.min(f11, f12));
    }

    @SinceKotlin(version = "1.4")
    public static final float c0(float f10, @NotNull float... fArr) {
        f0.p(fArr, "other");
        for (float min : fArr) {
            f10 = Math.min(f10, min);
        }
        return f10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int d0(int i10, int i11) {
        return Math.min(i10, i11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int e0(int i10, int i11, int i12) {
        return Math.min(i10, Math.min(i11, i12));
    }

    @SinceKotlin(version = "1.4")
    public static final int f0(int i10, @NotNull int... iArr) {
        f0.p(iArr, "other");
        for (int min : iArr) {
            i10 = Math.min(i10, min);
        }
        return i10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long g0(long j10, long j11) {
        return Math.min(j10, j11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long h0(long j10, long j11, long j12) {
        return Math.min(j10, Math.min(j11, j12));
    }

    @SinceKotlin(version = "1.4")
    public static final long i0(long j10, @NotNull long... jArr) {
        f0.p(jArr, "other");
        for (long min : jArr) {
            j10 = Math.min(j10, min);
        }
        return j10;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T extends Comparable<? super T>> T j0(@NotNull T t10, @NotNull T t11) {
        f0.p(t10, "a");
        f0.p(t11, "b");
        return t10.compareTo(t11) <= 0 ? t10 : t11;
    }

    @NotNull
    @SinceKotlin(version = "1.1")
    public static final <T extends Comparable<? super T>> T k0(@NotNull T t10, @NotNull T t11, @NotNull T t12) {
        f0.p(t10, "a");
        f0.p(t11, "b");
        f0.p(t12, "c");
        return j0(t10, j0(t11, t12));
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    public static final <T extends Comparable<? super T>> T l0(@NotNull T t10, @NotNull T... tArr) {
        f0.p(t10, "a");
        f0.p(tArr, "other");
        for (T j02 : tArr) {
            t10 = j0(t10, j02);
        }
        return t10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short m0(short s10, short s11) {
        return (short) Math.min(s10, s11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short n0(short s10, short s11, short s12) {
        return (short) Math.min(s10, Math.min(s11, s12));
    }

    @SinceKotlin(version = "1.4")
    public static final short o0(short s10, @NotNull short... sArr) {
        f0.p(sArr, "other");
        for (short min : sArr) {
            s10 = (short) Math.min(s10, min);
        }
        return s10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte z(byte b10, byte b11) {
        return (byte) Math.max(b10, b11);
    }
}
