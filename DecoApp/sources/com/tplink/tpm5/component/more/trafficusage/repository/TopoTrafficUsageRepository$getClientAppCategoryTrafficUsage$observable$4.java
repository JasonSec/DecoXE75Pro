package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageClientInfoResult;)V"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$4 extends Lambda implements l<TrafficUsageClientInfoResult, d1> {
    final /* synthetic */ Ref.ObjectRef<TrafficUsageClientInfoResult> $cacheResult;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getClientAppCategoryTrafficUsage$observable$4(Ref.ObjectRef<TrafficUsageClientInfoResult> objectRef) {
        super(1);
        this.$cacheResult = objectRef;
    }

    public final void a(TrafficUsageClientInfoResult trafficUsageClientInfoResult) {
        Ref.ObjectRef<TrafficUsageClientInfoResult> objectRef = this.$cacheResult;
        f0.o(trafficUsageClientInfoResult, "it");
        objectRef.element = trafficUsageClientInfoResult;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((TrafficUsageClientInfoResult) obj);
        return d1.f92397a;
    }
}
