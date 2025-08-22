package c8;

import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lc8/d;", "", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "a", "", "b", "serviceType", "isSelected", "c", "", "toString", "", "hashCode", "other", "equals", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "e", "()Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "h", "(Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;)V", "Z", "f", "()Z", "g", "(Z)V", "<init>", "(Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;Z)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private EnumPortForwardingServiceType f22484a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f22485b;

    public d(@NotNull EnumPortForwardingServiceType enumPortForwardingServiceType, boolean z10) {
        f0.p(enumPortForwardingServiceType, "serviceType");
        this.f22484a = enumPortForwardingServiceType;
        this.f22485b = z10;
    }

    public static /* synthetic */ d d(d dVar, EnumPortForwardingServiceType enumPortForwardingServiceType, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumPortForwardingServiceType = dVar.f22484a;
        }
        if ((i10 & 2) != 0) {
            z10 = dVar.f22485b;
        }
        return dVar.c(enumPortForwardingServiceType, z10);
    }

    @NotNull
    public final EnumPortForwardingServiceType a() {
        return this.f22484a;
    }

    public final boolean b() {
        return this.f22485b;
    }

    @NotNull
    public final d c(@NotNull EnumPortForwardingServiceType enumPortForwardingServiceType, boolean z10) {
        f0.p(enumPortForwardingServiceType, "serviceType");
        return new d(enumPortForwardingServiceType, z10);
    }

    @NotNull
    public final EnumPortForwardingServiceType e() {
        return this.f22484a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f22484a == dVar.f22484a && this.f22485b == dVar.f22485b;
    }

    public final boolean f() {
        return this.f22485b;
    }

    public final void g(boolean z10) {
        this.f22485b = z10;
    }

    public final void h(@NotNull EnumPortForwardingServiceType enumPortForwardingServiceType) {
        f0.p(enumPortForwardingServiceType, "<set-?>");
        this.f22484a = enumPortForwardingServiceType;
    }

    public int hashCode() {
        int hashCode = this.f22484a.hashCode() * 31;
        boolean z10 = this.f22485b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "PortForwardingServiceBean(serviceType=" + this.f22484a + ", isSelected=" + this.f22485b + ')';
    }
}
