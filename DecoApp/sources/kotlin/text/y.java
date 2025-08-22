package kotlin.text;

import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\f\n\u0002\bY\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bZ\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u001a\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u0012\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u00028\u0006XT¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u0012\u0004\b\u001f\u0010\u001cR\u0014\u0010\"\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b!\u0010\u0004R\u0014\u0010$\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b#\u0010\u0004R\u0014\u0010&\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u0014\u0010(\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b'\u0010\u0004R\u0014\u0010*\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b)\u0010\u0004R\u0014\u0010,\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b+\u0010\u0004R\u0014\u0010.\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b-\u0010\u0004R\u0014\u00100\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b/\u0010\u0004R\u0014\u00102\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b1\u0010\u0004R\u0014\u00104\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b3\u0010\u0004R\u0014\u00106\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b5\u0010\u0004R\u0014\u00108\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b7\u0010\u0004R\u0014\u0010:\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b9\u0010\u0004R\u0014\u0010<\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b;\u0010\u0004R\u0014\u0010=\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0004\u0010\u0004R\u0014\u0010?\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b>\u0010\u0004R\u0014\u0010A\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b@\u0010\u0004R\u0014\u0010C\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bB\u0010\u0004R\u0014\u0010E\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bD\u0010\u0004R\u0014\u0010G\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bF\u0010\u0004R\u0014\u0010I\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bH\u0010\u0004R\u0014\u0010K\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bJ\u0010\u0004R\u0014\u0010M\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bL\u0010\u0004R\u0014\u0010O\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bN\u0010\u0004R\u0014\u0010Q\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bP\u0010\u0004R\u0014\u0010S\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\bR\u0010\u0004R\u001a\u0010V\u001a\u00020\u00028\u0006XT¢\u0006\f\n\u0004\bT\u0010\u0004\u0012\u0004\bU\u0010\u001cR\u001a\u0010Y\u001a\u00020\u00028\u0006XT¢\u0006\f\n\u0004\bW\u0010\u0004\u0012\u0004\bX\u0010\u001c¨\u0006["}, d2 = {"Lkotlin/text/y;", "", "", "b", "C", "quote", "c", "dollar", "d", "amp", "e", "less", "f", "greater", "g", "nbsp", "h", "times", "i", "cent", "j", "pound", "k", "section", "l", "copyright", "m", "getLeftGuillemet$annotations", "()V", "leftGuillemet", "n", "getRightGuillemet$annotations", "rightGuillemet", "o", "registered", "p", "degree", "q", "plusMinus", "r", "paragraph", "s", "middleDot", "t", "half", "u", "ndash", "v", "mdash", "w", "leftSingleQuote", "x", "rightSingleQuote", "y", "lowSingleQuote", "z", "leftDoubleQuote", "A", "rightDoubleQuote", "B", "lowDoubleQuote", "dagger", "D", "doubleDagger", "E", "bullet", "F", "ellipsis", "G", "prime", "H", "doublePrime", "I", "euro", "J", "tm", "K", "almostEqual", "L", "notEqual", "M", "lessOrEqual", "N", "greaterOrEqual", "O", "getLeftGuillemete$annotations", "leftGuillemete", "P", "getRightGuillemete$annotations", "rightGuillemete", "<init>", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class y {
    public static final char A = '”';
    public static final char B = '„';
    public static final char C = '†';
    public static final char D = '‡';
    public static final char E = '•';
    public static final char F = '…';
    public static final char G = '′';
    public static final char H = '″';
    public static final char I = '€';
    public static final char J = '™';
    public static final char K = '≈';
    public static final char L = '≠';
    public static final char M = '≤';
    public static final char N = '≥';
    public static final char O = '«';
    public static final char P = '»';
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final y f92894a = new y();

    /* renamed from: b  reason: collision with root package name */
    public static final char f92895b = '\"';

    /* renamed from: c  reason: collision with root package name */
    public static final char f92896c = '$';

    /* renamed from: d  reason: collision with root package name */
    public static final char f92897d = '&';

    /* renamed from: e  reason: collision with root package name */
    public static final char f92898e = '<';

    /* renamed from: f  reason: collision with root package name */
    public static final char f92899f = '>';

    /* renamed from: g  reason: collision with root package name */
    public static final char f92900g = ' ';

    /* renamed from: h  reason: collision with root package name */
    public static final char f92901h = '×';

    /* renamed from: i  reason: collision with root package name */
    public static final char f92902i = '¢';

    /* renamed from: j  reason: collision with root package name */
    public static final char f92903j = '£';

    /* renamed from: k  reason: collision with root package name */
    public static final char f92904k = '§';

    /* renamed from: l  reason: collision with root package name */
    public static final char f92905l = '©';

    /* renamed from: m  reason: collision with root package name */
    public static final char f92906m = '«';

    /* renamed from: n  reason: collision with root package name */
    public static final char f92907n = '»';

    /* renamed from: o  reason: collision with root package name */
    public static final char f92908o = '®';

    /* renamed from: p  reason: collision with root package name */
    public static final char f92909p = '°';

    /* renamed from: q  reason: collision with root package name */
    public static final char f92910q = '±';

    /* renamed from: r  reason: collision with root package name */
    public static final char f92911r = '¶';

    /* renamed from: s  reason: collision with root package name */
    public static final char f92912s = '·';

    /* renamed from: t  reason: collision with root package name */
    public static final char f92913t = '½';

    /* renamed from: u  reason: collision with root package name */
    public static final char f92914u = '–';

    /* renamed from: v  reason: collision with root package name */
    public static final char f92915v = '—';

    /* renamed from: w  reason: collision with root package name */
    public static final char f92916w = '‘';

    /* renamed from: x  reason: collision with root package name */
    public static final char f92917x = '’';

    /* renamed from: y  reason: collision with root package name */
    public static final char f92918y = '‚';

    /* renamed from: z  reason: collision with root package name */
    public static final char f92919z = '“';

    private y() {
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void a() {
    }

    @Deprecated(message = "This constant has a typo in the name. Use leftGuillemet instead.", replaceWith = @ReplaceWith(expression = "Typography.leftGuillemet", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.6")
    public static /* synthetic */ void b() {
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void c() {
    }

    @Deprecated(message = "This constant has a typo in the name. Use rightGuillemet instead.", replaceWith = @ReplaceWith(expression = "Typography.rightGuillemet", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.6")
    public static /* synthetic */ void d() {
    }
}
