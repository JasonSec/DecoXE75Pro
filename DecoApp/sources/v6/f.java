package v6;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0002HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lv6/f;", "", "", "a", "statisticsType", "b", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class f {
    @SerializedName("statistics_type")
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f35162a;

    public f(@NotNull String str) {
        f0.p(str, "statisticsType");
        this.f35162a = str;
    }

    public static /* synthetic */ f c(f fVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fVar.f35162a;
        }
        return fVar.b(str);
    }

    @NotNull
    public final String a() {
        return this.f35162a;
    }

    @NotNull
    public final f b(@NotNull String str) {
        f0.p(str, "statisticsType");
        return new f(str);
    }

    @NotNull
    public final String d() {
        return this.f35162a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && f0.g(this.f35162a, ((f) obj).f35162a);
    }

    public int hashCode() {
        return this.f35162a.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrafficUsageStatisticsAnalysisBean(statisticsType=" + this.f35162a + ')';
    }
}
