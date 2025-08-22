package e8;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Le8/c;", "", "", "a", "", "b", "serviceType", "isSelected", "c", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "Z", "f", "()Z", "g", "(Z)V", "<init>", "(Ljava/lang/String;Z)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f33103a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f33104b;

    public c(@NotNull String str, boolean z10) {
        f0.p(str, "serviceType");
        this.f33103a = str;
        this.f33104b = z10;
    }

    public static /* synthetic */ c d(c cVar, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f33103a;
        }
        if ((i10 & 2) != 0) {
            z10 = cVar.f33104b;
        }
        return cVar.c(str, z10);
    }

    @NotNull
    public final String a() {
        return this.f33103a;
    }

    public final boolean b() {
        return this.f33104b;
    }

    @NotNull
    public final c c(@NotNull String str, boolean z10) {
        f0.p(str, "serviceType");
        return new c(str, z10);
    }

    @NotNull
    public final String e() {
        return this.f33103a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f33103a, cVar.f33103a) && this.f33104b == cVar.f33104b;
    }

    public final boolean f() {
        return this.f33104b;
    }

    public final void g(boolean z10) {
        this.f33104b = z10;
    }

    public final void h(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f33103a = str;
    }

    public int hashCode() {
        int hashCode = this.f33103a.hashCode() * 31;
        boolean z10 = this.f33104b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "PortTriggeringServiceBean(serviceType=" + this.f33103a + ", isSelected=" + this.f33104b + ')';
    }
}
