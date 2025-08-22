package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "it", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getTrafficUsageInfo$observable$3 extends Lambda implements l<TrafficUsageInfoResult, e0<? extends TrafficUsageInfoResult>> {
    final /* synthetic */ Long $endDate;
    final /* synthetic */ String $periodMode;
    final /* synthetic */ long $startDate;
    final /* synthetic */ TopoTrafficUsageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getTrafficUsageInfo$observable$3(TopoTrafficUsageRepository topoTrafficUsageRepository, String str, long j10, Long l10) {
        super(1);
        this.this$0 = topoTrafficUsageRepository;
        this.$periodMode = str;
        this.$startDate = j10;
        this.$endDate = l10;
    }

    /* renamed from: a */
    public final e0<? extends TrafficUsageInfoResult> invoke(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
        f0.p(trafficUsageInfoResult, "it");
        return trafficUsageInfoResult.getClientTrafficUsageList().isEmpty() ? this.this$0.H1(this.$periodMode, this.$startDate, this.$endDate, false).subscribeOn(b.e()) : z.just(trafficUsageInfoResult);
    }
}
