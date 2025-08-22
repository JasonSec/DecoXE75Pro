package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import com.github.mikephil.charting.charts.LineChart;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ChannelInterferResult;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u000520\u0010\u0004\u001a,\u0012\u0004\u0012\u00020\u0001 \u0003*\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00020\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelInterferResult;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class WifiInterferHistoryApTestFragment$subscribeToViewModel$2 extends Lambda implements l<ArrayList<ChannelInterferResult>, d1> {
    final /* synthetic */ WifiInterferHistoryApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferHistoryApTestFragment$subscribeToViewModel$2(WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment) {
        super(1);
        this.this$0 = wifiInterferHistoryApTestFragment;
    }

    public final void a(ArrayList<ChannelInterferResult> arrayList) {
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment = this.this$0;
        LineChart lineChart = WifiInterferHistoryApTestFragment.L0(wifiInterferHistoryApTestFragment).F;
        f0.o(lineChart, "mViewBinding.interferChart");
        f0.o(arrayList, "it");
        wifiInterferHistoryApTestFragment.l1(lineChart, arrayList);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}
