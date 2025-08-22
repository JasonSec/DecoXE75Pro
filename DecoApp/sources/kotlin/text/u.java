package kotlin.text;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.b;
import kotlin.collections.m0;
import kotlin.internal.InlineOnly;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.ranges.l;
import ob.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0010\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\b\u001a\u001d\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\b\u001a\u001d\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\b\u001a\u001d\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\b\u001a \u0010\r\u001a\u00020\u000b*\u0004\u0018\u00010\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a$\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a$\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a$\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a$\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a\r\u0010\u0016\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u0017\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u0018\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u0019\u001a\u00020\u0000*\u00020\u0000H\b\u001a\f\u0010\u001b\u001a\u00020\u0000*\u00020\u001aH\u0007\u001a \u0010\u001e\u001a\u00020\u0000*\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0003H\u0007\u001a \u0010\u001f\u001a\u00020\u001a*\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0003H\u0007\u001a\f\u0010!\u001a\u00020\u0000*\u00020 H\u0007\u001a*\u0010#\u001a\u00020\u0000*\u00020 2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u000bH\u0007\u001a\f\u0010$\u001a\u00020 *\u00020\u0000H\u0007\u001a*\u0010%\u001a\u00020 *\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u000bH\u0007\u001a\r\u0010&\u001a\u00020\u001a*\u00020\u0000H\b\u001a3\u0010)\u001a\u00020\u001a*\u00020\u00002\u0006\u0010'\u001a\u00020\u001a2\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0003H\b\u001a,\u0010-\u001a\u00020\u0000*\u00020\u00002\u0016\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010+0*\"\u0004\u0018\u00010+H\b¢\u0006\u0004\b-\u0010.\u001a4\u00101\u001a\u00020\u0000*\u00020/2\u0006\u00100\u001a\u00020\u00002\u0016\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010+0*\"\u0004\u0018\u00010+H\b¢\u0006\u0004\b1\u00102\u001a4\u00105\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u0002032\u0016\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010+0*\"\u0004\u0018\u00010+H\b¢\u0006\u0004\b5\u00106\u001a6\u00107\u001a\u00020\u0000*\u00020\u00002\b\u00104\u001a\u0004\u0018\u0001032\u0016\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010+0*\"\u0004\u0018\u00010+H\b¢\u0006\u0004\b7\u00106\u001a<\u00108\u001a\u00020\u0000*\u00020/2\u0006\u00104\u001a\u0002032\u0006\u00100\u001a\u00020\u00002\u0016\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010+0*\"\u0004\u0018\u00010+H\b¢\u0006\u0004\b8\u00109\u001a>\u0010:\u001a\u00020\u0000*\u00020/2\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00100\u001a\u00020\u00002\u0016\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010+0*\"\u0004\u0018\u00010+H\b¢\u0006\u0004\b:\u00109\u001a\"\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00000?*\u00020;2\u0006\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020\u0003\u001a\u0015\u0010A\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\b\u001a\u001d\u0010B\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003H\b\u001a\u001c\u0010D\u001a\u00020\u000b*\u00020\u00002\u0006\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a$\u0010E\u001a\u00020\u000b*\u00020\u00002\u0006\u0010C\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a\u001c\u0010G\u001a\u00020\u000b*\u00020\u00002\u0006\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a)\u0010M\u001a\u00020\u00002\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u00032\u0006\u0010L\u001a\u00020KH\b\u001a\u0019\u0010N\u001a\u00020\u00002\u0006\u0010H\u001a\u00020 2\u0006\u0010L\u001a\u00020KH\b\u001a!\u0010O\u001a\u00020\u00002\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u0003H\b\u001a\u0011\u0010P\u001a\u00020\u00002\u0006\u0010H\u001a\u00020 H\b\u001a\u0011\u0010R\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020\u001aH\b\u001a!\u0010S\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u0003H\b\u001a!\u0010V\u001a\u00020\u00002\u0006\u0010U\u001a\u00020T2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u0003H\b\u001a\u0011\u0010Y\u001a\u00020\u00002\u0006\u0010X\u001a\u00020WH\b\u001a\u0011\u0010\\\u001a\u00020\u00002\u0006\u0010[\u001a\u00020ZH\b\u001a\u0015\u0010^\u001a\u00020\u0003*\u00020\u00002\u0006\u0010]\u001a\u00020\u0003H\b\u001a\u0015\u0010_\u001a\u00020\u0003*\u00020\u00002\u0006\u0010]\u001a\u00020\u0003H\b\u001a\u001d\u0010a\u001a\u00020\u0003*\u00020\u00002\u0006\u0010`\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003H\b\u001a\u001c\u0010b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a\u0015\u0010d\u001a\u00020\u000b*\u00020\u00002\u0006\u0010c\u001a\u00020;H\b\u001a\u0015\u0010e\u001a\u00020\u000b*\u00020\u00002\u0006\u0010[\u001a\u00020WH\b\u001a\u0019\u0010f\u001a\u00020\u000b*\u0004\u0018\u00010;2\b\u0010\n\u001a\u0004\u0018\u00010;H\u0004\u001a \u0010g\u001a\u00020\u000b*\u0004\u0018\u00010;2\b\u0010\n\u001a\u0004\u0018\u00010;2\u0006\u0010\f\u001a\u00020\u000bH\u0007\u001a\r\u0010h\u001a\u00020\u0000*\u00020\u0000H\b\u001a\n\u0010i\u001a\u00020\u000b*\u00020;\u001a\u001d\u0010k\u001a\u00020\u0003*\u00020\u00002\u0006\u0010]\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u0003H\b\u001a4\u0010n\u001a\u00020\u000b*\u00020;2\u0006\u0010l\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020;2\u0006\u0010m\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a4\u0010o\u001a\u00020\u000b*\u00020\u00002\u0006\u0010l\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010m\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b\u001a\u0015\u0010p\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u000203H\b\u001a\u0015\u0010q\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u000203H\b\u001a\u0015\u0010r\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u000203H\b\u001a\u0015\u0010s\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u000203H\b\u001a\u0017\u0010t\u001a\u00020 *\u00020\u00002\b\b\u0002\u0010L\u001a\u00020KH\b\u001a\u0017\u0010v\u001a\u00020<*\u00020\u00002\b\b\u0002\u0010u\u001a\u00020\u0003H\b\u001a\f\u0010w\u001a\u00020\u0000*\u00020\u0000H\u0007\u001a\u0014\u0010x\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u000203H\u0007\u001a\f\u0010y\u001a\u00020\u0000*\u00020\u0000H\u0007\u001a\u0014\u0010z\u001a\u00020\u0000*\u00020\u00002\u0006\u00104\u001a\u000203H\u0007\u001a\u0012\u0010|\u001a\u00020\u0000*\u00020;2\u0006\u0010{\u001a\u00020\u0003\"'\u0010\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00000}j\b\u0012\u0004\u0012\u00020\u0000`~*\u00020/8F¢\u0006\u0007\u001a\u0005\b\u0010\u0001¨\u0006\u0001"}, d2 = {"", "", "ch", "", "fromIndex", "X1", "str", "Y1", "Z1", "a2", "other", "", "ignoreCase", "K1", "oldChar", "newChar", "h2", "oldValue", "newValue", "i2", "l2", "m2", "I2", "K2", "E2", "V1", "", "t1", "startIndex", "endIndex", "u1", "A2", "", "C1", "throwOnInvalidSequence", "D1", "F1", "G1", "z2", "destination", "destinationOffset", "B2", "", "", "args", "N1", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Lkotlin/String$Companion;", "format", "O1", "(Lkotlin/jvm/internal/s0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Ljava/util/Locale;", "locale", "M1", "(Ljava/lang/String;Ljava/util/Locale;[Ljava/lang/Object;)Ljava/lang/String;", "Q1", "P1", "(Lkotlin/jvm/internal/s0;Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "R1", "", "Ljava/util/regex/Pattern;", "regex", "limit", "", "p2", "v2", "w2", "prefix", "s2", "r2", "suffix", "I1", "bytes", "offset", "length", "Ljava/nio/charset/Charset;", "charset", "h1", "i1", "g1", "f1", "chars", "j1", "k1", "", "codePoints", "l1", "Ljava/lang/StringBuffer;", "stringBuffer", "d1", "Ljava/lang/StringBuilder;", "stringBuilder", "e1", "index", "o1", "p1", "beginIndex", "q1", "r1", "charSequence", "y1", "z1", "w1", "x1", "T1", "U1", "codePointOffset", "b2", "thisOffset", "otherOffset", "c2", "d2", "F2", "W1", "J2", "L2", "x2", "flags", "G2", "m1", "n1", "A1", "B1", "n", "g2", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "S1", "(Lkotlin/jvm/internal/s0;)Ljava/util/Comparator;", "CASE_INSENSITIVE_ORDER", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
class u extends t {
    @NotNull
    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { it.lowercase(Locale.getDefault()) }", imports = {"java.util.Locale"}))
    @DeprecatedSinceKotlin(warningSince = "1.5")
    public static final String A1(@NotNull String str) {
        f0.p(str, "<this>");
        if (!(str.length() > 0) || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String substring = str.substring(0, 1);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        f0.n(substring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = substring.toLowerCase();
        f0.o(lowerCase, "this as java.lang.String).toLowerCase()");
        sb2.append(lowerCase);
        String substring2 = str.substring(1);
        f0.o(substring2, "this as java.lang.String).substring(startIndex)");
        sb2.append(substring2);
        return sb2.toString();
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final char[] A2(@NotNull String str, int i10, int i11) {
        f0.p(str, "<this>");
        b.f92281a.a(i10, i11, str.length());
        char[] cArr = new char[(i11 - i10)];
        str.getChars(i10, i11, cArr, 0);
        return cArr;
    }

    @SinceKotlin(version = "1.4")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @NotNull
    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { it.lowercase(locale) }", imports = {}))
    @LowPriorityInOverloadResolution
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String B1(@NotNull String str, @NotNull Locale locale) {
        f0.p(str, "<this>");
        f0.p(locale, a.e.f49632f);
        if (!(str.length() > 0) || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String substring = str.substring(0, 1);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        f0.n(substring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = substring.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        sb2.append(lowerCase);
        String substring2 = str.substring(1);
        f0.o(substring2, "this as java.lang.String).substring(startIndex)");
        sb2.append(substring2);
        return sb2.toString();
    }

    @InlineOnly
    private static final char[] B2(String str, char[] cArr, int i10, int i11, int i12) {
        f0.p(str, "<this>");
        f0.p(cArr, RtspHeaders.Values.DESTINATION);
        str.getChars(i11, i12, cArr, i10);
        return cArr;
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String C1(@NotNull byte[] bArr) {
        f0.p(bArr, "<this>");
        return new String(bArr, d.f92868b);
    }

    public static /* synthetic */ char[] C2(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return A2(str, i10, i11);
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String D1(@NotNull byte[] bArr, int i10, int i11, boolean z10) {
        f0.p(bArr, "<this>");
        b.f92281a.a(i10, i11, bArr.length);
        if (!z10) {
            return new String(bArr, i10, i11 - i10, d.f92868b);
        }
        String charBuffer = d.f92868b.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bArr, i10, i11 - i10)).toString();
        f0.o(charBuffer, "decoder.decode(ByteBuffe…- startIndex)).toString()");
        return charBuffer;
    }

    static /* synthetic */ char[] D2(String str, char[] cArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = str.length();
        }
        f0.p(str, "<this>");
        f0.p(cArr, RtspHeaders.Values.DESTINATION);
        str.getChars(i11, i12, cArr, i10);
        return cArr;
    }

    public static /* synthetic */ String E1(byte[] bArr, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return D1(bArr, i10, i11, z10);
    }

    @Deprecated(message = "Use lowercase() instead.", replaceWith = @ReplaceWith(expression = "lowercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @InlineOnly
    @DeprecatedSinceKotlin(warningSince = "1.5")
    private static final String E2(String str) {
        f0.p(str, "<this>");
        String lowerCase = str.toLowerCase();
        f0.o(lowerCase, "this as java.lang.String).toLowerCase()");
        return lowerCase;
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final byte[] F1(@NotNull String str) {
        f0.p(str, "<this>");
        byte[] bytes = str.getBytes(d.f92868b);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Deprecated(message = "Use lowercase() instead.", replaceWith = @ReplaceWith(expression = "lowercase(locale)", imports = {}))
    @InlineOnly
    @DeprecatedSinceKotlin(warningSince = "1.5")
    private static final String F2(String str, Locale locale) {
        f0.p(str, "<this>");
        f0.p(locale, a.e.f49632f);
        String lowerCase = str.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final byte[] G1(@NotNull String str, int i10, int i11, boolean z10) {
        f0.p(str, "<this>");
        b.f92281a.a(i10, i11, str.length());
        if (!z10) {
            String substring = str.substring(i10, i11);
            f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = d.f92868b;
            f0.n(substring, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = substring.getBytes(charset);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        ByteBuffer encode = d.f92868b.newEncoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).encode(CharBuffer.wrap(str, i10, i11));
        if (encode.hasArray() && encode.arrayOffset() == 0) {
            int remaining = encode.remaining();
            byte[] array = encode.array();
            f0.m(array);
            if (remaining == array.length) {
                byte[] array2 = encode.array();
                f0.o(array2, "{\n        byteBuffer.array()\n    }");
                return array2;
            }
        }
        byte[] bArr = new byte[encode.remaining()];
        encode.get(bArr);
        return bArr;
    }

    @InlineOnly
    private static final Pattern G2(String str, int i10) {
        f0.p(str, "<this>");
        Pattern compile = Pattern.compile(str, i10);
        f0.o(compile, "compile(this, flags)");
        return compile;
    }

    public static /* synthetic */ byte[] H1(String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return G1(str, i10, i11, z10);
    }

    static /* synthetic */ Pattern H2(String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        f0.p(str, "<this>");
        Pattern compile = Pattern.compile(str, i10);
        f0.o(compile, "compile(this, flags)");
        return compile;
    }

    public static final boolean I1(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "<this>");
        f0.p(str2, "suffix");
        if (!z10) {
            return str.endsWith(str2);
        }
        return d2(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    @Deprecated(message = "Use uppercase() instead.", replaceWith = @ReplaceWith(expression = "uppercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @InlineOnly
    @DeprecatedSinceKotlin(warningSince = "1.5")
    private static final String I2(String str) {
        f0.p(str, "<this>");
        String upperCase = str.toUpperCase();
        f0.o(upperCase, "this as java.lang.String).toUpperCase()");
        return upperCase;
    }

    public static /* synthetic */ boolean J1(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return I1(str, str2, z10);
    }

    @Deprecated(message = "Use uppercase() instead.", replaceWith = @ReplaceWith(expression = "uppercase(locale)", imports = {}))
    @InlineOnly
    @DeprecatedSinceKotlin(warningSince = "1.5")
    private static final String J2(String str, Locale locale) {
        f0.p(str, "<this>");
        f0.p(locale, a.e.f49632f);
        String upperCase = str.toUpperCase(locale);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    public static boolean K1(@Nullable String str, @Nullable String str2, boolean z10) {
        return str == null ? str2 == null : !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String K2(String str) {
        f0.p(str, "<this>");
        String upperCase = str.toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }

    public static /* synthetic */ boolean L1(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return K1(str, str2, z10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String L2(String str, Locale locale) {
        f0.p(str, "<this>");
        f0.p(locale, a.e.f49632f);
        String upperCase = str.toUpperCase(locale);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @InlineOnly
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final /* synthetic */ String M1(String str, Locale locale, Object... objArr) {
        f0.p(str, "<this>");
        f0.p(locale, a.e.f49632f);
        f0.p(objArr, "args");
        String format = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        f0.o(format, "format(locale, this, *args)");
        return format;
    }

    @InlineOnly
    private static final String N1(String str, Object... objArr) {
        f0.p(str, "<this>");
        f0.p(objArr, "args");
        String format = String.format(str, Arrays.copyOf(objArr, objArr.length));
        f0.o(format, "format(this, *args)");
        return format;
    }

    @InlineOnly
    private static final String O1(s0 s0Var, String str, Object... objArr) {
        f0.p(s0Var, "<this>");
        f0.p(str, "format");
        f0.p(objArr, "args");
        String format = String.format(str, Arrays.copyOf(objArr, objArr.length));
        f0.o(format, "format(format, *args)");
        return format;
    }

    @Deprecated(message = "Use Kotlin compiler 1.4 to avoid deprecation warning.")
    @InlineOnly
    @DeprecatedSinceKotlin(hiddenSince = "1.4")
    private static final /* synthetic */ String P1(s0 s0Var, Locale locale, String str, Object... objArr) {
        f0.p(s0Var, "<this>");
        f0.p(locale, a.e.f49632f);
        f0.p(str, "format");
        f0.p(objArr, "args");
        String format = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        f0.o(format, "format(locale, format, *args)");
        return format;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "formatNullable")
    private static final String Q1(String str, Locale locale, Object... objArr) {
        f0.p(str, "<this>");
        f0.p(objArr, "args");
        String format = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        f0.o(format, "format(locale, this, *args)");
        return format;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "formatNullable")
    private static final String R1(s0 s0Var, Locale locale, String str, Object... objArr) {
        f0.p(s0Var, "<this>");
        f0.p(str, "format");
        f0.p(objArr, "args");
        String format = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        f0.o(format, "format(locale, format, *args)");
        return format;
    }

    @NotNull
    public static final Comparator<String> S1(@NotNull s0 s0Var) {
        f0.p(s0Var, "<this>");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        f0.o(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    @InlineOnly
    private static final String T1(String str) {
        f0.p(str, "<this>");
        String intern = str.intern();
        f0.o(intern, "this as java.lang.String).intern()");
        return intern;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean U1(@org.jetbrains.annotations.NotNull java.lang.CharSequence r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r4, r0)
            int r0 = r4.length()
            r1 = 1
            if (r0 == 0) goto L_0x0040
            kotlin.ranges.l r0 = kotlin.text.StringsKt__StringsKt.h3(r4)
            boolean r2 = r0 instanceof java.util.Collection
            r3 = 0
            if (r2 == 0) goto L_0x0020
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0020
        L_0x001e:
            r4 = r1
            goto L_0x003c
        L_0x0020:
            java.util.Iterator r0 = r0.iterator()
        L_0x0024:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x001e
            r2 = r0
            kotlin.collections.m0 r2 = (kotlin.collections.m0) r2
            int r2 = r2.b()
            char r2 = r4.charAt(r2)
            boolean r2 = kotlin.text.b.r(r2)
            if (r2 != 0) goto L_0x0024
            r4 = r3
        L_0x003c:
            if (r4 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r1 = r3
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.u.U1(java.lang.CharSequence):boolean");
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String V1(String str) {
        f0.p(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String W1(String str, Locale locale) {
        f0.p(str, "<this>");
        f0.p(locale, a.e.f49632f);
        String lowerCase = str.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    @InlineOnly
    private static final int X1(String str, char c10, int i10) {
        f0.p(str, "<this>");
        return str.indexOf(c10, i10);
    }

    @InlineOnly
    private static final int Y1(String str, String str2, int i10) {
        f0.p(str, "<this>");
        f0.p(str2, "str");
        return str.indexOf(str2, i10);
    }

    @InlineOnly
    private static final int Z1(String str, char c10, int i10) {
        f0.p(str, "<this>");
        return str.lastIndexOf(c10, i10);
    }

    @InlineOnly
    private static final int a2(String str, String str2, int i10) {
        f0.p(str, "<this>");
        f0.p(str2, "str");
        return str.lastIndexOf(str2, i10);
    }

    @InlineOnly
    private static final int b2(String str, int i10, int i11) {
        f0.p(str, "<this>");
        return str.offsetByCodePoints(i10, i11);
    }

    public static final boolean c2(@NotNull CharSequence charSequence, int i10, @NotNull CharSequence charSequence2, int i11, int i12, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "other");
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return StringsKt__StringsKt.a4(charSequence, i10, charSequence2, i11, i12, z10);
        }
        return d2((String) charSequence, i10, (String) charSequence2, i11, i12, z10);
    }

    @InlineOnly
    private static final String d1(StringBuffer stringBuffer) {
        f0.p(stringBuffer, "stringBuffer");
        return new String(stringBuffer);
    }

    public static boolean d2(@NotNull String str, int i10, @NotNull String str2, int i11, int i12, boolean z10) {
        f0.p(str, "<this>");
        f0.p(str2, "other");
        return !z10 ? str.regionMatches(i10, str2, i11, i12) : str.regionMatches(z10, i10, str2, i11, i12);
    }

    @InlineOnly
    private static final String e1(StringBuilder sb2) {
        f0.p(sb2, "stringBuilder");
        return new String(sb2);
    }

    public static /* synthetic */ boolean e2(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        return c2(charSequence, i10, charSequence2, i11, i12, z10);
    }

    @InlineOnly
    private static final String f1(byte[] bArr) {
        f0.p(bArr, "bytes");
        return new String(bArr, d.f92868b);
    }

    public static /* synthetic */ boolean f2(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        return d2(str, i10, str2, i11, i12, z10);
    }

    @InlineOnly
    private static final String g1(byte[] bArr, int i10, int i11) {
        f0.p(bArr, "bytes");
        return new String(bArr, i10, i11, d.f92868b);
    }

    @NotNull
    public static String g2(@NotNull CharSequence charSequence, int i10) {
        f0.p(charSequence, "<this>");
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        } else if (i10 == 0) {
            return "";
        } else {
            if (i10 == 1) {
                return charSequence.toString();
            }
            int length = charSequence.length();
            if (length == 0) {
                return "";
            }
            if (length != 1) {
                StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
                m0 p10 = new l(1, i10).iterator();
                while (p10.hasNext()) {
                    p10.b();
                    sb2.append(charSequence);
                }
                String sb3 = sb2.toString();
                f0.o(sb3, "{\n                    va…tring()\n                }");
                return sb3;
            }
            char charAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cArr[i11] = charAt;
            }
            return new String(cArr);
        }
    }

    @InlineOnly
    private static final String h1(byte[] bArr, int i10, int i11, Charset charset) {
        f0.p(bArr, "bytes");
        f0.p(charset, "charset");
        return new String(bArr, i10, i11, charset);
    }

    @NotNull
    public static final String h2(@NotNull String str, char c10, char c11, boolean z10) {
        String sb2;
        String str2;
        f0.p(str, "<this>");
        if (!z10) {
            sb2 = str.replace(c10, c11);
            str2 = "this as java.lang.String…replace(oldChar, newChar)";
        } else {
            StringBuilder sb3 = new StringBuilder(str.length());
            for (int i10 = 0; i10 < str.length(); i10++) {
                char charAt = str.charAt(i10);
                if (c.J(charAt, c10, z10)) {
                    charAt = c11;
                }
                sb3.append(charAt);
            }
            sb2 = sb3.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        }
        f0.o(sb2, str2);
        return sb2;
    }

    @InlineOnly
    private static final String i1(byte[] bArr, Charset charset) {
        f0.p(bArr, "bytes");
        f0.p(charset, "charset");
        return new String(bArr, charset);
    }

    @NotNull
    public static String i2(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
        f0.p(str, "<this>");
        f0.p(str2, "oldValue");
        f0.p(str3, "newValue");
        int i10 = 0;
        int n32 = StringsKt__StringsKt.n3(str, str2, 0, z10);
        if (n32 < 0) {
            return str;
        }
        int length = str2.length();
        int u10 = u.u(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 >= 0) {
            StringBuilder sb2 = new StringBuilder(length2);
            do {
                sb2.append(str, i10, n32);
                sb2.append(str3);
                i10 = n32 + length;
                if (n32 >= str.length() || (n32 = StringsKt__StringsKt.n3(str, str2, n32 + u10, z10)) <= 0) {
                    sb2.append(str, i10, str.length());
                    String sb3 = sb2.toString();
                    f0.o(sb3, "stringBuilder.append(this, i, length).toString()");
                }
                sb2.append(str, i10, n32);
                sb2.append(str3);
                i10 = n32 + length;
                break;
            } while ((n32 = StringsKt__StringsKt.n3(str, str2, n32 + u10, z10)) <= 0);
            sb2.append(str, i10, str.length());
            String sb32 = sb2.toString();
            f0.o(sb32, "stringBuilder.append(this, i, length).toString()");
            return sb32;
        }
        throw new OutOfMemoryError();
    }

    @InlineOnly
    private static final String j1(char[] cArr) {
        f0.p(cArr, "chars");
        return new String(cArr);
    }

    public static /* synthetic */ String j2(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return h2(str, c10, c11, z10);
    }

    @InlineOnly
    private static final String k1(char[] cArr, int i10, int i11) {
        f0.p(cArr, "chars");
        return new String(cArr, i10, i11);
    }

    public static /* synthetic */ String k2(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return i2(str, str2, str3, z10);
    }

    @InlineOnly
    private static final String l1(int[] iArr, int i10, int i11) {
        f0.p(iArr, "codePoints");
        return new String(iArr, i10, i11);
    }

    @NotNull
    public static final String l2(@NotNull String str, char c10, char c11, boolean z10) {
        f0.p(str, "<this>");
        int q32 = StringsKt__StringsKt.q3(str, c10, 0, z10, 2, (Object) null);
        return q32 < 0 ? str : StringsKt__StringsKt.I4(str, q32, q32 + 1, String.valueOf(c11)).toString();
    }

    @NotNull
    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }", imports = {"java.util.Locale"}))
    @DeprecatedSinceKotlin(warningSince = "1.5")
    public static final String m1(@NotNull String str) {
        f0.p(str, "<this>");
        Locale locale = Locale.getDefault();
        f0.o(locale, "getDefault()");
        return n1(str, locale);
    }

    @NotNull
    public static final String m2(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
        f0.p(str, "<this>");
        f0.p(str2, "oldValue");
        f0.p(str3, "newValue");
        int r32 = StringsKt__StringsKt.r3(str, str2, 0, z10, 2, (Object) null);
        return r32 < 0 ? str : StringsKt__StringsKt.I4(str, r32, str2.length() + r32, str3).toString();
    }

    @SinceKotlin(version = "1.4")
    @DeprecatedSinceKotlin(warningSince = "1.5")
    @NotNull
    @Deprecated(message = "Use replaceFirstChar instead.", replaceWith = @ReplaceWith(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }", imports = {}))
    @LowPriorityInOverloadResolution
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String n1(@NotNull String str, @NotNull Locale locale) {
        f0.p(str, "<this>");
        f0.p(locale, a.e.f49632f);
        if (!(str.length() > 0)) {
            return str;
        }
        char charAt = str.charAt(0);
        if (!Character.isLowerCase(charAt)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char titleCase = Character.toTitleCase(charAt);
        if (titleCase != Character.toUpperCase(charAt)) {
            sb2.append(titleCase);
        } else {
            String substring = str.substring(0, 1);
            f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            f0.n(substring, "null cannot be cast to non-null type java.lang.String");
            String upperCase = substring.toUpperCase(locale);
            f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
            sb2.append(upperCase);
        }
        String substring2 = str.substring(1);
        f0.o(substring2, "this as java.lang.String).substring(startIndex)");
        sb2.append(substring2);
        String sb3 = sb2.toString();
        f0.o(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public static /* synthetic */ String n2(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return l2(str, c10, c11, z10);
    }

    @InlineOnly
    private static final int o1(String str, int i10) {
        f0.p(str, "<this>");
        return str.codePointAt(i10);
    }

    public static /* synthetic */ String o2(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return m2(str, str2, str3, z10);
    }

    @InlineOnly
    private static final int p1(String str, int i10) {
        f0.p(str, "<this>");
        return str.codePointBefore(i10);
    }

    @NotNull
    public static final List<String> p2(@NotNull CharSequence charSequence, @NotNull Pattern pattern, int i10) {
        f0.p(charSequence, "<this>");
        f0.p(pattern, "regex");
        StringsKt__StringsKt.M4(i10);
        if (i10 == 0) {
            i10 = -1;
        }
        String[] split = pattern.split(charSequence, i10);
        f0.o(split, "regex.split(this, if (limit == 0) -1 else limit)");
        return m.t(split);
    }

    @InlineOnly
    private static final int q1(String str, int i10, int i11) {
        f0.p(str, "<this>");
        return str.codePointCount(i10, i11);
    }

    public static /* synthetic */ List q2(CharSequence charSequence, Pattern pattern, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return p2(charSequence, pattern, i10);
    }

    public static int r1(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "<this>");
        f0.p(str2, "other");
        return z10 ? str.compareToIgnoreCase(str2) : str.compareTo(str2);
    }

    public static final boolean r2(@NotNull String str, @NotNull String str2, int i10, boolean z10) {
        f0.p(str, "<this>");
        f0.p(str2, "prefix");
        if (!z10) {
            return str.startsWith(str2, i10);
        }
        return d2(str, i10, str2, 0, str2.length(), z10);
    }

    public static /* synthetic */ int s1(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return r1(str, str2, z10);
    }

    public static boolean s2(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "<this>");
        f0.p(str2, "prefix");
        if (!z10) {
            return str.startsWith(str2);
        }
        return d2(str, 0, str2, 0, str2.length(), z10);
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String t1(@NotNull char[] cArr) {
        f0.p(cArr, "<this>");
        return new String(cArr);
    }

    public static /* synthetic */ boolean t2(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return r2(str, str2, i10, z10);
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String u1(@NotNull char[] cArr, int i10, int i11) {
        f0.p(cArr, "<this>");
        b.f92281a.a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    public static /* synthetic */ boolean u2(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return s2(str, str2, z10);
    }

    public static /* synthetic */ String v1(char[] cArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = cArr.length;
        }
        return u1(cArr, i10, i11);
    }

    @InlineOnly
    private static final String v2(String str, int i10) {
        f0.p(str, "<this>");
        String substring = str.substring(i10);
        f0.o(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    @SinceKotlin(version = "1.5")
    public static final boolean w1(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        return (!(charSequence instanceof String) || charSequence2 == null) ? StringsKt__StringsKt.X2(charSequence, charSequence2) : ((String) charSequence).contentEquals(charSequence2);
    }

    @InlineOnly
    private static final String w2(String str, int i10, int i11) {
        f0.p(str, "<this>");
        String substring = str.substring(i10, i11);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @SinceKotlin(version = "1.5")
    public static final boolean x1(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, boolean z10) {
        return z10 ? StringsKt__StringsKt.W2(charSequence, charSequence2) : w1(charSequence, charSequence2);
    }

    @InlineOnly
    private static final byte[] x2(String str, Charset charset) {
        f0.p(str, "<this>");
        f0.p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @InlineOnly
    private static final boolean y1(String str, CharSequence charSequence) {
        f0.p(str, "<this>");
        f0.p(charSequence, "charSequence");
        return str.contentEquals(charSequence);
    }

    static /* synthetic */ byte[] y2(String str, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = d.f92868b;
        }
        f0.p(str, "<this>");
        f0.p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @InlineOnly
    private static final boolean z1(String str, StringBuffer stringBuffer) {
        f0.p(str, "<this>");
        f0.p(stringBuffer, "stringBuilder");
        return str.contentEquals(stringBuffer);
    }

    @InlineOnly
    private static final char[] z2(String str) {
        f0.p(str, "<this>");
        char[] charArray = str.toCharArray();
        f0.o(charArray, "this as java.lang.String).toCharArray()");
        return charArray;
    }
}
