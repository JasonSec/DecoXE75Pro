package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishAccountLoginResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishAccountLoginResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishAccountLoginResult;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$loginIPVanish$2 extends Lambda implements l<IPVanishAccountLoginResult, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$loginIPVanish$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public final void a(IPVanishAccountLoginResult iPVanishAccountLoginResult) {
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel = this.this$0;
        String accessToken = iPVanishAccountLoginResult.getAccessToken();
        if (accessToken == null) {
            accessToken = "";
        }
        thirdPartyVPNClientViewModel.f70108z = accessToken;
        this.this$0.S.n(0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((IPVanishAccountLoginResult) obj);
        return d1.f92397a;
    }
}
