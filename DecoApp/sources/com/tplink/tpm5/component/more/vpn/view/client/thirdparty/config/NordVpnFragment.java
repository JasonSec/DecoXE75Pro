package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.view.client.VPNClientActivity;
import com.tplink.tpm5.component.more.vpn.view.client.thirdparty.base.ThirdPartyVpnBaseFragment;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import gk.ys;
import gm.l;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0014J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\b\u0010\f\u001a\u00020\u0004H\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0014J\b\u0010\u0010\u001a\u00020\u0004H\u0014J\b\u0010\u0011\u001a\u00020\u0004H\u0014J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\b\u0010\u0013\u001a\u00020\u0004H\u0014J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¨\u0006\u001b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/NordVpnFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment;", "", "errorCode", "Lkotlin/d1;", "o5", "(Ljava/lang/Integer;)V", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "config", "n5", "C4", "J4", "K4", "", "j4", "W4", "q4", "r4", "t4", "u4", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "server", "s4", "<init>", "()V", "P7", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class NordVpnFragment extends ThirdPartyVpnBaseFragment {
    @NotNull
    public static final a P7 = new a((u) null);
    private static c S7;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/NordVpnFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/NordVpnFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final NordVpnFragment a(@NotNull ServerSettingBean serverSettingBean) {
            f0.p(serverSettingBean, "setting");
            NordVpnFragment nordVpnFragment = new NordVpnFragment();
            Bundle bundle = new Bundle();
            ThirdPartyVpnBaseFragment.a aVar = ThirdPartyVpnBaseFragment.f69701y2;
            bundle.putParcelable(ThirdPartyVpnBaseFragment.k4(), serverSettingBean);
            nordVpnFragment.setArguments(bundle);
            return nordVpnFragment;
        }
    }

    /* access modifiers changed from: private */
    public final void n5(ServerSettingBean serverSettingBean) {
        ThirdPartyServerBean E = f4().E();
        Boolean natEnable = serverSettingBean.getNatEnable();
        boolean booleanValue = natEnable != null ? natEnable.booleanValue() : true;
        String privateKey = serverSettingBean.getPrivateKey();
        String address = serverSettingBean.getAddress();
        String firstDnsServer = serverSettingBean.getFirstDnsServer();
        String secondaryDnsServer = serverSettingBean.getSecondaryDnsServer();
        Integer mtuSize = serverSettingBean.getMtuSize();
        int intValue = mtuSize != null ? mtuSize.intValue() : ThirdPartyVpnBaseFragment.b4();
        String publicKey = serverSettingBean.getPublicKey();
        String allowIps = serverSettingBean.getAllowIps();
        String endpointAddress = serverSettingBean.getEndpointAddress();
        Integer endpointPort = serverSettingBean.getEndpointPort();
        int intValue2 = endpointPort != null ? endpointPort.intValue() : ThirdPartyVpnBaseFragment.Y3();
        Integer keepAlive = serverSettingBean.getKeepAlive();
        int intValue3 = keepAlive != null ? keepAlive.intValue() : ThirdPartyVpnBaseFragment.a4();
        String country = E.getCountry();
        String region = E.getRegion();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        ServerSettingBean serverSettingBean2 = new ServerSettingBean((String) null, "wireguardvpn", "nordvpn", (String) null, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean(country, region, (String) null, vpnServerInfo != null ? vpnServerInfo.getToken() : null), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, Boolean.valueOf(booleanValue), privateKey, address, firstDnsServer, secondaryDnsServer, Integer.valueOf(intValue), publicKey, allowIps, endpointAddress, Integer.valueOf(intValue2), Integer.valueOf(intValue3), 65273, (u) null);
        if (F4()) {
            serverSettingBean2.setName(f4().P().getName());
            l4().N(serverSettingBean2, requireActivity() instanceof VPNClientActivity);
            return;
        }
        serverSettingBean2.setId(g4().getId());
        serverSettingBean2.setName(g4().getName());
        l4().C0(serverSettingBean2);
        b.a aVar = b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void o5(Integer num) {
        TPUnderlineButton tPUnderlineButton;
        View.OnClickListener iVar;
        ((ys) Y2()).f86759c.setLoading(num == null || num.intValue() == 0);
        if (num == null) {
            ((ys) Y2()).f86759c.setVisibility(0);
            ((ys) Y2()).f86760d.setVisibility(8);
            ((ys) Y2()).f86758b.setVisibility(8);
            return;
        }
        if (num.intValue() == 0) {
            l4().i3();
            ((ys) Y2()).f86759c.setVisibility(0);
            ((ys) Y2()).f86760d.setVisibility(8);
            ((ys) Y2()).f86758b.setVisibility(8);
            tPUnderlineButton = ((ys) Y2()).f86761e;
            iVar = new h(this);
        } else if (num.intValue() == 401) {
            o4();
            return;
        } else {
            ((ys) Y2()).f86759c.setLoading(false);
            ((ys) Y2()).f86759c.setVisibility(8);
            ((ys) Y2()).f86760d.setVisibility(8);
            ((ys) Y2()).f86758b.setVisibility(0);
            tPUnderlineButton = ((ys) Y2()).f86761e;
            iVar = new i(this);
        }
        tPUnderlineButton.setOnClickListener(iVar);
    }

    /* access modifiers changed from: private */
    public static final void p5(NordVpnFragment nordVpnFragment, View view) {
        if (S7 == null) {
            S7 = new c();
        }
        if (!S7.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/NordVpnFragment", "handleTokenVerifyEvent$lambda$4", new Object[]{view}))) {
            f0.p(nordVpnFragment, "this$0");
            nordVpnFragment.l4().i3();
        }
    }

    /* access modifiers changed from: private */
    public static final void q5(NordVpnFragment nordVpnFragment, View view) {
        String str;
        if (S7 == null) {
            S7 = new c();
        }
        if (!S7.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/NordVpnFragment", "handleTokenVerifyEvent$lambda$5", new Object[]{view}))) {
            f0.p(nordVpnFragment, "this$0");
            ThirdPartyVPNClientViewModel l42 = nordVpnFragment.l4();
            VpnServerConfigBean vpnServerInfo = nordVpnFragment.g4().getVpnServerInfo();
            if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
                str = "";
            }
            l42.i5(str);
        }
    }

    /* access modifiers changed from: private */
    public static final void r5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void C4() {
        D2(getString(R.string.vpn_client_add_vpn, getString(R.string.vpn_client_nord_vpn)));
    }

    /* access modifiers changed from: protected */
    public void J4() {
        l4().i3();
    }

    /* access modifiers changed from: protected */
    public void K4() {
        String str;
        if (!f0.g(g4().getType(), "wireguardvpn")) {
            return;
        }
        if (F4()) {
            l4().i3();
            return;
        }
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
        l42.i5(str);
    }

    /* access modifiers changed from: protected */
    public void W4() {
        super.W4();
        l4().A3().j(getViewLifecycleOwner(), new d(new NordVpnFragment$subscribeToViewModel$1(this)));
        l4().y3().j(getViewLifecycleOwner(), new e(new NordVpnFragment$subscribeToViewModel$2(this)));
        l4().z3().j(getViewLifecycleOwner(), new f(new NordVpnFragment$subscribeToViewModel$3(this)));
        l4().B3().j(getViewLifecycleOwner(), new g(new NordVpnFragment$subscribeToViewModel$4(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String j4() {
        return ThirdPartyVPNClientViewModel.P9;
    }

    /* access modifiers changed from: protected */
    public void q4() {
        String str;
        ServerSettingBean P = f4().P();
        byte[] Z = l4().Z();
        Charset charset = StandardCharsets.UTF_8;
        f0.o(charset, "UTF_8");
        String str2 = new String(Z, charset);
        String Q = g.Q(str2);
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
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        l4().N(new ServerSettingBean((String) null, "openvpn", vendors, name, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean((String) null, (String) null, (String) null, vpnServerInfo != null ? vpnServerInfo.getToken() : null), username, password, str2, str, f4().F(), (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134201585, (u) null), requireActivity() instanceof VPNClientActivity);
    }

    /* access modifiers changed from: protected */
    public void r4() {
        ThirdPartyServerBean E = f4().E();
        l4().W3(E.getCountryId(), E.getCityId());
    }

    /* access modifiers changed from: protected */
    public void s4(@NotNull ThirdPartyServerBean thirdPartyServerBean) {
        f0.p(thirdPartyServerBean, "server");
        f4().o0(false, true);
        l4().N4(g4());
    }

    /* access modifiers changed from: protected */
    public void t4() {
        b.a aVar = b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        byte[] Z = l4().Z();
        Charset charset = StandardCharsets.UTF_8;
        f0.o(charset, "UTF_8");
        String str = new String(Z, charset);
        String Q = g.Q(str);
        String id2 = g4().getId();
        String name = g4().getName();
        String type = g4().getType();
        String vendors = g4().getVendors();
        String username = g4().getUsername();
        String password = g4().getPassword();
        if (Q == null || Q.length() == 0) {
            Q = "";
        } else {
            f0.o(Q, "certMd5");
        }
        String str2 = Q;
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        String str3 = null;
        String country = vpnServerInfo != null ? vpnServerInfo.getCountry() : null;
        VpnServerConfigBean vpnServerInfo2 = g4().getVpnServerInfo();
        String region = vpnServerInfo2 != null ? vpnServerInfo2.getRegion() : null;
        VpnServerConfigBean vpnServerInfo3 = g4().getVpnServerInfo();
        String protocol = vpnServerInfo3 != null ? vpnServerInfo3.getProtocol() : null;
        VpnServerConfigBean vpnServerInfo4 = g4().getVpnServerInfo();
        if (vpnServerInfo4 != null) {
            str3 = vpnServerInfo4.getToken();
        }
        l4().C0(new ServerSettingBean(id2, type, vendors, name, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean(country, region, protocol, str3), username, password, str, str2, f4().F(), (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134201456, (u) null));
    }

    /* access modifiers changed from: protected */
    public void u4() {
        ThirdPartyServerBean E = f4().E();
        l4().W3(E.getCountryId(), E.getCityId());
    }
}
