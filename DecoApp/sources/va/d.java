package va;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0019"}, d2 = {"Lva/d;", "", "", "a", "", "b", "c", "ipAddress", "bleConnectionId", "errorMsg", "d", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "I", "f", "()I", "g", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "matter_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f52649a;

    /* renamed from: b  reason: collision with root package name */
    private final int f52650b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f52651c;

    public d(@Nullable String str, int i10, @Nullable String str2) {
        this.f52649a = str;
        this.f52650b = i10;
        this.f52651c = str2;
    }

    public static /* synthetic */ d e(d dVar, String str, int i10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = dVar.f52649a;
        }
        if ((i11 & 2) != 0) {
            i10 = dVar.f52650b;
        }
        if ((i11 & 4) != 0) {
            str2 = dVar.f52651c;
        }
        return dVar.d(str, i10, str2);
    }

    @Nullable
    public final String a() {
        return this.f52649a;
    }

    public final int b() {
        return this.f52650b;
    }

    @Nullable
    public final String c() {
        return this.f52651c;
    }

    @NotNull
    public final d d(@Nullable String str, int i10, @Nullable String str2) {
        return new d(str, i10, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f52649a, dVar.f52649a) && this.f52650b == dVar.f52650b && f0.g(this.f52651c, dVar.f52651c);
    }

    public final int f() {
        return this.f52650b;
    }

    @Nullable
    public final String g() {
        return this.f52651c;
    }

    @Nullable
    public final String h() {
        return this.f52649a;
    }

    public int hashCode() {
        String str = this.f52649a;
        int i10 = 0;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f52650b)) * 31;
        String str2 = this.f52651c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "MatterDeviceFindResult(ipAddress=" + this.f52649a + ", bleConnectionId=" + this.f52650b + ", errorMsg=" + this.f52651c + ')';
    }
}
