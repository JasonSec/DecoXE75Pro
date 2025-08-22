package h4;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006\u001b"}, d2 = {"Lh4/a;", "", "", "a", "b", "c", "enable", "lanPing", "wanPing", "d", "", "toString", "", "hashCode", "other", "equals", "Z", "f", "()Z", "i", "(Z)V", "g", "j", "h", "k", "<init>", "(ZZZ)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f33150a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f33151b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f33152c;

    public a() {
        this(false, false, false, 7, (u) null);
    }

    public a(boolean z10, boolean z11, boolean z12) {
        this.f33150a = z10;
        this.f33151b = z11;
        this.f33152c = z12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(boolean z10, boolean z11, boolean z12, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12);
    }

    public static /* synthetic */ a e(a aVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f33150a;
        }
        if ((i10 & 2) != 0) {
            z11 = aVar.f33151b;
        }
        if ((i10 & 4) != 0) {
            z12 = aVar.f33152c;
        }
        return aVar.d(z10, z11, z12);
    }

    public final boolean a() {
        return this.f33150a;
    }

    public final boolean b() {
        return this.f33151b;
    }

    public final boolean c() {
        return this.f33152c;
    }

    @NotNull
    public final a d(boolean z10, boolean z11, boolean z12) {
        return new a(z10, z11, z12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33150a == aVar.f33150a && this.f33151b == aVar.f33151b && this.f33152c == aVar.f33152c;
    }

    public final boolean f() {
        return this.f33150a;
    }

    public final boolean g() {
        return this.f33151b;
    }

    public final boolean h() {
        return this.f33152c;
    }

    public int hashCode() {
        boolean z10 = this.f33150a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f33151b;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.f33152c;
        if (!z13) {
            z11 = z13;
        }
        return i11 + (z11 ? 1 : 0);
    }

    public final void i(boolean z10) {
        this.f33150a = z10;
    }

    public final void j(boolean z10) {
        this.f33151b = z10;
    }

    public final void k(boolean z10) {
        this.f33152c = z10;
    }

    @NotNull
    public String toString() {
        return "FirewallInfo(enable=" + this.f33150a + ", lanPing=" + this.f33151b + ", wanPing=" + this.f33152c + ')';
    }
}
