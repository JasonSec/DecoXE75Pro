package gb;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lgb/d;", "", "Lgb/a;", "a", "", "b", "c", "appInfo", "origin", "test", "d", "toString", "", "hashCode", "other", "", "equals", "Lgb/a;", "f", "()Lgb/a;", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "h", "<init>", "(Lgb/a;Ljava/lang/String;Ljava/lang/String;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @SerializedName("AppInfo")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a f47790a;
    @SerializedName("Origin")
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f47791b;
    @SerializedName("Test")
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f47792c;

    public d(@NotNull a aVar, @NotNull String str, @NotNull String str2) {
        f0.p(aVar, "appInfo");
        f0.p(str, "origin");
        f0.p(str2, "test");
        this.f47790a = aVar;
        this.f47791b = str;
        this.f47792c = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(a aVar, String str, String str2, int i10, u uVar) {
        this(aVar, (i10 & 2) != 0 ? "client" : str, str2);
    }

    public static /* synthetic */ d e(d dVar, a aVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = dVar.f47790a;
        }
        if ((i10 & 2) != 0) {
            str = dVar.f47791b;
        }
        if ((i10 & 4) != 0) {
            str2 = dVar.f47792c;
        }
        return dVar.d(aVar, str, str2);
    }

    @NotNull
    public final a a() {
        return this.f47790a;
    }

    @NotNull
    public final String b() {
        return this.f47791b;
    }

    @NotNull
    public final String c() {
        return this.f47792c;
    }

    @NotNull
    public final d d(@NotNull a aVar, @NotNull String str, @NotNull String str2) {
        f0.p(aVar, "appInfo");
        f0.p(str, "origin");
        f0.p(str2, "test");
        return new d(aVar, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f47790a, dVar.f47790a) && f0.g(this.f47791b, dVar.f47791b) && f0.g(this.f47792c, dVar.f47792c);
    }

    @NotNull
    public final a f() {
        return this.f47790a;
    }

    @NotNull
    public final String g() {
        return this.f47791b;
    }

    @NotNull
    public final String h() {
        return this.f47792c;
    }

    public int hashCode() {
        return (((this.f47790a.hashCode() * 31) + this.f47791b.hashCode()) * 31) + this.f47792c.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientResponse(appInfo=" + this.f47790a + ", origin=" + this.f47791b + ", test=" + this.f47792c + ')';
    }
}
