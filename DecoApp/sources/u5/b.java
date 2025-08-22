package u5;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lu5/b;", "", "", "a", "b", "isInDSLite", "isInV6PlusOrOcn", "c", "", "toString", "", "hashCode", "other", "equals", "Z", "e", "()Z", "g", "(Z)V", "f", "h", "<init>", "(ZZ)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f35086a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f35087b;

    public b() {
        this(false, false, 3, (u) null);
    }

    public b(boolean z10, boolean z11) {
        this.f35086a = z10;
        this.f35087b = z11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(boolean z10, boolean z11, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }

    public static /* synthetic */ b d(b bVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = bVar.f35086a;
        }
        if ((i10 & 2) != 0) {
            z11 = bVar.f35087b;
        }
        return bVar.c(z10, z11);
    }

    public final boolean a() {
        return this.f35086a;
    }

    public final boolean b() {
        return this.f35087b;
    }

    @NotNull
    public final b c(boolean z10, boolean z11) {
        return new b(z10, z11);
    }

    public final boolean e() {
        return this.f35086a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f35086a == bVar.f35086a && this.f35087b == bVar.f35087b;
    }

    public final boolean f() {
        return this.f35087b;
    }

    public final void g(boolean z10) {
        this.f35086a = z10;
    }

    public final void h(boolean z10) {
        this.f35087b = z10;
    }

    public int hashCode() {
        boolean z10 = this.f35086a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f35087b;
        if (!z12) {
            z11 = z12;
        }
        return i10 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "DialingRestrictionBean(isInDSLite=" + this.f35086a + ", isInV6PlusOrOcn=" + this.f35087b + ')';
    }
}
