package com.tplink.tpm5.component.more.vpn.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.google.zxing.client.result.k;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishAccountLoginResult;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishServerResult;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardResult;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVPNTokenResult;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnCountryResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnAccessTokenResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnCountryListResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerParams;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnUserInfoResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkAccountLoginResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkOpenVPNResult;
import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkServerBean;
import com.tplink.libtpnetwork.vpn.repository.ThirdPartyVpnRepository;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.params.ServerRemoveParams;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.ServerRemoveResult;
import gm.l;
import io.reactivex.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 }2\u00020\u0001:\u0001`B\u000f\u0012\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH\u0002J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\u0006\u0010\u0003\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\fJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u0004J\u0006\u0010\u001f\u001a\u00020\u001cJ\u0006\u0010 \u001a\u00020\u0004J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00122\u0006\u0010!\u001a\u00020\tJ\u0012\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u0012J\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u00122\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010!\u001a\u00020\t2\u0006\u0010+\u001a\u00020'J\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00122\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tJ\u0016\u00102\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\t2\u0006\u00101\u001a\u00020\tJ\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00122\u0006\u0010!\u001a\u00020\tJ$\u00107\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00122\u0006\u0010!\u001a\u00020\t2\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\tJ\u0012\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080$0\u0012J\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00122\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tJ\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00122\u0006\u0010!\u001a\u00020\tJ,\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00122\u0006\u0010!\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u00106\u001a\u00020\t2\u0006\u0010>\u001a\u00020\tJ$\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u00122\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\tJ\u001a\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0G0\u00122\u0006\u0010F\u001a\u00020\tJ\"\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0G0\u00122\u0006\u0010F\u001a\u00020\t2\u0006\u0010>\u001a\u00020\tJ\"\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0G0\u00122\u0006\u0010F\u001a\u00020\t2\u0006\u0010M\u001a\u00020LJ\u000e\u0010R\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020PJ\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012J\u0006\u0010T\u001a\u00020\u0004J\u000e\u0010V\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u001cJ\u000e\u0010X\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001cJ\u000e\u0010Z\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u001cJ\u0006\u0010[\u001a\u00020\u001cJ\u0006\u0010\\\u001a\u00020\u001cJ\u0006\u0010]\u001a\u00020\u001cJ\u000e\u0010^\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020PR\u0014\u0010b\u001a\u00020_8\u0002X\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0016\u0010j\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010iR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00020m8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00100m8\u0002X\u0004¢\u0006\u0006\n\u0004\bq\u0010oR\u0016\u0010t\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010SR\u0016\u0010W\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010SR\u0016\u0010Y\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010SR\u0016\u0010x\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010=¨\u0006~"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "bean", "Lkotlin/d1;", "p0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ClientAccessBean;", "clientAccess", "", "", "clientList", "k0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "F0", "Landroidx/lifecycle/LiveData;", "Y", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "U", "Lio/reactivex/z;", "W", "V", "Lio/reactivex/a;", "x0", "S", "F", "server", "r0", "l0", "", "c0", "E0", "b0", "w0", "token", "Lcom/tplink/libtpnetwork/vpn/bean/nordvpn/NordVPNTokenResult;", "G0", "", "Lcom/tplink/libtpnetwork/vpn/bean/nordvpn/NordVpnCountryResult;", "I", "", "countryId", "cityId", "P", "serverId", "a0", "username", "password", "Lcom/tplink/libtpnetwork/vpn/bean/surfshark/SurfSharkAccountLoginResult;", "j0", "otp", "E", "Lcom/tplink/libtpnetwork/vpn/bean/surfshark/SurfSharkOpenVPNResult;", "H", "name", "publicKey", "q0", "Lcom/tplink/libtpnetwork/vpn/bean/surfshark/SurfSharkServerBean;", "R", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishAccountLoginResult;", "i0", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishServerResult;", "J", "uuid", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;", "K", "authorizationCode", "redirectUri", "codeVerifier", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnAccessTokenResult;", "L", "accessToken", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnUserInfoResult;", "O", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnCountryListResult;", "M", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerParams;", "params", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnServerResult;", "N", "Landroid/content/Context;", "context", "d0", "Z", "C0", "isVPNGuideCardManuallyClosed", "D0", "isBannerShown", "v0", "isVPNDisconnectedTipShown", "B0", "h0", "g0", "e0", "f0", "Lcom/tplink/libtpnetwork/vpn/repository/ThirdPartyVpnRepository;", "a", "Lcom/tplink/libtpnetwork/vpn/repository/ThirdPartyVpnRepository;", "thirdPartyVpnRepository", "b", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "vpnClientInfo", "c", "vpnClientInfoCache", "d", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "serverListInfo", "e", "serverListInfoCache", "Landroidx/lifecycle/f0;", "f", "Landroidx/lifecycle/f0;", "vpnClientInfoData", "g", "serverListInfoData", "h", "mIsVPNGuideCardManuallyClosed", "i", "j", "k", "mVPNStartConnectingTime", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "l", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class MeshVPNClientRepository extends d {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f69422l = new a((u) null);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final String[] f69423m = {"AE", "AF", "BH", "CN", "DZ", "EG", "IN", "IQ", "IR", "JO", "KP", "KW", k.f26953r, "LY", "MA", "OM", "QA", "SA", "SD", "SY", "TJ", "TN"};

    /* renamed from: n  reason: collision with root package name */
    private static final int f69424n = 10000;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ThirdPartyVpnRepository f69425a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public VPNClientInfoBean f69426b = new VPNClientInfoBean((Boolean) null, (Boolean) null, (ServerSettingBean) null, (ClientAccessBean) null, 15, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public VPNClientInfoBean f69427c = new VPNClientInfoBean((Boolean) null, (Boolean) null, (ServerSettingBean) null, (ClientAccessBean) null, 15, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public ServerListBean f69428d = new ServerListBean((Integer) null, (List) null, 3, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public ServerListBean f69429e = new ServerListBean((Integer) null, (List) null, 3, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<VPNClientInfoBean> f69430f = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final f0<ServerListBean> f69431g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f69432h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f69433i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f69434j = true;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f69435k;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository$a;", "", "", "", "LIMITED_REGION", "[Ljava/lang/String;", "", "VPN_CONNECTING_TIME", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MeshVPNClientRepository(@NotNull c cVar) {
        super(cVar);
        kotlin.jvm.internal.f0.p(cVar, "meshNetworkContext");
        this.f69425a = (ThirdPartyVpnRepository) com.tplink.apps.network.cloud.c.a(cVar.f44350a, ThirdPartyVpnRepository.class);
    }

    /* access modifiers changed from: private */
    public static final void A0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void F0(ServerSettingBean serverSettingBean) {
        String str;
        List serverList = this.f69428d.getServerList();
        if (serverList == null) {
            serverList = new ArrayList();
        }
        Iterator it2 = serverList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ServerSettingBean serverSettingBean2 = (ServerSettingBean) it2.next();
            if (kotlin.jvm.internal.f0.g(serverSettingBean2.getId(), serverSettingBean.getId())) {
                serverSettingBean2.setName(serverSettingBean.getName());
                serverSettingBean2.setUsername(serverSettingBean.getUsername());
                serverSettingBean2.setPassword(serverSettingBean.getPassword());
                serverSettingBean2.setFilename(serverSettingBean.getFilename());
                serverSettingBean2.setCert(serverSettingBean.getCert());
                serverSettingBean2.setMd5(serverSettingBean.getMd5());
                serverSettingBean2.setVpnServer(serverSettingBean.getVpnServer());
                serverSettingBean2.setEncryption(serverSettingBean.getEncryption());
                ClientIpSecBean ipSec = serverSettingBean2.getIpSec();
                if (ipSec != null) {
                    ClientIpSecBean ipSec2 = serverSettingBean.getIpSec();
                    if (ipSec2 == null || (str = ipSec2.getPsk()) == null) {
                        str = ipSec.getPsk();
                    }
                    ipSec.setPsk(str);
                }
                serverSettingBean2.setNatEnable(serverSettingBean.getNatEnable());
                serverSettingBean2.setPrivateKey(serverSettingBean.getPrivateKey());
                serverSettingBean2.setAddress(serverSettingBean.getAddress());
                serverSettingBean2.setFirstDnsServer(serverSettingBean.getFirstDnsServer());
                serverSettingBean2.setSecondaryDnsServer(serverSettingBean.getSecondaryDnsServer());
                serverSettingBean2.setMtuSize(serverSettingBean.getMtuSize());
                serverSettingBean2.setPublicKey(serverSettingBean.getPublicKey());
                serverSettingBean2.setAllowIps(serverSettingBean.getAllowIps());
                serverSettingBean2.setEndpointAddress(serverSettingBean.getEndpointAddress());
                serverSettingBean2.setEndpointPort(serverSettingBean.getEndpointPort());
                serverSettingBean2.setKeepAlive(serverSettingBean.getKeepAlive());
                String vendors = serverSettingBean.getVendors();
                if (vendors != null) {
                    serverSettingBean2.setVendors(vendors);
                }
                VpnServerConfigBean vpnServerInfo = serverSettingBean.getVpnServerInfo();
                if (vpnServerInfo != null) {
                    serverSettingBean2.setVpnServerInfo(vpnServerInfo);
                }
            }
        }
        this.f69431g.n(this.f69428d);
    }

    /* access modifiers changed from: private */
    public static final void G(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Long Q(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Long) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void k0(VPNClientInfoBean vPNClientInfoBean, ClientAccessBean clientAccessBean, List<String> list) {
        List<String> removeClientList;
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            ClientAccessBean clientAccess = vPNClientInfoBean.getClientAccess();
            boolean z10 = false;
            if (!(clientAccess == null || (removeClientList = clientAccess.getRemoveClientList()) == null || !removeClientList.contains(next))) {
                z10 = true;
            }
            if (z10) {
                it2.remove();
            }
        }
        List<String> addClientList = clientAccessBean.getAddClientList();
        if (addClientList != null) {
            for (String add : addClientList) {
                list.add(add);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void m0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n0(MeshVPNClientRepository meshVPNClientRepository) {
        kotlin.jvm.internal.f0.p(meshVPNClientRepository, "this$0");
        Serializable a10 = com.tplink.libtputility.serialize.a.a(meshVPNClientRepository.f69428d);
        kotlin.jvm.internal.f0.o(a10, "clone(serverListInfo)");
        meshVPNClientRepository.f69429e = (ServerListBean) a10;
    }

    /* access modifiers changed from: private */
    public static final void o0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void p0(VPNClientInfoBean vPNClientInfoBean) {
        List<String> clientList;
        Boolean enable = vPNClientInfoBean.getEnable();
        if (enable != null) {
            this.f69426b.setEnable(Boolean.valueOf(enable.booleanValue()));
        }
        Boolean killEnable = vPNClientInfoBean.getKillEnable();
        if (killEnable != null) {
            this.f69426b.setKillEnable(Boolean.valueOf(killEnable.booleanValue()));
        }
        ClientAccessBean clientAccess = vPNClientInfoBean.getClientAccess();
        if (clientAccess != null) {
            ClientAccessBean clientAccess2 = this.f69426b.getClientAccess();
            if (clientAccess2 != null) {
                clientAccess2.setType(clientAccess.getType());
            }
            ClientAccessBean clientAccess3 = this.f69426b.getClientAccess();
            if (!(clientAccess3 == null || (clientList = clientAccess3.getClientList()) == null)) {
                k0(vPNClientInfoBean, clientAccess, clientList);
            }
        }
        ServerSettingBean serverSetting = vPNClientInfoBean.getServerSetting();
        if (serverSetting != null) {
            List serverList = this.f69428d.getServerList();
            if (serverList == null) {
                serverList = new ArrayList();
            }
            Iterator it2 = serverList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ServerSettingBean serverSettingBean = (ServerSettingBean) it2.next();
                if (kotlin.jvm.internal.f0.g(serverSettingBean.getId(), serverSetting.getId())) {
                    this.f69426b.setServerSetting((ServerSettingBean) com.tplink.libtputility.serialize.a.a(serverSettingBean));
                    ServerSettingBean serverSetting2 = this.f69426b.getServerSetting();
                    if (serverSetting2 != null) {
                        serverSetting2.setStatus("connecting");
                    }
                }
            }
        }
        this.f69430f.n(this.f69426b);
    }

    /* access modifiers changed from: private */
    public static final void s0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z0(MeshVPNClientRepository meshVPNClientRepository) {
        kotlin.jvm.internal.f0.p(meshVPNClientRepository, "this$0");
        Serializable a10 = com.tplink.libtputility.serialize.a.a(meshVPNClientRepository.f69426b);
        kotlin.jvm.internal.f0.o(a10, "clone(vpnClientInfo)");
        meshVPNClientRepository.f69427c = (VPNClientInfoBean) a10;
    }

    public final void B0(boolean z10) {
        this.f69434j = z10;
    }

    public final void C0() {
        this.f69432h = true;
        this.mNetworkDataStoreDAO.t1();
    }

    public final void D0(boolean z10) {
        this.f69432h = z10;
    }

    @NotNull
    public final io.reactivex.a E(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "token");
        kotlin.jvm.internal.f0.p(str2, "otp");
        io.reactivex.a u22 = this.f69425a.u2(str, str2, ((c) getNetworkContext()).r(), ((c) getNetworkContext()).C());
        kotlin.jvm.internal.f0.o(u22, "thirdPartyVpnRepository.…erDeviceIdMd5()\n        )");
        return u22;
    }

    public final void E0() {
        this.mAppDataStoreDAO.N1();
    }

    @NotNull
    public final z<ServerSettingBean> F(@NotNull ServerSettingBean serverSettingBean) {
        kotlin.jvm.internal.f0.p(serverSettingBean, "bean");
        z<R> N1 = postRequestForSet(r.D6, serverSettingBean, ServerSettingBean.class).V(new g(new MeshVPNClientRepository$addServer$1(serverSettingBean, this))).N1();
        kotlin.jvm.internal.f0.o(N1, "fun addServer(bean: Serv…   }.toObservable()\n    }");
        return N1;
    }

    @NotNull
    public final z<NordVPNTokenResult> G0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "token");
        z<NordVPNTokenResult> N2 = this.f69425a.N2(str);
        kotlin.jvm.internal.f0.o(N2, "thirdPartyVpnRepository.verifyToken(token)");
        return N2;
    }

    @NotNull
    public final z<SurfSharkOpenVPNResult> H(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "token");
        z<SurfSharkOpenVPNResult> v22 = this.f69425a.v2(str, ((c) getNetworkContext()).r(), ((c) getNetworkContext()).C());
        kotlin.jvm.internal.f0.o(v22, "thirdPartyVpnRepository.…erDeviceIdMd5()\n        )");
        return v22;
    }

    @NotNull
    public final z<List<NordVpnCountryResult>> I() {
        z<List<NordVpnCountryResult>> x22 = this.f69425a.x2();
        kotlin.jvm.internal.f0.o(x22, "thirdPartyVpnRepository.countryList");
        return x22;
    }

    @NotNull
    public final z<IPVanishServerResult> J(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "token");
        z<IPVanishServerResult> y22 = this.f69425a.y2(str);
        kotlin.jvm.internal.f0.o(y22, "thirdPartyVpnRepository.…IPVanishServerList(token)");
        return y22;
    }

    @NotNull
    public final z<IPVanishWireGuardResult> K(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        kotlin.jvm.internal.f0.p(str, "token");
        kotlin.jvm.internal.f0.p(str2, "server");
        kotlin.jvm.internal.f0.p(str3, "publicKey");
        kotlin.jvm.internal.f0.p(str4, "uuid");
        z<IPVanishWireGuardResult> z22 = this.f69425a.z2(str, str2, str3, str4);
        kotlin.jvm.internal.f0.o(z22, "thirdPartyVpnRepository.… server, publicKey, uuid)");
        return z22;
    }

    @NotNull
    public final z<PureVpnAccessTokenResult> L(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        kotlin.jvm.internal.f0.p(str, "authorizationCode");
        kotlin.jvm.internal.f0.p(str2, e.f17502c);
        kotlin.jvm.internal.f0.p(str3, "codeVerifier");
        z<PureVpnAccessTokenResult> C2 = this.f69425a.C2(str, str2, str3);
        kotlin.jvm.internal.f0.o(C2, "thirdPartyVpnRepository.…edirectUri, codeVerifier)");
        return C2;
    }

    @NotNull
    public final z<PureVpnResult<PureVpnCountryListResult>> M(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "accessToken");
        kotlin.jvm.internal.f0.p(str2, "uuid");
        z<PureVpnResult<PureVpnCountryListResult>> D2 = this.f69425a.D2(str, str2);
        kotlin.jvm.internal.f0.o(D2, "thirdPartyVpnRepository.…ryList(accessToken, uuid)");
        return D2;
    }

    @NotNull
    public final z<PureVpnResult<PureVpnServerResult>> N(@NotNull String str, @NotNull PureVpnServerParams pureVpnServerParams) {
        kotlin.jvm.internal.f0.p(str, "accessToken");
        kotlin.jvm.internal.f0.p(pureVpnServerParams, "params");
        z<PureVpnResult<PureVpnServerResult>> E2 = this.f69425a.E2(str, pureVpnServerParams);
        kotlin.jvm.internal.f0.o(E2, "thirdPartyVpnRepository.…List(accessToken, params)");
        return E2;
    }

    @NotNull
    public final z<PureVpnResult<PureVpnUserInfoResult>> O(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "accessToken");
        z<PureVpnResult<PureVpnUserInfoResult>> F2 = this.f69425a.F2(str);
        kotlin.jvm.internal.f0.o(F2, "thirdPartyVpnRepository.…eVpnUserInfo(accessToken)");
        return F2;
    }

    @NotNull
    public final z<Long> P(long j10, long j11) {
        z<R> map = this.f69425a.A2(j10, j11).map(new f(MeshVPNClientRepository$getServerInfo$1.f69436a));
        kotlin.jvm.internal.f0.o(map, "thirdPartyVpnRepository.…urn@map -1L\n            }");
        return map;
    }

    @NotNull
    public final z<List<SurfSharkServerBean>> R() {
        z<List<SurfSharkServerBean>> G2 = this.f69425a.G2(((c) getNetworkContext()).r(), ((c) getNetworkContext()).C());
        kotlin.jvm.internal.f0.o(G2, "thirdPartyVpnRepository.…erDeviceIdMd5()\n        )");
        return G2;
    }

    @NotNull
    public final z<ServerListBean> S() {
        z<R> N1 = postRequestForGet(r.C6, null, ServerListBean.class).V(new e(new MeshVPNClientRepository$getServerListInfo$1(this))).N1();
        kotlin.jvm.internal.f0.o(N1, "fun getServerListInfo():…   }.toObservable()\n    }");
        return N1;
    }

    @NotNull
    public final LiveData<ServerListBean> U() {
        return this.f69431g;
    }

    @NotNull
    public final z<VPNClientInfoBean> V() {
        z<R> N1 = postRequestForGet(r.A6, null, VPNClientInfoBean.class).N1();
        kotlin.jvm.internal.f0.o(N1, "postRequestForGet(\n     …\n        ).toObservable()");
        return N1;
    }

    @NotNull
    public final z<VPNClientInfoBean> W() {
        z<VPNClientInfoBean> doOnNext = V().doOnNext(new a(new MeshVPNClientRepository$getVPNClientInfo$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "fun getVPNClientInfo(): …    }\n            }\n    }");
        return doOnNext;
    }

    @NotNull
    public final LiveData<VPNClientInfoBean> Y() {
        return this.f69430f;
    }

    @NotNull
    public final z<Boolean> Z() {
        z<Boolean> Z = this.mNetworkDataStoreDAO.Z();
        kotlin.jvm.internal.f0.o(Z, "mNetworkDataStoreDAO.vpnGuideCardManuallyClosed");
        return Z;
    }

    @NotNull
    public final z<String> a0(@NotNull String str, long j10) {
        kotlin.jvm.internal.f0.p(str, "token");
        z<String> H2 = this.f69425a.H2(str, j10);
        kotlin.jvm.internal.f0.o(H2, "thirdPartyVpnRepository.…rdConfig(token, serverId)");
        return H2;
    }

    public final boolean b0() {
        return this.mAppDataStoreDAO.h0();
    }

    public final boolean c0() {
        return this.mAppDataStoreDAO.i0();
    }

    public final boolean d0(@NotNull Context context) {
        String regionCode;
        kotlin.jvm.internal.f0.p(context, "context");
        TCAccountBean d10 = ((c) getNetworkContext()).f44350a.d();
        String str = null;
        RegionCode fromSymbol = RegionCode.fromSymbol(d10 != null ? d10.getCountryCode() : null);
        String regionString = RegionCode.getRegionString(context);
        kotlin.jvm.internal.f0.o(regionString, "getRegionString(context)");
        Locale locale = Locale.ROOT;
        String upperCase = regionString.toUpperCase(locale);
        kotlin.jvm.internal.f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String[] strArr = f69423m;
        if (!(fromSymbol == null || (regionCode = fromSymbol.getRegionCode()) == null)) {
            str = regionCode.toUpperCase(locale);
            kotlin.jvm.internal.f0.o(str, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        }
        return ArraysKt___ArraysKt.T8(strArr, str) || ArraysKt___ArraysKt.T8(strArr, upperCase);
    }

    public final boolean e0() {
        return !this.f69432h && !this.f69433i;
    }

    public final boolean f0(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        if (!((c) getNetworkContext()).O8() || d0(context)) {
            return false;
        }
        return ((c) getNetworkContext()).L8() || ((c) getNetworkContext()).f9();
    }

    public final boolean g0() {
        return System.currentTimeMillis() - this.f69435k < 10000;
    }

    public final boolean h0() {
        return this.f69434j;
    }

    @NotNull
    public final z<IPVanishAccountLoginResult> i0(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "username");
        kotlin.jvm.internal.f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        z<IPVanishAccountLoginResult> L2 = this.f69425a.L2(str, str2);
        kotlin.jvm.internal.f0.o(L2, "thirdPartyVpnRepository.…anish(username, password)");
        return L2;
    }

    @NotNull
    public final z<SurfSharkAccountLoginResult> j0(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "username");
        kotlin.jvm.internal.f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        z<SurfSharkAccountLoginResult> K2 = this.f69425a.K2(str, str2, ((c) getNetworkContext()).r(), ((c) getNetworkContext()).C());
        kotlin.jvm.internal.f0.o(K2, "thirdPartyVpnRepository.…erDeviceIdMd5()\n        )");
        return K2;
    }

    @NotNull
    public final io.reactivex.a l0(@NotNull ServerSettingBean serverSettingBean) {
        kotlin.jvm.internal.f0.p(serverSettingBean, "bean");
        ServerSettingBean serverSettingBean2 = (ServerSettingBean) com.tplink.libtputility.serialize.a.a(serverSettingBean);
        if (kotlin.jvm.internal.f0.g(serverSettingBean2.getVendors(), "surfshark") && kotlin.jvm.internal.f0.g(serverSettingBean2.getType(), "openvpn")) {
            serverSettingBean2.setVpnServer((String) null);
        }
        io.reactivex.a t02 = postRequestForSet(r.F6, serverSettingBean2, Boolean.class).U(new h(new MeshVPNClientRepository$modifyServer$1(this, serverSettingBean))).Q(new i(this)).S(new j(new MeshVPNClientRepository$modifyServer$3(this))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun modifyServer(bean: S…  }.ignoreElement()\n    }");
        return t02;
    }

    @NotNull
    public final z<Boolean> q0(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        kotlin.jvm.internal.f0.p(str, "token");
        kotlin.jvm.internal.f0.p(str2, "name");
        kotlin.jvm.internal.f0.p(str3, "publicKey");
        z<Boolean> M2 = this.f69425a.M2(str, str2, str3, ((c) getNetworkContext()).r(), ((c) getNetworkContext()).C());
        kotlin.jvm.internal.f0.o(M2, "thirdPartyVpnRepository.…erDeviceIdMd5()\n        )");
        return M2;
    }

    @NotNull
    public final io.reactivex.a r0(@NotNull ServerSettingBean serverSettingBean) {
        kotlin.jvm.internal.f0.p(serverSettingBean, "server");
        ArrayList arrayList = new ArrayList();
        String id2 = serverSettingBean.getId();
        if (id2 == null) {
            id2 = "";
        }
        arrayList.add(id2);
        io.reactivex.a t02 = postRequestForSet(r.E6, new ServerRemoveParams(arrayList), ServerRemoveResult.class).U(new b(new MeshVPNClientRepository$removeServer$1(this, serverSettingBean))).V(new c(new MeshVPNClientRepository$removeServer$2(this, serverSettingBean))).S(new d(new MeshVPNClientRepository$removeServer$3(this, serverSettingBean))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun removeServer(server:…  }.ignoreElement()\n    }");
        return t02;
    }

    public final void v0(boolean z10) {
        this.f69433i = z10;
    }

    public final void w0() {
        this.mAppDataStoreDAO.Q0();
    }

    @NotNull
    public final io.reactivex.a x0(@NotNull VPNClientInfoBean vPNClientInfoBean) {
        kotlin.jvm.internal.f0.p(vPNClientInfoBean, "bean");
        io.reactivex.a t02 = postRequestForSet(r.B6, vPNClientInfoBean, Boolean.class).U(new k(new MeshVPNClientRepository$setVPNClientInfo$1(this, vPNClientInfoBean))).Q(new l(this)).S(new m(new MeshVPNClientRepository$setVPNClientInfo$3(this))).t0();
        kotlin.jvm.internal.f0.o(t02, "fun setVPNClientInfo(bea…  }.ignoreElement()\n    }");
        return t02;
    }
}
