package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class WifiInterferApTestFragment$initAccessibility$13 extends Lambda implements a<String> {
    final /* synthetic */ WifiInterferApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferApTestFragment$initAccessibility$13(WifiInterferApTestFragment wifiInterferApTestFragment) {
        super(0);
        this.this$0 = wifiInterferApTestFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        WifiInterferApTestFragment wifiInterferApTestFragment = this.this$0;
        String string = wifiInterferApTestFragment.getString(c.r.tools_wifi_interfer_ada_line_chart_co_channel, WifiInterferApTestFragment.O0(wifiInterferApTestFragment).f66934g.getText().toString());
        f0.o(string, "getString(R.string.tools…oChannel.text.toString())");
        WifiInterferApTestFragment wifiInterferApTestFragment2 = this.this$0;
        String string2 = wifiInterferApTestFragment2.getString(c.r.tools_wifi_interfer_ada_line_chart_adjacent_channel, WifiInterferApTestFragment.O0(wifiInterferApTestFragment2).f66930c.getText().toString());
        f0.o(string2, "getString(R.string.tools…jChannel.text.toString())");
        WifiInterferApTestFragment wifiInterferApTestFragment3 = this.this$0;
        String string3 = wifiInterferApTestFragment3.getString(c.r.tools_wifi_interfer_ada_line_chart_max_signal_strength, u.k2(String.valueOf(wifiInterferApTestFragment3.f54843j), "-", "", false, 4, (Object) null));
        f0.o(string3, "getString(R.string.tools…tring().replace(\"-\", \"\"))");
        WifiInterferApTestFragment wifiInterferApTestFragment4 = this.this$0;
        String string4 = wifiInterferApTestFragment4.getString(c.r.tools_wifi_interfer_ada_line_chart_min_signal_strength, u.k2(String.valueOf(wifiInterferApTestFragment4.f54844k), "-", "", false, 4, (Object) null));
        f0.o(string4, "getString(R.string.tools…tring().replace(\"-\", \"\"))");
        WifiInterferApTestFragment wifiInterferApTestFragment5 = this.this$0;
        String string5 = wifiInterferApTestFragment5.getString(c.r.tools_wifi_interfer_ada_line_chart_across_channel, Integer.valueOf((wifiInterferApTestFragment5.f54841h - this.this$0.f54842i) + 1), Integer.valueOf(this.this$0.f54842i), Integer.valueOf(this.this$0.f54841h));
        f0.o(string5, "getString(R.string.tools…hannelNum, maxChannelNum)");
        return g.u(new String[]{string, string2, string3, string4, string5}, (Boolean) null, 2, (Object) null);
    }
}
