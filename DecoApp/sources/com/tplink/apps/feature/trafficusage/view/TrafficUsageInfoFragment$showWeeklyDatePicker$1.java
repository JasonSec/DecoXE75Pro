package com.tplink.apps.feature.trafficusage.view;

import androidx.core.util.n;
import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel;
import gm.l;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/core/util/n;", "", "selection", "Lkotlin/d1;", "a", "(Landroidx/core/util/n;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageInfoFragment$showWeeklyDatePicker$1 extends Lambda implements l<n<Long, Long>, d1> {
    final /* synthetic */ TrafficUsageInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageInfoFragment$showWeeklyDatePicker$1(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        super(1);
        this.this$0 = trafficUsageInfoFragment;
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
        TrafficUsageParams Z1 = this.this$0.C;
        String str = null;
        if (Z1 == null) {
            f0.S("mTrafficUsageParams");
            Z1 = null;
        }
        Z1.setStartDate(instance.getTimeInMillis());
        TrafficUsageParams Z12 = this.this$0.C;
        if (Z12 == null) {
            f0.S("mTrafficUsageParams");
            Z12 = null;
        }
        Z12.setEndDate(Long.valueOf(instance2.getTimeInMillis()));
        this.this$0.o3();
        this.this$0.D2();
        TrafficUsageDetailViewModel a22 = this.this$0.B2();
        String R1 = this.this$0.f43278q;
        if (R1 == null) {
            f0.S("displayMode");
        } else {
            str = R1;
        }
        a22.l0(str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((n) obj);
        return d1.f92397a;
    }
}
