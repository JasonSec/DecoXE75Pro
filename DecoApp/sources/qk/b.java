package qk;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\t\u001a\u00020\u0007HÆ\u0003J1\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001e¨\u0006#"}, d2 = {"Lqk/b;", "", "", "k", "", "a", "b", "", "c", "d", "packageName", "packageMD5", "mTotalBytes", "mReceivedBytes", "e", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "i", "n", "I", "h", "()I", "m", "(I)V", "g", "l", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f87315a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f87316b;

    /* renamed from: c  reason: collision with root package name */
    private int f87317c;

    /* renamed from: d  reason: collision with root package name */
    private int f87318d;

    public b(@NotNull String str, @NotNull String str2, int i10, int i11) {
        f0.p(str, "packageName");
        f0.p(str2, "packageMD5");
        this.f87315a = str;
        this.f87316b = str2;
        this.f87317c = i10;
        this.f87318d = i11;
    }

    public static /* synthetic */ b f(b bVar, String str, String str2, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = bVar.f87315a;
        }
        if ((i12 & 2) != 0) {
            str2 = bVar.f87316b;
        }
        if ((i12 & 4) != 0) {
            i10 = bVar.f87317c;
        }
        if ((i12 & 8) != 0) {
            i11 = bVar.f87318d;
        }
        return bVar.e(str, str2, i10, i11);
    }

    @NotNull
    public final String a() {
        return this.f87315a;
    }

    @NotNull
    public final String b() {
        return this.f87316b;
    }

    public final int c() {
        return this.f87317c;
    }

    public final int d() {
        return this.f87318d;
    }

    @NotNull
    public final b e(@NotNull String str, @NotNull String str2, int i10, int i11) {
        f0.p(str, "packageName");
        f0.p(str2, "packageMD5");
        return new b(str, str2, i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f87315a, bVar.f87315a) && f0.g(this.f87316b, bVar.f87316b) && this.f87317c == bVar.f87317c && this.f87318d == bVar.f87318d;
    }

    public final int g() {
        return this.f87318d;
    }

    public final int h() {
        return this.f87317c;
    }

    public int hashCode() {
        return (((((this.f87315a.hashCode() * 31) + this.f87316b.hashCode()) * 31) + Integer.hashCode(this.f87317c)) * 31) + Integer.hashCode(this.f87318d);
    }

    @NotNull
    public final String i() {
        return this.f87316b;
    }

    @NotNull
    public final String j() {
        return this.f87315a;
    }

    public final boolean k() {
        int i10 = this.f87318d;
        return i10 > 0 && this.f87317c == i10;
    }

    public final void l(int i10) {
        this.f87318d = i10;
    }

    public final void m(int i10) {
        this.f87317c = i10;
    }

    public final void n(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f87316b = str;
    }

    public final void o(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f87315a = str;
    }

    @NotNull
    public String toString() {
        return "PackageDownloadProgress(packageName=" + this.f87315a + ", packageMD5=" + this.f87316b + ", mTotalBytes=" + this.f87317c + ", mReceivedBytes=" + this.f87318d + ')';
    }
}
