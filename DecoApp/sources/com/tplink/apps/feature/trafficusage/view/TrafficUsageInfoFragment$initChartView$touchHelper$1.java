package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "selectHour", "", "a", "(I)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageInfoFragment$initChartView$touchHelper$1 extends Lambda implements l<Integer, String> {
    final /* synthetic */ TrafficUsageInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageInfoFragment$initChartView$touchHelper$1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        super(1);
        this.this$0 = trafficUsageInfoFragment;
    }

    @NotNull
    public final String a(int i10) {
        TrafficUsageDetailViewModel a22 = this.this$0.B2();
        TrafficUsageParams Z1 = this.this$0.C;
        TrafficUsageParams trafficUsageParams = null;
        if (Z1 == null) {
            f0.S("mTrafficUsageParams");
            Z1 = null;
        }
        String periodMode = Z1.getPeriodMode();
        TrafficUsageParams Z12 = this.this$0.C;
        if (Z12 == null) {
            f0.S("mTrafficUsageParams");
        } else {
            trafficUsageParams = Z12;
        }
        return a22.H(periodMode, trafficUsageParams.getStartDate(), i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Number) obj).intValue());
    }
}
