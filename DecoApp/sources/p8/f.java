package p8;

import com.tplink.apps.feature.security.norton.bean.ListType;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J5\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lp8/f;", "", "", "a", "b", "c", "Lcom/tplink/apps/feature/security/norton/bean/ListType;", "d", "ip", "location", "isp", "position", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "i", "h", "Lcom/tplink/apps/feature/security/norton/bean/ListType;", "j", "()Lcom/tplink/apps/feature/security/norton/bean/ListType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/feature/security/norton/bean/ListType;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f51328a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f51329b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f51330c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ListType f51331d;

    public f(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull ListType listType) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(listType, "position");
        this.f51328a = str;
        this.f51329b = str2;
        this.f51330c = str3;
        this.f51331d = listType;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(String str, String str2, String str3, ListType listType, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, listType);
    }

    public static /* synthetic */ f f(f fVar, String str, String str2, String str3, ListType listType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fVar.f51328a;
        }
        if ((i10 & 2) != 0) {
            str2 = fVar.f51329b;
        }
        if ((i10 & 4) != 0) {
            str3 = fVar.f51330c;
        }
        if ((i10 & 8) != 0) {
            listType = fVar.f51331d;
        }
        return fVar.e(str, str2, str3, listType);
    }

    @NotNull
    public final String a() {
        return this.f51328a;
    }

    @Nullable
    public final String b() {
        return this.f51329b;
    }

    @Nullable
    public final String c() {
        return this.f51330c;
    }

    @NotNull
    public final ListType d() {
        return this.f51331d;
    }

    @NotNull
    public final f e(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull ListType listType) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(listType, "position");
        return new f(str, str2, str3, listType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return f0.g(this.f51328a, fVar.f51328a) && f0.g(this.f51329b, fVar.f51329b) && f0.g(this.f51330c, fVar.f51330c) && this.f51331d == fVar.f51331d;
    }

    @NotNull
    public final String g() {
        return this.f51328a;
    }

    @Nullable
    public final String h() {
        return this.f51330c;
    }

    public int hashCode() {
        int hashCode = this.f51328a.hashCode() * 31;
        String str = this.f51329b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f51330c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.f51331d.hashCode();
    }

    @Nullable
    public final String i() {
        return this.f51329b;
    }

    @NotNull
    public final ListType j() {
        return this.f51331d;
    }

    @NotNull
    public String toString() {
        return "PublicIpLookupViewShowResult(ip=" + this.f51328a + ", location=" + this.f51329b + ", isp=" + this.f51330c + ", position=" + this.f51331d + ')';
    }
}
