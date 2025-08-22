package p8;

import com.tplink.apps.feature.security.norton.bean.ListType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J5\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lp8/a;", "", "", "a", "b", "c", "Lcom/tplink/apps/feature/security/norton/bean/ListType;", "d", "oui", "vendor", "vendorAddress", "position", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "i", "j", "Lcom/tplink/apps/feature/security/norton/bean/ListType;", "h", "()Lcom/tplink/apps/feature/security/norton/bean/ListType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/feature/security/norton/bean/ListType;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f51311a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f51312b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f51313c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ListType f51314d;

    public a(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull ListType listType) {
        f0.p(str, "oui");
        f0.p(listType, "position");
        this.f51311a = str;
        this.f51312b = str2;
        this.f51313c = str3;
        this.f51314d = listType;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, String str3, ListType listType, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, listType);
    }

    public static /* synthetic */ a f(a aVar, String str, String str2, String str3, ListType listType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f51311a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f51312b;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.f51313c;
        }
        if ((i10 & 8) != 0) {
            listType = aVar.f51314d;
        }
        return aVar.e(str, str2, str3, listType);
    }

    @NotNull
    public final String a() {
        return this.f51311a;
    }

    @Nullable
    public final String b() {
        return this.f51312b;
    }

    @Nullable
    public final String c() {
        return this.f51313c;
    }

    @NotNull
    public final ListType d() {
        return this.f51314d;
    }

    @NotNull
    public final a e(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull ListType listType) {
        f0.p(str, "oui");
        f0.p(listType, "position");
        return new a(str, str2, str3, listType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f51311a, aVar.f51311a) && f0.g(this.f51312b, aVar.f51312b) && f0.g(this.f51313c, aVar.f51313c) && this.f51314d == aVar.f51314d;
    }

    @NotNull
    public final String g() {
        return this.f51311a;
    }

    @NotNull
    public final ListType h() {
        return this.f51314d;
    }

    public int hashCode() {
        int hashCode = this.f51311a.hashCode() * 31;
        String str = this.f51312b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f51313c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.f51314d.hashCode();
    }

    @Nullable
    public final String i() {
        return this.f51312b;
    }

    @Nullable
    public final String j() {
        return this.f51313c;
    }

    @NotNull
    public String toString() {
        return "MacVendorViewShowResult(oui=" + this.f51311a + ", vendor=" + this.f51312b + ", vendorAddress=" + this.f51313c + ", position=" + this.f51314d + ')';
    }
}
