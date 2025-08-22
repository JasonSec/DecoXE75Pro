package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.apps.network.kasa.util.g;
import com.tplink.base.lib.b;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerResult;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getPureVPNServerList$1 extends Lambda implements l<PureVpnResult<PureVpnServerResult>, d1> {
    final /* synthetic */ String $protocolSlug1;
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$getPureVPNServerList$1(String str, ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.$protocolSlug1 = str;
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public final void a(@NotNull PureVpnResult<PureVpnServerResult> pureVpnResult) {
        ServerSettingBean serverSettingBean;
        b bVar;
        f0.p(pureVpnResult, "it");
        if (pureVpnResult.getHeader().getResponseCode() != 200) {
            bVar = this.this$0.f70103b1;
            serverSettingBean = null;
        } else if (f0.g(this.$protocolSlug1, "WireGuard")) {
            ServerSettingBean s22 = this.this$0.g3(pureVpnResult.getBody().getServers().get(0).getWireGuardConfiguration());
            if (s22 != null) {
                s22.setType("wireguardvpn");
                s22.setAddress(s22.getAddress() + "/32");
            }
            this.this$0.f70103b1.n(s22);
            return;
        } else {
            String k22 = u.k2(pureVpnResult.getBody().getServers().get(0).getConfiguration(), "auth-user-pass login.conf", "auth-user-pass", false, 4, (Object) null);
            String str = k22;
            String Q = g.Q(k22);
            bVar = this.this$0.f70103b1;
            serverSettingBean = new ServerSettingBean((String) null, "openvpn", (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, str, Q, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134211581, (u) null);
        }
        bVar.n(serverSettingBean);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((PureVpnResult) obj);
        return d1.f92397a;
    }
}
