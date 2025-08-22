package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "cloudRequest", "Lio/reactivex/e0;", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "kotlin.jvm.PlatformType", "a", "(Z)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getTrafficUsageInfoRemote$1 extends Lambda implements l<Boolean, e0<? extends TrafficUsageInfoResult>> {
    final /* synthetic */ Long $endDate;
    final /* synthetic */ String $periodMode;
    final /* synthetic */ long $startDate;
    final /* synthetic */ TopoTrafficUsageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getTrafficUsageInfoRemote$1(TopoTrafficUsageRepository topoTrafficUsageRepository, String str, long j10, Long l10) {
        super(1);
        this.this$0 = topoTrafficUsageRepository;
        this.$periodMode = str;
        this.$startDate = j10;
        this.$endDate = l10;
    }

    public final e0<? extends TrafficUsageInfoResult> a(boolean z10) {
        return z10 ? this.this$0.D1(this.$periodMode, this.$startDate, this.$endDate).onErrorResumeNext(this.this$0.J1().E(this.$periodMode, Long.valueOf(this.$startDate), this.$endDate)) : this.this$0.J1().E(this.$periodMode, Long.valueOf(this.$startDate), this.$endDate);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Boolean) obj).booleanValue());
    }
}
