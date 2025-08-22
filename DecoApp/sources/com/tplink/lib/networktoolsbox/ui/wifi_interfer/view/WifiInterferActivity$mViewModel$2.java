package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import androidx.lifecycle.w0;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;", "a", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferViewModel;"}, k = 3, mv = {1, 7, 1})
final class WifiInterferActivity$mViewModel$2 extends Lambda implements a<WifiInterferViewModel> {
    final /* synthetic */ WifiInterferActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferActivity$mViewModel$2(WifiInterferActivity wifiInterferActivity) {
        super(0);
        this.this$0 = wifiInterferActivity;
    }

    @NotNull
    /* renamed from: a */
    public final WifiInterferViewModel invoke() {
        return (WifiInterferViewModel) new w0(this.this$0).a(WifiInterferViewModel.class);
    }
}
