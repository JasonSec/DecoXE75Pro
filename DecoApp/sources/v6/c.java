package v6;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u001f\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lv6/c;", "", "", "a", "b", "type", "switchType", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "e", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f35156a;
    @SerializedName("switch_type")
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f35157b;

    public c(@NotNull String str, @Nullable String str2) {
        f0.p(str, "type");
        this.f35156a = str;
        this.f35157b = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, String str2, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ c d(c cVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f35156a;
        }
        if ((i10 & 2) != 0) {
            str2 = cVar.f35157b;
        }
        return cVar.c(str, str2);
    }

    @NotNull
    public final String a() {
        return this.f35156a;
    }

    @Nullable
    public final String b() {
        return this.f35157b;
    }

    @NotNull
    public final c c(@NotNull String str, @Nullable String str2) {
        f0.p(str, "type");
        return new c(str, str2);
    }

    @Nullable
    public final String e() {
        return this.f35157b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f35156a, cVar.f35156a) && f0.g(this.f35157b, cVar.f35157b);
    }

    @NotNull
    public final String f() {
        return this.f35156a;
    }

    public int hashCode() {
        int hashCode = this.f35156a.hashCode() * 31;
        String str = this.f35157b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TrafficUsageDateAnalysisBean(type=" + this.f35156a + ", switchType=" + this.f35157b + ')';
    }
}
