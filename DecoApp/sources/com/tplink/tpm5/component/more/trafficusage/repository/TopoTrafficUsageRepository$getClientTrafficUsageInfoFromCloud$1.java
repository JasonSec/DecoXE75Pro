package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.nbu.bean.traffic.TrafficResult;
import com.tplink.nbu.bean.traffic.TrafficUsageDetailResult;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import ni.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/traffic/TrafficResult;", "Lcom/tplink/nbu/bean/traffic/TrafficUsageDetailResult;", "it", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/traffic/TrafficResult;)Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getClientTrafficUsageInfoFromCloud$1 extends Lambda implements l<TrafficResult<TrafficUsageDetailResult>, ClientTrafficUsageBean> {
    final /* synthetic */ String $clientMac;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getClientTrafficUsageInfoFromCloud$1(String str) {
        super(1);
        this.$clientMac = str;
    }

    /* renamed from: a */
    public final ClientTrafficUsageBean invoke(@NotNull TrafficResult<TrafficUsageDetailResult> trafficResult) {
        f0.p(trafficResult, "it");
        TrafficUsageDetailResult result = trafficResult.getResult();
        f0.o(result, "it.result");
        return a.d(result, this.$clientMac);
    }
}
