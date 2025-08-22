package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.github.mikephil.charting.charts.LineChart;
import com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl$a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl$a;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeViewData$5 extends Lambda implements l<InterferenceTestControl.a, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeViewData$5(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(InterferenceTestControl.a aVar) {
        WirelessExamineActivity wirelessExamineActivity = this.this$0;
        InterfereData a10 = aVar.a();
        f0.m(a10);
        wirelessExamineActivity.Z3(a10);
        WirelessExamineActivity.C3(this.this$0).f66794r.setText(aVar.b());
        WirelessExamineActivity.C3(this.this$0).f66785n.setText(aVar.c());
        WirelessExamineActivity.C3(this.this$0).f66787o.setText(aVar.d());
        WirelessExamineActivity wirelessExamineActivity2 = this.this$0;
        LineChart lineChart = WirelessExamineActivity.C3(wirelessExamineActivity2).f66792q;
        f0.o(lineChart, "viewBinding.interfereChart");
        wirelessExamineActivity2.p4(lineChart, aVar.a());
        this.this$0.V3().getInterfereComplete().q(Boolean.TRUE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((InterferenceTestControl.a) obj);
        return d1.f92397a;
    }
}
