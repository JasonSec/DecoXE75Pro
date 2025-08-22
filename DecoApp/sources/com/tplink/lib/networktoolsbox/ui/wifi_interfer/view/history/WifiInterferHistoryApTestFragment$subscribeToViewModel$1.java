package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestInfo;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;)V"}, k = 3, mv = {1, 7, 1})
final class WifiInterferHistoryApTestFragment$subscribeToViewModel$1 extends Lambda implements l<ApTestInfo, d1> {
    final /* synthetic */ WifiInterferHistoryApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferHistoryApTestFragment$subscribeToViewModel$1(WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment) {
        super(1);
        this.this$0 = wifiInterferHistoryApTestFragment;
    }

    public final void a(ApTestInfo apTestInfo) {
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66992o.setText(apTestInfo.getTitle());
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66991n.setText(apTestInfo.getContent());
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66987j.setText(apTestInfo.getSsid());
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66981d.setText(apTestInfo.getMac());
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66989l.setText(apTestInfo.getTestTime());
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66985h.setText(apTestInfo.getSignal());
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66983f.setText(apTestInfo.getCoChannel());
        WifiInterferHistoryApTestFragment.L0(this.this$0).f66979b.setText(apTestInfo.getAdjChannel());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ApTestInfo) obj);
        return d1.f92397a;
    }
}
