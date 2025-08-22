package com.tplink.tpm5.component.more.trafficusage.repository;

import com.tplink.nbu.bean.traffic.TrafficResult;
import com.tplink.nbu.bean.traffic.TrafficUsageResult;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import ni.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/traffic/TrafficResult;", "Lcom/tplink/nbu/bean/traffic/TrafficUsageResult;", "it", "Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;", "a", "(Lcom/tplink/nbu/bean/traffic/TrafficResult;)Lcom/tplink/tpm5/component/more/trafficusage/repository/bo/result/TrafficUsageInfoResult;"}, k = 3, mv = {1, 7, 1})
final class TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$1 extends Lambda implements l<TrafficResult<TrafficUsageResult>, TrafficUsageInfoResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$1 f65469a = new TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$1();

    TopoTrafficUsageRepository$getTrafficUsageInfoFromCloud$1() {
        super(1);
    }

    @Nullable
    /* renamed from: a */
    public final TrafficUsageInfoResult invoke(@NotNull TrafficResult<TrafficUsageResult> trafficResult) {
        f0.p(trafficResult, "it");
        TrafficUsageResult result = trafficResult.getResult();
        if (result != null) {
            return a.j(result);
        }
        return null;
    }
}
