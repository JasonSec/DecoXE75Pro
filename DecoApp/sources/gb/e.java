package gb;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lgb/e;", "", "", "a", "b", "c", "client", "server", "uuid", "d", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "g", "h", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @SerializedName("Client")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f47793a;
    @SerializedName("Server")
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f47794b;
    @SerializedName("UUID")
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f47795c;

    public e(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "client");
        f0.p(str2, "server");
        f0.p(str3, "uuid");
        this.f47793a = str;
        this.f47794b = str2;
        this.f47795c = str3;
    }

    public static /* synthetic */ e e(e eVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = eVar.f47793a;
        }
        if ((i10 & 2) != 0) {
            str2 = eVar.f47794b;
        }
        if ((i10 & 4) != 0) {
            str3 = eVar.f47795c;
        }
        return eVar.d(str, str2, str3);
    }

    @NotNull
    public final String a() {
        return this.f47793a;
    }

    @NotNull
    public final String b() {
        return this.f47794b;
    }

    @NotNull
    public final String c() {
        return this.f47795c;
    }

    @NotNull
    public final e d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "client");
        f0.p(str2, "server");
        f0.p(str3, "uuid");
        return new e(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return f0.g(this.f47793a, eVar.f47793a) && f0.g(this.f47794b, eVar.f47794b) && f0.g(this.f47795c, eVar.f47795c);
    }

    @NotNull
    public final String f() {
        return this.f47793a;
    }

    @NotNull
    public final String g() {
        return this.f47794b;
    }

    @NotNull
    public final String h() {
        return this.f47795c;
    }

    public int hashCode() {
        return (((this.f47793a.hashCode() * 31) + this.f47794b.hashCode()) * 31) + this.f47795c.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConnectionInfo(client=" + this.f47793a + ", server=" + this.f47794b + ", uuid=" + this.f47795c + ')';
    }
}
