package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.design.dialog.b;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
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
import nk.b;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\b\u0010\r\u001a\u00020\fH\u0014J\b\u0010\u000e\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\b\u0010\u0010\u001a\u00020\u0004H\u0014J\b\u0010\u0011\u001a\u00020\u0004H\u0014J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/IpVanishVpnFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "config", "Lkotlin/d1;", "i5", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "server", "j5", "C4", "J4", "K4", "", "j4", "W4", "q4", "r4", "t4", "u4", "s4", "<init>", "()V", "P7", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class IpVanishVpnFragment extends ThirdPartyVpnBaseFragment {
    @NotNull
    public static final a P7 = new a((u) null);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/IpVanishVpnFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/IpVanishVpnFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IpVanishVpnFragment a(@NotNull ServerSettingBean serverSettingBean) {
            f0.p(serverSettingBean, "setting");
            IpVanishVpnFragment ipVanishVpnFragment = new IpVanishVpnFragment();
            Bundle bundle = new Bundle();
            ThirdPartyVpnBaseFragment.a aVar = ThirdPartyVpnBaseFragment.f69701y2;
            bundle.putParcelable(ThirdPartyVpnBaseFragment.k4(), serverSettingBean);
            ipVanishVpnFragment.setArguments(bundle);
            return ipVanishVpnFragment;
        }
    }

    /* access modifiers changed from: private */
    public final void i5(ServerSettingBean serverSettingBean) {
        Boolean bool;
        ThirdPartyServerBean E = f4().E();
        String name = (F4() ? f4().P() : g4()).getName();
        if (F4()) {
            Boolean natEnable = g4().getNatEnable();
            bool = Boolean.valueOf(natEnable != null ? natEnable.booleanValue() : true);
        } else {
            bool = g4().getNatEnable();
        }
        Boolean bool2 = bool;
        String str = d4()[0];
        String address = serverSettingBean.getAddress();
        String firstDnsServer = serverSettingBean.getFirstDnsServer();
        String secondaryDnsServer = serverSettingBean.getSecondaryDnsServer();
        Integer valueOf = F4() ? Integer.valueOf(ThirdPartyVpnBaseFragment.b4()) : g4().getMtuSize();
        String publicKey = serverSettingBean.getPublicKey();
        String allowIps = serverSettingBean.getAllowIps();
        String endpointAddress = serverSettingBean.getEndpointAddress();
        Integer endpointPort = serverSettingBean.getEndpointPort();
        Integer valueOf2 = F4() ? Integer.valueOf(ThirdPartyVpnBaseFragment.a4()) : g4().getKeepAlive();
        String country = E.getCountry();
        String region = E.getRegion();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, "wireguardvpn", "ipvanish", name, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean(country, region, (String) null, vpnServerInfo != null ? vpnServerInfo.getToken() : null, 4, (u) null), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, bool2, str, address, firstDnsServer, secondaryDnsServer, valueOf, publicKey, allowIps, endpointAddress, endpointPort, valueOf2, 65265, (u) null);
        if (F4()) {
            l4().N(serverSettingBean2, requireActivity() instanceof VPNClientActivity);
            return;
        }
        serverSettingBean2.setId(g4().getId());
        l4().C0(serverSettingBean2);
    }

    private final void j5(ThirdPartyServerBean thirdPartyServerBean) {
        Boolean bool;
        int i10 = 0;
        if (!f0.g(g4().getVpnServer(), thirdPartyServerBean.getConnectionName())) {
            Dialog dialog = getDialog();
            String string = getString(R.string.common_succeeded);
            TPTopBar W0 = W0();
            if (W0 != null) {
                i10 = W0.getMeasuredHeight();
            }
            b.B(dialog, string, i10);
            bool = Boolean.TRUE;
        } else {
            Dialog dialog2 = getDialog();
            String string2 = getString(R.string.vpn_client_no_available_update);
            TPTopBar W02 = W0();
            if (W02 != null) {
                i10 = W02.getMeasuredHeight();
            }
            b.B(dialog2, string2, i10);
            bool = Boolean.valueOf(f4().j0());
        }
        h2(bool);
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

    /* access modifiers changed from: private */
    public static final void m5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void C4() {
        D2(getString(R.string.vpn_client_add_vpn, getString(R.string.vpn_client_ipvanish)));
    }

    /* access modifiers changed from: protected */
    public void J4() {
        String str;
        ThirdPartyVPNClientViewModel l42 = l4();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
            str = "";
        }
        l42.q3(str);
    }

    /* access modifiers changed from: protected */
    public void K4() {
        String str;
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        String token = vpnServerInfo != null ? vpnServerInfo.getToken() : null;
        if (token == null || token.length() == 0) {
            o4();
            return;
        }
        ThirdPartyVPNClientViewModel l42 = l4();
        VpnServerConfigBean vpnServerInfo2 = g4().getVpnServerInfo();
        if (vpnServerInfo2 == null || (str = vpnServerInfo2.getToken()) == null) {
            str = "";
        }
        l42.q3(str);
    }

    /* access modifiers changed from: protected */
    public void W4() {
        super.W4();
        l4().o3().j(getViewLifecycleOwner(), new a(new IpVanishVpnFragment$subscribeToViewModel$1(this)));
        l4().p3().j(getViewLifecycleOwner(), new b(new IpVanishVpnFragment$subscribeToViewModel$2(this)));
        l4().x3().j(getViewLifecycleOwner(), new c(new IpVanishVpnFragment$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String j4() {
        return ThirdPartyVPNClientViewModel.f70098x2;
    }

    /* access modifiers changed from: protected */
    public void q4() {
        String str;
        ServerSettingBean P = f4().P();
        ThirdPartyServerBean E = f4().E();
        ThirdPartyVPNClientViewModel l42 = l4();
        String K = f4().K();
        String connectionName = E.getConnectionName();
        if (connectionName == null) {
            connectionName = "";
        }
        String n32 = l42.n3(K, connectionName);
        String Q = g.Q(n32);
        String name = P.getName();
        String vendors = g4().getVendors();
        String username = g4().getUsername();
        String password = g4().getPassword();
        if (Q == null || Q.length() == 0) {
            str = "";
        } else {
            f0.o(Q, "certMd5");
            str = Q;
        }
        String country = E.getCountry();
        String region = E.getRegion();
        String K2 = f4().K();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        l4().N(new ServerSettingBean((String) null, "openvpn", vendors, name, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean(country, region, K2, vpnServerInfo != null ? vpnServerInfo.getToken() : null), username, password, n32, str, f4().F(), (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134201585, (u) null), requireActivity() instanceof VPNClientActivity);
    }

    /* access modifiers changed from: protected */
    public void r4() {
        String str;
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        if (!H4()) {
            P4(l4().f3());
        }
        ThirdPartyVPNClientViewModel l42 = l4();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        String str2 = "";
        if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
            str = str2;
        }
        String str3 = d4()[1];
        String connectionName = f4().E().getConnectionName();
        if (connectionName != null) {
            str2 = connectionName;
        }
        l42.u3(str, str3, str2);
    }

    /* access modifiers changed from: protected */
    public void s4(@NotNull ThirdPartyServerBean thirdPartyServerBean) {
        f0.p(thirdPartyServerBean, "server");
        if (f0.g(g4().getType(), "openvpn")) {
            j5(thirdPartyServerBean);
            return;
        }
        f4().o0(false, true);
        l4().N4(g4());
    }

    /* access modifiers changed from: protected */
    public void t4() {
        String str;
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        ThirdPartyServerBean E = f4().E();
        ThirdPartyVPNClientViewModel l42 = l4();
        String K = f4().K();
        String connectionName = E.getConnectionName();
        if (connectionName == null) {
            connectionName = "";
        }
        String n32 = l42.n3(K, connectionName);
        String Q = g.Q(n32);
        String id2 = g4().getId();
        String name = g4().getName();
        String type = g4().getType();
        String vendors = g4().getVendors();
        String username = g4().getUsername();
        String password = g4().getPassword();
        if (Q == null || Q.length() == 0) {
            str = "";
        } else {
            f0.o(Q, "certMd5");
            str = Q;
        }
        String country = E.getCountry();
        String region = E.getRegion();
        String K2 = f4().K();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        l4().C0(new ServerSettingBean(id2, type, vendors, name, (String) null, (String) null, (String) null, E.getConnectionName(), new VpnServerConfigBean(country, region, K2, vpnServerInfo != null ? vpnServerInfo.getToken() : null), username, password, n32, str, f4().F(), (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134201456, (u) null));
    }

    /* access modifiers changed from: protected */
    public void u4() {
        String str;
        b.a aVar = com.tplink.design.dialog.b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        if (!H4()) {
            P4(l4().f3());
        }
        ThirdPartyVPNClientViewModel l42 = l4();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        String str2 = "";
        if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
            str = str2;
        }
        String str3 = d4()[1];
        String connectionName = f4().E().getConnectionName();
        if (connectionName != null) {
            str2 = connectionName;
        }
        l42.u3(str, str3, str2);
    }
}
