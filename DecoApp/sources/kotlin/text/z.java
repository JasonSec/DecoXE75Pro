package kotlin.text;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.e1;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.l0;
import kotlin.p0;
import kotlin.t0;
import kotlin.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001e\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001e\u0010\r\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0016\u0010\u000f\u001a\u00020\u0000*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001e\u0010\u0011\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0016\u0010\u0013\u001a\u00020\u0006*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001e\u0010\u0015\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0016\u0010\u0017\u001a\u00020\t*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001e\u0010\u0019\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0016\u0010\u001b\u001a\u00020\f*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001e\u0010\u001d\u001a\u00020\f*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0000*\u00020\u0003H\u0007ø\u0001\u0000\u001a\u0019\u0010 \u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000\u001a\u0011\u0010!\u001a\u0004\u0018\u00010\u0006*\u00020\u0003H\u0007ø\u0001\u0000\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000\u001a\u0011\u0010#\u001a\u0004\u0018\u00010\t*\u00020\u0003H\u0007ø\u0001\u0000\u001a\u0019\u0010$\u001a\u0004\u0018\u00010\t*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000\u001a\u0011\u0010%\u001a\u0004\u0018\u00010\f*\u00020\u0003H\u0007ø\u0001\u0000\u001a\u0019\u0010&\u001a\u0004\u0018\u00010\f*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lkotlin/l0;", "", "radix", "", "b", "(BI)Ljava/lang/String;", "Lkotlin/z0;", "d", "(SI)Ljava/lang/String;", "Lkotlin/p0;", "c", "(II)Ljava/lang/String;", "Lkotlin/t0;", "a", "(JI)Ljava/lang/String;", "e", "(Ljava/lang/String;)B", "f", "(Ljava/lang/String;I)B", "q", "(Ljava/lang/String;)S", "r", "(Ljava/lang/String;I)S", "i", "(Ljava/lang/String;)I", "j", "(Ljava/lang/String;I)I", "m", "(Ljava/lang/String;)J", "n", "(Ljava/lang/String;I)J", "g", "h", "s", "t", "k", "l", "o", "p", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
@JvmName(name = "UStringsKt")
public final class z {
    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final String a(long j10, int i10) {
        return e1.l(j10, b.a(i10));
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final String b(byte b10, int i10) {
        String num = Integer.toString(b10 & 255, b.a(i10));
        f0.o(num, "toString(this, checkRadix(radix))");
        return num;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final String c(int i10, int i11) {
        String l10 = Long.toString(((long) i10) & 4294967295L, b.a(i11));
        f0.o(l10, "toString(this, checkRadix(radix))");
        return l10;
    }

    @NotNull
    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final String d(short s10, int i10) {
        String num = Integer.toString(s10 & z0.f92958d, b.a(i10));
        f0.o(num, "toString(this, checkRadix(radix))");
        return num;
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final byte e(@NotNull String str) {
        f0.p(str, "<this>");
        l0 g10 = g(str);
        if (g10 != null) {
            return g10.k0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final byte f(@NotNull String str, int i10) {
        f0.p(str, "<this>");
        l0 h10 = h(str, i10);
        if (h10 != null) {
            return h10.k0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final l0 g(@NotNull String str) {
        f0.p(str, "<this>");
        return h(str, 10);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final l0 h(@NotNull String str, int i10) {
        f0.p(str, "<this>");
        p0 l10 = l(str, i10);
        if (l10 == null) {
            return null;
        }
        int m02 = l10.m0();
        if (e1.c(m02, p0.l(255)) > 0) {
            return null;
        }
        return l0.c(l0.l((byte) m02));
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int i(@NotNull String str) {
        f0.p(str, "<this>");
        p0 k10 = k(str);
        if (k10 != null) {
            return k10.m0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final int j(@NotNull String str, int i10) {
        f0.p(str, "<this>");
        p0 l10 = l(str, i10);
        if (l10 != null) {
            return l10.m0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final p0 k(@NotNull String str) {
        f0.p(str, "<this>");
        return l(str, 10);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final p0 l(@NotNull String str, int i10) {
        int i11;
        f0.p(str, "<this>");
        int unused = b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char charAt = str.charAt(0);
        if (f0.t(charAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int l10 = p0.l(i10);
        int i13 = 119304647;
        while (i11 < length) {
            int b10 = b.b(str.charAt(i11), i10);
            if (b10 < 0) {
                return null;
            }
            if (e1.c(i12, i13) > 0) {
                if (i13 == 119304647) {
                    i13 = e1.d(-1, l10);
                    if (e1.c(i12, i13) > 0) {
                    }
                }
                return null;
            }
            int l11 = p0.l(i12 * l10);
            int l12 = p0.l(p0.l(b10) + l11);
            if (e1.c(l12, l11) < 0) {
                return null;
            }
            i11++;
            i12 = l12;
        }
        return p0.c(i12);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long m(@NotNull String str) {
        f0.p(str, "<this>");
        t0 o10 = o(str);
        if (o10 != null) {
            return o10.m0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final long n(@NotNull String str, int i10) {
        f0.p(str, "<this>");
        t0 p10 = p(str, i10);
        if (p10 != null) {
            return p10.m0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final t0 o(@NotNull String str) {
        f0.p(str, "<this>");
        return p(str, 10);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final t0 p(@NotNull String str, int i10) {
        String str2 = str;
        int i11 = i10;
        f0.p(str2, "<this>");
        int unused = b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char charAt = str2.charAt(0);
        if (f0.t(charAt, 48) < 0) {
            i12 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long l10 = t0.l((long) i11);
        long j10 = 0;
        long j11 = 512409557603043100L;
        while (i12 < length) {
            int b10 = b.b(str2.charAt(i12), i11);
            if (b10 < 0) {
                return null;
            }
            if (e1.g(j10, j11) > 0) {
                if (j11 == 512409557603043100L) {
                    j11 = e1.h(-1, l10);
                    if (e1.g(j10, j11) > 0) {
                    }
                }
                return null;
            }
            long l11 = t0.l(j10 * l10);
            long l12 = t0.l(t0.l(((long) p0.l(b10)) & 4294967295L) + l11);
            if (e1.g(l12, l11) < 0) {
                return null;
            }
            i12++;
            j10 = l12;
        }
        return t0.c(j10);
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final short q(@NotNull String str) {
        f0.p(str, "<this>");
        z0 s10 = s(str);
        if (s10 != null) {
            return s10.k0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final short r(@NotNull String str, int i10) {
        f0.p(str, "<this>");
        z0 t10 = t(str, i10);
        if (t10 != null) {
            return t10.k0();
        }
        t.U0(str);
        throw new KotlinNothingValueException();
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final z0 s(@NotNull String str) {
        f0.p(str, "<this>");
        return t(str, 10);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    @WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
    public static final z0 t(@NotNull String str, int i10) {
        f0.p(str, "<this>");
        p0 l10 = l(str, i10);
        if (l10 == null) {
            return null;
        }
        int m02 = l10.m0();
        if (e1.c(m02, p0.l(65535)) > 0) {
            return null;
        }
        return z0.c(z0.l((short) m02));
    }
}
