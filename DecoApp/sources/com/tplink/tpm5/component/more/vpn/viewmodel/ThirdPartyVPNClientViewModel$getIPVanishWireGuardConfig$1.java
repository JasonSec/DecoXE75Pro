package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.base.lib.b;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getIPVanishWireGuardConfig$1 extends Lambda implements l<IPVanishWireGuardResult, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$getIPVanishWireGuardConfig$1(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public final void a(IPVanishWireGuardResult iPVanishWireGuardResult) {
        b w22 = this.this$0.X;
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel = this.this$0;
        f0.o(iPVanishWireGuardResult, "it");
        w22.n(thirdPartyVPNClientViewModel.m3(iPVanishWireGuardResult));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((IPVanishWireGuardResult) obj);
        return d1.f92397a;
    }
}
