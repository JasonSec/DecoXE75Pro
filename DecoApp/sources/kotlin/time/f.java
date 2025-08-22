package kotlin.time;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.m0;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import kotlin.ranges.c;
import kotlin.ranges.l;
import kotlin.ranges.o;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Marker;

@Metadata(d1 = {"\u0000<\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\bE\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001e\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\u0003*\u00020\t2\u0006\u0010\f\u001a\u00020\u0003H\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\"\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u001a)\u0010\u001c\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\b\u001a)\u0010\u001d\u001a\u00020\u0000*\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\b\u001a\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002\u001a\u0010\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002\u001a\u001a\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001a\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010$\u001a\"\u0010)\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u001a\u0010+\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010$\u001a\u001a\u0010,\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b,\u0010$\"\u0014\u0010/\u001a\u00020\u00008\u0000XT¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u00102\u001a\u00020\u00068\u0000XT¢\u0006\u0006\n\u0004\b0\u00101\"\u0014\u00104\u001a\u00020\u00068\u0000XT¢\u0006\u0006\n\u0004\b3\u00101\"\u0014\u00106\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b5\u00101\"!\u0010;\u001a\u00020\u0003*\u00020\u00008FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b9\u0010:\u001a\u0004\b7\u00108\"!\u0010;\u001a\u00020\u0003*\u00020\u00068FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b9\u0010=\u001a\u0004\b<\u0010$\"!\u0010;\u001a\u00020\u0003*\u00020\t8FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b9\u0010@\u001a\u0004\b>\u0010?\"!\u0010C\u001a\u00020\u0003*\u00020\u00008FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u0010:\u001a\u0004\bA\u00108\"!\u0010C\u001a\u00020\u0003*\u00020\u00068FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u0010=\u001a\u0004\bD\u0010$\"!\u0010C\u001a\u00020\u0003*\u00020\t8FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u0010@\u001a\u0004\bE\u0010?\"!\u0010H\u001a\u00020\u0003*\u00020\u00008FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bG\u0010:\u001a\u0004\bF\u00108\"!\u0010H\u001a\u00020\u0003*\u00020\u00068FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bG\u0010=\u001a\u0004\bI\u0010$\"!\u0010H\u001a\u00020\u0003*\u00020\t8FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bG\u0010@\u001a\u0004\bJ\u0010?\"!\u0010M\u001a\u00020\u0003*\u00020\u00008FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bL\u0010:\u001a\u0004\bK\u00108\"!\u0010M\u001a\u00020\u0003*\u00020\u00068FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bL\u0010=\u001a\u0004\bN\u0010$\"!\u0010M\u001a\u00020\u0003*\u00020\t8FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bL\u0010@\u001a\u0004\bO\u0010?\"!\u0010R\u001a\u00020\u0003*\u00020\u00008FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bQ\u0010:\u001a\u0004\bP\u00108\"!\u0010R\u001a\u00020\u0003*\u00020\u00068FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bQ\u0010=\u001a\u0004\bS\u0010$\"!\u0010R\u001a\u00020\u0003*\u00020\t8FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bQ\u0010@\u001a\u0004\bT\u0010?\"!\u0010W\u001a\u00020\u0003*\u00020\u00008FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bV\u0010:\u001a\u0004\bU\u00108\"!\u0010W\u001a\u00020\u0003*\u00020\u00068FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bV\u0010=\u001a\u0004\bX\u0010$\"!\u0010W\u001a\u00020\u0003*\u00020\t8FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\bV\u0010@\u001a\u0004\bY\u0010?\"!\u0010\\\u001a\u00020\u0003*\u00020\u00008FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b[\u0010:\u001a\u0004\bZ\u00108\"!\u0010\\\u001a\u00020\u0003*\u00020\u00068FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b[\u0010=\u001a\u0004\b]\u0010$\"!\u0010\\\u001a\u00020\u0003*\u00020\t8FX\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b[\u0010@\u001a\u0004\b^\u0010?\u0002\u0004\n\u0002\b\u0019¨\u0006_"}, d2 = {"", "Lkotlin/time/DurationUnit;", "unit", "Lkotlin/time/d;", "m0", "(ILkotlin/time/DurationUnit;)J", "", "n0", "(JLkotlin/time/DurationUnit;)J", "", "l0", "(DLkotlin/time/DurationUnit;)J", "duration", "k0", "(IJ)J", "j0", "(DJ)J", "", "value", "", "strictIso", "f0", "(Ljava/lang/String;Z)J", "g0", "startIndex", "Lkotlin/Function1;", "", "predicate", "i0", "h0", "nanos", "e0", "millis", "d0", "normalNanos", "l", "(J)J", "normalMillis", "j", "normalValue", "unitDiscriminator", "i", "(JI)J", "m", "k", "a", "I", "NANOS_IN_MILLIS", "b", "J", "MAX_NANOS", "c", "MAX_MILLIS", "d", "MAX_NANOS_IN_MILLIS", "S", "(I)J", "getNanoseconds$annotations", "(I)V", "nanoseconds", "T", "(J)V", "R", "(D)J", "(D)V", "A", "getMicroseconds$annotations", "microseconds", "B", "z", "G", "getMilliseconds$annotations", "milliseconds", "H", "F", "Y", "getSeconds$annotations", "seconds", "Z", "X", "M", "getMinutes$annotations", "minutes", "N", "L", "u", "getHours$annotations", "hours", "v", "t", "o", "getDays$annotations", "days", "p", "n", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final int f92937a = 1000000;

    /* renamed from: b  reason: collision with root package name */
    public static final long f92938b = 4611686018426999999L;

    /* renamed from: c  reason: collision with root package name */
    public static final long f92939c = 4611686018427387903L;

    /* renamed from: d  reason: collision with root package name */
    private static final long f92940d = 4611686018426L;

    public static final long A(int i10) {
        return m0(i10, DurationUnit.MICROSECONDS);
    }

    public static final long B(long j10) {
        return n0(j10, DurationUnit.MICROSECONDS);
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void C(double d10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void D(int i10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void E(long j10) {
    }

    public static final long F(double d10) {
        return l0(d10, DurationUnit.MILLISECONDS);
    }

    public static final long G(int i10) {
        return m0(i10, DurationUnit.MILLISECONDS);
    }

    public static final long H(long j10) {
        return n0(j10, DurationUnit.MILLISECONDS);
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void I(double d10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void J(int i10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void K(long j10) {
    }

    public static final long L(double d10) {
        return l0(d10, DurationUnit.MINUTES);
    }

    public static final long M(int i10) {
        return m0(i10, DurationUnit.MINUTES);
    }

    public static final long N(long j10) {
        return n0(j10, DurationUnit.MINUTES);
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @ExperimentalTime
    public static /* synthetic */ void O(double d10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @ExperimentalTime
    public static /* synthetic */ void P(int i10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @ExperimentalTime
    public static /* synthetic */ void Q(long j10) {
    }

    public static final long R(double d10) {
        return l0(d10, DurationUnit.NANOSECONDS);
    }

    public static final long S(int i10) {
        return m0(i10, DurationUnit.NANOSECONDS);
    }

    public static final long T(long j10) {
        return n0(j10, DurationUnit.NANOSECONDS);
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void U(double d10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void V(int i10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @ExperimentalTime
    public static /* synthetic */ void W(long j10) {
    }

    public static final long X(double d10) {
        return l0(d10, DurationUnit.SECONDS);
    }

    public static final long Y(int i10) {
        return m0(i10, DurationUnit.SECONDS);
    }

    public static final long Z(long j10) {
        return n0(j10, DurationUnit.SECONDS);
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @ExperimentalTime
    public static /* synthetic */ void a0(double d10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @ExperimentalTime
    public static /* synthetic */ void b0(int i10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @ExperimentalTime
    public static /* synthetic */ void c0(long j10) {
    }

    /* access modifiers changed from: private */
    public static final long d0(long j10) {
        return j10 * ((long) f92937a);
    }

    /* access modifiers changed from: private */
    public static final long e0(long j10) {
        return j10 / ((long) f92937a);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x00a6 A[EDGE_INSN: B:160:0x00a6->B:45:0x00a6 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009a A[LOOP:1: B:33:0x006c->B:43:0x009a, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long f0(java.lang.String r27, boolean r28) {
        /*
            r6 = r27
            int r7 = r27.length()
            if (r7 == 0) goto L_0x02cb
            kotlin.time.d$a r8 = kotlin.time.d.f92930b
            long r9 = r8.W()
            java.lang.String r2 = "Infinity"
            r11 = 0
            char r0 = r6.charAt(r11)
            r1 = 43
            r3 = 45
            r12 = 1
            if (r0 != r1) goto L_0x001e
        L_0x001c:
            r13 = r12
            goto L_0x0022
        L_0x001e:
            if (r0 != r3) goto L_0x0021
            goto L_0x001c
        L_0x0021:
            r13 = r11
        L_0x0022:
            if (r13 <= 0) goto L_0x0026
            r14 = r12
            goto L_0x0027
        L_0x0026:
            r14 = r11
        L_0x0027:
            r0 = 2
            r15 = 0
            if (r14 == 0) goto L_0x0034
            boolean r1 = kotlin.text.StringsKt__StringsKt.d5(r6, r3, r11, r0, r15)
            if (r1 == 0) goto L_0x0034
            r16 = r12
            goto L_0x0036
        L_0x0034:
            r16 = r11
        L_0x0036:
            java.lang.String r5 = "No components"
            if (r7 <= r13) goto L_0x02c4
            char r1 = r6.charAt(r13)
            r3 = 80
            java.lang.String r4 = "this as java.lang.String).substring(startIndex)"
            r17 = r5
            java.lang.String r5 = "Unexpected order of duration components"
            r11 = 48
            java.lang.String r15 = "this as java.lang.String…ing(startIndex, endIndex)"
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            if (r1 != r3) goto L_0x0158
            int r13 = r13 + r12
            if (r13 == r7) goto L_0x0152
            r1 = 0
            r2 = 0
        L_0x0053:
            if (r13 >= r7) goto L_0x02b7
            char r3 = r6.charAt(r13)
            r8 = 84
            if (r3 != r8) goto L_0x006b
            if (r1 != 0) goto L_0x0065
            int r13 = r13 + 1
            if (r13 == r7) goto L_0x0065
            r1 = r12
            goto L_0x0053
        L_0x0065:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x006b:
            r3 = r13
        L_0x006c:
            int r8 = r27.length()
            if (r3 >= r8) goto L_0x00a2
            char r8 = r6.charAt(r3)
            kotlin.ranges.c r14 = new kotlin.ranges.c
            r12 = 57
            r14.<init>(r11, r12)
            boolean r14 = r14.t(r8)
            if (r14 != 0) goto L_0x0093
            java.lang.String r14 = "+-."
            r18 = r7
            r7 = 0
            r11 = 0
            r12 = 2
            boolean r8 = kotlin.text.StringsKt__StringsKt.U2(r14, r8, r7, r12, r11)
            if (r8 == 0) goto L_0x0091
            goto L_0x0097
        L_0x0091:
            r7 = 0
            goto L_0x0098
        L_0x0093:
            r18 = r7
            r11 = 0
            r12 = 2
        L_0x0097:
            r7 = 1
        L_0x0098:
            if (r7 == 0) goto L_0x00a6
            int r3 = r3 + 1
            r7 = r18
            r11 = 48
            r12 = 1
            goto L_0x006c
        L_0x00a2:
            r18 = r7
            r11 = 0
            r12 = 2
        L_0x00a6:
            kotlin.jvm.internal.f0.n(r6, r0)
            java.lang.String r3 = r6.substring(r13, r3)
            kotlin.jvm.internal.f0.o(r3, r15)
            int r7 = r3.length()
            if (r7 != 0) goto L_0x00b8
            r7 = 1
            goto L_0x00b9
        L_0x00b8:
            r7 = 0
        L_0x00b9:
            if (r7 != 0) goto L_0x014c
            int r7 = r3.length()
            int r13 = r13 + r7
            if (r13 < 0) goto L_0x0135
            int r7 = kotlin.text.StringsKt__StringsKt.i3(r27)
            if (r13 > r7) goto L_0x0135
            char r7 = r6.charAt(r13)
            int r13 = r13 + 1
            kotlin.time.DurationUnit r7 = kotlin.time.i.f(r7, r1)
            if (r2 == 0) goto L_0x00e1
            int r2 = r2.compareTo(r7)
            if (r2 <= 0) goto L_0x00db
            goto L_0x00e1
        L_0x00db:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        L_0x00e1:
            r20 = 46
            r21 = 0
            r22 = 0
            r23 = 6
            r24 = 0
            r19 = r3
            int r2 = kotlin.text.StringsKt__StringsKt.q3(r19, r20, r21, r22, r23, r24)
            kotlin.time.DurationUnit r8 = kotlin.time.DurationUnit.SECONDS
            if (r7 != r8) goto L_0x0121
            if (r2 <= 0) goto L_0x0121
            kotlin.jvm.internal.f0.n(r3, r0)
            r8 = 0
            java.lang.String r14 = r3.substring(r8, r2)
            kotlin.jvm.internal.f0.o(r14, r15)
            long r11 = g0(r14)
            long r11 = n0(r11, r7)
            long r9 = kotlin.time.d.j0(r9, r11)
            kotlin.jvm.internal.f0.n(r3, r0)
            java.lang.String r2 = r3.substring(r2)
            kotlin.jvm.internal.f0.o(r2, r4)
            double r2 = java.lang.Double.parseDouble(r2)
            long r2 = l0(r2, r7)
            goto L_0x0129
        L_0x0121:
            long r2 = g0(r3)
            long r2 = n0(r2, r7)
        L_0x0129:
            long r9 = kotlin.time.d.j0(r9, r2)
            r2 = r7
            r7 = r18
            r11 = 48
            r12 = 1
            goto L_0x0053
        L_0x0135:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Missing unit for value "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x014c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0152:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0158:
            r18 = r7
            if (r28 != 0) goto L_0x02be
            r3 = 0
            int r7 = r18 - r13
            r1 = 8
            int r7 = java.lang.Math.max(r7, r1)
            r11 = 1
            r1 = r0
            r12 = 57
            r0 = r27
            r25 = r1
            r1 = r13
            r26 = r4
            r4 = r7
            r7 = r5
            r12 = r17
            r5 = r11
            boolean r0 = kotlin.text.u.d2(r0, r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0181
            long r9 = r8.q()
            goto L_0x02b7
        L_0x0181:
            r0 = r14 ^ 1
            if (r14 == 0) goto L_0x01a4
            char r1 = r6.charAt(r13)
            r2 = 40
            if (r1 != r2) goto L_0x01a4
            char r1 = kotlin.text.StringsKt___StringsKt.t7(r27)
            r2 = 41
            if (r1 != r2) goto L_0x01a4
            int r13 = r13 + 1
            int r0 = r18 + -1
            if (r13 == r0) goto L_0x019e
            r1 = r0
            r0 = 1
            goto L_0x01a6
        L_0x019e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        L_0x01a4:
            r1 = r18
        L_0x01a6:
            r2 = 0
            r3 = 0
        L_0x01a8:
            if (r13 >= r1) goto L_0x02b7
            if (r2 == 0) goto L_0x01c4
            if (r0 == 0) goto L_0x01c4
        L_0x01ae:
            int r2 = r27.length()
            if (r13 >= r2) goto L_0x01c4
            char r2 = r6.charAt(r13)
            r4 = 32
            if (r2 != r4) goto L_0x01be
            r2 = 1
            goto L_0x01bf
        L_0x01be:
            r2 = 0
        L_0x01bf:
            if (r2 == 0) goto L_0x01c4
            int r13 = r13 + 1
            goto L_0x01ae
        L_0x01c4:
            r2 = r13
        L_0x01c5:
            int r4 = r27.length()
            if (r2 >= r4) goto L_0x01eb
            char r4 = r6.charAt(r2)
            kotlin.ranges.c r5 = new kotlin.ranges.c
            r8 = 57
            r11 = 48
            r5.<init>(r11, r8)
            boolean r5 = r5.t(r4)
            if (r5 != 0) goto L_0x01e5
            r5 = 46
            if (r4 != r5) goto L_0x01e3
            goto L_0x01e5
        L_0x01e3:
            r4 = 0
            goto L_0x01e6
        L_0x01e5:
            r4 = 1
        L_0x01e6:
            if (r4 == 0) goto L_0x01ef
            int r2 = r2 + 1
            goto L_0x01c5
        L_0x01eb:
            r8 = 57
            r11 = 48
        L_0x01ef:
            r4 = r25
            kotlin.jvm.internal.f0.n(r6, r4)
            java.lang.String r2 = r6.substring(r13, r2)
            kotlin.jvm.internal.f0.o(r2, r15)
            int r5 = r2.length()
            if (r5 != 0) goto L_0x0203
            r5 = 1
            goto L_0x0204
        L_0x0203:
            r5 = 0
        L_0x0204:
            if (r5 != 0) goto L_0x02b1
            int r5 = r2.length()
            int r13 = r13 + r5
            r5 = r13
        L_0x020c:
            int r12 = r27.length()
            if (r5 >= r12) goto L_0x022c
            char r12 = r6.charAt(r5)
            kotlin.ranges.c r14 = new kotlin.ranges.c
            r8 = 97
            r11 = 122(0x7a, float:1.71E-43)
            r14.<init>(r8, r11)
            boolean r8 = r14.t(r12)
            if (r8 == 0) goto L_0x022c
            int r5 = r5 + 1
            r8 = 57
            r11 = 48
            goto L_0x020c
        L_0x022c:
            kotlin.jvm.internal.f0.n(r6, r4)
            java.lang.String r5 = r6.substring(r13, r5)
            kotlin.jvm.internal.f0.o(r5, r15)
            int r8 = r5.length()
            int r13 = r13 + r8
            kotlin.time.DurationUnit r5 = kotlin.time.i.g(r5)
            if (r3 == 0) goto L_0x024e
            int r3 = r3.compareTo(r5)
            if (r3 <= 0) goto L_0x0248
            goto L_0x024e
        L_0x0248:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
        L_0x024e:
            r20 = 46
            r21 = 0
            r22 = 0
            r23 = 6
            r24 = 0
            r19 = r2
            int r3 = kotlin.text.StringsKt__StringsKt.q3(r19, r20, r21, r22, r23, r24)
            if (r3 <= 0) goto L_0x029c
            kotlin.jvm.internal.f0.n(r2, r4)
            r8 = 0
            java.lang.String r11 = r2.substring(r8, r3)
            kotlin.jvm.internal.f0.o(r11, r15)
            long r11 = java.lang.Long.parseLong(r11)
            long r11 = n0(r11, r5)
            long r9 = kotlin.time.d.j0(r9, r11)
            kotlin.jvm.internal.f0.n(r2, r4)
            java.lang.String r2 = r2.substring(r3)
            r3 = r26
            kotlin.jvm.internal.f0.o(r2, r3)
            double r11 = java.lang.Double.parseDouble(r2)
            long r11 = l0(r11, r5)
            long r9 = kotlin.time.d.j0(r9, r11)
            if (r13 < r1) goto L_0x0294
            r26 = r3
            goto L_0x02ab
        L_0x0294:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Fractional component must be last"
            r0.<init>(r1)
            throw r0
        L_0x029c:
            r3 = r26
            r8 = 0
            long r11 = java.lang.Long.parseLong(r2)
            long r11 = n0(r11, r5)
            long r9 = kotlin.time.d.j0(r9, r11)
        L_0x02ab:
            r25 = r4
            r3 = r5
            r2 = 1
            goto L_0x01a8
        L_0x02b1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x02b7:
            if (r16 == 0) goto L_0x02bd
            long r9 = kotlin.time.d.z0(r9)
        L_0x02bd:
            return r9
        L_0x02be:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x02c4:
            r12 = r5
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r12)
            throw r0
        L_0x02cb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The string is empty"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.f.f0(java.lang.String, boolean):long");
    }

    private static final long g0(String str) {
        boolean z10;
        int length = str.length();
        int i10 = (length <= 0 || !StringsKt__StringsKt.U2("+-", str.charAt(0), false, 2, (Object) null)) ? 0 : 1;
        if (length - i10 > 16) {
            l lVar = new l(i10, StringsKt__StringsKt.i3(str));
            if (!(lVar instanceof Collection) || !((Collection) lVar).isEmpty()) {
                Iterator it2 = lVar.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!new c('0', '9').t(str.charAt(((m0) it2).b()))) {
                        z10 = false;
                        break;
                    }
                }
            }
            z10 = true;
            if (z10) {
                return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
        }
        if (u.u2(str, Marker.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
            str = StringsKt___StringsKt.A6(str, 1);
        }
        return Long.parseLong(str);
    }

    private static final int h0(String str, int i10, gm.l<? super Character, Boolean> lVar) {
        while (i10 < str.length() && lVar.invoke(Character.valueOf(str.charAt(i10))).booleanValue()) {
            i10++;
        }
        return i10;
    }

    /* access modifiers changed from: private */
    public static final long i(long j10, int i10) {
        return d.m((j10 << 1) + ((long) i10));
    }

    private static final String i0(String str, int i10, gm.l<? super Character, Boolean> lVar) {
        int i11 = i10;
        while (i11 < str.length() && lVar.invoke(Character.valueOf(str.charAt(i11))).booleanValue()) {
            i11++;
        }
        f0.n(str, "null cannot be cast to non-null type java.lang.String");
        String substring = str.substring(i10, i11);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* access modifiers changed from: private */
    public static final long j(long j10) {
        return d.m((j10 << 1) + 1);
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalTime.class})
    private static final long j0(double d10, long j10) {
        return d.k0(j10, d10);
    }

    /* access modifiers changed from: private */
    public static final long k(long j10) {
        return new o(-4611686018426L, f92940d).t(j10) ? l(d0(j10)) : j(u.K(j10, -4611686018427387903L, f92939c));
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalTime.class})
    private static final long k0(int i10, long j10) {
        return d.l0(j10, i10);
    }

    /* access modifiers changed from: private */
    public static final long l(long j10) {
        return d.m(j10 << 1);
    }

    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final long l0(double d10, @NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        double a10 = h.a(d10, durationUnit, DurationUnit.NANOSECONDS);
        if (!Double.isNaN(a10)) {
            long M0 = d.M0(a10);
            return new o(-4611686018426999999L, f92938b).t(M0) ? l(M0) : k(d.M0(h.a(d10, durationUnit, DurationUnit.MILLISECONDS)));
        }
        throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
    }

    /* access modifiers changed from: private */
    public static final long m(long j10) {
        return new o(-4611686018426999999L, f92938b).t(j10) ? l(j10) : j(e0(j10));
    }

    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final long m0(int i10, @NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        return durationUnit.compareTo(DurationUnit.SECONDS) <= 0 ? l(h.c((long) i10, durationUnit, DurationUnit.NANOSECONDS)) : n0((long) i10, durationUnit);
    }

    public static final long n(double d10) {
        return l0(d10, DurationUnit.DAYS);
    }

    @SinceKotlin(version = "1.6")
    @WasExperimental(markerClass = {ExperimentalTime.class})
    public static final long n0(long j10, @NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        long c10 = h.c(f92938b, durationUnit2, durationUnit);
        return new o(-c10, c10).t(j10) ? l(h.c(j10, durationUnit, durationUnit2)) : j(u.K(h.b(j10, durationUnit, DurationUnit.MILLISECONDS), -4611686018427387903L, f92939c));
    }

    public static final long o(int i10) {
        return m0(i10, DurationUnit.DAYS);
    }

    public static final long p(long j10) {
        return n0(j10, DurationUnit.DAYS);
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @ExperimentalTime
    public static /* synthetic */ void q(double d10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @ExperimentalTime
    public static /* synthetic */ void r(int i10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @ExperimentalTime
    public static /* synthetic */ void s(long j10) {
    }

    public static final long t(double d10) {
        return l0(d10, DurationUnit.HOURS);
    }

    public static final long u(int i10) {
        return m0(i10, DurationUnit.HOURS);
    }

    public static final long v(long j10) {
        return n0(j10, DurationUnit.HOURS);
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @ExperimentalTime
    public static /* synthetic */ void w(double d10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @ExperimentalTime
    public static /* synthetic */ void x(int i10) {
    }

    @SinceKotlin(version = "1.3")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @ExperimentalTime
    public static /* synthetic */ void y(long j10) {
    }

    public static final long z(double d10) {
        return l0(d10, DurationUnit.MICROSECONDS);
    }
}
