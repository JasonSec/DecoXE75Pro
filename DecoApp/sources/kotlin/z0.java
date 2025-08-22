package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.ranges.x;
import org.jetbrains.annotations.NotNull;

@JvmInline
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b@\u0018\u0000 X2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00014B\u0014\b\u0001\u0012\u0006\u0010V\u001a\u00020;ø\u0001\u0000¢\u0006\u0004\bW\u0010/J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006J\u001b\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\bJ\u001b\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\u001b\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0006J\u001b\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\bJ\u001b\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u000bJ\u001b\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0013J\u001b\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0006J\u001b\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\bJ\u001b\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u000bJ\u001b\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0013J\u001b\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0006J\u001b\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\bJ\u001b\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u000bJ\u001b\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0013J\u001b\u0010 \u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b \u0010\u0006J\u001b\u0010!\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b!\u0010\bJ\u001b\u0010\"\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\"\u0010\u000bJ\u001b\u0010#\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b#\u0010\u0013J\u001b\u0010$\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\bø\u0001\u0000¢\u0006\u0004\b$\u0010\u0006J\u001b\u0010%\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b%\u0010\bJ\u001b\u0010&\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\bø\u0001\u0000¢\u0006\u0004\b&\u0010\u000bJ\u001b\u0010'\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\bø\u0001\u0000¢\u0006\u0004\b'\u0010\u0013J\u001b\u0010(\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\bø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\bø\u0001\u0000¢\u0006\u0004\b,\u0010\u000bJ\u001b\u0010-\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\bø\u0001\u0000¢\u0006\u0004\b-\u0010\u0013J\u0016\u0010.\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0016\u00100\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010/J\u001b\u00102\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b4\u0010+J\u001b\u00105\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b5\u0010+J\u001b\u00106\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b6\u0010+J\u0016\u00107\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b7\u0010/J\u0010\u00109\u001a\u000208H\b¢\u0006\u0004\b9\u0010:J\u0010\u0010<\u001a\u00020;H\b¢\u0006\u0004\b<\u0010/J\u0010\u0010=\u001a\u00020\u0004H\b¢\u0006\u0004\b=\u0010>J\u0010\u0010@\u001a\u00020?H\b¢\u0006\u0004\b@\u0010AJ\u0016\u0010B\u001a\u00020\u0002H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bB\u0010:J\u0016\u0010C\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010/J\u0016\u0010D\u001a\u00020\tH\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010>J\u0016\u0010E\u001a\u00020\fH\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010AJ\u0010\u0010G\u001a\u00020FH\b¢\u0006\u0004\bG\u0010HJ\u0010\u0010J\u001a\u00020IH\b¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bO\u0010>J\u001a\u0010R\u001a\u00020Q2\b\u0010\u0003\u001a\u0004\u0018\u00010PHÖ\u0003¢\u0006\u0004\bR\u0010SR\u001a\u0010V\u001a\u00020;8\u0000X\u0004¢\u0006\f\n\u0004\b4\u0010#\u0012\u0004\bT\u0010U\u0001V\u0001\u00020;ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006Y"}, d2 = {"Lkotlin/z0;", "", "Lkotlin/l0;", "other", "", "e", "(SB)I", "k", "(SS)I", "Lkotlin/p0;", "h", "(SI)I", "Lkotlin/t0;", "g", "(SJ)I", "M", "P", "O", "N", "(SJ)J", "D", "G", "F", "E", "V", "Y", "X", "W", "p", "s", "r", "q", "R", "U", "T", "S", "v", "y", "x", "w", "H", "(SB)B", "K", "(SS)S", "J", "I", "B", "(S)S", "m", "Lkotlin/ranges/x;", "Q", "(SS)Lkotlin/ranges/x;", "a", "L", "l0", "C", "", "Z", "(S)B", "", "e0", "c0", "(S)I", "", "d0", "(S)J", "g0", "j0", "h0", "i0", "", "b0", "(S)F", "", "a0", "(S)D", "", "f0", "(S)Ljava/lang/String;", "A", "", "", "t", "(SLjava/lang/Object;)Z", "getData$annotations", "()V", "data", "l", "b", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class z0 implements Comparable<z0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f92956b = new a((u) null);

    /* renamed from: c  reason: collision with root package name */
    public static final short f92957c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final short f92958d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f92959e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f92960f = 16;

    /* renamed from: a  reason: collision with root package name */
    private final short f92961a;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\b\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\f"}, d2 = {"Lkotlin/z0$a;", "", "Lkotlin/z0;", "MAX_VALUE", "S", "MIN_VALUE", "", "SIZE_BITS", "I", "SIZE_BYTES", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ z0(short s10) {
        this.f92961a = s10;
    }

    public static int A(short s10) {
        return s10;
    }

    @InlineOnly
    private static final short B(short s10) {
        return l((short) (s10 + 1));
    }

    @InlineOnly
    private static final short C(short s10) {
        return l((short) (~s10));
    }

    @InlineOnly
    private static final int D(short s10, byte b10) {
        return p0.l(p0.l(s10 & f92958d) - p0.l(b10 & 255));
    }

    @InlineOnly
    private static final long E(short s10, long j10) {
        return t0.l(t0.l(((long) s10) & 65535) - j10);
    }

    @InlineOnly
    private static final int F(short s10, int i10) {
        return p0.l(p0.l(s10 & f92958d) - i10);
    }

    @InlineOnly
    private static final int G(short s10, short s11) {
        return p0.l(p0.l(s10 & f92958d) - p0.l(s11 & f92958d));
    }

    @InlineOnly
    private static final byte H(short s10, byte b10) {
        return l0.l((byte) e1.e(p0.l(s10 & f92958d), p0.l(b10 & 255)));
    }

    @InlineOnly
    private static final long I(short s10, long j10) {
        return e1.i(t0.l(((long) s10) & 65535), j10);
    }

    @InlineOnly
    private static final int J(short s10, int i10) {
        return e1.e(p0.l(s10 & f92958d), i10);
    }

    @InlineOnly
    private static final short K(short s10, short s11) {
        return l((short) e1.e(p0.l(s10 & f92958d), p0.l(s11 & f92958d)));
    }

    @InlineOnly
    private static final short L(short s10, short s11) {
        return l((short) (s10 | s11));
    }

    @InlineOnly
    private static final int M(short s10, byte b10) {
        return p0.l(p0.l(s10 & f92958d) + p0.l(b10 & 255));
    }

    @InlineOnly
    private static final long N(short s10, long j10) {
        return t0.l(t0.l(((long) s10) & 65535) + j10);
    }

    @InlineOnly
    private static final int O(short s10, int i10) {
        return p0.l(p0.l(s10 & f92958d) + i10);
    }

    @InlineOnly
    private static final int P(short s10, short s11) {
        return p0.l(p0.l(s10 & f92958d) + p0.l(s11 & f92958d));
    }

    @InlineOnly
    private static final x Q(short s10, short s11) {
        return new x(p0.l(s10 & f92958d), p0.l(s11 & f92958d), (u) null);
    }

    @InlineOnly
    private static final int R(short s10, byte b10) {
        return e1.e(p0.l(s10 & f92958d), p0.l(b10 & 255));
    }

    @InlineOnly
    private static final long S(short s10, long j10) {
        return e1.i(t0.l(((long) s10) & 65535), j10);
    }

    @InlineOnly
    private static final int T(short s10, int i10) {
        return e1.e(p0.l(s10 & f92958d), i10);
    }

    @InlineOnly
    private static final int U(short s10, short s11) {
        return e1.e(p0.l(s10 & f92958d), p0.l(s11 & f92958d));
    }

    @InlineOnly
    private static final int V(short s10, byte b10) {
        return p0.l(p0.l(s10 & f92958d) * p0.l(b10 & 255));
    }

    @InlineOnly
    private static final long W(short s10, long j10) {
        return t0.l(t0.l(((long) s10) & 65535) * j10);
    }

    @InlineOnly
    private static final int X(short s10, int i10) {
        return p0.l(p0.l(s10 & f92958d) * i10);
    }

    @InlineOnly
    private static final int Y(short s10, short s11) {
        return p0.l(p0.l(s10 & f92958d) * p0.l(s11 & f92958d));
    }

    @InlineOnly
    private static final byte Z(short s10) {
        return (byte) s10;
    }

    @InlineOnly
    private static final short a(short s10, short s11) {
        return l((short) (s10 & s11));
    }

    @InlineOnly
    private static final double a0(short s10) {
        return (double) (s10 & f92958d);
    }

    @InlineOnly
    private static final float b0(short s10) {
        return (float) (s10 & f92958d);
    }

    public static final /* synthetic */ z0 c(short s10) {
        return new z0(s10);
    }

    @InlineOnly
    private static final int c0(short s10) {
        return s10 & f92958d;
    }

    @InlineOnly
    private static final long d0(short s10) {
        return ((long) s10) & 65535;
    }

    @InlineOnly
    private static final int e(short s10, byte b10) {
        return f0.t(s10 & f92958d, b10 & 255);
    }

    @InlineOnly
    private static final short e0(short s10) {
        return s10;
    }

    @NotNull
    public static String f0(short s10) {
        return String.valueOf(s10 & f92958d);
    }

    @InlineOnly
    private static final int g(short s10, long j10) {
        return e1.g(t0.l(((long) s10) & 65535), j10);
    }

    @InlineOnly
    private static final byte g0(short s10) {
        return l0.l((byte) s10);
    }

    @InlineOnly
    private static final int h(short s10, int i10) {
        return e1.c(p0.l(s10 & f92958d), i10);
    }

    @InlineOnly
    private static final int h0(short s10) {
        return p0.l(s10 & f92958d);
    }

    @InlineOnly
    private static final long i0(short s10) {
        return t0.l(((long) s10) & 65535);
    }

    @InlineOnly
    private int j(short s10) {
        return f0.t(k0() & f92958d, s10 & f92958d);
    }

    @InlineOnly
    private static final short j0(short s10) {
        return s10;
    }

    @InlineOnly
    private static int k(short s10, short s11) {
        return f0.t(s10 & f92958d, s11 & f92958d);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static short l(short s10) {
        return s10;
    }

    @InlineOnly
    private static final short l0(short s10, short s11) {
        return l((short) (s10 ^ s11));
    }

    @InlineOnly
    private static final short m(short s10) {
        return l((short) (s10 - 1));
    }

    @InlineOnly
    private static final int p(short s10, byte b10) {
        return e1.d(p0.l(s10 & f92958d), p0.l(b10 & 255));
    }

    @InlineOnly
    private static final long q(short s10, long j10) {
        return e1.h(t0.l(((long) s10) & 65535), j10);
    }

    @InlineOnly
    private static final int r(short s10, int i10) {
        return e1.d(p0.l(s10 & f92958d), i10);
    }

    @InlineOnly
    private static final int s(short s10, short s11) {
        return e1.d(p0.l(s10 & f92958d), p0.l(s11 & f92958d));
    }

    public static boolean t(short s10, Object obj) {
        return (obj instanceof z0) && s10 == ((z0) obj).k0();
    }

    public static final boolean u(short s10, short s11) {
        return s10 == s11;
    }

    @InlineOnly
    private static final int v(short s10, byte b10) {
        return e1.d(p0.l(s10 & f92958d), p0.l(b10 & 255));
    }

    @InlineOnly
    private static final long w(short s10, long j10) {
        return e1.h(t0.l(((long) s10) & 65535), j10);
    }

    @InlineOnly
    private static final int x(short s10, int i10) {
        return e1.d(p0.l(s10 & f92958d), i10);
    }

    @InlineOnly
    private static final int y(short s10, short s11) {
        return e1.d(p0.l(s10 & f92958d), p0.l(s11 & f92958d));
    }

    @PublishedApi
    public static /* synthetic */ void z() {
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return f0.t(k0() & f92958d, ((z0) obj).k0() & f92958d);
    }

    public boolean equals(Object obj) {
        return t(this.f92961a, obj);
    }

    public int hashCode() {
        return A(this.f92961a);
    }

    public final /* synthetic */ short k0() {
        return this.f92961a;
    }

    @NotNull
    public String toString() {
        return f0(this.f92961a);
    }
}
