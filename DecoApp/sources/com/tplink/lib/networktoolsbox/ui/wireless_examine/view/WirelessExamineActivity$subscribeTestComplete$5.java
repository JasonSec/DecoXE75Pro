package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.widget.TextView;
import com.github.mikephil.charting.charts.LineChart;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$subscribeTestComplete$5 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$subscribeTestComplete$5(WirelessExamineActivity wirelessExamineActivity) {
        super(1);
        this.this$0 = wirelessExamineActivity;
    }

    public final void a(Boolean bool) {
        TextView textView = WirelessExamineActivity.C3(this.this$0).V2;
        f0.o(bool, "it");
        int i10 = 0;
        textView.setVisibility(bool.booleanValue() ? 0 : 8);
        LineChart lineChart = WirelessExamineActivity.C3(this.this$0).f66792q;
        if (!bool.booleanValue()) {
            i10 = 8;
        }
        lineChart.setVisibility(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
