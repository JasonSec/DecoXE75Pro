package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel;
import gm.l;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "selection", "Lkotlin/d1;", "a", "(J)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$showDailyDatePicker$1 extends Lambda implements l<Long, d1> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$showDailyDatePicker$1(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(1);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    public final void a(long j10) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j10);
        instance.set(11, 12);
        TrafficUsageParams h22 = this.this$0.f43259v;
        String str = null;
        if (h22 == null) {
            f0.S("mTrafficUsageParams");
            h22 = null;
        }
        h22.setStartDate(instance.getTimeInMillis());
        this.this$0.O3();
        this.this$0.M2();
        TrafficUsageClientViewModel i22 = this.this$0.L2();
        String Z1 = this.this$0.f43253p;
        if (Z1 == null) {
            f0.S("displayMode");
        } else {
            str = Z1;
        }
        i22.z0(str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Number) obj).longValue());
        return d1.f92397a;
    }
}
