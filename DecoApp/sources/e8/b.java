package e8;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Le8/b;", "", "", "a", "b", "", "c", "protocolType", "protocolEnum", "isSelected", "d", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "f", "Z", "h", "()Z", "i", "(Z)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33100a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f33101b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f33102c;

    public b(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "protocolType");
        f0.p(str2, "protocolEnum");
        this.f33100a = str;
        this.f33101b = str2;
        this.f33102c = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, String str2, boolean z10, int i10, u uVar) {
        this(str, str2, (i10 & 4) != 0 ? false : z10);
    }

    public static /* synthetic */ b e(b bVar, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f33100a;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.f33101b;
        }
        if ((i10 & 4) != 0) {
            z10 = bVar.f33102c;
        }
        return bVar.d(str, str2, z10);
    }

    @NotNull
    public final String a() {
        return this.f33100a;
    }

    @NotNull
    public final String b() {
        return this.f33101b;
    }

    public final boolean c() {
        return this.f33102c;
    }

    @NotNull
    public final b d(@NotNull String str, @NotNull String str2, boolean z10) {
        f0.p(str, "protocolType");
        f0.p(str2, "protocolEnum");
        return new b(str, str2, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f33100a, bVar.f33100a) && f0.g(this.f33101b, bVar.f33101b) && this.f33102c == bVar.f33102c;
    }

    @NotNull
    public final String f() {
        return this.f33101b;
    }

    @NotNull
    public final String g() {
        return this.f33100a;
    }

    public final boolean h() {
        return this.f33102c;
    }

    public int hashCode() {
        int hashCode = ((this.f33100a.hashCode() * 31) + this.f33101b.hashCode()) * 31;
        boolean z10 = this.f33102c;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final void i(boolean z10) {
        this.f33102c = z10;
    }

    @NotNull
    public String toString() {
        return "PortTriggeringProtocolBean(protocolType=" + this.f33100a + ", protocolEnum=" + this.f33101b + ", isSelected=" + this.f33102c + ')';
    }
}
