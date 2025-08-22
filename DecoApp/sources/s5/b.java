package s5;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Ls5/b;", "", "", "a", "b", "startIP", "endIP", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "e", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f34785a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f34786b;

    public b() {
        this((String) null, (String) null, 3, (u) null);
    }

    public b(@NotNull String str, @NotNull String str2) {
        f0.p(str, "startIP");
        f0.p(str2, "endIP");
        this.f34785a = str;
        this.f34786b = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ b d(b bVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f34785a;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.f34786b;
        }
        return bVar.c(str, str2);
    }

    @NotNull
    public final String a() {
        return this.f34785a;
    }

    @NotNull
    public final String b() {
        return this.f34786b;
    }

    @NotNull
    public final b c(@NotNull String str, @NotNull String str2) {
        f0.p(str, "startIP");
        f0.p(str2, "endIP");
        return new b(str, str2);
    }

    @NotNull
    public final String e() {
        return this.f34786b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f34785a, bVar.f34785a) && f0.g(this.f34786b, bVar.f34786b);
    }

    @NotNull
    public final String f() {
        return this.f34785a;
    }

    public int hashCode() {
        return (this.f34785a.hashCode() * 31) + this.f34786b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DHCPServerIPRange(startIP=" + this.f34785a + ", endIP=" + this.f34786b + ')';
    }
}
