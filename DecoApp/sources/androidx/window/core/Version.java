package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB)\b\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H\u0002J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0016R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Landroidx/window/core/Version;", "", "", "toString", "other", "", "h", "", "", "equals", "hashCode", "a", "I", "l", "()I", "major", "b", "m", "minor", "c", "p", "patch", "d", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "description", "Ljava/math/BigInteger;", "e", "Lkotlin/p;", "j", "()Ljava/math/BigInteger;", "bigInteger", "<init>", "(IIILjava/lang/String;)V", "f", "window_release"}, k = 1, mv = {1, 6, 0})
public final class Version implements Comparable<Version> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f15278f = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final Version f15279g = new Version(0, 0, 0, "");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final Version f15280h = new Version(0, 1, 0, "");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final Version f15281i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final Version f15282j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final String f15283k = "(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?";

    /* renamed from: a  reason: collision with root package name */
    private final int f15284a;

    /* renamed from: b  reason: collision with root package name */
    private final int f15285b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15286c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f15287d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f15288e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/window/core/Version$a;", "", "", "versionString", "Landroidx/window/core/Version;", "e", "UNKNOWN", "Landroidx/window/core/Version;", "b", "()Landroidx/window/core/Version;", "VERSION_0_1", "c", "VERSION_1_0", "d", "CURRENT", "a", "VERSION_PATTERN_STRING", "Ljava/lang/String;", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final Version a() {
            return Version.f15282j;
        }

        @NotNull
        public final Version b() {
            return Version.f15279g;
        }

        @NotNull
        public final Version c() {
            return Version.f15280h;
        }

        @NotNull
        public final Version d() {
            return Version.f15281i;
        }

        @JvmStatic
        @Nullable
        public final Version e(@Nullable String str) {
            if (str == null || u.U1(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile(Version.f15283k).matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String group = matcher.group(1);
            Integer valueOf = group == null ? null : Integer.valueOf(Integer.parseInt(group));
            if (valueOf == null) {
                return null;
            }
            int intValue = valueOf.intValue();
            String group2 = matcher.group(2);
            Integer valueOf2 = group2 == null ? null : Integer.valueOf(Integer.parseInt(group2));
            if (valueOf2 == null) {
                return null;
            }
            int intValue2 = valueOf2.intValue();
            String group3 = matcher.group(3);
            Integer valueOf3 = group3 == null ? null : Integer.valueOf(Integer.parseInt(group3));
            if (valueOf3 == null) {
                return null;
            }
            int intValue3 = valueOf3.intValue();
            String group4 = matcher.group(4) != null ? matcher.group(4) : "";
            f0.o(group4, "description");
            return new Version(intValue, intValue2, intValue3, group4, (u) null);
        }
    }

    static {
        Version version = new Version(1, 0, 0, "");
        f15281i = version;
        f15282j = version;
    }

    private Version(int i10, int i11, int i12, String str) {
        this.f15284a = i10;
        this.f15285b = i11;
        this.f15286c = i12;
        this.f15287d = str;
        this.f15288e = r.a(new Version$bigInteger$2(this));
    }

    public /* synthetic */ Version(int i10, int i11, int i12, String str, u uVar) {
        this(i10, i11, i12, str);
    }

    private final BigInteger j() {
        Object value = this.f15288e.getValue();
        f0.o(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    @JvmStatic
    @Nullable
    public static final Version q(@Nullable String str) {
        return f15278f.e(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f15284a == version.f15284a && this.f15285b == version.f15285b && this.f15286c == version.f15286c;
    }

    /* renamed from: h */
    public int compareTo(@NotNull Version version) {
        f0.p(version, "other");
        return j().compareTo(version.j());
    }

    public int hashCode() {
        return ((((527 + this.f15284a) * 31) + this.f15285b) * 31) + this.f15286c;
    }

    @NotNull
    public final String k() {
        return this.f15287d;
    }

    public final int l() {
        return this.f15284a;
    }

    public final int m() {
        return this.f15285b;
    }

    public final int p() {
        return this.f15286c;
    }

    @NotNull
    public String toString() {
        String C = u.U1(this.f15287d) ^ true ? f0.C("-", this.f15287d) : "";
        return this.f15284a + '.' + this.f15285b + '.' + this.f15286c + C;
    }
}
