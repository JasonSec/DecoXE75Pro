package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVPNTokenResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/nordvpn/NordVPNTokenResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/nordvpn/NordVPNTokenResult;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$verifyToken$2 extends Lambda implements l<NordVPNTokenResult, d1> {
    final /* synthetic */ String $token;
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$verifyToken$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, String str) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
        this.$token = str;
    }

    public final void a(NordVPNTokenResult nordVPNTokenResult) {
        this.this$0.f70108z = this.$token;
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel = this.this$0;
        String username = nordVPNTokenResult.getUsername();
        f0.o(username, "it.username");
        thirdPartyVPNClientViewModel.A = username;
        ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel2 = this.this$0;
        String password = nordVPNTokenResult.getPassword();
        f0.o(password, "it.password");
        thirdPartyVPNClientViewModel2.B = password;
        this.this$0.G.n(0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((NordVPNTokenResult) obj);
        return d1.f92397a;
    }
}
