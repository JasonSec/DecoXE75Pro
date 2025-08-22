package ba;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0019"}, d2 = {"Lba/a;", "", "", "a", "", "b", "c", "mfaCode", "mfaType", "mfaProcessId", "d", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "I", "h", "()I", "g", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f35573a;

    /* renamed from: b  reason: collision with root package name */
    private final int f35574b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f35575c;

    public a(@NotNull String str, int i10, @NotNull String str2) {
        f0.p(str, "mfaCode");
        f0.p(str2, "mfaProcessId");
        this.f35573a = str;
        this.f35574b = i10;
        this.f35575c = str2;
    }

    public static /* synthetic */ a e(a aVar, String str, int i10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aVar.f35573a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f35574b;
        }
        if ((i11 & 4) != 0) {
            str2 = aVar.f35575c;
        }
        return aVar.d(str, i10, str2);
    }

    @NotNull
    public final String a() {
        return this.f35573a;
    }

    public final int b() {
        return this.f35574b;
    }

    @NotNull
    public final String c() {
        return this.f35575c;
    }

    @NotNull
    public final a d(@NotNull String str, int i10, @NotNull String str2) {
        f0.p(str, "mfaCode");
        f0.p(str2, "mfaProcessId");
        return new a(str, i10, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f35573a, aVar.f35573a) && this.f35574b == aVar.f35574b && f0.g(this.f35575c, aVar.f35575c);
    }

    @NotNull
    public final String f() {
        return this.f35573a;
    }

    @NotNull
    public final String g() {
        return this.f35575c;
    }

    public final int h() {
        return this.f35574b;
    }

    public int hashCode() {
        return (((this.f35573a.hashCode() * 31) + Integer.hashCode(this.f35574b)) * 31) + this.f35575c.hashCode();
    }

    @NotNull
    public String toString() {
        return "MfaMetadata(mfaCode=" + this.f35573a + ", mfaType=" + this.f35574b + ", mfaProcessId=" + this.f35575c + ')';
    }
}
