package vf;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0019\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J-\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0005HÖ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lvf/a;", "", "", "a", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "b", "maxCount", "websiteList", "c", "toString", "hashCode", "other", "", "equals", "I", "e", "()I", "Ljava/util/ArrayList;", "f", "()Ljava/util/ArrayList;", "<init>", "(ILjava/util/ArrayList;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a {
    @SerializedName("max_count")

    /* renamed from: a  reason: collision with root package name */
    private final int f68187a;
    @SerializedName("website_list")
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f68188b;

    public a() {
        this(0, (ArrayList) null, 3, (u) null);
    }

    public a(int i10, @NotNull ArrayList<String> arrayList) {
        f0.p(arrayList, "websiteList");
        this.f68187a = i10;
        this.f68188b = arrayList;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i10, ArrayList arrayList, int i11, u uVar) {
        this((i11 & 1) != 0 ? 256 : i10, (i11 & 2) != 0 ? new ArrayList() : arrayList);
    }

    public static /* synthetic */ a d(a aVar, int i10, ArrayList<String> arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = aVar.f68187a;
        }
        if ((i11 & 2) != 0) {
            arrayList = aVar.f68188b;
        }
        return aVar.c(i10, arrayList);
    }

    public final int a() {
        return this.f68187a;
    }

    @NotNull
    public final ArrayList<String> b() {
        return this.f68188b;
    }

    @NotNull
    public final a c(int i10, @NotNull ArrayList<String> arrayList) {
        f0.p(arrayList, "websiteList");
        return new a(i10, arrayList);
    }

    public final int e() {
        return this.f68187a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f68187a == aVar.f68187a && f0.g(this.f68188b, aVar.f68188b);
    }

    @NotNull
    public final ArrayList<String> f() {
        return this.f68188b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f68187a) * 31) + this.f68188b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AntivirusWebsiteWhiteListResult(maxCount=" + this.f68187a + ", websiteList=" + this.f68188b + ')';
    }
}
