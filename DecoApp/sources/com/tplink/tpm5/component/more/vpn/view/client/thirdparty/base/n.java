package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base;

import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.IpVanishVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.NordVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.PureVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.SurfSharkVpnFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.IpVanishLoginFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.NordVpnLoginFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.PureVpnLoginFragment;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.login.SurfSharkLoginFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/n;", "", "", "vendors", "", "expired", "subscribed", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyLoginBaseFragment;", "a", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment;", "c", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n f69721a = new n();

    private n() {
    }

    public static /* synthetic */ ThirdPartyLoginBaseFragment b(n nVar, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return nVar.a(str, z10, z11);
    }

    @Nullable
    public final ThirdPartyLoginBaseFragment a(@NotNull String str, boolean z10, boolean z11) {
        f0.p(str, "vendors");
        switch (str.hashCode()) {
            case -1896108446:
                if (str.equals("ipvanish")) {
                    return IpVanishLoginFragment.V2.a(str, z10, z11);
                }
                break;
            case -220784900:
                if (str.equals("purevpn")) {
                    return PureVpnLoginFragment.f69751w3.a(str, z10, z11);
                }
                break;
            case 1472291215:
                if (str.equals("surfshark")) {
                    return SurfSharkLoginFragment.V2.a(str, z10, z11);
                }
                break;
            case 2127370337:
                if (str.equals("nordvpn")) {
                    return NordVpnLoginFragment.V2.a(str, z10, z11);
                }
                break;
        }
        return null;
    }

    @Nullable
    public final ThirdPartyVpnBaseFragment c(@NotNull ServerSettingBean serverSettingBean) {
        f0.p(serverSettingBean, "setting");
        String vendors = serverSettingBean.getVendors();
        if (vendors != null) {
            switch (vendors.hashCode()) {
                case -1896108446:
                    if (vendors.equals("ipvanish")) {
                        return IpVanishVpnFragment.P7.a(serverSettingBean);
                    }
                    break;
                case -220784900:
                    if (vendors.equals("purevpn")) {
                        return PureVpnFragment.P7.a(serverSettingBean);
                    }
                    break;
                case 1472291215:
                    if (vendors.equals("surfshark")) {
                        return SurfSharkVpnFragment.P7.a(serverSettingBean);
                    }
                    break;
                case 2127370337:
                    if (vendors.equals("nordvpn")) {
                        return NordVpnFragment.P7.a(serverSettingBean);
                    }
                    break;
            }
        }
        return null;
    }
}
