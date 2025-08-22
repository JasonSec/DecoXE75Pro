package com.tplink.tpm5.component.more.vpn.view.client;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class VPNClientActivity$updateVpnKillSwitchView$2 extends Lambda implements a<d1> {
    final /* synthetic */ VPNClientActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNClientActivity$updateVpnKillSwitchView$2(VPNClientActivity vPNClientActivity) {
        super(0);
        this.this$0 = vPNClientActivity;
    }

    public final void invoke() {
        VPNClientActivity.F2(this.this$0).D.setVisibility(8);
        VPNClientActivity.F2(this.this$0).J.setVisibility(8);
    }
}
