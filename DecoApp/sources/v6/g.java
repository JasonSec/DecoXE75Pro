package v6;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lv6/g;", "", "", "a", "type", "b", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f35163a;

    public g(@NotNull String str) {
        f0.p(str, "type");
        this.f35163a = str;
    }

    public static /* synthetic */ g c(g gVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.f35163a;
        }
        return gVar.b(str);
    }

    @NotNull
    public final String a() {
        return this.f35163a;
    }

    @NotNull
    public final g b(@NotNull String str) {
        f0.p(str, "type");
        return new g(str);
    }

    @NotNull
    public final String d() {
        return this.f35163a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && f0.g(this.f35163a, ((g) obj).f35163a);
    }

    public int hashCode() {
        return this.f35163a.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrafficUsageTypeAnalysisBean(type=" + this.f35163a + ')';
    }
}
