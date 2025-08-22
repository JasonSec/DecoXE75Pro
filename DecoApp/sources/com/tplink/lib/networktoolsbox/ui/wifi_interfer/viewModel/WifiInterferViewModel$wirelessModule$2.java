package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import com.tplink.base.module.w;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/base/module/w;", "invoke", "()Lcom/tplink/base/module/w;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WifiInterferViewModel$wirelessModule$2 extends Lambda implements a<w> {
    final /* synthetic */ WifiInterferViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferViewModel$wirelessModule$2(WifiInterferViewModel wifiInterferViewModel) {
        super(0);
        this.this$0 = wifiInterferViewModel;
    }

    @NotNull
    public final w invoke() {
        return new w(this.this$0.context);
    }
}
