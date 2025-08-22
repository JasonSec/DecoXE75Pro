package w5;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003J7\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u001a¨\u0006\u001f"}, d2 = {"Lw5/b;", "", "", "a", "", "b", "c", "d", "enable", "ipAddress", "mac", "mode", "e", "toString", "", "hashCode", "other", "equals", "Z", "g", "()Z", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "i", "k", "(Ljava/lang/String;)V", "j", "l", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f35194a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f35195b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f35196c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f35197d;

    public b(boolean z10, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f35194a = z10;
        this.f35195b = str;
        this.f35196c = str2;
        this.f35197d = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(boolean z10, String str, String str2, String str3, int i10, u uVar) {
        this(z10, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ b f(b bVar, boolean z10, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = bVar.f35194a;
        }
        if ((i10 & 2) != 0) {
            str = bVar.f35195b;
        }
        if ((i10 & 4) != 0) {
            str2 = bVar.f35196c;
        }
        if ((i10 & 8) != 0) {
            str3 = bVar.f35197d;
        }
        return bVar.e(z10, str, str2, str3);
    }

    public final boolean a() {
        return this.f35194a;
    }

    @Nullable
    public final String b() {
        return this.f35195b;
    }

    @Nullable
    public final String c() {
        return this.f35196c;
    }

    @Nullable
    public final String d() {
        return this.f35197d;
    }

    @NotNull
    public final b e(boolean z10, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new b(z10, str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f35194a == bVar.f35194a && f0.g(this.f35195b, bVar.f35195b) && f0.g(this.f35196c, bVar.f35196c) && f0.g(this.f35197d, bVar.f35197d);
    }

    public final boolean g() {
        return this.f35194a;
    }

    @Nullable
    public final String h() {
        return this.f35195b;
    }

    public int hashCode() {
        boolean z10 = this.f35194a;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        String str = this.f35195b;
        int i11 = 0;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f35196c;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35197d;
        if (str3 != null) {
            i11 = str3.hashCode();
        }
        return hashCode2 + i11;
    }

    @Nullable
    public final String i() {
        return this.f35196c;
    }

    @Nullable
    public final String j() {
        return this.f35197d;
    }

    public final void k(@Nullable String str) {
        this.f35196c = str;
    }

    public final void l(@Nullable String str) {
        this.f35197d = str;
    }

    @NotNull
    public String toString() {
        return "DmzSettingInfo(enable=" + this.f35194a + ", ipAddress=" + this.f35195b + ", mac=" + this.f35196c + ", mode=" + this.f35197d + ')';
    }
}
