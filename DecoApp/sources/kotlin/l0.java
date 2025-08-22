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
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b@\u0018\u0000 X2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00014B\u0014\b\u0001\u0012\u0006\u0010V\u001a\u000208ø\u0001\u0000¢\u0006\u0004\bW\u0010/J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0006H\nø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0005J\u001b\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0006H\nø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\bJ\u001b\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\u001b\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0005J\u001b\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0006H\nø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\bJ\u001b\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u000bJ\u001b\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0013J\u001b\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0005J\u001b\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0006H\nø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\bJ\u001b\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u000bJ\u001b\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0013J\u001b\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0005J\u001b\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0006H\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\bJ\u001b\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u000bJ\u001b\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0013J\u001b\u0010 \u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b \u0010\u0005J\u001b\u0010!\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0006H\nø\u0001\u0000¢\u0006\u0004\b!\u0010\bJ\u001b\u0010\"\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\nø\u0001\u0000¢\u0006\u0004\b\"\u0010\u000bJ\u001b\u0010#\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b#\u0010\u0013J\u001b\u0010$\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b$\u0010\u0005J\u001b\u0010%\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0006H\bø\u0001\u0000¢\u0006\u0004\b%\u0010\bJ\u001b\u0010&\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\bø\u0001\u0000¢\u0006\u0004\b&\u0010\u000bJ\u001b\u0010'\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\bø\u0001\u0000¢\u0006\u0004\b'\u0010\u0013J\u001b\u0010(\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006H\bø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\bø\u0001\u0000¢\u0006\u0004\b,\u0010\u000bJ\u001b\u0010-\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\bø\u0001\u0000¢\u0006\u0004\b-\u0010\u0013J\u0016\u0010.\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0016\u00100\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010/J\u001b\u00102\u001a\u0002012\u0006\u0010\u0002\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001b\u00104\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b4\u0010)J\u001b\u00105\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b5\u0010)J\u001b\u00106\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b6\u0010)J\u0016\u00107\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b7\u0010/J\u0010\u00109\u001a\u000208H\b¢\u0006\u0004\b9\u0010/J\u0010\u0010;\u001a\u00020:H\b¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0003H\b¢\u0006\u0004\b=\u0010>J\u0010\u0010@\u001a\u00020?H\b¢\u0006\u0004\b@\u0010AJ\u0016\u0010B\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bB\u0010/J\u0016\u0010C\u001a\u00020\u0006H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010<J\u0016\u0010D\u001a\u00020\tH\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010>J\u0016\u0010E\u001a\u00020\fH\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010AJ\u0010\u0010G\u001a\u00020FH\b¢\u0006\u0004\bG\u0010HJ\u0010\u0010J\u001a\u00020IH\b¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bO\u0010>J\u001a\u0010R\u001a\u00020Q2\b\u0010\u0002\u001a\u0004\u0018\u00010PHÖ\u0003¢\u0006\u0004\bR\u0010SR\u001a\u0010V\u001a\u0002088\u0000X\u0004¢\u0006\f\n\u0004\b4\u0010.\u0012\u0004\bT\u0010U\u0001V\u0001\u000208ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006Y"}, d2 = {"Lkotlin/l0;", "", "other", "", "g", "(BB)I", "Lkotlin/z0;", "k", "(BS)I", "Lkotlin/p0;", "j", "(BI)I", "Lkotlin/t0;", "h", "(BJ)I", "M", "P", "O", "N", "(BJ)J", "D", "G", "F", "E", "V", "Y", "X", "W", "p", "s", "r", "q", "R", "U", "T", "S", "v", "y", "x", "w", "H", "(BB)B", "K", "(BS)S", "J", "I", "B", "(B)B", "m", "Lkotlin/ranges/x;", "Q", "(BB)Lkotlin/ranges/x;", "a", "L", "l0", "C", "", "Z", "", "e0", "(B)S", "c0", "(B)I", "", "d0", "(B)J", "g0", "j0", "h0", "i0", "", "b0", "(B)F", "", "a0", "(B)D", "", "f0", "(B)Ljava/lang/String;", "A", "", "", "t", "(BLjava/lang/Object;)Z", "getData$annotations", "()V", "data", "l", "b", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class l0 implements Comparable<l0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f92600b = new a((u) null);

    /* renamed from: c  reason: collision with root package name */
    public static final byte f92601c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final byte f92602d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f92603e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f92604f = 8;

    /* renamed from: a  reason: collision with root package name */
    private final byte f92605a;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\b\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\f"}, d2 = {"Lkotlin/l0$a;", "", "Lkotlin/l0;", "MAX_VALUE", "B", "MIN_VALUE", "", "SIZE_BITS", "I", "SIZE_BYTES", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ l0(byte b10) {
        this.f92605a = b10;
    }

    public static int A(byte b10) {
        return b10;
    }

    @InlineOnly
    private static final byte B(byte b10) {
        return l((byte) (b10 + 1));
    }

    @InlineOnly
    private static final byte C(byte b10) {
        return l((byte) (~b10));
    }

    @InlineOnly
    private static final int D(byte b10, byte b11) {
        return p0.l(p0.l(b10 & 255) - p0.l(b11 & 255));
    }

    @InlineOnly
    private static final long E(byte b10, long j10) {
        return t0.l(t0.l(((long) b10) & 255) - j10);
    }

    @InlineOnly
    private static final int F(byte b10, int i10) {
        return p0.l(p0.l(b10 & 255) - i10);
    }

    @InlineOnly
    private static final int G(byte b10, short s10) {
        return p0.l(p0.l(b10 & 255) - p0.l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final byte H(byte b10, byte b11) {
        return l((byte) e1.e(p0.l(b10 & 255), p0.l(b11 & 255)));
    }

    @InlineOnly
    private static final long I(byte b10, long j10) {
        return e1.i(t0.l(((long) b10) & 255), j10);
    }

    @InlineOnly
    private static final int J(byte b10, int i10) {
        return e1.e(p0.l(b10 & 255), i10);
    }

    @InlineOnly
    private static final short K(byte b10, short s10) {
        return z0.l((short) e1.e(p0.l(b10 & 255), p0.l(s10 & z0.f92958d)));
    }

    @InlineOnly
    private static final byte L(byte b10, byte b11) {
        return l((byte) (b10 | b11));
    }

    @InlineOnly
    private static final int M(byte b10, byte b11) {
        return p0.l(p0.l(b10 & 255) + p0.l(b11 & 255));
    }

    @InlineOnly
    private static final long N(byte b10, long j10) {
        return t0.l(t0.l(((long) b10) & 255) + j10);
    }

    @InlineOnly
    private static final int O(byte b10, int i10) {
        return p0.l(p0.l(b10 & 255) + i10);
    }

    @InlineOnly
    private static final int P(byte b10, short s10) {
        return p0.l(p0.l(b10 & 255) + p0.l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final x Q(byte b10, byte b11) {
        return new x(p0.l(b10 & 255), p0.l(b11 & 255), (u) null);
    }

    @InlineOnly
    private static final int R(byte b10, byte b11) {
        return e1.e(p0.l(b10 & 255), p0.l(b11 & 255));
    }

    @InlineOnly
    private static final long S(byte b10, long j10) {
        return e1.i(t0.l(((long) b10) & 255), j10);
    }

    @InlineOnly
    private static final int T(byte b10, int i10) {
        return e1.e(p0.l(b10 & 255), i10);
    }

    @InlineOnly
    private static final int U(byte b10, short s10) {
        return e1.e(p0.l(b10 & 255), p0.l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final int V(byte b10, byte b11) {
        return p0.l(p0.l(b10 & 255) * p0.l(b11 & 255));
    }

    @InlineOnly
    private static final long W(byte b10, long j10) {
        return t0.l(t0.l(((long) b10) & 255) * j10);
    }

    @InlineOnly
    private static final int X(byte b10, int i10) {
        return p0.l(p0.l(b10 & 255) * i10);
    }

    @InlineOnly
    private static final int Y(byte b10, short s10) {
        return p0.l(p0.l(b10 & 255) * p0.l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final byte Z(byte b10) {
        return b10;
    }

    @InlineOnly
    private static final byte a(byte b10, byte b11) {
        return l((byte) (b10 & b11));
    }

    @InlineOnly
    private static final double a0(byte b10) {
        return (double) (b10 & 255);
    }

    @InlineOnly
    private static final float b0(byte b10) {
        return (float) (b10 & 255);
    }

    public static final /* synthetic */ l0 c(byte b10) {
        return new l0(b10);
    }

    @InlineOnly
    private static final int c0(byte b10) {
        return b10 & 255;
    }

    @InlineOnly
    private static final long d0(byte b10) {
        return ((long) b10) & 255;
    }

    @InlineOnly
    private int e(byte b10) {
        return f0.t(k0() & 255, b10 & 255);
    }

    @InlineOnly
    private static final short e0(byte b10) {
        return (short) (((short) b10) & 255);
    }

    @NotNull
    public static String f0(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @InlineOnly
    private static int g(byte b10, byte b11) {
        return f0.t(b10 & 255, b11 & 255);
    }

    @InlineOnly
    private static final byte g0(byte b10) {
        return b10;
    }

    @InlineOnly
    private static final int h(byte b10, long j10) {
        return e1.g(t0.l(((long) b10) & 255), j10);
    }

    @InlineOnly
    private static final int h0(byte b10) {
        return p0.l(b10 & 255);
    }

    @InlineOnly
    private static final long i0(byte b10) {
        return t0.l(((long) b10) & 255);
    }

    @InlineOnly
    private static final int j(byte b10, int i10) {
        return e1.c(p0.l(b10 & 255), i10);
    }

    @InlineOnly
    private static final short j0(byte b10) {
        return z0.l((short) (((short) b10) & 255));
    }

    @InlineOnly
    private static final int k(byte b10, short s10) {
        return f0.t(b10 & 255, s10 & z0.f92958d);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static byte l(byte b10) {
        return b10;
    }

    @InlineOnly
    private static final byte l0(byte b10, byte b11) {
        return l((byte) (b10 ^ b11));
    }

    @InlineOnly
    private static final byte m(byte b10) {
        return l((byte) (b10 - 1));
    }

    @InlineOnly
    private static final int p(byte b10, byte b11) {
        return e1.d(p0.l(b10 & 255), p0.l(b11 & 255));
    }

    @InlineOnly
    private static final long q(byte b10, long j10) {
        return e1.h(t0.l(((long) b10) & 255), j10);
    }

    @InlineOnly
    private static final int r(byte b10, int i10) {
        return e1.d(p0.l(b10 & 255), i10);
    }

    @InlineOnly
    private static final int s(byte b10, short s10) {
        return e1.d(p0.l(b10 & 255), p0.l(s10 & z0.f92958d));
    }

    public static boolean t(byte b10, Object obj) {
        return (obj instanceof l0) && b10 == ((l0) obj).k0();
    }

    public static final boolean u(byte b10, byte b11) {
        return b10 == b11;
    }

    @InlineOnly
    private static final int v(byte b10, byte b11) {
        return e1.d(p0.l(b10 & 255), p0.l(b11 & 255));
    }

    @InlineOnly
    private static final long w(byte b10, long j10) {
        return e1.h(t0.l(((long) b10) & 255), j10);
    }

    @InlineOnly
    private static final int x(byte b10, int i10) {
        return e1.d(p0.l(b10 & 255), i10);
    }

    @InlineOnly
    private static final int y(byte b10, short s10) {
        return e1.d(p0.l(b10 & 255), p0.l(s10 & z0.f92958d));
    }

    @PublishedApi
    public static /* synthetic */ void z() {
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return f0.t(k0() & 255, ((l0) obj).k0() & 255);
    }

    public boolean equals(Object obj) {
        return t(this.f92605a, obj);
    }

    public int hashCode() {
        return A(this.f92605a);
    }

    public final /* synthetic */ byte k0() {
        return this.f92605a;
    }

    @NotNull
    public String toString() {
        return f0(this.f92605a);
    }
}
