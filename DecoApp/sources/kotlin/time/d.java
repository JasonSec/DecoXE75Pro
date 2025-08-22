package kotlin.time;

import androidx.exifinterface.media.ExifInterface;
import com.airbnb.lottie.utils.j;
import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.p;
import gm.q;
import gm.r;
import gm.s;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.ranges.o;
import org.apache.commons.codec.language.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xbill.DNS.TTL;

@JvmInline
@SinceKotlin(version = "1.6")
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bA\b@\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001VB\u0015\b\u0000\u0012\u0006\u0010X\u001a\u00020\u000bø\u0001\u0001¢\u0006\u0005\b\u0001\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0016\u0010\u0006\u001a\u00020\u0000H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0002ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u001e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0015H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0014J\u001e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0015H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0017J\u001b\u0010\u001a\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0000H\u0002ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\r\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\r\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\r\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u001b\u0010 \u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0000H\u0002ø\u0001\u0001¢\u0006\u0004\b \u0010!J\u0001\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2u\u0010+\u001aq\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(*\u0012\u0004\u0012\u00028\u00000#H\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b,\u0010-J\u0001\u0010/\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2`\u0010+\u001a\\\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(*\u0012\u0004\u0012\u00028\u00000.H\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b/\u00100Js\u00102\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2K\u0010+\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(*\u0012\u0004\u0012\u00028\u000001H\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b2\u00103J^\u00105\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"26\u0010+\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(*\u0012\u0004\u0012\u00028\u000004H\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\u00152\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u000b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00112\u0006\u00108\u001a\u000207¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000bH\u0007¢\u0006\u0004\b?\u0010\u0007J\u000f\u0010@\u001a\u00020\u000bH\u0007¢\u0006\u0004\b@\u0010\u0007J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ?\u0010K\u001a\u00020J*\u00060Dj\u0002`E2\u0006\u0010F\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u00112\u0006\u00108\u001a\u00020A2\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\u00020A2\u0006\u00108\u001a\u0002072\b\b\u0002\u0010M\u001a\u00020\u0011¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020A¢\u0006\u0004\bP\u0010CJ\u0010\u0010Q\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\bQ\u0010RJ\u001a\u0010T\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010SHÖ\u0003¢\u0006\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020\u000b8BX\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u0007R\u0015\u0010\\\u001a\u00020\u00118Â\u0002X\u0004¢\u0006\u0006\u001a\u0004\b[\u0010RR\u0014\u0010_\u001a\u0002078BX\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0017\u0010a\u001a\u00020\u00008Fø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b`\u0010\u0007R\u001a\u0010e\u001a\u00020\u00118@X\u0004¢\u0006\f\u0012\u0004\bc\u0010d\u001a\u0004\bb\u0010RR\u001a\u0010g\u001a\u00020\u00118@X\u0004¢\u0006\f\u0012\u0004\bf\u0010d\u001a\u0004\b\"\u0010RR\u001a\u0010j\u001a\u00020\u00118@X\u0004¢\u0006\f\u0012\u0004\bi\u0010d\u001a\u0004\bh\u0010RR\u001a\u0010m\u001a\u00020\u00118@X\u0004¢\u0006\f\u0012\u0004\bl\u0010d\u001a\u0004\bk\u0010RR\u001a\u0010q\u001a\u00020\u00158FX\u0004¢\u0006\f\u0012\u0004\bp\u0010d\u001a\u0004\bn\u0010oR\u001a\u0010t\u001a\u00020\u00158FX\u0004¢\u0006\f\u0012\u0004\bs\u0010d\u001a\u0004\br\u0010oR\u001a\u0010w\u001a\u00020\u00158FX\u0004¢\u0006\f\u0012\u0004\bv\u0010d\u001a\u0004\bu\u0010oR\u001a\u0010z\u001a\u00020\u00158FX\u0004¢\u0006\f\u0012\u0004\by\u0010d\u001a\u0004\bx\u0010oR\u001a\u0010}\u001a\u00020\u00158FX\u0004¢\u0006\f\u0012\u0004\b|\u0010d\u001a\u0004\b{\u0010oR\u001b\u0010\u0001\u001a\u00020\u00158FX\u0004¢\u0006\f\u0012\u0004\b\u0010d\u001a\u0004\b~\u0010oR\u001d\u0010\u0001\u001a\u00020\u00158FX\u0004¢\u0006\u000e\u0012\u0005\b\u0001\u0010d\u001a\u0005\b\u0001\u0010oR\u0013\u0010\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0007R\u0013\u0010\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0007R\u0013\u0010\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0007R\u0013\u0010\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0007R\u0013\u0010\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0007R\u0013\u0010\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0007R\u0013\u0010\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0007\u0001X\u0001\u00020\u000bø\u0001\u0001\u0002\u000f\n\u0002\b!\n\u0002\b\u0019\n\u0005\b20\u0001¨\u0006\u0001"}, d2 = {"Lkotlin/time/d;", "", "", "e0", "(J)Z", "d0", "z0", "(J)J", "other", "j0", "(JJ)J", "", "thisMillis", "otherNanos", "g", "(JJJ)J", "i0", "", "scale", "l0", "(JI)J", "", "k0", "(JD)J", "r", "q", "p", "(JJ)D", "g0", "h0", "f0", "c0", "l", "(JJ)I", "T", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "days", "hours", "minutes", "seconds", "nanoseconds", "action", "p0", "(JLgm/s;)Ljava/lang/Object;", "Lkotlin/Function4;", "o0", "(JLgm/r;)Ljava/lang/Object;", "Lkotlin/Function3;", "n0", "(JLgm/q;)Ljava/lang/Object;", "Lkotlin/Function2;", "m0", "(JLgm/p;)Ljava/lang/Object;", "Lkotlin/time/DurationUnit;", "unit", "q0", "(JLkotlin/time/DurationUnit;)D", "t0", "(JLkotlin/time/DurationUnit;)J", "r0", "(JLkotlin/time/DurationUnit;)I", "v0", "u0", "", "w0", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "Lkotlin/d1;", "h", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "decimals", "x0", "(JLkotlin/time/DurationUnit;I)Ljava/lang/String;", "s0", "b0", "(J)I", "", "s", "(JLjava/lang/Object;)Z", "a", "J", "rawValue", "a0", "value", "Z", "unitDiscriminator", "Y", "(J)Lkotlin/time/DurationUnit;", "storageUnit", "u", "absoluteValue", "w", "getHoursComponent$annotations", "()V", "hoursComponent", "getMinutesComponent$annotations", "minutesComponent", "X", "getSecondsComponent$annotations", "secondsComponent", "V", "getNanosecondsComponent$annotations", "nanosecondsComponent", "y", "(J)D", "getInDays$annotations", "inDays", "A", "getInHours$annotations", "inHours", "G", "getInMinutes$annotations", "inMinutes", "K", "getInSeconds$annotations", "inSeconds", "E", "getInMilliseconds$annotations", "inMilliseconds", "C", "getInMicroseconds$annotations", "inMicroseconds", "I", "getInNanoseconds$annotations", "inNanoseconds", "L", "inWholeDays", "M", "inWholeHours", "P", "inWholeMinutes", "R", "inWholeSeconds", "O", "inWholeMilliseconds", "N", "inWholeMicroseconds", "Q", "inWholeNanoseconds", "m", "b", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
@WasExperimental(markerClass = {ExperimentalTime.class})
public final class d implements Comparable<d> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f92930b = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final long f92931c = m(0);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final long f92932d = f.j(f.f92939c);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final long f92933e = f.j(-4611686018427387903L);

    /* renamed from: a  reason: collision with root package name */
    private final long f92934a;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b6\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bW\u0010XJ \u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001d\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001d\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u001d\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u000bJ\u001d\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u001d\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\u001d\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u001d\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u000eJ\u001d\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010\u0010J\u001d\u0010 \u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010\u000bJ\u001d\u0010!\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\u000eJ\u001d\u0010\"\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\"\u0010\u0010J\u001b\u0010$\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020#ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020#ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010%J\u001d\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020#ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020#ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010(R%\u0010-\u001a\u00020\t*\u00020\b8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u000bR%\u0010-\u001a\u00020\t*\u00020\f8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b+\u0010/\u001a\u0004\b.\u0010\u000eR%\u0010-\u001a\u00020\t*\u00020\u00028Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b+\u00101\u001a\u0004\b0\u0010\u0010R%\u00104\u001a\u00020\t*\u00020\b8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b3\u0010,\u001a\u0004\b2\u0010\u000bR%\u00104\u001a\u00020\t*\u00020\f8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b3\u0010/\u001a\u0004\b5\u0010\u000eR%\u00104\u001a\u00020\t*\u00020\u00028Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b3\u00101\u001a\u0004\b6\u0010\u0010R%\u00109\u001a\u00020\t*\u00020\b8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b8\u0010,\u001a\u0004\b7\u0010\u000bR%\u00109\u001a\u00020\t*\u00020\f8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b8\u0010/\u001a\u0004\b:\u0010\u000eR%\u00109\u001a\u00020\t*\u00020\u00028Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b8\u00101\u001a\u0004\b;\u0010\u0010R%\u0010>\u001a\u00020\t*\u00020\b8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b=\u0010,\u001a\u0004\b<\u0010\u000bR%\u0010>\u001a\u00020\t*\u00020\f8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b=\u0010/\u001a\u0004\b?\u0010\u000eR%\u0010>\u001a\u00020\t*\u00020\u00028Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\b=\u00101\u001a\u0004\b@\u0010\u0010R%\u0010C\u001a\u00020\t*\u00020\b8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u0010,\u001a\u0004\bA\u0010\u000bR%\u0010C\u001a\u00020\t*\u00020\f8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u0010/\u001a\u0004\bD\u0010\u000eR%\u0010C\u001a\u00020\t*\u00020\u00028Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u00101\u001a\u0004\bE\u0010\u0010R%\u0010H\u001a\u00020\t*\u00020\b8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bG\u0010,\u001a\u0004\bF\u0010\u000bR%\u0010H\u001a\u00020\t*\u00020\f8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bG\u0010/\u001a\u0004\bI\u0010\u000eR%\u0010H\u001a\u00020\t*\u00020\u00028Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bG\u00101\u001a\u0004\bJ\u0010\u0010R%\u0010M\u001a\u00020\t*\u00020\b8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bL\u0010,\u001a\u0004\bK\u0010\u000bR%\u0010M\u001a\u00020\t*\u00020\f8Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bL\u0010/\u001a\u0004\bN\u0010\u000eR%\u0010M\u001a\u00020\t*\u00020\u00028Æ\u0002X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\u0012\u0004\bL\u00101\u001a\u0004\bO\u0010\u0010R\u001d\u0010P\u001a\u00020\t8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001d\u0010T\u001a\u00020\t8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bT\u0010Q\u001a\u0004\bU\u0010SR \u0010V\u001a\u00020\t8\u0000X\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bV\u0010Q\u001a\u0004\bQ\u0010S\u0002\b\n\u0002\b!\n\u0002\b\u0019¨\u0006Y"}, d2 = {"Lkotlin/time/d$a;", "", "", "value", "Lkotlin/time/DurationUnit;", "sourceUnit", "targetUnit", "a", "", "Lkotlin/time/d;", "k0", "(I)J", "", "l0", "(J)J", "j0", "(D)J", "b0", "c0", "a0", "e0", "f0", "d0", "r0", "s0", "q0", "h0", "i0", "g0", "Y", "Z", "X", "c", "d", "b", "", "m0", "(Ljava/lang/String;)J", "n0", "p0", "(Ljava/lang/String;)Lkotlin/time/d;", "o0", "L", "getNanoseconds-UwyO8pc$annotations", "(I)V", "nanoseconds", "M", "(J)V", "K", "(D)V", "s", "getMicroseconds-UwyO8pc$annotations", "microseconds", "t", "r", "y", "getMilliseconds-UwyO8pc$annotations", "milliseconds", "z", "x", "R", "getSeconds-UwyO8pc$annotations", "seconds", "S", "Q", "E", "getMinutes-UwyO8pc$annotations", "minutes", "F", "D", "l", "getHours-UwyO8pc$annotations", "hours", "m", "k", "f", "getDays-UwyO8pc$annotations", "days", "g", "e", "ZERO", "J", "W", "()J", "INFINITE", "q", "NEG_INFINITE", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @InlineOnly
        public static /* synthetic */ void A(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void B(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void C(long j10) {
        }

        private final long D(double d10) {
            return f.l0(d10, DurationUnit.MINUTES);
        }

        private final long E(int i10) {
            return f.m0(i10, DurationUnit.MINUTES);
        }

        private final long F(long j10) {
            return f.n0(j10, DurationUnit.MINUTES);
        }

        @InlineOnly
        public static /* synthetic */ void G(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void H(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void I(long j10) {
        }

        private final long K(double d10) {
            return f.l0(d10, DurationUnit.NANOSECONDS);
        }

        private final long L(int i10) {
            return f.m0(i10, DurationUnit.NANOSECONDS);
        }

        private final long M(long j10) {
            return f.n0(j10, DurationUnit.NANOSECONDS);
        }

        @InlineOnly
        public static /* synthetic */ void N(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void O(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void P(long j10) {
        }

        private final long Q(double d10) {
            return f.l0(d10, DurationUnit.SECONDS);
        }

        private final long R(int i10) {
            return f.m0(i10, DurationUnit.SECONDS);
        }

        private final long S(long j10) {
            return f.n0(j10, DurationUnit.SECONDS);
        }

        @InlineOnly
        public static /* synthetic */ void T(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void U(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void V(long j10) {
        }

        private final long e(double d10) {
            return f.l0(d10, DurationUnit.DAYS);
        }

        private final long f(int i10) {
            return f.m0(i10, DurationUnit.DAYS);
        }

        private final long g(long j10) {
            return f.n0(j10, DurationUnit.DAYS);
        }

        @InlineOnly
        public static /* synthetic */ void h(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void i(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void j(long j10) {
        }

        private final long k(double d10) {
            return f.l0(d10, DurationUnit.HOURS);
        }

        private final long l(int i10) {
            return f.m0(i10, DurationUnit.HOURS);
        }

        private final long m(long j10) {
            return f.n0(j10, DurationUnit.HOURS);
        }

        @InlineOnly
        public static /* synthetic */ void n(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void o(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void p(long j10) {
        }

        private final long r(double d10) {
            return f.l0(d10, DurationUnit.MICROSECONDS);
        }

        private final long s(int i10) {
            return f.m0(i10, DurationUnit.MICROSECONDS);
        }

        private final long t(long j10) {
            return f.n0(j10, DurationUnit.MICROSECONDS);
        }

        @InlineOnly
        public static /* synthetic */ void u(double d10) {
        }

        @InlineOnly
        public static /* synthetic */ void v(int i10) {
        }

        @InlineOnly
        public static /* synthetic */ void w(long j10) {
        }

        private final long x(double d10) {
            return f.l0(d10, DurationUnit.MILLISECONDS);
        }

        private final long y(int i10) {
            return f.m0(i10, DurationUnit.MILLISECONDS);
        }

        private final long z(long j10) {
            return f.n0(j10, DurationUnit.MILLISECONDS);
        }

        public final long J() {
            return d.f92933e;
        }

        public final long W() {
            return d.f92931c;
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @ExperimentalTime
        public final long X(double d10) {
            return f.l0(d10, DurationUnit.HOURS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @ExperimentalTime
        public final long Y(int i10) {
            return f.m0(i10, DurationUnit.HOURS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @ExperimentalTime
        public final long Z(long j10) {
            return f.n0(j10, DurationUnit.HOURS);
        }

        @ExperimentalTime
        public final double a(double d10, @NotNull DurationUnit durationUnit, @NotNull DurationUnit durationUnit2) {
            f0.p(durationUnit, "sourceUnit");
            f0.p(durationUnit2, "targetUnit");
            return h.a(d10, durationUnit, durationUnit2);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @ExperimentalTime
        public final long a0(double d10) {
            return f.l0(d10, DurationUnit.MICROSECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @ExperimentalTime
        public final long b(double d10) {
            return f.l0(d10, DurationUnit.DAYS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @ExperimentalTime
        public final long b0(int i10) {
            return f.m0(i10, DurationUnit.MICROSECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @ExperimentalTime
        public final long c(int i10) {
            return f.m0(i10, DurationUnit.DAYS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @ExperimentalTime
        public final long c0(long j10) {
            return f.n0(j10, DurationUnit.MICROSECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @ExperimentalTime
        public final long d(long j10) {
            return f.n0(j10, DurationUnit.DAYS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @ExperimentalTime
        public final long d0(double d10) {
            return f.l0(d10, DurationUnit.MILLISECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @ExperimentalTime
        public final long e0(int i10) {
            return f.m0(i10, DurationUnit.MILLISECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @ExperimentalTime
        public final long f0(long j10) {
            return f.n0(j10, DurationUnit.MILLISECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @ExperimentalTime
        public final long g0(double d10) {
            return f.l0(d10, DurationUnit.MINUTES);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @ExperimentalTime
        public final long h0(int i10) {
            return f.m0(i10, DurationUnit.MINUTES);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @ExperimentalTime
        public final long i0(long j10) {
            return f.n0(j10, DurationUnit.MINUTES);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @ExperimentalTime
        public final long j0(double d10) {
            return f.l0(d10, DurationUnit.NANOSECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @ExperimentalTime
        public final long k0(int i10) {
            return f.m0(i10, DurationUnit.NANOSECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @ExperimentalTime
        public final long l0(long j10) {
            return f.n0(j10, DurationUnit.NANOSECONDS);
        }

        public final long m0(@NotNull String str) {
            f0.p(str, "value");
            try {
                return f.f0(str, false);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid duration string format: '" + str + "'.", e10);
            }
        }

        public final long n0(@NotNull String str) {
            f0.p(str, "value");
            try {
                return f.f0(str, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + str + "'.", e10);
            }
        }

        @Nullable
        public final d o0(@NotNull String str) {
            f0.p(str, "value");
            try {
                return d.j(f.f0(str, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @Nullable
        public final d p0(@NotNull String str) {
            f0.p(str, "value");
            try {
                return d.j(f.f0(str, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final long q() {
            return d.f92932d;
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @ExperimentalTime
        public final long q0(double d10) {
            return f.l0(d10, DurationUnit.SECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @ExperimentalTime
        public final long r0(int i10) {
            return f.m0(i10, DurationUnit.SECONDS);
        }

        @SinceKotlin(version = "1.5")
        @DeprecatedSinceKotlin(warningSince = "1.6")
        @Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @ExperimentalTime
        public final long s0(long j10) {
            return f.n0(j10, DurationUnit.SECONDS);
        }
    }

    private /* synthetic */ d(long j10) {
        this.f92934a = j10;
    }

    public static final double A(long j10) {
        return q0(j10, DurationUnit.HOURS);
    }

    @Deprecated(message = "Use inWholeMicroseconds property instead or convert toDouble(MICROSECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MICROSECONDS)", imports = {}))
    @ExperimentalTime
    public static /* synthetic */ void B() {
    }

    public static final double C(long j10) {
        return q0(j10, DurationUnit.MICROSECONDS);
    }

    @Deprecated(message = "Use inWholeMilliseconds property instead or convert toDouble(MILLISECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MILLISECONDS)", imports = {}))
    @ExperimentalTime
    public static /* synthetic */ void D() {
    }

    public static final double E(long j10) {
        return q0(j10, DurationUnit.MILLISECONDS);
    }

    @Deprecated(message = "Use inWholeMinutes property instead or convert toDouble(MINUTES) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MINUTES)", imports = {}))
    @ExperimentalTime
    public static /* synthetic */ void F() {
    }

    public static final double G(long j10) {
        return q0(j10, DurationUnit.MINUTES);
    }

    @Deprecated(message = "Use inWholeNanoseconds property instead or convert toDouble(NANOSECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.NANOSECONDS)", imports = {}))
    @ExperimentalTime
    public static /* synthetic */ void H() {
    }

    public static final double I(long j10) {
        return q0(j10, DurationUnit.NANOSECONDS);
    }

    @Deprecated(message = "Use inWholeSeconds property instead or convert toDouble(SECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.SECONDS)", imports = {}))
    @ExperimentalTime
    public static /* synthetic */ void J() {
    }

    public static final double K(long j10) {
        return q0(j10, DurationUnit.SECONDS);
    }

    public static final long L(long j10) {
        return t0(j10, DurationUnit.DAYS);
    }

    public static final long M(long j10) {
        return t0(j10, DurationUnit.HOURS);
    }

    public static final long N(long j10) {
        return t0(j10, DurationUnit.MICROSECONDS);
    }

    public static final long O(long j10) {
        return (!d0(j10) || !c0(j10)) ? t0(j10, DurationUnit.MILLISECONDS) : a0(j10);
    }

    public static final long P(long j10) {
        return t0(j10, DurationUnit.MINUTES);
    }

    public static final long Q(long j10) {
        long a02 = a0(j10);
        if (e0(j10)) {
            return a02;
        }
        if (a02 > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (a02 < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return f.d0(a02);
    }

    public static final long R(long j10) {
        return t0(j10, DurationUnit.SECONDS);
    }

    @PublishedApi
    public static /* synthetic */ void S() {
    }

    public static final int T(long j10) {
        if (f0(j10)) {
            return 0;
        }
        return (int) (P(j10) % ((long) 60));
    }

    @PublishedApi
    public static /* synthetic */ void U() {
    }

    public static final int V(long j10) {
        if (f0(j10)) {
            return 0;
        }
        boolean d02 = d0(j10);
        long a02 = a0(j10);
        return (int) (d02 ? f.d0(a02 % ((long) 1000)) : a02 % ((long) j.f17219a));
    }

    @PublishedApi
    public static /* synthetic */ void W() {
    }

    public static final int X(long j10) {
        if (f0(j10)) {
            return 0;
        }
        return (int) (R(j10) % ((long) 60));
    }

    private static final DurationUnit Y(long j10) {
        return e0(j10) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    private static final int Z(long j10) {
        return ((int) j10) & 1;
    }

    private static final long a0(long j10) {
        return j10 >> 1;
    }

    public static int b0(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static final boolean c0(long j10) {
        return !f0(j10);
    }

    private static final boolean d0(long j10) {
        return (((int) j10) & 1) == 1;
    }

    private static final boolean e0(long j10) {
        return (((int) j10) & 1) == 0;
    }

    public static final boolean f0(long j10) {
        return j10 == f92932d || j10 == f92933e;
    }

    private static final long g(long j10, long j11, long j12) {
        long g10 = f.e0(j12);
        long j13 = j11 + g10;
        if (!new o(-4611686018426L, 4611686018426L).t(j13)) {
            return f.j(u.K(j13, -4611686018427387903L, f.f92939c));
        }
        return f.l(f.d0(j13) + (j12 - f.d0(g10)));
    }

    public static final boolean g0(long j10) {
        return j10 < 0;
    }

    private static final void h(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String T3 = StringsKt__StringsKt.T3(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = T3.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (T3.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                i15 = ((i15 + 2) / 3) * 3;
            }
            sb2.append(T3, 0, i15);
            f0.o(sb2, "this.append(value, startIndex, endIndex)");
        }
        sb2.append(str);
    }

    public static final boolean h0(long j10) {
        return j10 > 0;
    }

    public static final long i0(long j10, long j11) {
        return j0(j10, z0(j11));
    }

    public static final /* synthetic */ d j(long j10) {
        return new d(j10);
    }

    public static final long j0(long j10, long j11) {
        if (f0(j10)) {
            if (c0(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        } else if (f0(j11)) {
            return j11;
        } else {
            if ((((int) j10) & 1) == (((int) j11) & 1)) {
                long a02 = a0(j10) + a0(j11);
                return e0(j10) ? f.m(a02) : f.k(a02);
            } else if (d0(j10)) {
                return g(j10, a0(j10), a0(j11));
            } else {
                return g(j10, a0(j11), a0(j10));
            }
        }
    }

    public static final long k0(long j10, double d10) {
        int K0 = d.K0(d10);
        if (((double) K0) == d10) {
            return l0(j10, K0);
        }
        DurationUnit Y = Y(j10);
        return f.l0(q0(j10, Y) * d10, Y);
    }

    public static int l(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return f0.u(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return g0(j10) ? -i10 : i10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008c, code lost:
        if ((kotlin.math.d.V(r1) * kotlin.math.d.U(r18)) > 0) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ac, code lost:
        if ((kotlin.math.d.V(r1) * kotlin.math.d.U(r18)) > 0) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return f92933e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        return f92932d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long l0(long r16, int r18) {
        /*
            r0 = r18
            boolean r1 = f0(r16)
            if (r1 == 0) goto L_0x001c
            if (r0 == 0) goto L_0x0014
            if (r0 <= 0) goto L_0x000f
            r0 = r16
            goto L_0x0013
        L_0x000f:
            long r0 = z0(r16)
        L_0x0013:
            return r0
        L_0x0014:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Multiplying infinite duration by zero yields an undefined result."
            r0.<init>(r1)
            throw r0
        L_0x001c:
            if (r0 != 0) goto L_0x0021
            long r0 = f92931c
            return r0
        L_0x0021:
            long r1 = a0(r16)
            long r3 = (long) r0
            long r5 = r1 * r3
            boolean r7 = e0(r16)
            r8 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            r10 = -4611686018427387903(0xc000000000000001, double:-2.0000000000000004)
            if (r7 == 0) goto L_0x008f
            kotlin.ranges.o r7 = new kotlin.ranges.o
            r12 = -2147483647(0xffffffff80000001, double:NaN)
            r14 = 2147483647(0x7fffffff, double:1.060997895E-314)
            r7.<init>(r12, r14)
            boolean r7 = r7.t(r1)
            if (r7 == 0) goto L_0x004e
            long r0 = kotlin.time.f.l(r5)
            goto L_0x00b3
        L_0x004e:
            long r12 = r5 / r3
            int r7 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x0059
            long r0 = kotlin.time.f.m(r5)
            goto L_0x00b3
        L_0x0059:
            long r5 = kotlin.time.f.e0(r1)
            long r12 = kotlin.time.f.d0(r5)
            long r12 = r1 - r12
            long r14 = r5 * r3
            long r12 = r12 * r3
            long r12 = kotlin.time.f.e0(r12)
            long r12 = r12 + r14
            long r3 = r14 / r3
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x0083
            long r3 = r12 ^ r14
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L_0x0083
            kotlin.ranges.o r0 = new kotlin.ranges.o
            r0.<init>(r10, r8)
            long r0 = kotlin.ranges.u.L(r12, r0)
            goto L_0x009e
        L_0x0083:
            int r1 = kotlin.math.d.V(r1)
            int r0 = kotlin.math.d.U(r18)
            int r1 = r1 * r0
            if (r1 <= 0) goto L_0x00b1
            goto L_0x00ae
        L_0x008f:
            long r3 = r5 / r3
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x00a3
            kotlin.ranges.o r0 = new kotlin.ranges.o
            r0.<init>(r10, r8)
            long r0 = kotlin.ranges.u.L(r5, r0)
        L_0x009e:
            long r0 = kotlin.time.f.j(r0)
            goto L_0x00b3
        L_0x00a3:
            int r1 = kotlin.math.d.V(r1)
            int r0 = kotlin.math.d.U(r18)
            int r1 = r1 * r0
            if (r1 <= 0) goto L_0x00b1
        L_0x00ae:
            long r0 = f92932d
            goto L_0x00b3
        L_0x00b1:
            long r0 = f92933e
        L_0x00b3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.d.l0(long, int):long");
    }

    public static long m(long j10) {
        if (e.d()) {
            if (e0(j10)) {
                if (!new o(-4611686018426999999L, f.f92938b).t(a0(j10))) {
                    throw new AssertionError(a0(j10) + " ns is out of nanoseconds range");
                }
            } else if (!new o(-4611686018427387903L, f.f92939c).t(a0(j10))) {
                throw new AssertionError(a0(j10) + " ms is out of milliseconds range");
            } else if (new o(-4611686018426L, 4611686018426L).t(a0(j10))) {
                throw new AssertionError(a0(j10) + " ms is denormalized");
            }
        }
        return j10;
    }

    public static final <T> T m0(long j10, @NotNull p<? super Long, ? super Integer, ? extends T> pVar) {
        f0.p(pVar, h.f54092e);
        return pVar.invoke(Long.valueOf(R(j10)), Integer.valueOf(V(j10)));
    }

    public static final <T> T n0(long j10, @NotNull q<? super Long, ? super Integer, ? super Integer, ? extends T> qVar) {
        f0.p(qVar, h.f54092e);
        return qVar.invoke(Long.valueOf(P(j10)), Integer.valueOf(X(j10)), Integer.valueOf(V(j10)));
    }

    public static final <T> T o0(long j10, @NotNull r<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> rVar) {
        f0.p(rVar, h.f54092e);
        return rVar.invoke(Long.valueOf(M(j10)), Integer.valueOf(T(j10)), Integer.valueOf(X(j10)), Integer.valueOf(V(j10)));
    }

    public static final double p(long j10, long j11) {
        DurationUnit durationUnit = (DurationUnit) c.O(Y(j10), Y(j11));
        return q0(j10, durationUnit) / q0(j11, durationUnit);
    }

    public static final <T> T p0(long j10, @NotNull s<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> sVar) {
        f0.p(sVar, h.f54092e);
        return sVar.invoke(Long.valueOf(L(j10)), Integer.valueOf(w(j10)), Integer.valueOf(T(j10)), Integer.valueOf(X(j10)), Integer.valueOf(V(j10)));
    }

    public static final long q(long j10, double d10) {
        int K0 = d.K0(d10);
        if ((((double) K0) == d10) && K0 != 0) {
            return r(j10, K0);
        }
        DurationUnit Y = Y(j10);
        return f.l0(q0(j10, Y) / d10, Y);
    }

    public static final double q0(long j10, @NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        if (j10 == f92932d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f92933e) {
            return Double.NEGATIVE_INFINITY;
        }
        return h.a((double) a0(j10), Y(j10), durationUnit);
    }

    public static final long r(long j10, int i10) {
        if (i10 == 0) {
            if (h0(j10)) {
                return f92932d;
            }
            if (g0(j10)) {
                return f92933e;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        } else if (e0(j10)) {
            return f.l(a0(j10) / ((long) i10));
        } else {
            if (f0(j10)) {
                return l0(j10, d.U(i10));
            }
            long j11 = (long) i10;
            long a02 = a0(j10) / j11;
            if (!new o(-4611686018426L, 4611686018426L).t(a02)) {
                return f.j(a02);
            }
            return f.l(f.d0(a02) + (f.d0(a0(j10) - (a02 * j11)) / j11));
        }
    }

    public static final int r0(long j10, @NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        return (int) u.K(t0(j10, durationUnit), -2147483648L, TTL.MAX_VALUE);
    }

    public static boolean s(long j10, Object obj) {
        return (obj instanceof d) && j10 == ((d) obj).A0();
    }

    @NotNull
    public static final String s0(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (g0(j10)) {
            sb2.append(l.f94698d);
        }
        sb2.append("PT");
        long u10 = u(j10);
        long M = M(u10);
        int T = T(u10);
        int X = X(u10);
        int V = V(u10);
        if (f0(j10)) {
            M = 9999999999999L;
        }
        boolean z10 = true;
        boolean z11 = M != 0;
        boolean z12 = (X == 0 && V == 0) ? false : true;
        if (T == 0 && (!z12 || !z11)) {
            z10 = false;
        }
        if (z11) {
            sb2.append(M);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(T);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            h(j10, sb2, X, V, 9, ExifInterface.LATITUDE_SOUTH, true);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public static final boolean t(long j10, long j11) {
        return j10 == j11;
    }

    public static final long t0(long j10, @NotNull DurationUnit durationUnit) {
        f0.p(durationUnit, "unit");
        if (j10 == f92932d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f92933e) {
            return Long.MIN_VALUE;
        }
        return h.b(a0(j10), Y(j10), durationUnit);
    }

    public static final long u(long j10) {
        return g0(j10) ? z0(j10) : j10;
    }

    @Deprecated(message = "Use inWholeMilliseconds property instead.", replaceWith = @ReplaceWith(expression = "this.inWholeMilliseconds", imports = {}))
    @ExperimentalTime
    public static final long u0(long j10) {
        return O(j10);
    }

    @PublishedApi
    public static /* synthetic */ void v() {
    }

    @Deprecated(message = "Use inWholeNanoseconds property instead.", replaceWith = @ReplaceWith(expression = "this.inWholeNanoseconds", imports = {}))
    @ExperimentalTime
    public static final long v0(long j10) {
        return Q(j10);
    }

    public static final int w(long j10) {
        if (f0(j10)) {
            return 0;
        }
        return (int) (M(j10) % ((long) 24));
    }

    @NotNull
    public static String w0(long j10) {
        boolean z10;
        String str;
        int i10;
        int i11;
        int i12;
        StringBuilder sb2;
        long j11;
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f92932d) {
            return "Infinity";
        }
        if (j10 == f92933e) {
            return "-Infinity";
        }
        boolean g02 = g0(j10);
        StringBuilder sb3 = new StringBuilder();
        if (g02) {
            sb3.append(l.f94698d);
        }
        long u10 = u(j10);
        long L = L(u10);
        int w10 = w(u10);
        int T = T(u10);
        int X = X(u10);
        int V = V(u10);
        int i13 = 0;
        boolean z11 = L != 0;
        boolean z12 = w10 != 0;
        boolean z13 = T != 0;
        boolean z14 = (X == 0 && V == 0) ? false : true;
        if (z11) {
            sb3.append(L);
            sb3.append('d');
            i13 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i14 = i13 + 1;
            if (i13 > 0) {
                sb3.append(' ');
            }
            sb3.append(w10);
            sb3.append('h');
            i13 = i14;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i15 = i13 + 1;
            if (i13 > 0) {
                sb3.append(' ');
            }
            sb3.append(T);
            sb3.append('m');
            i13 = i15;
        }
        if (z14) {
            int i16 = i13 + 1;
            if (i13 > 0) {
                sb3.append(' ');
            }
            if (X != 0 || z11 || z12 || z13) {
                i10 = 9;
                j11 = j10;
                sb2 = sb3;
                i12 = X;
                i11 = V;
                str = "s";
                z10 = false;
            } else {
                if (V >= 1000000) {
                    i12 = V / f.f92937a;
                    i11 = V % f.f92937a;
                    i10 = 6;
                    str = "ms";
                } else if (V >= 1000) {
                    i12 = V / 1000;
                    i11 = V % 1000;
                    i10 = 3;
                    str = "us";
                } else {
                    sb3.append(V);
                    sb3.append("ns");
                    i13 = i16;
                }
                z10 = false;
                j11 = j10;
                sb2 = sb3;
            }
            h(j11, sb2, i12, i11, i10, str, z10);
            i13 = i16;
        }
        if (g02 && i13 > 1) {
            sb3.insert(1, '(').append(')');
        }
        String sb4 = sb3.toString();
        f0.o(sb4, "StringBuilder().apply(builderAction).toString()");
        return sb4;
    }

    @Deprecated(message = "Use inWholeDays property instead or convert toDouble(DAYS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.DAYS)", imports = {}))
    @ExperimentalTime
    public static /* synthetic */ void x() {
    }

    @NotNull
    public static final String x0(long j10, @NotNull DurationUnit durationUnit, int i10) {
        f0.p(durationUnit, "unit");
        if (i10 >= 0) {
            double q02 = q0(j10, durationUnit);
            if (Double.isInfinite(q02)) {
                return String.valueOf(q02);
            }
            return e.b(q02, u.B(i10, 12)) + i.h(durationUnit);
        }
        throw new IllegalArgumentException(("decimals must be not negative, but was " + i10).toString());
    }

    public static final double y(long j10) {
        return q0(j10, DurationUnit.DAYS);
    }

    public static /* synthetic */ String y0(long j10, DurationUnit durationUnit, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return x0(j10, durationUnit, i10);
    }

    @Deprecated(message = "Use inWholeHours property instead or convert toDouble(HOURS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.HOURS)", imports = {}))
    @ExperimentalTime
    public static /* synthetic */ void z() {
    }

    public static final long z0(long j10) {
        return f.i(-a0(j10), ((int) j10) & 1);
    }

    public final /* synthetic */ long A0() {
        return this.f92934a;
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return k(((d) obj).A0());
    }

    public boolean equals(Object obj) {
        return s(this.f92934a, obj);
    }

    public int hashCode() {
        return b0(this.f92934a);
    }

    public int k(long j10) {
        return l(this.f92934a, j10);
    }

    @NotNull
    public String toString() {
        return w0(this.f92934a);
    }
}
