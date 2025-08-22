package uf;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004HÆ\u0003J#\u0010\u0007\u001a\u00020\u00002\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004HÆ\u0001J\t\u0010\b\u001a\u00020\u0003HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Luf/a;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "websiteList", "b", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/ArrayList;", "d", "()Ljava/util/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a {
    @SerializedName("website_list")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<String> f68130a;

    public a(@NotNull ArrayList<String> arrayList) {
        f0.p(arrayList, "websiteList");
        this.f68130a = arrayList;
    }

    public static /* synthetic */ a c(a aVar, ArrayList<String> arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = aVar.f68130a;
        }
        return aVar.b(arrayList);
    }

    @NotNull
    public final ArrayList<String> a() {
        return this.f68130a;
    }

    @NotNull
    public final a b(@NotNull ArrayList<String> arrayList) {
        f0.p(arrayList, "websiteList");
        return new a(arrayList);
    }

    @NotNull
    public final ArrayList<String> d() {
        return this.f68130a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && f0.g(this.f68130a, ((a) obj).f68130a);
    }

    public int hashCode() {
        return this.f68130a.hashCode();
    }

    @NotNull
    public String toString() {
        return "AntivirusWebsiteWhiteListParams(websiteList=" + this.f68130a + ')';
    }
}
