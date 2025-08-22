package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.lib.b;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/base/lib/b;", "Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;", "kotlin.jvm.PlatformType", "invoke", "()Lcom/tplink/base/lib/b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WifiInterferViewModel$interferApLiveData$2 extends Lambda implements a<b<InterferenceData>> {
    final /* synthetic */ WifiInterferViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferViewModel$interferApLiveData$2(WifiInterferViewModel wifiInterferViewModel) {
        super(0);
        this.this$0 = wifiInterferViewModel;
    }

    public final b<InterferenceData> invoke() {
        return this.this$0.getWirelessModule().v();
    }
}
