package com.tplink.tpm5.component.more.vpn.adapter.server;

import com.tplink.tpm5.component.more.vpn.adapter.server.VPNServerAdapter;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class VPNServerAdapter$handleServerAccessibility$2 extends Lambda implements a<d1> {
    final /* synthetic */ VPNServerBean $server;
    final /* synthetic */ VPNServerAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerAdapter$handleServerAccessibility$2(VPNServerAdapter vPNServerAdapter, VPNServerBean vPNServerBean) {
        super(0);
        this.this$0 = vPNServerAdapter;
        this.$server = vPNServerBean;
    }

    public final void invoke() {
        VPNServerAdapter.a k10 = this.this$0.f69384f;
        if (k10 == null) {
            f0.S("onItemClickListener");
            k10 = null;
        }
        VPNServerBean vPNServerBean = this.$server;
        k10.d(vPNServerBean, f0.g(vPNServerBean.getEnable(), Boolean.TRUE));
    }
}
