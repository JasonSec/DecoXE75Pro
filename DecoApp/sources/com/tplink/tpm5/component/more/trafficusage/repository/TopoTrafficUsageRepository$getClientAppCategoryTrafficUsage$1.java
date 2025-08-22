package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import ni.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;", "it", "Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;)Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$1 extends Lambda implements l<TrafficUsageClientInfoResult, DetailTrafficUsageBean> {
    final /* synthetic */ TopoTrafficUsageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$1(TopoTrafficUsageRepository topoTrafficUsageRepository) {
        super(1);
        this.this$0 = topoTrafficUsageRepository;
    }

    /* renamed from: a */
    public final DetailTrafficUsageBean invoke(@NotNull TrafficUsageClientInfoResult trafficUsageClientInfoResult) {
        f0.p(trafficUsageClientInfoResult, "it");
        Map<Integer, String> C0 = this.this$0.t1().C0();
        f0.o(C0, "familyCareRepository.dpiAppIconMap");
        Map<Integer, Map<String, String>> G0 = this.this$0.t1().G0();
        f0.o(G0, "familyCareRepository.dpiAppNameMap");
        return a.e(trafficUsageClientInfoResult, C0, G0);
    }
}
