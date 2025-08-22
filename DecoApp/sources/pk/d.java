package pk;

import com.tplink.tpresourceupdate.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0019"}, d2 = {"Lpk/d;", "", "", "a", "", "b", "c", "resourcePackageName", "isSuccess", "errorMsg", "d", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Z", "h", "()Z", "f", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f87289a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f87290b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f87291c;

    public d(@NotNull String str, boolean z10, @NotNull String str2) {
        f0.p(str, b.F);
        f0.p(str2, "errorMsg");
        this.f87289a = str;
        this.f87290b = z10;
        this.f87291c = str2;
    }

    public static /* synthetic */ d e(d dVar, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dVar.f87289a;
        }
        if ((i10 & 2) != 0) {
            z10 = dVar.f87290b;
        }
        if ((i10 & 4) != 0) {
            str2 = dVar.f87291c;
        }
        return dVar.d(str, z10, str2);
    }

    @NotNull
    public final String a() {
        return this.f87289a;
    }

    public final boolean b() {
        return this.f87290b;
    }

    @NotNull
    public final String c() {
        return this.f87291c;
    }

    @NotNull
    public final d d(@NotNull String str, boolean z10, @NotNull String str2) {
        f0.p(str, b.F);
        f0.p(str2, "errorMsg");
        return new d(str, z10, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f87289a, dVar.f87289a) && this.f87290b == dVar.f87290b && f0.g(this.f87291c, dVar.f87291c);
    }

    @NotNull
    public final String f() {
        return this.f87291c;
    }

    @NotNull
    public final String g() {
        return this.f87289a;
    }

    public final boolean h() {
        return this.f87290b;
    }

    public int hashCode() {
        int hashCode = this.f87289a.hashCode() * 31;
        boolean z10 = this.f87290b;
        if (z10) {
            z10 = true;
        }
        return ((hashCode + (z10 ? 1 : 0)) * 31) + this.f87291c.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateResult(resourcePackageName=" + this.f87289a + ", isSuccess=" + this.f87290b + ", errorMsg=" + this.f87291c + ')';
    }
}
