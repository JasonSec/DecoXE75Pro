package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import gm.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;)V"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$2 extends Lambda implements l<TrafficUsageClientInfoResult, d1> {
    final /* synthetic */ String $mac;
    final /* synthetic */ TopoTrafficUsageRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$2(TopoTrafficUsageRepository topoTrafficUsageRepository, String str) {
        super(1);
        this.this$0 = topoTrafficUsageRepository;
        this.$mac = str;
    }

    public final void a(TrafficUsageClientInfoResult trafficUsageClientInfoResult) {
        Map E0 = this.this$0.f65462n;
        String str = this.$mac;
        f0.o(trafficUsageClientInfoResult, "it");
        E0.put(str, trafficUsageClientInfoResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((TrafficUsageClientInfoResult) obj);
        return d1.f92397a;
    }
}
