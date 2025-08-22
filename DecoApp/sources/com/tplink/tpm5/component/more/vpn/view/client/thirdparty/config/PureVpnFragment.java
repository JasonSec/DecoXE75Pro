package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.bean.PureVpnTokenBean;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyVpnBaseFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0014J\b\u0010\u0007\u001a\u00020\u0004H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\b\u0010\f\u001a\u00020\u0004H\u0014J\b\u0010\r\u001a\u00020\u0004H\u0014J\b\u0010\u000e\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¨\u0006\u0017"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/PureVpnFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "config", "Lkotlin/d1;", "i5", "C4", "J4", "K4", "", "j4", "W4", "q4", "r4", "t4", "u4", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "server", "s4", "<init>", "()V", "P7", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class PureVpnFragment extends ThirdPartyVpnBaseFragment {
    @NotNull
    public static final a P7 = new a((u) null);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/PureVpnFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/PureVpnFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PureVpnFragment a(@NotNull ServerSettingBean serverSettingBean) {
            f0.p(serverSettingBean, "setting");
            PureVpnFragment pureVpnFragment = new PureVpnFragment();
            Bundle bundle = new Bundle();
            ThirdPartyVpnBaseFragment.a aVar = ThirdPartyVpnBaseFragment.f69701y2;
            bundle.putParcelable(ThirdPartyVpnBaseFragment.k4(), serverSettingBean);
            pureVpnFragment.setArguments(bundle);
            return pureVpnFragment;
        }
    }

    /* access modifiers changed from: private */
    public final void i5(ServerSettingBean serverSettingBean) {
        ServerSettingBean P = f4().P();
        ThirdPartyServerBean E = f4().E();
        String name = P.getName();
        String country = E.getCountry();
        String K = f4().K();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, (String) null, "purevpn", name, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean(country, (String) null, K, vpnServerInfo != null ? vpnServerInfo.getToken() : null, 2, (u) null), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217459, (u) null);
        if (f0.g(serverSettingBean.getType(), "openvpn")) {
            serverSettingBean2.setType("openvpn");
            serverSettingBean2.setCert(serverSettingBean.getCert());
            serverSettingBean2.setMd5(serverSettingBean.getMd5());
        } else {
            serverSettingBean2.setType("wireguardvpn");
            Boolean natEnable = g4().getNatEnable();
            if (natEnable == null) {
                natEnable = Boolean.TRUE;
            }
            serverSettingBean2.setNatEnable(natEnable);
            serverSettingBean2.setPrivateKey(d4()[0]);
            serverSettingBean2.setAddress(serverSettingBean.getAddress());
            serverSettingBean2.setFirstDnsServer(serverSettingBean.getFirstDnsServer());
            serverSettingBean2.setSecondaryDnsServer(serverSettingBean.getSecondaryDnsServer());
            Integer mtuSize = serverSettingBean.getMtuSize();
            if (mtuSize == null) {
                mtuSize = Integer.valueOf(ThirdPartyVpnBaseFragment.b4());
            }
            serverSettingBean2.setMtuSize(mtuSize);
            serverSettingBean2.setPublicKey(serverSettingBean.getPublicKey());
            serverSettingBean2.setAllowIps(serverSettingBean.getAllowIps());
            serverSettingBean2.setEndpointAddress(serverSettingBean.getEndpointAddress());
            serverSettingBean2.setEndpointPort(serverSettingBean.getEndpointPort());
            Integer keepAlive = serverSettingBean.getKeepAlive();
            if (keepAlive == null) {
                keepAlive = Integer.valueOf(ThirdPartyVpnBaseFragment.a4());
            }
            serverSettingBean2.setKeepAlive(keepAlive);
        }
        if (F4()) {
            l4().N(serverSettingBean2, requireActivity() instanceof VPNClientActivity);
            return;
        }
        serverSettingBean2.setId(g4().getId());
        l4().C0(serverSettingBean2);
    }

    /* access modifiers changed from: private */
    public static final void j5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void k5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void C4() {
        D2(getString(R.string.vpn_client_add_vpn, getString(R.string.vpn_client_pure_vpn)));
    }

    /* access modifiers changed from: protected */
    public void J4() {
        String str;
        String accountCode;
        Gson a10 = b.a();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) a10.n(vpnServerInfo != null ? vpnServerInfo.getToken() : null, PureVpnTokenBean.class);
        ThirdPartyVPNClientViewModel l42 = l4();
        String str2 = "";
        if (pureVpnTokenBean == null || (str = pureVpnTokenBean.getToken()) == null) {
            str = str2;
        }
        if (!(pureVpnTokenBean == null || (accountCode = pureVpnTokenBean.getAccountCode()) == null)) {
            str2 = accountCode;
        }
        l42.H3(str, str2);
    }

    /* access modifiers changed from: protected */
    public void K4() {
        String str;
        String accountCode;
        Gson a10 = b.a();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        String str2 = null;
        PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) a10.n(vpnServerInfo != null ? vpnServerInfo.getToken() : null, PureVpnTokenBean.class);
        String token = pureVpnTokenBean != null ? pureVpnTokenBean.getToken() : null;
        boolean z10 = false;
        if (!(token == null || token.length() == 0)) {
            if (pureVpnTokenBean != null) {
                str2 = pureVpnTokenBean.getAccountCode();
            }
            if (str2 == null || str2.length() == 0) {
                z10 = true;
            }
            if (!z10) {
                ThirdPartyVPNClientViewModel l42 = l4();
                String str3 = "";
                if (pureVpnTokenBean == null || (str = pureVpnTokenBean.getToken()) == null) {
                    str = str3;
                }
                if (!(pureVpnTokenBean == null || (accountCode = pureVpnTokenBean.getAccountCode()) == null)) {
                    str3 = accountCode;
                }
                l42.H3(str, str3);
                return;
            }
        }
        o4();
    }

    /* access modifiers changed from: protected */
    public void W4() {
        super.W4();
        l4().M3().j(getViewLifecycleOwner(), new j(new PureVpnFragment$subscribeToViewModel$1(this)));
        l4().L3().j(getViewLifecycleOwner(), new k(new PureVpnFragment$subscribeToViewModel$2(this)));
        l4().G3().j(getViewLifecycleOwner(), new l(new PureVpnFragment$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String j4() {
        return ThirdPartyVPNClientViewModel.f70096w3;
    }

    /* access modifiers changed from: protected */
    public void q4() {
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        ThirdPartyServerBean E = f4().E();
        Gson a10 = rd.b.a();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) a10.n(vpnServerInfo != null ? vpnServerInfo.getToken() : null, PureVpnTokenBean.class);
        ThirdPartyVPNClientViewModel l42 = l4();
        f0.o(pureVpnTokenBean, "info");
        String countryCode = E.getCountryCode();
        if (countryCode == null) {
            countryCode = "";
        }
        l42.N3(pureVpnTokenBean, countryCode, f4().K(), "");
    }

    /* access modifiers changed from: protected */
    public void r4() {
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        if (!H4()) {
            P4(l4().f3());
        }
        ThirdPartyServerBean E = f4().E();
        Gson a10 = rd.b.a();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) a10.n(vpnServerInfo != null ? vpnServerInfo.getToken() : null, PureVpnTokenBean.class);
        ThirdPartyVPNClientViewModel l42 = l4();
        f0.o(pureVpnTokenBean, "info");
        String countryCode = E.getCountryCode();
        if (countryCode == null) {
            countryCode = "";
        }
        l42.N3(pureVpnTokenBean, countryCode, "", d4()[1]);
    }

    /* access modifiers changed from: protected */
    public void s4(@NotNull ThirdPartyServerBean thirdPartyServerBean) {
        f0.p(thirdPartyServerBean, "server");
        f4().o0(false, true);
        l4().N4(g4());
    }

    /* access modifiers changed from: protected */
    public void t4() {
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        ThirdPartyServerBean E = f4().E();
        Gson a10 = rd.b.a();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) a10.n(vpnServerInfo != null ? vpnServerInfo.getToken() : null, PureVpnTokenBean.class);
        ThirdPartyVPNClientViewModel l42 = l4();
        f0.o(pureVpnTokenBean, "info");
        String countryCode = E.getCountryCode();
        if (countryCode == null) {
            countryCode = "";
        }
        l42.N3(pureVpnTokenBean, countryCode, f4().K(), "");
    }

    /* access modifiers changed from: protected */
    public void u4() {
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        if (!H4()) {
            P4(l4().f3());
        }
        ThirdPartyServerBean E = f4().E();
        Gson a10 = rd.b.a();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) a10.n(vpnServerInfo != null ? vpnServerInfo.getToken() : null, PureVpnTokenBean.class);
        ThirdPartyVPNClientViewModel l42 = l4();
        f0.o(pureVpnTokenBean, "info");
        String countryCode = E.getCountryCode();
        if (countryCode == null) {
            countryCode = "";
        }
        l42.N3(pureVpnTokenBean, countryCode, "", d4()[1]);
    }
}
