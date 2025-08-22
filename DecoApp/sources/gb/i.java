package gb;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lgb/i;", "", "Lgb/g;", "a", "", "b", "Lgb/k;", "c", "location", "machine", "urls", "d", "toString", "", "hashCode", "other", "", "equals", "Lgb/g;", "f", "()Lgb/g;", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Lgb/k;", "h", "()Lgb/k;", "<init>", "(Lgb/g;Ljava/lang/String;Lgb/k;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @SerializedName("location")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f47802a;
    @SerializedName("machine")
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f47803b;
    @SerializedName("urls")
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final k f47804c;

    public i(@NotNull g gVar, @NotNull String str, @NotNull k kVar) {
        f0.p(gVar, "location");
        f0.p(str, "machine");
        f0.p(kVar, "urls");
        this.f47802a = gVar;
        this.f47803b = str;
        this.f47804c = kVar;
    }

    public static /* synthetic */ i e(i iVar, g gVar, String str, k kVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = iVar.f47802a;
        }
        if ((i10 & 2) != 0) {
            str = iVar.f47803b;
        }
        if ((i10 & 4) != 0) {
            kVar = iVar.f47804c;
        }
        return iVar.d(gVar, str, kVar);
    }

    @NotNull
    public final g a() {
        return this.f47802a;
    }

    @NotNull
    public final String b() {
        return this.f47803b;
    }

    @NotNull
    public final k c() {
        return this.f47804c;
    }

    @NotNull
    public final i d(@NotNull g gVar, @NotNull String str, @NotNull k kVar) {
        f0.p(gVar, "location");
        f0.p(str, "machine");
        f0.p(kVar, "urls");
        return new i(gVar, str, kVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return f0.g(this.f47802a, iVar.f47802a) && f0.g(this.f47803b, iVar.f47803b) && f0.g(this.f47804c, iVar.f47804c);
    }

    @NotNull
    public final g f() {
        return this.f47802a;
    }

    @NotNull
    public final String g() {
        return this.f47803b;
    }

    @NotNull
    public final k h() {
        return this.f47804c;
    }

    public int hashCode() {
        return (((this.f47802a.hashCode() * 31) + this.f47803b.hashCode()) * 31) + this.f47804c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Result(location=" + this.f47802a + ", machine=" + this.f47803b + ", urls=" + this.f47804c + ')';
    }
}
