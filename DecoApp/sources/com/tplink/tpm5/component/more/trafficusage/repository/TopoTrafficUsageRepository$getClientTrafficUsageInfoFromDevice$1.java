package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "it", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;)Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/ClientTrafficUsageBean;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getClientTrafficUsageInfoFromDevice$1 extends Lambda implements l<TrafficUsageInfoResult, ClientTrafficUsageBean> {
    final /* synthetic */ String $clientMac;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoTrafficUsageRepository$getClientTrafficUsageInfoFromDevice$1(String str) {
        super(1);
        this.$clientMac = str;
    }

    /* renamed from: a */
    public final ClientTrafficUsageBean invoke(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
        f0.p(trafficUsageInfoResult, "it");
        for (ClientTrafficUsageBean next : trafficUsageInfoResult.getClientTrafficUsageList()) {
            if (f0.g(next.getClientMac(), this.$clientMac)) {
                return next;
            }
        }
        ClientTrafficUsageBean clientTrafficUsageBean = new ClientTrafficUsageBean();
        clientTrafficUsageBean.setClientMac(this.$clientMac);
        return clientTrafficUsageBean;
    }
}
