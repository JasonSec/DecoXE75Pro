package c8;

import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lc8/c;", "", "", "a", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;", "b", "", "c", "protocolType", "protocolEnum", "isSelected", "d", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;", "f", "()Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;", "Z", "h", "()Z", "i", "(Z)V", "<init>", "(Ljava/lang/String;Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;Z)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f22481a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final EnumPortForwardingProtocol f22482b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f22483c;

    public c(@NotNull String str, @NotNull EnumPortForwardingProtocol enumPortForwardingProtocol, boolean z10) {
        f0.p(str, "protocolType");
        f0.p(enumPortForwardingProtocol, "protocolEnum");
        this.f22481a = str;
        this.f22482b = enumPortForwardingProtocol;
        this.f22483c = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, EnumPortForwardingProtocol enumPortForwardingProtocol, boolean z10, int i10, u uVar) {
        this(str, enumPortForwardingProtocol, (i10 & 4) != 0 ? false : z10);
    }

    public static /* synthetic */ c e(c cVar, String str, EnumPortForwardingProtocol enumPortForwardingProtocol, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f22481a;
        }
        if ((i10 & 2) != 0) {
            enumPortForwardingProtocol = cVar.f22482b;
        }
        if ((i10 & 4) != 0) {
            z10 = cVar.f22483c;
        }
        return cVar.d(str, enumPortForwardingProtocol, z10);
    }

    @NotNull
    public final String a() {
        return this.f22481a;
    }

    @NotNull
    public final EnumPortForwardingProtocol b() {
        return this.f22482b;
    }

    public final boolean c() {
        return this.f22483c;
    }

    @NotNull
    public final c d(@NotNull String str, @NotNull EnumPortForwardingProtocol enumPortForwardingProtocol, boolean z10) {
        f0.p(str, "protocolType");
        f0.p(enumPortForwardingProtocol, "protocolEnum");
        return new c(str, enumPortForwardingProtocol, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f22481a, cVar.f22481a) && this.f22482b == cVar.f22482b && this.f22483c == cVar.f22483c;
    }

    @NotNull
    public final EnumPortForwardingProtocol f() {
        return this.f22482b;
    }

    @NotNull
    public final String g() {
        return this.f22481a;
    }

    public final boolean h() {
        return this.f22483c;
    }

    public int hashCode() {
        int hashCode = ((this.f22481a.hashCode() * 31) + this.f22482b.hashCode()) * 31;
        boolean z10 = this.f22483c;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final void i(boolean z10) {
        this.f22483c = z10;
    }

    @NotNull
    public String toString() {
        return "PortForwardingProtocolBean(protocolType=" + this.f22481a + ", protocolEnum=" + this.f22482b + ", isSelected=" + this.f22483c + ')';
    }
}
