package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class WifiInterferHistoryApTestFragment$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ WifiInterferHistoryApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferHistoryApTestFragment$initAccessibility$1(WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment) {
        super(0);
        this.this$0 = wifiInterferHistoryApTestFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment = this.this$0;
        return wifiInterferHistoryApTestFragment.getString(c.r.tools_wifi_interfer_ada_interference, WifiInterferHistoryApTestFragment.L0(wifiInterferHistoryApTestFragment).f66992o.getText().toString());
    }
}
