package ia;

import com.tplink.nbu.bean.traffic.TrafficResult;
import com.tplink.nbu.bean.traffic.TrafficUsageDetailResult;
import com.tplink.nbu.bean.traffic.TrafficUsageResult;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Je\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0013JU\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00100\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lia/a;", "", "", "periodMode", "", "startTime", "endTime", "deviceId", "groupId", "sortType", "", "startIndex", "pageSize", "", "isIncludeTotalTrafficUsage", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/traffic/TrafficResult;", "Lcom/tplink/nbu/bean/traffic/TrafficUsageResult;", "Z1", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)Lio/reactivex/z;", "dataType", "mac", "Lcom/tplink/nbu/bean/traffic/TrafficUsageDetailResult;", "u0", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/z;", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    z<TrafficResult<TrafficUsageResult>> Z1(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i10, int i11, boolean z10);

    @NotNull
    z<TrafficResult<TrafficUsageDetailResult>> u0(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5);
}
