package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerParams;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerResult;
import com.tplink.tpm5.component.more.vpn.bean.PureVpnTokenBean;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "it", "Lio/reactivex/e0;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$refreshServerInfo$11 extends Lambda implements l<ThirdPartyServerBean, e0<? extends PureVpnResult<PureVpnServerResult>>> {
    final /* synthetic */ PureVpnTokenBean $info;
    final /* synthetic */ PureVpnServerParams $params;
    final /* synthetic */ ServerSettingBean $server;
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$refreshServerInfo$11(PureVpnServerParams pureVpnServerParams, ServerSettingBean serverSettingBean, ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, PureVpnTokenBean pureVpnTokenBean) {
        super(1);
        this.$params = pureVpnServerParams;
        this.$server = serverSettingBean;
        this.this$0 = thirdPartyVPNClientViewModel;
        this.$info = pureVpnTokenBean;
    }

    /* renamed from: a */
    public final e0<? extends PureVpnResult<PureVpnServerResult>> invoke(@NotNull ThirdPartyServerBean thirdPartyServerBean) {
        f0.p(thirdPartyServerBean, "it");
        this.$params.setCountrySlug(thirdPartyServerBean.getCountryCode());
        if (f0.g(this.$server.getType(), "wireguardvpn")) {
            this.$params.setProtocolSlug1("WireGuard");
            this.$params.setClientPublicKey(this.this$0.f3()[1]);
        } else {
            PureVpnServerParams pureVpnServerParams = this.$params;
            VpnServerConfigBean vpnServerInfo = this.$server.getVpnServerInfo();
            pureVpnServerParams.setProtocolSlug1(f0.g(vpnServerInfo != null ? vpnServerInfo.getProtocol() : null, "udp") ? "UDP" : "TCP");
            this.$params.setClientPublicKey("");
        }
        return this.this$0.c0().N(this.$info.getToken(), this.$params);
    }
}
