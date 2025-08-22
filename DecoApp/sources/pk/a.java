package pk;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003JH\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\tR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018¨\u0006\""}, d2 = {"Lpk/a;", "", "", "a", "", "b", "c", "", "d", "()Ljava/lang/Integer;", "e", "resourceName", "hasResourceUpdate", "resourcePackageUrl", "resourcePackageSize", "releaseNote", "f", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lpk/a;", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "Z", "h", "()Z", "l", "Ljava/lang/Integer;", "k", "i", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f87284a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f87285b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f87286c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Integer f87287d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final String f87288e;

    public a(@NotNull String str, boolean z10, @Nullable String str2, @Nullable Integer num, @Nullable String str3) {
        f0.p(str, "resourceName");
        this.f87284a = str;
        this.f87285b = z10;
        this.f87286c = str2;
        this.f87287d = num;
        this.f87288e = str3;
    }

    public static /* synthetic */ a g(a aVar, String str, boolean z10, String str2, Integer num, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f87284a;
        }
        if ((i10 & 2) != 0) {
            z10 = aVar.f87285b;
        }
        boolean z11 = z10;
        if ((i10 & 4) != 0) {
            str2 = aVar.f87286c;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            num = aVar.f87287d;
        }
        Integer num2 = num;
        if ((i10 & 16) != 0) {
            str3 = aVar.f87288e;
        }
        return aVar.f(str, z11, str4, num2, str3);
    }

    @NotNull
    public final String a() {
        return this.f87284a;
    }

    public final boolean b() {
        return this.f87285b;
    }

    @Nullable
    public final String c() {
        return this.f87286c;
    }

    @Nullable
    public final Integer d() {
        return this.f87287d;
    }

    @Nullable
    public final String e() {
        return this.f87288e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f87284a, aVar.f87284a) && this.f87285b == aVar.f87285b && f0.g(this.f87286c, aVar.f87286c) && f0.g(this.f87287d, aVar.f87287d) && f0.g(this.f87288e, aVar.f87288e);
    }

    @NotNull
    public final a f(@NotNull String str, boolean z10, @Nullable String str2, @Nullable Integer num, @Nullable String str3) {
        f0.p(str, "resourceName");
        return new a(str, z10, str2, num, str3);
    }

    public final boolean h() {
        return this.f87285b;
    }

    public int hashCode() {
        int hashCode = this.f87284a.hashCode() * 31;
        boolean z10 = this.f87285b;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        String str = this.f87286c;
        int i11 = 0;
        int hashCode2 = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f87287d;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f87288e;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return hashCode3 + i11;
    }

    @Nullable
    public final String i() {
        return this.f87288e;
    }

    @NotNull
    public final String j() {
        return this.f87284a;
    }

    @Nullable
    public final Integer k() {
        return this.f87287d;
    }

    @Nullable
    public final String l() {
        return this.f87286c;
    }

    @NotNull
    public String toString() {
        return "CheckResult(resourceName=" + this.f87284a + ", hasResourceUpdate=" + this.f87285b + ", resourcePackageUrl=" + this.f87286c + ", resourcePackageSize=" + this.f87287d + ", releaseNote=" + this.f87288e + ')';
    }
}
