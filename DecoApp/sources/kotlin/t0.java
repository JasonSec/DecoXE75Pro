package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.u;
import kotlin.ranges.a0;
import org.jetbrains.annotations.NotNull;

@JvmInline
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b@\u0018\u0000 ^2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001:B\u0014\b\u0001\u0012\u0006\u0010\\\u001a\u00020Fø\u0001\u0000¢\u0006\u0004\b]\u00102J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH\nø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\nH\nø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0010J\u001b\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0012J\u001b\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\nH\nø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0014J\u001b\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0016J\u001b\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0012J\u001b\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\nH\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0014J\u001b\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0016J\u001b\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0010J\u001b\u0010 \u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b \u0010\u0012J\u001b\u0010!\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\nH\nø\u0001\u0000¢\u0006\u0004\b!\u0010\u0014J\u001b\u0010\"\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0016J\u001b\u0010#\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\nø\u0001\u0000¢\u0006\u0004\b#\u0010\u0010J\u001b\u0010$\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\nø\u0001\u0000¢\u0006\u0004\b$\u0010\u0012J\u001b\u0010%\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\nH\nø\u0001\u0000¢\u0006\u0004\b%\u0010\u0014J\u001b\u0010&\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b&\u0010\u0016J\u001b\u0010'\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\bø\u0001\u0000¢\u0006\u0004\b'\u0010\u0010J\u001b\u0010(\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007H\bø\u0001\u0000¢\u0006\u0004\b(\u0010\u0012J\u001b\u0010)\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\nH\bø\u0001\u0000¢\u0006\u0004\b)\u0010\u0014J\u001b\u0010*\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b*\u0010\u0016J\u001b\u0010+\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\bø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\bø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001b\u0010/\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\bø\u0001\u0000¢\u0006\u0004\b/\u0010\fJ\u001b\u00100\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\bø\u0001\u0000¢\u0006\u0004\b0\u0010\u0016J\u0016\u00101\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\u00020\u0000H\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b3\u00102J\u001b\u00105\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u0000H\nø\u0001\u0000¢\u0006\u0004\b5\u00106J\u001e\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0004H\fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b8\u0010\u0014J\u001e\u00109\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0004H\fø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010\u0014J\u001b\u0010:\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b:\u0010\u0016J\u001b\u0010;\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b;\u0010\u0016J\u001b\u0010<\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\fø\u0001\u0000¢\u0006\u0004\b<\u0010\u0016J\u0016\u0010=\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u00102J\u0010\u0010?\u001a\u00020>H\b¢\u0006\u0004\b?\u0010@J\u0010\u0010B\u001a\u00020AH\b¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0004H\b¢\u0006\u0004\bD\u0010EJ\u0010\u0010G\u001a\u00020FH\b¢\u0006\u0004\bG\u00102J\u0016\u0010H\u001a\u00020\u0002H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bH\u0010@J\u0016\u0010I\u001a\u00020\u0007H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bI\u0010CJ\u0016\u0010J\u001a\u00020\nH\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bJ\u0010EJ\u0016\u0010K\u001a\u00020\u0000H\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bK\u00102J\u0010\u0010M\u001a\u00020LH\b¢\u0006\u0004\bM\u0010NJ\u0010\u0010P\u001a\u00020OH\b¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bU\u0010EJ\u001a\u0010X\u001a\u00020W2\b\u0010\u0003\u001a\u0004\u0018\u00010VHÖ\u0003¢\u0006\u0004\bX\u0010YR\u001a\u0010\\\u001a\u00020F8\u0000X\u0004¢\u0006\f\n\u0004\b:\u0010/\u0012\u0004\bZ\u0010[\u0001\\\u0001\u00020Fø\u0001\u0000\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006_"}, d2 = {"Lkotlin/t0;", "", "Lkotlin/l0;", "other", "", "e", "(JB)I", "Lkotlin/z0;", "k", "(JS)I", "Lkotlin/p0;", "j", "(JI)I", "h", "(JJ)I", "M", "(JB)J", "P", "(JS)J", "O", "(JI)J", "N", "(JJ)J", "D", "G", "F", "E", "X", "a0", "Z", "Y", "p", "s", "r", "q", "R", "U", "T", "S", "v", "y", "x", "w", "H", "(JB)B", "K", "(JS)S", "J", "I", "B", "(J)J", "m", "Lkotlin/ranges/a0;", "Q", "(JJ)Lkotlin/ranges/a0;", "bitCount", "V", "W", "a", "L", "n0", "C", "", "b0", "(J)B", "", "g0", "(J)S", "e0", "(J)I", "", "f0", "i0", "l0", "j0", "k0", "", "d0", "(J)F", "", "c0", "(J)D", "", "h0", "(J)Ljava/lang/String;", "A", "", "", "t", "(JLjava/lang/Object;)Z", "getData$annotations", "()V", "data", "l", "b", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class t0 implements Comparable<t0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f92842b = new a((u) null);

    /* renamed from: c  reason: collision with root package name */
    public static final long f92843c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final long f92844d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f92845e = 8;

    /* renamed from: f  reason: collision with root package name */
    public static final int f92846f = 64;

    /* renamed from: a  reason: collision with root package name */
    private final long f92847a;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0006XTø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\b\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\f"}, d2 = {"Lkotlin/t0$a;", "", "Lkotlin/t0;", "MAX_VALUE", "J", "MIN_VALUE", "", "SIZE_BITS", "I", "SIZE_BYTES", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ t0(long j10) {
        this.f92847a = j10;
    }

    public static int A(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    @InlineOnly
    private static final long B(long j10) {
        return l(j10 + 1);
    }

    @InlineOnly
    private static final long C(long j10) {
        return l(~j10);
    }

    @InlineOnly
    private static final long D(long j10, byte b10) {
        return l(j10 - l(((long) b10) & 255));
    }

    @InlineOnly
    private static final long E(long j10, long j11) {
        return l(j10 - j11);
    }

    @InlineOnly
    private static final long F(long j10, int i10) {
        return l(j10 - l(((long) i10) & 4294967295L));
    }

    @InlineOnly
    private static final long G(long j10, short s10) {
        return l(j10 - l(((long) s10) & 65535));
    }

    @InlineOnly
    private static final byte H(long j10, byte b10) {
        return l0.l((byte) ((int) e1.i(j10, l(((long) b10) & 255))));
    }

    @InlineOnly
    private static final long I(long j10, long j11) {
        return e1.i(j10, j11);
    }

    @InlineOnly
    private static final int J(long j10, int i10) {
        return p0.l((int) e1.i(j10, l(((long) i10) & 4294967295L)));
    }

    @InlineOnly
    private static final short K(long j10, short s10) {
        return z0.l((short) ((int) e1.i(j10, l(((long) s10) & 65535))));
    }

    @InlineOnly
    private static final long L(long j10, long j11) {
        return l(j10 | j11);
    }

    @InlineOnly
    private static final long M(long j10, byte b10) {
        return l(j10 + l(((long) b10) & 255));
    }

    @InlineOnly
    private static final long N(long j10, long j11) {
        return l(j10 + j11);
    }

    @InlineOnly
    private static final long O(long j10, int i10) {
        return l(j10 + l(((long) i10) & 4294967295L));
    }

    @InlineOnly
    private static final long P(long j10, short s10) {
        return l(j10 + l(((long) s10) & 65535));
    }

    @InlineOnly
    private static final a0 Q(long j10, long j11) {
        return new a0(j10, j11, (u) null);
    }

    @InlineOnly
    private static final long R(long j10, byte b10) {
        return e1.i(j10, l(((long) b10) & 255));
    }

    @InlineOnly
    private static final long S(long j10, long j11) {
        return e1.i(j10, j11);
    }

    @InlineOnly
    private static final long T(long j10, int i10) {
        return e1.i(j10, l(((long) i10) & 4294967295L));
    }

    @InlineOnly
    private static final long U(long j10, short s10) {
        return e1.i(j10, l(((long) s10) & 65535));
    }

    @InlineOnly
    private static final long V(long j10, int i10) {
        return l(j10 << i10);
    }

    @InlineOnly
    private static final long W(long j10, int i10) {
        return l(j10 >>> i10);
    }

    @InlineOnly
    private static final long X(long j10, byte b10) {
        return l(j10 * l(((long) b10) & 255));
    }

    @InlineOnly
    private static final long Y(long j10, long j11) {
        return l(j10 * j11);
    }

    @InlineOnly
    private static final long Z(long j10, int i10) {
        return l(j10 * l(((long) i10) & 4294967295L));
    }

    @InlineOnly
    private static final long a(long j10, long j11) {
        return l(j10 & j11);
    }

    @InlineOnly
    private static final long a0(long j10, short s10) {
        return l(j10 * l(((long) s10) & 65535));
    }

    @InlineOnly
    private static final byte b0(long j10) {
        return (byte) ((int) j10);
    }

    public static final /* synthetic */ t0 c(long j10) {
        return new t0(j10);
    }

    @InlineOnly
    private static final double c0(long j10) {
        return e1.j(j10);
    }

    @InlineOnly
    private static final float d0(long j10) {
        return (float) e1.j(j10);
    }

    @InlineOnly
    private static final int e(long j10, byte b10) {
        return e1.g(j10, l(((long) b10) & 255));
    }

    @InlineOnly
    private static final int e0(long j10) {
        return (int) j10;
    }

    @InlineOnly
    private static final long f0(long j10) {
        return j10;
    }

    @InlineOnly
    private int g(long j10) {
        return e1.g(m0(), j10);
    }

    @InlineOnly
    private static final short g0(long j10) {
        return (short) ((int) j10);
    }

    @InlineOnly
    private static int h(long j10, long j11) {
        return e1.g(j10, j11);
    }

    @NotNull
    public static String h0(long j10) {
        return e1.k(j10);
    }

    @InlineOnly
    private static final byte i0(long j10) {
        return l0.l((byte) ((int) j10));
    }

    @InlineOnly
    private static final int j(long j10, int i10) {
        return e1.g(j10, l(((long) i10) & 4294967295L));
    }

    @InlineOnly
    private static final int j0(long j10) {
        return p0.l((int) j10);
    }

    @InlineOnly
    private static final int k(long j10, short s10) {
        return e1.g(j10, l(((long) s10) & 65535));
    }

    @InlineOnly
    private static final long k0(long j10) {
        return j10;
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static long l(long j10) {
        return j10;
    }

    @InlineOnly
    private static final short l0(long j10) {
        return z0.l((short) ((int) j10));
    }

    @InlineOnly
    private static final long m(long j10) {
        return l(j10 - 1);
    }

    @InlineOnly
    private static final long n0(long j10, long j11) {
        return l(j10 ^ j11);
    }

    @InlineOnly
    private static final long p(long j10, byte b10) {
        return e1.h(j10, l(((long) b10) & 255));
    }

    @InlineOnly
    private static final long q(long j10, long j11) {
        return e1.h(j10, j11);
    }

    @InlineOnly
    private static final long r(long j10, int i10) {
        return e1.h(j10, l(((long) i10) & 4294967295L));
    }

    @InlineOnly
    private static final long s(long j10, short s10) {
        return e1.h(j10, l(((long) s10) & 65535));
    }

    public static boolean t(long j10, Object obj) {
        return (obj instanceof t0) && j10 == ((t0) obj).m0();
    }

    public static final boolean u(long j10, long j11) {
        return j10 == j11;
    }

    @InlineOnly
    private static final long v(long j10, byte b10) {
        return e1.h(j10, l(((long) b10) & 255));
    }

    @InlineOnly
    private static final long w(long j10, long j11) {
        return e1.h(j10, j11);
    }

    @InlineOnly
    private static final long x(long j10, int i10) {
        return e1.h(j10, l(((long) i10) & 4294967295L));
    }

    @InlineOnly
    private static final long y(long j10, short s10) {
        return e1.h(j10, l(((long) s10) & 65535));
    }

    @PublishedApi
    public static /* synthetic */ void z() {
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return e1.g(m0(), ((t0) obj).m0());
    }

    public boolean equals(Object obj) {
        return t(this.f92847a, obj);
    }

    public int hashCode() {
        return A(this.f92847a);
    }

    public final /* synthetic */ long m0() {
        return this.f92847a;
    }

    @NotNull
    public String toString() {
        return h0(this.f92847a);
    }
}
