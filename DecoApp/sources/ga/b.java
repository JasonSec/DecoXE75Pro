package ga;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B-\u0012$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0014\u0010\u0013J%\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J/\u0010\b\u001a\u00020\u00002$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\t\u0010\t\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R>\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lga/b;", "", "Ljava/util/HashMap;", "", "Lga/a;", "Lkotlin/collections/HashMap;", "a", "ispLogoMap", "b", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/HashMap;", "d", "()Ljava/util/HashMap;", "e", "(Ljava/util/HashMap;)V", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, a> f47779a;

    public b() {
        this((HashMap) null, 1, (u) null);
    }

    public b(@NotNull HashMap<String, a> hashMap) {
        f0.p(hashMap, "ispLogoMap");
        this.f47779a = hashMap;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(HashMap hashMap, int i10, u uVar) {
        this((i10 & 1) != 0 ? new HashMap() : hashMap);
    }

    public static /* synthetic */ b c(b bVar, HashMap<String, a> hashMap, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hashMap = bVar.f47779a;
        }
        return bVar.b(hashMap);
    }

    @NotNull
    public final HashMap<String, a> a() {
        return this.f47779a;
    }

    @NotNull
    public final b b(@NotNull HashMap<String, a> hashMap) {
        f0.p(hashMap, "ispLogoMap");
        return new b(hashMap);
    }

    @NotNull
    public final HashMap<String, a> d() {
        return this.f47779a;
    }

    public final void e(@NotNull HashMap<String, a> hashMap) {
        f0.p(hashMap, "<set-?>");
        this.f47779a = hashMap;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && f0.g(this.f47779a, ((b) obj).f47779a);
    }

    public int hashCode() {
        return this.f47779a.hashCode();
    }

    @NotNull
    public String toString() {
        return "IspLogoInfoBean(ispLogoMap=" + this.f47779a + ')';
    }
}
