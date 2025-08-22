package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import ni.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "it", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;)Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getTrafficUsageInfo$1 extends Lambda implements l<TrafficUsageInfoResult, TrafficUsageBean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoTrafficUsageRepository$getTrafficUsageInfo$1 f65468a = new TopoTrafficUsageRepository$getTrafficUsageInfo$1();

    TopoTrafficUsageRepository$getTrafficUsageInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final TrafficUsageBean invoke(@NotNull TrafficUsageInfoResult trafficUsageInfoResult) {
        f0.p(trafficUsageInfoResult, "it");
        return a.g(trafficUsageInfoResult);
    }
}
