package n4;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Ln4/a;", "", "", "a", "", "b", "Ln4/b;", "c", "isEnable", "rebootTime", "repeatRule", "d", "", "toString", "hashCode", "other", "equals", "Z", "h", "()Z", "i", "(Z)V", "I", "f", "()I", "j", "(I)V", "Ln4/b;", "g", "()Ln4/b;", "k", "(Ln4/b;)V", "<init>", "(ZILn4/b;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f33820a;

    /* renamed from: b  reason: collision with root package name */
    private int f33821b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private b f33822c;

    public a(boolean z10, int i10, @NotNull b bVar) {
        f0.p(bVar, "repeatRule");
        this.f33820a = z10;
        this.f33821b = i10;
        this.f33822c = bVar;
    }

    public static /* synthetic */ a e(a aVar, boolean z10, int i10, b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = aVar.f33820a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f33821b;
        }
        if ((i11 & 4) != 0) {
            bVar = aVar.f33822c;
        }
        return aVar.d(z10, i10, bVar);
    }

    public final boolean a() {
        return this.f33820a;
    }

    public final int b() {
        return this.f33821b;
    }

    @NotNull
    public final b c() {
        return this.f33822c;
    }

    @NotNull
    public final a d(boolean z10, int i10, @NotNull b bVar) {
        f0.p(bVar, "repeatRule");
        return new a(z10, i10, bVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33820a == aVar.f33820a && this.f33821b == aVar.f33821b && f0.g(this.f33822c, aVar.f33822c);
    }

    public final int f() {
        return this.f33821b;
    }

    @NotNull
    public final b g() {
        return this.f33822c;
    }

    public final boolean h() {
        return this.f33820a;
    }

    public int hashCode() {
        boolean z10 = this.f33820a;
        if (z10) {
            z10 = true;
        }
        return ((((z10 ? 1 : 0) * true) + Integer.hashCode(this.f33821b)) * 31) + this.f33822c.hashCode();
    }

    public final void i(boolean z10) {
        this.f33820a = z10;
    }

    public final void j(int i10) {
        this.f33821b = i10;
    }

    public final void k(@NotNull b bVar) {
        f0.p(bVar, "<set-?>");
        this.f33822c = bVar;
    }

    @NotNull
    public String toString() {
        return "RebootScheduleBean(isEnable=" + this.f33820a + ", rebootTime=" + this.f33821b + ", repeatRule=" + this.f33822c + ')';
    }
}
