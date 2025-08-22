package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.u;
import kotlin.ranges.x;
import org.jetbrains.annotations.NotNull;

@JvmInline
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b@\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00017B\u0014\b\u0001\u0012\u0006\u0010Y\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\bZ\u0010/J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006J\u001b\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\tJ\u001b\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\u001b\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0006J\u001b\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\tJ\u001b\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u000bJ\u001b\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0013J\u001b\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0006J\u001b\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\tJ\u001b\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u000bJ\u001b\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0013J\u001b\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0006J\u001b\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\tJ\u001b\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u000bJ\u001b\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0013J\u001b\u0010 \u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b \u0010\u0006J\u001b\u0010!\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b!\u0010\tJ\u001b\u0010\"\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\"\u0010\u000bJ\u001b\u0010#\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\nø\u0001\u0000¢\u0006\u0004\b#\u0010\u0013J\u001b\u0010$\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\bø\u0001\u0000¢\u0006\u0004\b$\u0010\u0006J\u001b\u0010%\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\bø\u0001\u0000¢\u0006\u0004\b%\u0010\tJ\u001b\u0010&\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b&\u0010\u000bJ\u001b\u0010'\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\bø\u0001\u0000¢\u0006\u0004\b'\u0010\u0013J\u001b\u0010(\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\bø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\bø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b,\u0010\u000bJ\u001b\u0010-\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\bø\u0001\u0000¢\u0006\u0004\b-\u0010\u0013J\u0016\u0010.\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0016\u00100\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010/J\u001b\u00102\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001e\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u0004H\fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b5\u0010\u000bJ\u001e\u00106\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u0004H\fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b6\u0010\u000bJ\u001b\u00107\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b7\u0010\u000bJ\u001b\u00108\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b8\u0010\u000bJ\u001b\u00109\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b9\u0010\u000bJ\u0016\u0010:\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b:\u0010/J\u0010\u0010<\u001a\u00020;H\b¢\u0006\u0004\b<\u0010=J\u0010\u0010?\u001a\u00020>H\b¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0004H\b¢\u0006\u0004\bA\u0010/J\u0010\u0010C\u001a\u00020BH\b¢\u0006\u0004\bC\u0010DJ\u0016\u0010E\u001a\u00020\u0002H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010=J\u0016\u0010F\u001a\u00020\u0007H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bF\u0010@J\u0016\u0010G\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bG\u0010/J\u0016\u0010H\u001a\u00020\fH\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bH\u0010DJ\u0010\u0010J\u001a\u00020IH\b¢\u0006\u0004\bJ\u0010KJ\u0010\u0010M\u001a\u00020LH\b¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bR\u0010/J\u001a\u0010U\u001a\u00020T2\b\u0010\u0003\u001a\u0004\u0018\u00010SHÖ\u0003¢\u0006\u0004\bU\u0010VR\u001a\u0010Y\u001a\u00020\u00048\u0000X\u0004¢\u0006\f\n\u0004\b7\u0010-\u0012\u0004\bW\u0010X\u0001Y\u0001\u00020\u0004ø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\\"}, d2 = {"Lkotlin/p0;", "", "Lkotlin/l0;", "other", "", "e", "(IB)I", "Lkotlin/z0;", "k", "(IS)I", "j", "(II)I", "Lkotlin/t0;", "g", "(IJ)I", "M", "P", "O", "N", "(IJ)J", "D", "G", "F", "E", "X", "a0", "Z", "Y", "p", "s", "r", "q", "R", "U", "T", "S", "v", "y", "x", "w", "H", "(IB)B", "K", "(IS)S", "J", "I", "B", "(I)I", "m", "Lkotlin/ranges/x;", "Q", "(II)Lkotlin/ranges/x;", "bitCount", "V", "W", "a", "L", "n0", "C", "", "b0", "(I)B", "", "g0", "(I)S", "e0", "", "f0", "(I)J", "i0", "l0", "j0", "k0", "", "d0", "(I)F", "", "c0", "(I)D", "", "h0", "(I)Ljava/lang/String;", "A", "", "", "t", "(ILjava/lang/Object;)Z", "getData$annotations", "()V", "data", "l", "b", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class p0 implements Comparable<p0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f92626b = new a((u) null);

    /* renamed from: c  reason: collision with root package name */
    public static final int f92627c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f92628d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f92629e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f92630f = 32;

    /* renamed from: a  reason: collision with root package name */
    private final int f92631a;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u000b"}, d2 = {"Lkotlin/p0$a;", "", "Lkotlin/p0;", "MAX_VALUE", "I", "MIN_VALUE", "", "SIZE_BITS", "SIZE_BYTES", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ p0(int i10) {
        this.f92631a = i10;
    }

    public static int A(int i10) {
        return i10;
    }

    @InlineOnly
    private static final int B(int i10) {
        return l(i10 + 1);
    }

    @InlineOnly
    private static final int C(int i10) {
        return l(~i10);
    }

    @InlineOnly
    private static final int D(int i10, byte b10) {
        return l(i10 - l(b10 & 255));
    }

    @InlineOnly
    private static final long E(int i10, long j10) {
        return t0.l(t0.l(((long) i10) & 4294967295L) - j10);
    }

    @InlineOnly
    private static final int F(int i10, int i11) {
        return l(i10 - i11);
    }

    @InlineOnly
    private static final int G(int i10, short s10) {
        return l(i10 - l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final byte H(int i10, byte b10) {
        return l0.l((byte) e1.e(i10, l(b10 & 255)));
    }

    @InlineOnly
    private static final long I(int i10, long j10) {
        return e1.i(t0.l(((long) i10) & 4294967295L), j10);
    }

    @InlineOnly
    private static final int J(int i10, int i11) {
        return e1.e(i10, i11);
    }

    @InlineOnly
    private static final short K(int i10, short s10) {
        return z0.l((short) e1.e(i10, l(s10 & z0.f92958d)));
    }

    @InlineOnly
    private static final int L(int i10, int i11) {
        return l(i10 | i11);
    }

    @InlineOnly
    private static final int M(int i10, byte b10) {
        return l(i10 + l(b10 & 255));
    }

    @InlineOnly
    private static final long N(int i10, long j10) {
        return t0.l(t0.l(((long) i10) & 4294967295L) + j10);
    }

    @InlineOnly
    private static final int O(int i10, int i11) {
        return l(i10 + i11);
    }

    @InlineOnly
    private static final int P(int i10, short s10) {
        return l(i10 + l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final x Q(int i10, int i11) {
        return new x(i10, i11, (u) null);
    }

    @InlineOnly
    private static final int R(int i10, byte b10) {
        return e1.e(i10, l(b10 & 255));
    }

    @InlineOnly
    private static final long S(int i10, long j10) {
        return e1.i(t0.l(((long) i10) & 4294967295L), j10);
    }

    @InlineOnly
    private static final int T(int i10, int i11) {
        return e1.e(i10, i11);
    }

    @InlineOnly
    private static final int U(int i10, short s10) {
        return e1.e(i10, l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final int V(int i10, int i11) {
        return l(i10 << i11);
    }

    @InlineOnly
    private static final int W(int i10, int i11) {
        return l(i10 >>> i11);
    }

    @InlineOnly
    private static final int X(int i10, byte b10) {
        return l(i10 * l(b10 & 255));
    }

    @InlineOnly
    private static final long Y(int i10, long j10) {
        return t0.l(t0.l(((long) i10) & 4294967295L) * j10);
    }

    @InlineOnly
    private static final int Z(int i10, int i11) {
        return l(i10 * i11);
    }

    @InlineOnly
    private static final int a(int i10, int i11) {
        return l(i10 & i11);
    }

    @InlineOnly
    private static final int a0(int i10, short s10) {
        return l(i10 * l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final byte b0(int i10) {
        return (byte) i10;
    }

    public static final /* synthetic */ p0 c(int i10) {
        return new p0(i10);
    }

    @InlineOnly
    private static final double c0(int i10) {
        return e1.f(i10);
    }

    @InlineOnly
    private static final float d0(int i10) {
        return (float) e1.f(i10);
    }

    @InlineOnly
    private static final int e(int i10, byte b10) {
        return e1.c(i10, l(b10 & 255));
    }

    @InlineOnly
    private static final int e0(int i10) {
        return i10;
    }

    @InlineOnly
    private static final long f0(int i10) {
        return ((long) i10) & 4294967295L;
    }

    @InlineOnly
    private static final int g(int i10, long j10) {
        return e1.g(t0.l(((long) i10) & 4294967295L), j10);
    }

    @InlineOnly
    private static final short g0(int i10) {
        return (short) i10;
    }

    @InlineOnly
    private int h(int i10) {
        return e1.c(m0(), i10);
    }

    @NotNull
    public static String h0(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final byte i0(int i10) {
        return l0.l((byte) i10);
    }

    @InlineOnly
    private static int j(int i10, int i11) {
        return e1.c(i10, i11);
    }

    @InlineOnly
    private static final int j0(int i10) {
        return i10;
    }

    @InlineOnly
    private static final int k(int i10, short s10) {
        return e1.c(i10, l(s10 & z0.f92958d));
    }

    @InlineOnly
    private static final long k0(int i10) {
        return t0.l(((long) i10) & 4294967295L);
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static int l(int i10) {
        return i10;
    }

    @InlineOnly
    private static final short l0(int i10) {
        return z0.l((short) i10);
    }

    @InlineOnly
    private static final int m(int i10) {
        return l(i10 - 1);
    }

    @InlineOnly
    private static final int n0(int i10, int i11) {
        return l(i10 ^ i11);
    }

    @InlineOnly
    private static final int p(int i10, byte b10) {
        return e1.d(i10, l(b10 & 255));
    }

    @InlineOnly
    private static final long q(int i10, long j10) {
        return e1.h(t0.l(((long) i10) & 4294967295L), j10);
    }

    @InlineOnly
    private static final int r(int i10, int i11) {
        return e1.d(i10, i11);
    }

    @InlineOnly
    private static final int s(int i10, short s10) {
        return e1.d(i10, l(s10 & z0.f92958d));
    }

    public static boolean t(int i10, Object obj) {
        return (obj instanceof p0) && i10 == ((p0) obj).m0();
    }

    public static final boolean u(int i10, int i11) {
        return i10 == i11;
    }

    @InlineOnly
    private static final int v(int i10, byte b10) {
        return e1.d(i10, l(b10 & 255));
    }

    @InlineOnly
    private static final long w(int i10, long j10) {
        return e1.h(t0.l(((long) i10) & 4294967295L), j10);
    }

    @InlineOnly
    private static final int x(int i10, int i11) {
        return e1.d(i10, i11);
    }

    @InlineOnly
    private static final int y(int i10, short s10) {
        return e1.d(i10, l(s10 & z0.f92958d));
    }

    @PublishedApi
    public static /* synthetic */ void z() {
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return e1.c(m0(), ((p0) obj).m0());
    }

    public boolean equals(Object obj) {
        return t(this.f92631a, obj);
    }

    public int hashCode() {
        return A(this.f92631a);
    }

    public final /* synthetic */ int m0() {
        return this.f92631a;
    }

    @NotNull
    public String toString() {
        return h0(this.f92631a);
    }
}
