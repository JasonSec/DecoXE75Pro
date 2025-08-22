package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginParams;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkOpenVPNResult;
import ec.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/surfshark/SurfSharkOpenVPNResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/surfshark/SurfSharkOpenVPNResult;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$checkAccountSubscribeStatus$1 extends Lambda implements l<SurfSharkOpenVPNResult, d1> {
    final /* synthetic */ String $token;
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$checkAccountSubscribeStatus$1(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, String str) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
        this.$token = str;
    }

    public final void a(SurfSharkOpenVPNResult surfSharkOpenVPNResult) {
        this.this$0.f70108z = this.$token;
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel = this.this$0;
        SurfSharkAccountLoginParams serviceCredentials = surfSharkOpenVPNResult.getServiceCredentials();
        String str = null;
        String username = serviceCredentials != null ? serviceCredentials.getUsername() : null;
        String str2 = "";
        if (username == null) {
            username = str2;
        }
        thirdPartyVPNClientViewModel.A = username;
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel2 = this.this$0;
        SurfSharkAccountLoginParams serviceCredentials2 = surfSharkOpenVPNResult.getServiceCredentials();
        if (serviceCredentials2 != null) {
            str = serviceCredentials2.getPassword();
        }
        if (str != null) {
            str2 = str;
        }
        thirdPartyVPNClientViewModel2.B = str2;
        this.this$0.P.n(Boolean.valueOf(surfSharkOpenVPNResult.getTechnologies().contains(a.c.D)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((SurfSharkOpenVPNResult) obj);
        return d1.f92397a;
    }
}
