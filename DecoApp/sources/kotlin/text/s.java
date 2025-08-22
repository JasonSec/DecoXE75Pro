package kotlin.text;

import gm.l;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0010\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\u0015\u0010\u0006\u001a\u00020\u0003*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\u0015\u0010\u0007\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\u0015\u0010\t\u001a\u00020\u0003*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\r\u0010\u000b\u001a\u00020\n*\u00020\u0003H\b\u001a\u0016\u0010\f\u001a\u00020\n*\u0004\u0018\u00010\u0003H\b¢\u0006\u0004\b\f\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0000*\u00020\u0003H\b\u001a\u0015\u0010\u000f\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\r\u0010\u0010\u001a\u00020\u0005*\u00020\u0003H\b\u001a\u0015\u0010\u0011\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\r\u0010\u0012\u001a\u00020\u0001*\u00020\u0003H\b\u001a\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\r\u0010\u0014\u001a\u00020\b*\u00020\u0003H\b\u001a\u0015\u0010\u0015\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\r\u0010\u0017\u001a\u00020\u0016*\u00020\u0003H\b\u001a\r\u0010\u0019\u001a\u00020\u0018*\u00020\u0003H\b\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0016*\u00020\u0003H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0018*\u00020\u0003H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\r\u0010\u001f\u001a\u00020\u001e*\u00020\u0003H\b\u001a\u0015\u0010 \u001a\u00020\u001e*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\u000e\u0010!\u001a\u0004\u0018\u00010\u001e*\u00020\u0003H\u0007\u001a\u0016\u0010\"\u001a\u0004\u0018\u00010\u001e*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u001a\r\u0010$\u001a\u00020#*\u00020\u0003H\b\u001a\u0015\u0010'\u001a\u00020#*\u00020\u00032\u0006\u0010&\u001a\u00020%H\b\u001a\u000e\u0010(\u001a\u0004\u0018\u00010#*\u00020\u0003H\u0007\u001a\u0016\u0010)\u001a\u0004\u0018\u00010#*\u00020\u00032\u0006\u0010&\u001a\u00020%H\u0007\u001a4\u0010.\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010*2\u0006\u0010+\u001a\u00020\u00032\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000,H\b¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"", "", "radix", "", "Q0", "", "T0", "R0", "", "S0", "", "C0", "D0", "(Ljava/lang/String;)Z", "E0", "F0", "O0", "P0", "K0", "L0", "M0", "N0", "", "I0", "", "G0", "J0", "(Ljava/lang/String;)Ljava/lang/Float;", "H0", "(Ljava/lang/String;)Ljava/lang/Double;", "Ljava/math/BigInteger;", "y0", "z0", "A0", "B0", "Ljava/math/BigDecimal;", "u0", "Ljava/math/MathContext;", "mathContext", "v0", "w0", "x0", "T", "str", "Lkotlin/Function1;", "parse", "t0", "(Ljava/lang/String;Lgm/l;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
class s extends r {
    @SinceKotlin(version = "1.2")
    @Nullable
    public static final BigInteger A0(@NotNull String str) {
        f0.p(str, "<this>");
        return B0(str, 10);
    }

    @SinceKotlin(version = "1.2")
    @Nullable
    public static final BigInteger B0(@NotNull String str, int i10) {
        f0.p(str, "<this>");
        int unused = b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        if (length != 1) {
            if (str.charAt(0) == '-') {
                i11 = 1;
            }
            while (i11 < length) {
                if (b.b(str.charAt(i11), i10) < 0) {
                    return null;
                }
                i11++;
            }
        } else if (b.b(str.charAt(0), i10) < 0) {
            return null;
        }
        return new BigInteger(str, b.a(i10));
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "toBooleanNullable")
    private static final boolean D0(String str) {
        return Boolean.parseBoolean(str);
    }

    @InlineOnly
    private static final byte E0(String str) {
        f0.p(str, "<this>");
        return Byte.parseByte(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte F0(String str, int i10) {
        f0.p(str, "<this>");
        return Byte.parseByte(str, b.a(i10));
    }

    @InlineOnly
    private static final double G0(String str) {
        f0.p(str, "<this>");
        return Double.parseDouble(str);
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Double H0(@NotNull String str) {
        f0.p(str, "<this>");
        try {
            if (l.f92891b.matches(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @InlineOnly
    private static final float I0(String str) {
        f0.p(str, "<this>");
        return Float.parseFloat(str);
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Float J0(@NotNull String str) {
        f0.p(str, "<this>");
        try {
            if (l.f92891b.matches(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @InlineOnly
    private static final int K0(String str) {
        f0.p(str, "<this>");
        return Integer.parseInt(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int L0(String str, int i10) {
        f0.p(str, "<this>");
        return Integer.parseInt(str, b.a(i10));
    }

    @InlineOnly
    private static final long M0(String str) {
        f0.p(str, "<this>");
        return Long.parseLong(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long N0(String str, int i10) {
        f0.p(str, "<this>");
        return Long.parseLong(str, b.a(i10));
    }

    @InlineOnly
    private static final short O0(String str) {
        f0.p(str, "<this>");
        return Short.parseShort(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short P0(String str, int i10) {
        f0.p(str, "<this>");
        return Short.parseShort(str, b.a(i10));
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String Q0(byte b10, int i10) {
        String num = Integer.toString(b10, b.a(b.a(i10)));
        f0.o(num, "toString(this, checkRadix(radix))");
        return num;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String R0(int i10, int i11) {
        String num = Integer.toString(i10, b.a(i11));
        f0.o(num, "toString(this, checkRadix(radix))");
        return num;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String S0(long j10, int i10) {
        String l10 = Long.toString(j10, b.a(i10));
        f0.o(l10, "toString(this, checkRadix(radix))");
        return l10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String T0(short s10, int i10) {
        String num = Integer.toString(s10, b.a(b.a(i10)));
        f0.o(num, "toString(this, checkRadix(radix))");
        return num;
    }

    private static final <T> T t0(String str, l<? super String, ? extends T> lVar) {
        try {
            if (l.f92891b.matches(str)) {
                return lVar.invoke(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigDecimal u0(String str) {
        f0.p(str, "<this>");
        return new BigDecimal(str);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigDecimal v0(String str, MathContext mathContext) {
        f0.p(str, "<this>");
        f0.p(mathContext, "mathContext");
        return new BigDecimal(str, mathContext);
    }

    @SinceKotlin(version = "1.2")
    @Nullable
    public static final BigDecimal w0(@NotNull String str) {
        f0.p(str, "<this>");
        try {
            if (l.f92891b.matches(str)) {
                return new BigDecimal(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @SinceKotlin(version = "1.2")
    @Nullable
    public static final BigDecimal x0(@NotNull String str, @NotNull MathContext mathContext) {
        f0.p(str, "<this>");
        f0.p(mathContext, "mathContext");
        try {
            if (l.f92891b.matches(str)) {
                return new BigDecimal(str, mathContext);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigInteger y0(String str) {
        f0.p(str, "<this>");
        return new BigInteger(str);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigInteger z0(String str, int i10) {
        f0.p(str, "<this>");
        return new BigInteger(str, b.a(i10));
    }
}
