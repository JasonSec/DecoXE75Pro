package w5;

import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0015¨\u0006\u001a"}, d2 = {"Lw5/a;", "", "", "a", "b", "c", "ip", "name", "clientType", "d", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "h", "j", "(Ljava/lang/String;)V", "f", "i", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f35191a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f35192b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f35193c;

    public a() {
        this((String) null, (String) null, (String) null, 7, (u) null);
    }

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "name");
        f0.p(str3, "clientType");
        this.f35191a = str;
        this.f35192b = str2;
        this.f35193c = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, String str3, int i10, u uVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ a e(a aVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f35191a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f35192b;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.f35193c;
        }
        return aVar.d(str, str2, str3);
    }

    @NotNull
    public final String a() {
        return this.f35191a;
    }

    @NotNull
    public final String b() {
        return this.f35192b;
    }

    @NotNull
    public final String c() {
        return this.f35193c;
    }

    @NotNull
    public final a d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "name");
        f0.p(str3, "clientType");
        return new a(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f35191a, aVar.f35191a) && f0.g(this.f35192b, aVar.f35192b) && f0.g(this.f35193c, aVar.f35193c);
    }

    @NotNull
    public final String f() {
        return this.f35193c;
    }

    @NotNull
    public final String g() {
        return this.f35191a;
    }

    @NotNull
    public final String h() {
        return this.f35192b;
    }

    public int hashCode() {
        return (((this.f35191a.hashCode() * 31) + this.f35192b.hashCode()) * 31) + this.f35193c.hashCode();
    }

    public final void i(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f35193c = str;
    }

    public final void j(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f35192b = str;
    }

    @NotNull
    public String toString() {
        return "Client(ip=" + this.f35191a + ", name=" + this.f35192b + ", clientType=" + this.f35193c + ')';
    }
}
