package gb;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J1\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u001a"}, d2 = {"Lgb/k;", "", "", "a", "b", "c", "d", "ndt7DownloadWS", "ndt7UploadWS", "ndt7DownloadWSS", "ndt7UploadWSS", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "i", "h", "j", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class k {
    @SerializedName("ws:///ndt/v7/download")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f47832a;
    @SerializedName("ws:///ndt/v7/upload")
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f47833b;
    @SerializedName("wss:///ndt/v7/download")
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f47834c;
    @SerializedName("wss:///ndt/v7/upload")
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f47835d;

    public k(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "ndt7DownloadWS");
        f0.p(str2, "ndt7UploadWS");
        f0.p(str3, "ndt7DownloadWSS");
        f0.p(str4, "ndt7UploadWSS");
        this.f47832a = str;
        this.f47833b = str2;
        this.f47834c = str3;
        this.f47835d = str4;
    }

    public static /* synthetic */ k f(k kVar, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = kVar.f47832a;
        }
        if ((i10 & 2) != 0) {
            str2 = kVar.f47833b;
        }
        if ((i10 & 4) != 0) {
            str3 = kVar.f47834c;
        }
        if ((i10 & 8) != 0) {
            str4 = kVar.f47835d;
        }
        return kVar.e(str, str2, str3, str4);
    }

    @NotNull
    public final String a() {
        return this.f47832a;
    }

    @NotNull
    public final String b() {
        return this.f47833b;
    }

    @NotNull
    public final String c() {
        return this.f47834c;
    }

    @NotNull
    public final String d() {
        return this.f47835d;
    }

    @NotNull
    public final k e(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "ndt7DownloadWS");
        f0.p(str2, "ndt7UploadWS");
        f0.p(str3, "ndt7DownloadWSS");
        f0.p(str4, "ndt7UploadWSS");
        return new k(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return f0.g(this.f47832a, kVar.f47832a) && f0.g(this.f47833b, kVar.f47833b) && f0.g(this.f47834c, kVar.f47834c) && f0.g(this.f47835d, kVar.f47835d);
    }

    @NotNull
    public final String g() {
        return this.f47832a;
    }

    @NotNull
    public final String h() {
        return this.f47834c;
    }

    public int hashCode() {
        return (((((this.f47832a.hashCode() * 31) + this.f47833b.hashCode()) * 31) + this.f47834c.hashCode()) * 31) + this.f47835d.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f47833b;
    }

    @NotNull
    public final String j() {
        return this.f47835d;
    }

    @NotNull
    public String toString() {
        return "Urls(ndt7DownloadWS=" + this.f47832a + ", ndt7UploadWS=" + this.f47833b + ", ndt7DownloadWSS=" + this.f47834c + ", ndt7UploadWSS=" + this.f47835d + ')';
    }
}
