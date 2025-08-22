package com.tplink.apps.network.cloud.nbu.repo.trafficusage;

import ae.n;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.nbu.bean.traffic.TrafficResult;
import com.tplink.nbu.bean.traffic.TrafficUsageDetailParams;
import com.tplink.nbu.bean.traffic.TrafficUsageDetailResult;
import com.tplink.nbu.bean.traffic.TrafficUsagePageParams;
import com.tplink.nbu.bean.traffic.TrafficUsageParams;
import com.tplink.nbu.bean.traffic.TrafficUsagePeriodParams;
import com.tplink.nbu.bean.traffic.TrafficUsageResult;
import io.reactivex.z;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import org.apache.commons.codec.language.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B\u0017\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012Je\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJU\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001b0\u001a2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u00063"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/trafficusage/NbuTrafficUsageIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lia/a;", "", "M2", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "", "value", "Lkotlin/d1;", "K2", "periodMode", "", "startTime", "endTime", "Lcom/tplink/nbu/bean/traffic/TrafficUsagePeriodParams;", "L2", "(Ljava/lang/String;JLjava/lang/Long;)Lcom/tplink/nbu/bean/traffic/TrafficUsagePeriodParams;", "deviceId", "groupId", "sortType", "startIndex", "pageSize", "", "isIncludeTotalTrafficUsage", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/traffic/TrafficResult;", "Lcom/tplink/nbu/bean/traffic/TrafficUsageResult;", "Z1", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)Lio/reactivex/z;", "dataType", "mac", "Lcom/tplink/nbu/bean/traffic/TrafficUsageDetailResult;", "u0", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/z;", "Lae/n;", "e", "Lae/n;", "mTrafficApi", "f", "Ljava/lang/String;", "mTrafficUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "g", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class NbuTrafficUsageIntegratedRepository extends AbstractNbuCloudStoreRepository implements ia.a {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f44084g = new a((u) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f44085h = "nbu_router_server_cloud_url";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f44086i = "yyyy-MM-dd";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final n f44087e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f44088f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/trafficusage/NbuTrafficUsageIntegratedRepository$a;", "", "", "NBU_ROUTER_SERVER_CLOUD_URL", "Ljava/lang/String;", "TRAFFIC_USAGE_INFO_DATE_FORMAT", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuTrafficUsageIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudStore");
        Object m10 = this.f57358a.m(n.class);
        f0.o(m10, "mNbuCloudClient.create(TrafficApi::class.java)");
        this.f44087e = (n) m10;
        String str = this.mAccountContext.i().i().get("nbu_router_server_cloud_url");
        this.f44088f = (String) (str == null ? "" : str);
    }

    private final void K2(StringBuilder sb2, int i10) {
        String valueOf = String.valueOf(i10);
        int length = 2 - valueOf.length();
        for (int i11 = 0; i11 < length; i11++) {
            sb2.append('0');
        }
        sb2.append(valueOf);
    }

    private final TrafficUsagePeriodParams L2(String str, long j10, Long l10) {
        Date date;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        TrafficUsagePeriodParams trafficUsagePeriodParams = new TrafficUsagePeriodParams();
        trafficUsagePeriodParams.setPeriodType(str);
        trafficUsagePeriodParams.setStartDate(simpleDateFormat.format(new Date(j10)));
        if (f0.g("daily", str)) {
            date = new Date(j10);
        } else {
            date = new Date(l10 != null ? l10.longValue() : System.currentTimeMillis());
        }
        trafficUsagePeriodParams.setEndDate(simpleDateFormat.format(date));
        return trafficUsagePeriodParams;
    }

    private final String M2() {
        char c10;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset();
        if (timeZone.useDaylightTime()) {
            rawOffset += timeZone.getDSTSavings();
        }
        int i10 = rawOffset / 60000;
        if (i10 < 0) {
            i10 = -i10;
            c10 = l.f94698d;
        } else {
            c10 = '+';
        }
        StringBuilder sb2 = new StringBuilder(9);
        sb2.append("GMT");
        sb2.append(c10);
        K2(sb2, i10 / 60);
        sb2.append(':');
        K2(sb2, i10 % 60);
        String sb3 = sb2.toString();
        f0.o(sb3, "builder.toString()");
        return sb3;
    }

    @NotNull
    public z<TrafficResult<TrafficUsageResult>> Z1(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i10, int i11, boolean z10) {
        String str5 = str;
        f0.p(str, "periodMode");
        String str6 = str2;
        f0.p(str6, "deviceId");
        String str7 = str3;
        f0.p(str7, "groupId");
        String str8 = str4;
        f0.p(str8, "sortType");
        z<TrafficResult<TrafficUsageResult>> b10 = this.f44087e.b(this.f44088f, new TrafficUsageParams(str6, str7, str8, M2(), z10, L2(str, j10, l10), new TrafficUsagePageParams(i10, i11)));
        f0.o(b10, "mTrafficApi.getTrafficUs…)\n            )\n        )");
        return b10;
    }

    @NotNull
    public z<TrafficResult<TrafficUsageDetailResult>> u0(@NotNull String str, long j10, @Nullable Long l10, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        String str6 = str;
        f0.p(str, "periodMode");
        String str7 = str2;
        f0.p(str7, "deviceId");
        String str8 = str3;
        f0.p(str8, "groupId");
        String str9 = str4;
        f0.p(str9, "dataType");
        String str10 = str5;
        f0.p(str10, "mac");
        z<TrafficResult<TrafficUsageDetailResult>> a10 = this.f44087e.a(this.f44088f, new TrafficUsageDetailParams(str7, str10, str8, str9, M2(), L2(str, j10, l10)));
        f0.o(a10, "mTrafficApi.getTrafficUs…)\n            )\n        )");
        return a10;
    }
}
