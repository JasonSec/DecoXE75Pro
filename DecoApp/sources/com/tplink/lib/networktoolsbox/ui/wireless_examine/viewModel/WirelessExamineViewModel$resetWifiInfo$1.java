package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import androidx.lifecycle.f0;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.lib.networktoolsbox.c;
import gm.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "it", "Lkotlin/d1;", "invoke", "(Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineViewModel$resetWifiInfo$1 extends Lambda implements l<WiFiData, d1> {
    final /* synthetic */ WirelessExamineViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineViewModel$resetWifiInfo$1(WirelessExamineViewModel wirelessExamineViewModel) {
        super(1);
        this.this$0 = wirelessExamineViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((WiFiData) obj);
        return d1.f92397a;
    }

    public final void invoke(@Nullable WiFiData wiFiData) {
        f0 f0Var;
        Pair pair;
        if (this.this$0.wifiRepository.getWifiData() == null) {
            f0Var = this.this$0.wifiStatus;
            pair = new Pair(Boolean.FALSE, this.this$0.getString(c.r.tools_not_connect_to_wifi));
        } else {
            f0Var = this.this$0.wifiStatus;
            Boolean bool = Boolean.TRUE;
            WiFiData wifiData = this.this$0.wifiRepository.getWifiData();
            kotlin.jvm.internal.f0.m(wifiData);
            pair = new Pair(bool, wifiData.getSsid());
        }
        f0Var.n(pair);
    }
}
