package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class WifiInterferHistoryApTestFragment$initAccessibility$12 extends Lambda implements a<String> {
    final /* synthetic */ WifiInterferHistoryApTestFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferHistoryApTestFragment$initAccessibility$12(WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment) {
        super(0);
        this.this$0 = wifiInterferHistoryApTestFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment = this.this$0;
        String string = wifiInterferHistoryApTestFragment.getString(c.r.tools_wifi_interfer_ada_line_chart_co_channel, WifiInterferHistoryApTestFragment.L0(wifiInterferHistoryApTestFragment).f66983f.getText().toString());
        f0.o(string, "getString(R.string.tools…oChannel.text.toString())");
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment2 = this.this$0;
        String string2 = wifiInterferHistoryApTestFragment2.getString(c.r.tools_wifi_interfer_ada_line_chart_adjacent_channel, WifiInterferHistoryApTestFragment.L0(wifiInterferHistoryApTestFragment2).f66979b.getText().toString());
        f0.o(string2, "getString(R.string.tools…jChannel.text.toString())");
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment3 = this.this$0;
        String string3 = wifiInterferHistoryApTestFragment3.getString(c.r.tools_wifi_interfer_ada_line_chart_max_signal_strength, u.k2(String.valueOf(wifiInterferHistoryApTestFragment3.f54890k), "-", "", false, 4, (Object) null));
        f0.o(string3, "getString(R.string.tools…tring().replace(\"-\", \"\"))");
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment4 = this.this$0;
        String string4 = wifiInterferHistoryApTestFragment4.getString(c.r.tools_wifi_interfer_ada_line_chart_min_signal_strength, u.k2(String.valueOf(wifiInterferHistoryApTestFragment4.f54891l), "-", "", false, 4, (Object) null));
        f0.o(string4, "getString(R.string.tools…tring().replace(\"-\", \"\"))");
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment5 = this.this$0;
        String string5 = wifiInterferHistoryApTestFragment5.getString(c.r.tools_wifi_interfer_ada_line_chart_across_channel, Integer.valueOf((wifiInterferHistoryApTestFragment5.f54888i - this.this$0.f54889j) + 1), Integer.valueOf(this.this$0.f54889j), Integer.valueOf(this.this$0.f54888i));
        f0.o(string5, "getString(R.string.tools…hannelNum, maxChannelNum)");
        return g.u(new String[]{string, string2, string3, string4, string5}, (Boolean) null, 2, (Object) null);
    }
}
