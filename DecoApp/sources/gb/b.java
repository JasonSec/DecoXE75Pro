package gb;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\u0004J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\u0004JL\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\u0004R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001a\u0010\u0004R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001b\u0010\u0004R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0004¨\u0006\u001f"}, d2 = {"Lgb/b;", "", "", "a", "()Ljava/lang/Long;", "b", "c", "d", "e", "bw", "minRtt", "pacingGain", "cwndGain", "elapsedTime", "f", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lgb/b;", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/Long;", "h", "k", "l", "i", "j", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @SerializedName("BW")
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Long f47782a;
    @SerializedName("MinRTT")
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Long f47783b;
    @SerializedName("PacingGain")
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Long f47784c;
    @SerializedName("CwndGain")
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Long f47785d;
    @SerializedName("ElapsedTime")
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final Long f47786e;

    public b(@Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Long l14) {
        this.f47782a = l10;
        this.f47783b = l11;
        this.f47784c = l12;
        this.f47785d = l13;
        this.f47786e = l14;
    }

    public static /* synthetic */ b g(b bVar, Long l10, Long l11, Long l12, Long l13, Long l14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = bVar.f47782a;
        }
        if ((i10 & 2) != 0) {
            l11 = bVar.f47783b;
        }
        Long l15 = l11;
        if ((i10 & 4) != 0) {
            l12 = bVar.f47784c;
        }
        Long l16 = l12;
        if ((i10 & 8) != 0) {
            l13 = bVar.f47785d;
        }
        Long l17 = l13;
        if ((i10 & 16) != 0) {
            l14 = bVar.f47786e;
        }
        return bVar.f(l10, l15, l16, l17, l14);
    }

    @Nullable
    public final Long a() {
        return this.f47782a;
    }

    @Nullable
    public final Long b() {
        return this.f47783b;
    }

    @Nullable
    public final Long c() {
        return this.f47784c;
    }

    @Nullable
    public final Long d() {
        return this.f47785d;
    }

    @Nullable
    public final Long e() {
        return this.f47786e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f47782a, bVar.f47782a) && f0.g(this.f47783b, bVar.f47783b) && f0.g(this.f47784c, bVar.f47784c) && f0.g(this.f47785d, bVar.f47785d) && f0.g(this.f47786e, bVar.f47786e);
    }

    @NotNull
    public final b f(@Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Long l14) {
        return new b(l10, l11, l12, l13, l14);
    }

    @Nullable
    public final Long h() {
        return this.f47782a;
    }

    public int hashCode() {
        Long l10 = this.f47782a;
        int i10 = 0;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f47783b;
        int hashCode2 = (hashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f47784c;
        int hashCode3 = (hashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.f47785d;
        int hashCode4 = (hashCode3 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.f47786e;
        if (l14 != null) {
            i10 = l14.hashCode();
        }
        return hashCode4 + i10;
    }

    @Nullable
    public final Long i() {
        return this.f47785d;
    }

    @Nullable
    public final Long j() {
        return this.f47786e;
    }

    @Nullable
    public final Long k() {
        return this.f47783b;
    }

    @Nullable
    public final Long l() {
        return this.f47784c;
    }

    @NotNull
    public String toString() {
        return "BBRInfo(bw=" + this.f47782a + ", minRtt=" + this.f47783b + ", pacingGain=" + this.f47784c + ", cwndGain=" + this.f47785d + ", elapsedTime=" + this.f47786e + ')';
    }
}
