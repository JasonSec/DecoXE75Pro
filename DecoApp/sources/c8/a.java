package c8;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lc8/a;", "", "Lcom/tplink/apps/data/nat/portforwarding/model/a;", "a", "", "b", "client", "isSelected", "c", "", "toString", "", "hashCode", "other", "equals", "Lcom/tplink/apps/data/nat/portforwarding/model/a;", "e", "()Lcom/tplink/apps/data/nat/portforwarding/model/a;", "g", "(Lcom/tplink/apps/data/nat/portforwarding/model/a;)V", "Z", "f", "()Z", "h", "(Z)V", "<init>", "(Lcom/tplink/apps/data/nat/portforwarding/model/a;Z)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private com.tplink.apps.data.nat.portforwarding.model.a f22477a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f22478b;

    public a(@NotNull com.tplink.apps.data.nat.portforwarding.model.a aVar, boolean z10) {
        f0.p(aVar, "client");
        this.f22477a = aVar;
        this.f22478b = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(com.tplink.apps.data.nat.portforwarding.model.a aVar, boolean z10, int i10, u uVar) {
        this(aVar, (i10 & 2) != 0 ? false : z10);
    }

    public static /* synthetic */ a d(a aVar, com.tplink.apps.data.nat.portforwarding.model.a aVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = aVar.f22477a;
        }
        if ((i10 & 2) != 0) {
            z10 = aVar.f22478b;
        }
        return aVar.c(aVar2, z10);
    }

    @NotNull
    public final com.tplink.apps.data.nat.portforwarding.model.a a() {
        return this.f22477a;
    }

    public final boolean b() {
        return this.f22478b;
    }

    @NotNull
    public final a c(@NotNull com.tplink.apps.data.nat.portforwarding.model.a aVar, boolean z10) {
        f0.p(aVar, "client");
        return new a(aVar, z10);
    }

    @NotNull
    public final com.tplink.apps.data.nat.portforwarding.model.a e() {
        return this.f22477a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f22477a, aVar.f22477a) && this.f22478b == aVar.f22478b;
    }

    public final boolean f() {
        return this.f22478b;
    }

    public final void g(@NotNull com.tplink.apps.data.nat.portforwarding.model.a aVar) {
        f0.p(aVar, "<set-?>");
        this.f22477a = aVar;
    }

    public final void h(boolean z10) {
        this.f22478b = z10;
    }

    public int hashCode() {
        int hashCode = this.f22477a.hashCode() * 31;
        boolean z10 = this.f22478b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "ClientDevice(client=" + this.f22477a + ", isSelected=" + this.f22478b + ')';
    }
}
