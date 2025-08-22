package com.tplink.lib.networktoolsbox.ui.permission.view;

import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.lib.networktoolsbox.ui.permission.viewModel.PermissionViewModel;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WifiInterferPermissionFragment$setOnClick$1$1 extends Lambda implements a<d1> {
    final /* synthetic */ WifiInterferPermissionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferPermissionFragment$setOnClick$1$1(WifiInterferPermissionFragment wifiInterferPermissionFragment) {
        super(0);
        this.this$0 = wifiInterferPermissionFragment;
    }

    public final void invoke() {
        PermissionViewModel N0 = this.this$0.Q0();
        final WifiInterferPermissionFragment wifiInterferPermissionFragment = this.this$0;
        N0.getCurrentWifiInfo(new l<WiFiData, d1>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((WiFiData) obj);
                return d1.f92397a;
            }

            public final void invoke(@Nullable WiFiData wiFiData) {
                wifiInterferPermissionFragment.P0();
            }
        });
    }
}
