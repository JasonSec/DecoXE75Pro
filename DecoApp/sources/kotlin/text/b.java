package kotlin.text;

import java.util.Locale;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;
import kotlin.ranges.l;
import ob.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0007\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\b\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\t\u001a\u00020\u0001*\u00020\u0000H\b\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u0000\u001a\r\u0010\u000b\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\f\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\r\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u000e\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\b\u001a\u0014\u0010\u0013\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007\u001a\r\u0010\u0014\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u0015\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u0016\u001a\u00020\u000f*\u00020\u0000H\b\u001a\u0014\u0010\u0017\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007\u001a\r\u0010\u0018\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u0019\u001a\u00020\u0000*\u00020\u0000H\b\u001a\r\u0010\u001a\u001a\u00020\u0000*\u00020\u0000H\b\u001a\u0014\u0010\u001b\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007\u001a\r\u0010\u001c\u001a\u00020\u0001*\u00020\u0000H\b\u001a\r\u0010\u001d\u001a\u00020\u0001*\u00020\u0000H\b\u001a\u0018\u0010!\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001fH\u0000\u001a\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0001\"\u0015\u0010&\u001a\u00020#*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0015\u0010*\u001a\u00020'*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"", "", "e", "l", "m", "f", "i", "h", "j", "k", "r", "q", "o", "z", "C", "", "A", "Ljava/util/Locale;", "locale", "B", "x", "u", "s", "t", "p", "y", "w", "v", "g", "n", "char", "", "radix", "b", "a", "Lkotlin/text/CharCategory;", "c", "(C)Lkotlin/text/CharCategory;", "category", "Lkotlin/text/CharDirectionality;", "d", "(C)Lkotlin/text/CharDirectionality;", "directionality", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/CharsKt")
class b {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String A(char c10) {
        String valueOf = String.valueOf(c10);
        f0.n(valueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = valueOf.toUpperCase(Locale.ROOT);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String B(char c10, @NotNull Locale locale) {
        f0.p(locale, a.e.f49632f);
        String valueOf = String.valueOf(c10);
        f0.n(valueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = valueOf.toUpperCase(locale);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final char C(char c10) {
        return Character.toUpperCase(c10);
    }

    @PublishedApi
    public static int a(int i10) {
        if (new l(2, 36).t(i10)) {
            return i10;
        }
        throw new IllegalArgumentException("radix " + i10 + " was not in valid range " + new l(2, 36));
    }

    public static final int b(char c10, int i10) {
        return Character.digit(c10, i10);
    }

    @NotNull
    public static final CharCategory c(char c10) {
        return CharCategory.Companion.a(Character.getType(c10));
    }

    @NotNull
    public static final CharDirectionality d(char c10) {
        return CharDirectionality.Companion.b(Character.getDirectionality(c10));
    }

    @InlineOnly
    private static final boolean e(char c10) {
        return Character.isDefined(c10);
    }

    @InlineOnly
    private static final boolean f(char c10) {
        return Character.isDigit(c10);
    }

    @InlineOnly
    private static final boolean g(char c10) {
        return Character.isHighSurrogate(c10);
    }

    @InlineOnly
    private static final boolean h(char c10) {
        return Character.isISOControl(c10);
    }

    @InlineOnly
    private static final boolean i(char c10) {
        return Character.isIdentifierIgnorable(c10);
    }

    @InlineOnly
    private static final boolean j(char c10) {
        return Character.isJavaIdentifierPart(c10);
    }

    @InlineOnly
    private static final boolean k(char c10) {
        return Character.isJavaIdentifierStart(c10);
    }

    @InlineOnly
    private static final boolean l(char c10) {
        return Character.isLetter(c10);
    }

    @InlineOnly
    private static final boolean m(char c10) {
        return Character.isLetterOrDigit(c10);
    }

    @InlineOnly
    private static final boolean n(char c10) {
        return Character.isLowSurrogate(c10);
    }

    @InlineOnly
    private static final boolean o(char c10) {
        return Character.isLowerCase(c10);
    }

    @InlineOnly
    private static final boolean p(char c10) {
        return Character.isTitleCase(c10);
    }

    @InlineOnly
    private static final boolean q(char c10) {
        return Character.isUpperCase(c10);
    }

    public static final boolean r(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final String s(char c10) {
        String valueOf = String.valueOf(c10);
        f0.n(valueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = valueOf.toLowerCase(Locale.ROOT);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String t(char c10, @NotNull Locale locale) {
        f0.p(locale, a.e.f49632f);
        String valueOf = String.valueOf(c10);
        f0.n(valueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = valueOf.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final char u(char c10) {
        return Character.toLowerCase(c10);
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final String v(char c10, @NotNull Locale locale) {
        f0.p(locale, a.e.f49632f);
        String B = B(c10, locale);
        if (B.length() <= 1) {
            String valueOf = String.valueOf(c10);
            f0.n(valueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return !f0.g(B, upperCase) ? B : String.valueOf(Character.toTitleCase(c10));
        } else if (c10 == 329) {
            return B;
        } else {
            char charAt = B.charAt(0);
            f0.n(B, "null cannot be cast to non-null type java.lang.String");
            String substring = B.substring(1);
            f0.o(substring, "this as java.lang.String).substring(startIndex)");
            f0.n(substring, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = substring.toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            return charAt + lowerCase;
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final char w(char c10) {
        return Character.toTitleCase(c10);
    }

    @Deprecated(message = "Use lowercaseChar() instead.", replaceWith = @ReplaceWith(expression = "lowercaseChar()", imports = {}))
    @InlineOnly
    @DeprecatedSinceKotlin(warningSince = "1.5")
    private static final char x(char c10) {
        return Character.toLowerCase(c10);
    }

    @Deprecated(message = "Use titlecaseChar() instead.", replaceWith = @ReplaceWith(expression = "titlecaseChar()", imports = {}))
    @InlineOnly
    @DeprecatedSinceKotlin(warningSince = "1.5")
    private static final char y(char c10) {
        return Character.toTitleCase(c10);
    }

    @Deprecated(message = "Use uppercaseChar() instead.", replaceWith = @ReplaceWith(expression = "uppercaseChar()", imports = {}))
    @InlineOnly
    @DeprecatedSinceKotlin(warningSince = "1.5")
    private static final char z(char c10) {
        return Character.toUpperCase(c10);
    }
}
