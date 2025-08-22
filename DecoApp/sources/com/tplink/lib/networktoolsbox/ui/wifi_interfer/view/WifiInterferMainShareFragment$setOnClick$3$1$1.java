package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view;

import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseActivity;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WifiInterferMainShareFragment$setOnClick$3$1$1 extends Lambda implements a<d1> {
    final /* synthetic */ BaseActivity<?> $baseActivity;
    final /* synthetic */ WifiInterferMainShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiInterferMainShareFragment$setOnClick$3$1$1(BaseActivity<?> baseActivity, WifiInterferMainShareFragment wifiInterferMainShareFragment) {
        super(0);
        this.$baseActivity = baseActivity;
        this.this$0 = wifiInterferMainShareFragment;
    }

    public final void invoke() {
        BaseActivity<?> baseActivity = this.$baseActivity;
        WifiInterferViewModel O0 = this.this$0.S0();
        final WifiInterferMainShareFragment wifiInterferMainShareFragment = this.this$0;
        BaseActivity.p2(baseActivity, O0, new a<d1>() {
            public final void invoke() {
                ExtensionKt.L(wifiInterferMainShareFragment, c.i.action_wifiInterferMainShareFragment_to_wifiInterferApTestFragment);
            }
        }, (a) null, 4, (Object) null);
    }
}
