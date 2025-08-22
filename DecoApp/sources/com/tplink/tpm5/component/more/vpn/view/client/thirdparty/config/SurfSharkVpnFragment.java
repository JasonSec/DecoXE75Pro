package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.content.Context;
import android.os.Bundle;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.design.dialog.b;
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
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0014J\b\u0010\u0005\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\u0002H\u0014J\b\u0010\n\u001a\u00020\u0002H\u0014J\b\u0010\u000b\u001a\u00020\u0002H\u0014J\b\u0010\f\u001a\u00020\u0002H\u0014J\b\u0010\r\u001a\u00020\u0002H\u0014J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¨\u0006\u0015"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/SurfSharkVpnFragment;", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/base/ThirdPartyVpnBaseFragment;", "Lkotlin/d1;", "g5", "C4", "J4", "K4", "", "j4", "W4", "q4", "r4", "t4", "u4", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "server", "s4", "<init>", "()V", "P7", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SurfSharkVpnFragment extends ThirdPartyVpnBaseFragment {
    @NotNull
    public static final a P7 = new a((u) null);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/SurfSharkVpnFragment$a;", "", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "setting", "Lcom/tplink/tpm5/component/more/vpn/view/client/thirdparty/config/SurfSharkVpnFragment;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final SurfSharkVpnFragment a(@NotNull ServerSettingBean serverSettingBean) {
            f0.p(serverSettingBean, "setting");
            SurfSharkVpnFragment surfSharkVpnFragment = new SurfSharkVpnFragment();
            Bundle bundle = new Bundle();
            ThirdPartyVpnBaseFragment.a aVar = ThirdPartyVpnBaseFragment.f69701y2;
            bundle.putParcelable(ThirdPartyVpnBaseFragment.k4(), serverSettingBean);
            surfSharkVpnFragment.setArguments(bundle);
            return surfSharkVpnFragment;
        }
    }

    /* access modifiers changed from: private */
    public final void g5() {
        ThirdPartyServerBean E = f4().E();
        Boolean natEnable = g4().getNatEnable();
        boolean booleanValue = natEnable != null ? natEnable.booleanValue() : true;
        String privateKey = F4() ? d4()[0] : g4().getPrivateKey();
        String W3 = F4() ? ThirdPartyVpnBaseFragment.W3() : g4().getAddress();
        String Z3 = F4() ? ThirdPartyVpnBaseFragment.Z3() : g4().getFirstDnsServer();
        String c42 = F4() ? ThirdPartyVpnBaseFragment.c4() : g4().getSecondaryDnsServer();
        Integer valueOf = F4() ? Integer.valueOf(ThirdPartyVpnBaseFragment.b4()) : g4().getMtuSize();
        String publicKey = E.getPublicKey();
        String X3 = F4() ? ThirdPartyVpnBaseFragment.X3() : g4().getAllowIps();
        String connectionName = E.getConnectionName();
        Integer valueOf2 = F4() ? Integer.valueOf(ThirdPartyVpnBaseFragment.Y3()) : g4().getEndpointPort();
        Integer valueOf3 = F4() ? Integer.valueOf(ThirdPartyVpnBaseFragment.a4()) : g4().getKeepAlive();
        String country = E.getCountry();
        String region = E.getRegion();
        VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
        ServerSettingBean serverSettingBean = new ServerSettingBean((String) null, "wireguardvpn", "surfshark", (String) null, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean(country, region, (String) null, vpnServerInfo != null ? vpnServerInfo.getToken() : null, 4, (u) null), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, Boolean.valueOf(booleanValue), privateKey, W3, Z3, c42, valueOf, publicKey, X3, connectionName, valueOf2, valueOf3, 65273, (u) null);
        if (F4()) {
            serverSettingBean.setName(f4().P().getName());
            l4().N(serverSettingBean, requireActivity() instanceof VPNClientActivity);
            return;
        }
        serverSettingBean.setId(g4().getId());
        serverSettingBean.setName(g4().getName());
        l4().C0(serverSettingBean);
        b.a aVar = b.f46261a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void h5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void C4() {
        D2(getString(R.string.vpn_client_add_vpn, getString(R.string.vpn_client_surk_shark)));
    }

    /* access modifiers changed from: protected */
    public void J4() {
        l4().l4();
    }

    /* access modifiers changed from: protected */
    public void K4() {
        l4().l4();
    }

    /* access modifiers changed from: protected */
    public void W4() {
        super.W4();
        l4().j4().j(getViewLifecycleOwner(), new m(new SurfSharkVpnFragment$subscribeToViewModel$1(this)));
        l4().i4().j(getViewLifecycleOwner(), new n(new SurfSharkVpnFragment$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String j4() {
        return ThirdPartyVPNClientViewModel.M5;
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
        String h32 = l42.h3(K, connectionName);
        String Q = g.Q(h32);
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
        l4().N(new ServerSettingBean((String) null, "openvpn", vendors, name, (String) null, (String) null, (String) null, (String) null, new VpnServerConfigBean(country, region, K2, vpnServerInfo != null ? vpnServerInfo.getToken() : null), username, password, h32, str, f4().F(), (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134201585, (u) null), requireActivity() instanceof VPNClientActivity);
    }

    /* access modifiers changed from: protected */
    public void r4() {
        String str;
        ServerSettingBean P = f4().P();
        if (!H4()) {
            P4(l4().f3());
        }
        if (!f0.g(l4().i4().f(), Boolean.TRUE)) {
            b.a aVar = b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
            ThirdPartyVPNClientViewModel l42 = l4();
            VpnServerConfigBean vpnServerInfo = g4().getVpnServerInfo();
            String str2 = "";
            if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
                str = str2;
            }
            String name = P.getName();
            if (name != null) {
                str2 = name;
            }
            l42.b5(str, str2, d4()[1]);
            return;
        }
        g5();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0071, code lost:
        if (r1 != null) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0037, code lost:
        if (r1 != null) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s4(@org.jetbrains.annotations.NotNull com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r5) {
        /*
            r4 = this;
            java.lang.String r0 = "server"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r4.g4()
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = "openvpn"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            r1 = 2131953276(0x7f13067c, float:1.9543018E38)
            r2 = 0
            if (r0 == 0) goto L_0x0043
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r4.g4()
            java.lang.String r0 = r0.getVpnServer()
            java.lang.String r3 = r5.getConnectionName()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 != 0) goto L_0x0043
            android.app.Dialog r5 = r4.getDialog()
            java.lang.String r0 = r4.getString(r1)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003d
        L_0x0039:
            int r2 = r1.getMeasuredHeight()
        L_0x003d:
            nk.b.B(r5, r0, r2)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L_0x0098
        L_0x0043:
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r4.g4()
            java.lang.String r0 = r0.getType()
            java.lang.String r3 = "wireguardvpn"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x0074
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = r4.g4()
            java.lang.String r0 = r0.getEndpointAddress()
            java.lang.String r5 = r5.getConnectionName()
            boolean r5 = kotlin.jvm.internal.f0.g(r0, r5)
            if (r5 != 0) goto L_0x0074
            android.app.Dialog r5 = r4.getDialog()
            java.lang.String r0 = r4.getString(r1)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003d
            goto L_0x0039
        L_0x0074:
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960788(0x7f1323d4, float:1.9558255E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x0089
            int r2 = r1.getMeasuredHeight()
        L_0x0089:
            nk.b.B(r5, r0, r2)
            com.tplink.tpm5.component.more.vpn.adapter.client.ThirdPartyServerConfigAdapter r5 = r4.f4()
            boolean r5 = r5.j0()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
        L_0x0098:
            r4.h2(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config.SurfSharkVpnFragment.s4(com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean):void");
    }

    /* access modifiers changed from: protected */
    public void t4() {
        String str;
        b.a aVar = b.f46261a;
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
        String h32 = l42.h3(K, connectionName);
        String Q = g.Q(h32);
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
        l4().C0(new ServerSettingBean(id2, type, vendors, name, (String) null, (String) null, (String) null, E.getConnectionName(), new VpnServerConfigBean(country, region, K2, vpnServerInfo != null ? vpnServerInfo.getToken() : null), username, password, h32, str, f4().F(), (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134201456, (u) null));
    }

    /* access modifiers changed from: protected */
    public void u4() {
        g5();
    }
}
