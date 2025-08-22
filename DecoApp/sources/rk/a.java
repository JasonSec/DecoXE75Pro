package rk;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lrk/a;", "", "", "a", "b", "", "c", "()Ljava/lang/Long;", "currentPackageMd5", "downloadPackageMd5", "downloadStartTime", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lrk/a;", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "i", "(Ljava/lang/String;)V", "g", "j", "Ljava/lang/Long;", "h", "k", "(Ljava/lang/Long;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f87337a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f87338b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Long f87339c;

    public a() {
        this((String) null, (String) null, (Long) null, 7, (u) null);
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable Long l10) {
        this.f87337a = str;
        this.f87338b = str2;
        this.f87339c = l10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, Long l10, int i10, u uVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : l10);
    }

    public static /* synthetic */ a e(a aVar, String str, String str2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f87337a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f87338b;
        }
        if ((i10 & 4) != 0) {
            l10 = aVar.f87339c;
        }
        return aVar.d(str, str2, l10);
    }

    @Nullable
    public final String a() {
        return this.f87337a;
    }

    @Nullable
    public final String b() {
        return this.f87338b;
    }

    @Nullable
    public final Long c() {
        return this.f87339c;
    }

    @NotNull
    public final a d(@Nullable String str, @Nullable String str2, @Nullable Long l10) {
        return new a(str, str2, l10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f87337a, aVar.f87337a) && f0.g(this.f87338b, aVar.f87338b) && f0.g(this.f87339c, aVar.f87339c);
    }

    @Nullable
    public final String f() {
        return this.f87337a;
    }

    @Nullable
    public final String g() {
        return this.f87338b;
    }

    @Nullable
    public final Long h() {
        return this.f87339c;
    }

    public int hashCode() {
        String str = this.f87337a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f87338b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.f87339c;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void i(@Nullable String str) {
        this.f87337a = str;
    }

    public final void j(@Nullable String str) {
        this.f87338b = str;
    }

    public final void k(@Nullable Long l10) {
        this.f87339c = l10;
    }

    @NotNull
    public String toString() {
        return "TPResourceConfigDM(currentPackageMd5=" + this.f87337a + ", downloadPackageMd5=" + this.f87338b + ", downloadStartTime=" + this.f87339c + ')';
    }
}
