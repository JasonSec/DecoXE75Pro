package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.AppCategoryTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00000\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;", "it", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;)Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getClientAppTrafficUsageInfoFromDevice$1 extends Lambda implements l<TrafficUsageClientInfoResult, TrafficUsageClientInfoResult> {
    final /* synthetic */ TrafficUsageClientInfoResult $cacheResult;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getClientAppTrafficUsageInfoFromDevice$1(TrafficUsageClientInfoResult trafficUsageClientInfoResult) {
        super(1);
        this.$cacheResult = trafficUsageClientInfoResult;
    }

    /* renamed from: a */
    public final TrafficUsageClientInfoResult invoke(@NotNull TrafficUsageClientInfoResult trafficUsageClientInfoResult) {
        f0.p(trafficUsageClientInfoResult, "it");
        this.$cacheResult.setSum(trafficUsageClientInfoResult.getSum());
        this.$cacheResult.setTrafficUsageDownload(trafficUsageClientInfoResult.getTrafficUsageDownload());
        this.$cacheResult.setTrafficUsageUpload(trafficUsageClientInfoResult.getTrafficUsageUpload());
        this.$cacheResult.setTotalTrafficUsedListDownload(trafficUsageClientInfoResult.getTotalTrafficUsedListDownload());
        this.$cacheResult.setTotalTrafficUsedListUpload(trafficUsageClientInfoResult.getTotalTrafficUsedListUpload());
        List<AppCategoryTrafficUsageBean> appTrafficUsageList = this.$cacheResult.getAppTrafficUsageList();
        List<AppCategoryTrafficUsageBean> appTrafficUsageList2 = trafficUsageClientInfoResult.getAppTrafficUsageList();
        f0.o(appTrafficUsageList2, "it.appTrafficUsageList");
        appTrafficUsageList.addAll(appTrafficUsageList2);
        List<AppCategoryTrafficUsageBean> categoryTrafficUsageList = this.$cacheResult.getCategoryTrafficUsageList();
        List<AppCategoryTrafficUsageBean> categoryTrafficUsageList2 = trafficUsageClientInfoResult.getCategoryTrafficUsageList();
        f0.o(categoryTrafficUsageList2, "it.categoryTrafficUsageList");
        categoryTrafficUsageList.addAll(categoryTrafficUsageList2);
        return this.$cacheResult;
    }
}
