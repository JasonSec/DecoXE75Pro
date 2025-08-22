package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import gm.l;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00000\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "it", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;)Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$2 extends Lambda implements l<TrafficUsageInfoResult, TrafficUsageInfoResult> {
    final /* synthetic */ TrafficUsageInfoResult $cacheResult;
    final /* synthetic */ AtomicInteger $index;
    final /* synthetic */ AtomicBoolean $isGetMore;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$2(TrafficUsageInfoResult trafficUsageInfoResult, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean) {
        super(1);
        this.$cacheResult = trafficUsageInfoResult;
        this.$index = atomicInteger;
        this.$isGetMore = atomicBoolean;
    }

    /* renamed from: a */
    public final TrafficUsageInfoResult invoke(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
        f0.p(trafficUsageInfoResult, "it");
        this.$cacheResult.setTotalTrafficUsageDownload(trafficUsageInfoResult.getTotalTrafficUsageDownload());
        this.$cacheResult.setTotalTrafficUsageUpload(trafficUsageInfoResult.getTotalTrafficUsageUpload());
        this.$cacheResult.setTotalTrafficUsedListDownload(trafficUsageInfoResult.getTotalTrafficUsedListDownload());
        this.$cacheResult.setTotalTrafficUsedListUpload(trafficUsageInfoResult.getTotalTrafficUsedListUpload());
        List<ClientTrafficUsageBean> clientTrafficUsageList = this.$cacheResult.getClientTrafficUsageList();
        List<ClientTrafficUsageBean> clientTrafficUsageList2 = trafficUsageInfoResult.getClientTrafficUsageList();
        f0.o(clientTrafficUsageList2, "it.clientTrafficUsageList");
        clientTrafficUsageList.addAll(clientTrafficUsageList2);
        this.$index.getAndIncrement();
        if (this.$index.get() * 16 >= trafficUsageInfoResult.getSum()) {
            this.$isGetMore.set(false);
        }
        return this.$cacheResult;
    }
}
