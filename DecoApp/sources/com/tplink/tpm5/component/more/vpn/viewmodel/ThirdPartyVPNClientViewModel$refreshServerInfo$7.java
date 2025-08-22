package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardResult;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import gm.l;
import io.reactivex.e0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "it", "Lio/reactivex/e0;", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$refreshServerInfo$7 extends Lambda implements l<ThirdPartyServerBean, e0<? extends IPVanishWireGuardResult>> {
    final /* synthetic */ ServerSettingBean $server;
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$refreshServerInfo$7(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ServerSettingBean serverSettingBean) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
        this.$server = serverSettingBean;
    }

    /* renamed from: a */
    public final e0<? extends IPVanishWireGuardResult> invoke(@NotNull ThirdPartyServerBean thirdPartyServerBean) {
        String str;
        f0.p(thirdPartyServerBean, "it");
        String[] f32 = this.this$0.f3();
        MeshVPNClientRepository c02 = this.this$0.c0();
        VpnServerConfigBean vpnServerInfo = this.$server.getVpnServerInfo();
        String str2 = "";
        if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
            str = str2;
        }
        String connectionName = thirdPartyServerBean.getConnectionName();
        if (connectionName != null) {
            str2 = connectionName;
        }
        String str3 = f32[1];
        String uuid = UUID.randomUUID().toString();
        f0.o(uuid, "randomUUID().toString()");
        return c02.K(str, str2, str3, uuid);
    }
}
