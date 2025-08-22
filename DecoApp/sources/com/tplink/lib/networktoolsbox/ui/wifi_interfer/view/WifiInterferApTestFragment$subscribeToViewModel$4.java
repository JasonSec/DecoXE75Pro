package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestInfo;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;)V"}, k = 3, mv = {1, 7, 1})
final class WifiInterferApTestFragment$subscribeToViewModel$4 extends Lambda implements l<ApTestInfo, d1> {
    final /* synthetic */ WifiInterferApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferApTestFragment$subscribeToViewModel$4(WifiInterferApTestFragment wifiInterferApTestFragment) {
        super(1);
        this.this$0 = wifiInterferApTestFragment;
    }

    public final void a(ApTestInfo apTestInfo) {
        WifiInterferApTestFragment.O0(this.this$0).f66943p.setText(apTestInfo.getTitle());
        WifiInterferApTestFragment.O0(this.this$0).f66942o.setText(apTestInfo.getContent());
        WifiInterferApTestFragment.O0(this.this$0).f66938k.setText(apTestInfo.getSsid());
        WifiInterferApTestFragment.O0(this.this$0).f66932e.setText(apTestInfo.getMac());
        WifiInterferApTestFragment.O0(this.this$0).f66940m.setText(apTestInfo.getTestTime());
        WifiInterferApTestFragment.O0(this.this$0).f66936i.setText(apTestInfo.getSignal());
        WifiInterferApTestFragment.O0(this.this$0).f66934g.setText(apTestInfo.getCoChannel());
        WifiInterferApTestFragment.O0(this.this$0).f66930c.setText(apTestInfo.getAdjChannel());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ApTestInfo) obj);
        return d1.f92397a;
    }
}
