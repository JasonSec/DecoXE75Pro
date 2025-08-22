package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Long;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$refreshServerInfo$3 extends Lambda implements l<Long, e0<? extends String>> {
    final /* synthetic */ ServerSettingBean $server;
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$refreshServerInfo$3(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, ServerSettingBean serverSettingBean) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
        this.$server = serverSettingBean;
    }

    /* renamed from: a */
    public final e0<? extends String> invoke(@NotNull Long l10) {
        String str;
        f0.p(l10, "it");
        if (l10.longValue() != -1) {
            MeshVPNClientRepository c02 = this.this$0.c0();
            VpnServerConfigBean vpnServerInfo = this.$server.getVpnServerInfo();
            if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
                str = "";
            }
            return c02.a0(str, l10.longValue());
        }
        throw new AppException();
    }
}
