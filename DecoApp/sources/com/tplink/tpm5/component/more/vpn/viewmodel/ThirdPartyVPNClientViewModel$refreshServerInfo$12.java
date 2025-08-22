package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerResult;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$refreshServerInfo$12 extends Lambda implements l<PureVpnResult<PureVpnServerResult>, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$refreshServerInfo$12(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public final void a(@NotNull PureVpnResult<PureVpnServerResult> pureVpnResult) {
        f0.p(pureVpnResult, "it");
        if (pureVpnResult.getHeader().getResponseCode() == 200) {
            this.this$0.F.n(Boolean.TRUE);
            return;
        }
        throw new AppException();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((PureVpnResult) obj);
        return d1.f92397a;
    }
}
