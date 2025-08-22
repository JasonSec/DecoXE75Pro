package p8;

import com.tplink.apps.feature.security.norton.bean.PortItemViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lp8/e;", "", "Lcom/tplink/apps/feature/security/norton/bean/PortItemViewType;", "a", "", "b", "c", "type", "portName", "portDesc", "d", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/apps/feature/security/norton/bean/PortItemViewType;", "h", "()Lcom/tplink/apps/feature/security/norton/bean/PortItemViewType;", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "f", "<init>", "(Lcom/tplink/apps/feature/security/norton/bean/PortItemViewType;Ljava/lang/String;Ljava/lang/String;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final PortItemViewType f51325a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f51326b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f51327c;

    public e(@NotNull PortItemViewType portItemViewType, @NotNull String str, @NotNull String str2) {
        f0.p(portItemViewType, "type");
        f0.p(str, "portName");
        f0.p(str2, "portDesc");
        this.f51325a = portItemViewType;
        this.f51326b = str;
        this.f51327c = str2;
    }

    public static /* synthetic */ e e(e eVar, PortItemViewType portItemViewType, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            portItemViewType = eVar.f51325a;
        }
        if ((i10 & 2) != 0) {
            str = eVar.f51326b;
        }
        if ((i10 & 4) != 0) {
            str2 = eVar.f51327c;
        }
        return eVar.d(portItemViewType, str, str2);
    }

    @NotNull
    public final PortItemViewType a() {
        return this.f51325a;
    }

    @NotNull
    public final String b() {
        return this.f51326b;
    }

    @NotNull
    public final String c() {
        return this.f51327c;
    }

    @NotNull
    public final e d(@NotNull PortItemViewType portItemViewType, @NotNull String str, @NotNull String str2) {
        f0.p(portItemViewType, "type");
        f0.p(str, "portName");
        f0.p(str2, "portDesc");
        return new e(portItemViewType, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f51325a == eVar.f51325a && f0.g(this.f51326b, eVar.f51326b) && f0.g(this.f51327c, eVar.f51327c);
    }

    @NotNull
    public final String f() {
        return this.f51327c;
    }

    @NotNull
    public final String g() {
        return this.f51326b;
    }

    @NotNull
    public final PortItemViewType h() {
        return this.f51325a;
    }

    public int hashCode() {
        return (((this.f51325a.hashCode() * 31) + this.f51326b.hashCode()) * 31) + this.f51327c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PortInfoItem(type=" + this.f51325a + ", portName=" + this.f51326b + ", portDesc=" + this.f51327c + ')';
    }
}
