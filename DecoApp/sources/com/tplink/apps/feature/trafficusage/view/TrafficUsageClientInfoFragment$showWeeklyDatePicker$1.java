package com.tplink.apps.feature.trafficusage.view;

import androidx.core.util.n;
import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel;
import gm.l;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/core/util/n;", "", "selection", "Lkotlin/d1;", "a", "(Landroidx/core/util/n;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$showWeeklyDatePicker$1 extends Lambda implements l<n<Long, Long>, d1> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$showWeeklyDatePicker$1(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(1);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    public final void a(@NotNull n<Long, Long> nVar) {
        f0.p(nVar, "selection");
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        F f10 = nVar.f9452a;
        f0.o(f10, "selection.first");
        instance.setTimeInMillis(((Number) f10).longValue());
        S s10 = nVar.f9453b;
        f0.o(s10, "selection.second");
        instance2.setTimeInMillis(((Number) s10).longValue());
        instance.set(11, 12);
        instance2.set(11, 12);
        TrafficUsageParams h22 = this.this$0.f43259v;
        String str = null;
        if (h22 == null) {
            f0.S("mTrafficUsageParams");
            h22 = null;
        }
        h22.setStartDate(instance.getTimeInMillis());
        TrafficUsageParams h23 = this.this$0.f43259v;
        if (h23 == null) {
            f0.S("mTrafficUsageParams");
            h23 = null;
        }
        h23.setEndDate(Long.valueOf(instance2.getTimeInMillis()));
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
        a((n) obj);
        return d1.f92397a;
    }
}
