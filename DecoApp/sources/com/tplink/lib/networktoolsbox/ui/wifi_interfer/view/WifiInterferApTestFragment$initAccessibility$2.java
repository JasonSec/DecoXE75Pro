package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class WifiInterferApTestFragment$initAccessibility$2 extends Lambda implements a<String> {
    final /* synthetic */ WifiInterferApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferApTestFragment$initAccessibility$2(WifiInterferApTestFragment wifiInterferApTestFragment) {
        super(0);
        this.this$0 = wifiInterferApTestFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        WifiInterferApTestFragment wifiInterferApTestFragment = this.this$0;
        return wifiInterferApTestFragment.getString(c.r.tools_wifi_interfer_ada_interference, WifiInterferApTestFragment.O0(wifiInterferApTestFragment).f66943p.getText().toString());
    }
}
