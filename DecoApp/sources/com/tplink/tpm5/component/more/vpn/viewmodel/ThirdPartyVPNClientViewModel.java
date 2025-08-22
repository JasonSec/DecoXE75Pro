package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.app.Application;
import android.util.Base64;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.google.gson.Gson;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.base.lib.b;
import com.tplink.libtpnetwork.cloud.m;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardConfigBean;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardConfigInterfaceBean;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardConfigPeerBean;
import com.tplink.libtpnetwork.vpn.bean.ipvanish.IPVanishWireGuardResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnServerParams;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.analysis.bean.CaptivePortalAnalysisBean;
import com.tplink.tpm5.component.more.vpn.bean.PureVpnTokenBean;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import gm.l;
import io.reactivex.e0;
import io.reactivex.h0;
import io.reactivex.z;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.text.d;
import ol.g;
import org.bouncycastle.crypto.generators.o0;
import org.bouncycastle.crypto.params.m2;
import org.bouncycastle.crypto.params.n2;
import org.bouncycastle.crypto.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 §\u00012\u00020\u0001:\u0002¨\u0001B+\u0012\b\u0010 \u0001\u001a\u00030\u0001\u0012\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001\u0012\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002J\u0016\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002J\b\u0010\u0015\u001a\u00020\u0002H\u0002J\u0006\u0010\u0016\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0018\u001a\u00020\u0002J\u0006\u0010\u0019\u001a\u00020\u0002J\u0006\u0010\u001a\u001a\u00020\u000eJ\u0016\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002J\u0016\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u0014\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u001fJ\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001fJ\u0014\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u001fJ\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u001fJ\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001fJ\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001fJ\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001fJ\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001fJ\f\u0010,\u001a\b\u0012\u0004\u0012\u00020#0\u001fJ\u0014\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u001fJ\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001fJ\u0014\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u001fJ\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001fJ\u000e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001fJ\u0014\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u001fJ\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001fJ\u000e\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u0004J\u000e\u00108\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u0004J\u000e\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u0002J\u0006\u0010;\u001a\u00020\u000eJ\u0016\u0010>\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020&J\u0016\u0010@\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00022\u0006\u0010?\u001a\u00020&J\u0016\u0010C\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u0002J\u0016\u0010E\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u0002J\u0016\u0010F\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u0002J\u000e\u0010G\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u0002J\u0006\u0010H\u001a\u00020\u000eJ\u0016\u0010I\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u0002J\u000e\u0010K\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u0002J\u001e\u0010M\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u0002J\u0006\u0010N\u001a\u00020\u000eJ\u0006\u0010O\u001a\u00020\u0002J\u000e\u0010Q\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u0002J\u0016\u0010S\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u0002J&\u0010W\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u0002J\u0014\u0010X\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0013\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00020Y¢\u0006\u0004\bZ\u0010[J\u001e\u0010]\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u0002J\u0006\u0010^\u001a\u00020 J\b\u0010_\u001a\u00020\u000eH\u0014J\u000e\u0010a\u001a\u00020\u00022\u0006\u0010`\u001a\u00020#J\u0006\u0010b\u001a\u00020 R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010A\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0016\u0010B\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0016\u0010R\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010dR\u0016\u0010\t\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010dR\u0016\u0010j\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010dR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020 0k8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001c\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0k8\u0002X\u0004¢\u0006\u0006\n\u0004\bo\u0010mR\"\u0010r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0k8\u0002X\u0004¢\u0006\u0006\n\u0004\bq\u0010mR\u001c\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0k8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010mR\u001c\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040k8\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010mR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0k8\u0002X\u0004¢\u0006\u0006\n\u0004\bw\u0010mR\u001c\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0k8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010mR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020#0k8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010mR\u001c\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0k8\u0002X\u0004¢\u0006\u0006\n\u0004\b}\u0010mR#\u0010\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0k8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010mR \u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0k8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010mR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040k8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010mR \u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R$\u0010\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0k8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010mR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040k8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010mR$\u0010\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0k8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010mR\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020 0k8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010mR\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006©\u0001"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel;", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNClientViewModel;", "", "result", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "g3", "Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishWireGuardResult;", "m3", "e3", "codeVerifier", "d3", "", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "serverList", "Lkotlin/d1;", "I4", "serverName", "", "D3", "command", "H4", "e4", "r4", "s4", "C3", "V3", "t4", "protocol", "connectionName", "h3", "n3", "Landroidx/lifecycle/LiveData;", "", "a4", "E3", "", "A3", "y3", "", "z3", "B3", "f4", "k4", "h4", "g4", "j4", "i4", "o3", "p3", "x3", "M3", "L3", "G3", "server", "N4", "bean", "h5", "token", "i5", "i3", "countryId", "cityId", "W3", "serverId", "u4", "username", "password", "D4", "otp", "W2", "e5", "a3", "l4", "z4", "accessToken", "q3", "publicKey", "u3", "M4", "F3", "authorizationCode", "Q3", "accountCode", "H3", "Lcom/tplink/tpm5/component/more/vpn/bean/PureVpnTokenBean;", "info", "countryCode", "N3", "b4", "", "f3", "()[Ljava/lang/String;", "name", "b5", "x4", "onCleared", "mode", "q4", "y4", "z", "Ljava/lang/String;", "A", "B", "C", "D", "E", "codeChallenge", "Lcom/tplink/base/lib/b;", "F", "Lcom/tplink/base/lib/b;", "serverRefreshEvent", "G", "nordTokenVerifyEvent", "H", "nordCountryListData", "I", "nordTargetServerIdData", "J", "nordWireGuardConfigData", "K", "surfSharkLoginEvent", "L", "surfSharkMfaVerifyEvent", "M", "surfSharkMfaResendEvent", "P", "surfSharkSubscribeEvent", "Q", "surfSharkServersData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "S", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "ipVanishLoginEvent", "W", "ipVanishServersData", "X", "ipVanishWireGuardConfigData", "Y", "pureVPNLoginEvent", "Z", "pureVPNCountriesData", "b1", "pureVPNConfigurationData", "i1", "pingTestResultData", "v1", "surfSharkRegisterKeyEvent", "Lio/reactivex/disposables/b;", "x1", "Lio/reactivex/disposables/b;", "pingTestDisposable", "Lio/reactivex/disposables/a;", "y1", "Lio/reactivex/disposables/a;", "pingTaskDisposable", "Lio/reactivex/h0;", "V1", "Lio/reactivex/h0;", "pingExecutorService", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "b2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class ThirdPartyVPNClientViewModel extends VPNClientViewModel {
    @NotNull
    private static final String Ad = "Endpoint";
    @NotNull
    private static final String Bd = "PersistentKeepalive";
    private static final int Cd = 25;
    private static final int Dd = 43;
    @NotNull
    public static final String E3 = "https://auth.purevpn.com/oauth2/authorize";
    @NotNull
    public static final String E4 = "70047852-b9a9-4cba-9545-886d71804307";
    private static final int Ed = 128;
    @NotNull
    public static final String G5 = "https://www.tp-link.com/vpn/surfshark/tou/?app=deco";
    @NotNull
    public static final String G6 = "https://www.tp-link.com/vpn/nordvpn/?app=deco";
    @NotNull
    public static final String M3 = "https://download-app.tp-link.com/pure/deco";
    @NotNull
    public static final String M4 = "https://www.tp-link.com/vpn/surfshark/?app=deco";
    @NotNull
    public static final String M5 = "https://www.tp-link.com/vpn/surfshark/support/?app=deco";
    @NotNull
    public static final String O2 = "https://www.tp-link.com/vpn/purevpn/pp/?app=deco";
    @NotNull
    public static final String P7 = "https://www.tp-link.com/vpn/nordvpn/pp/?app=deco";
    @NotNull
    public static final String P9 = "https://www.tp-link.com/vpn/nordvpn/support/?app=deco";
    @NotNull
    public static final String S4 = "https://www.tp-link.com/vpn/surfshark/pp/?app=deco";
    @NotNull
    public static final String S7 = "https://www.tp-link.com/vpn/nordvpn/tou/?app=deco";
    @NotNull
    public static final String V2 = "https://www.tp-link.com/vpn/purevpn/tou/?app=deco";

    /* renamed from: ad  reason: collision with root package name */
    private static final int f70069ad = 3;
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public static final a f70070b2 = new a((u) null);
    @NotNull

    /* renamed from: cc  reason: collision with root package name */
    public static final String f70071cc = "https://www.tp-link.com/vpn/nordvpn/tool/?app=deco";
    @NotNull

    /* renamed from: dc  reason: collision with root package name */
    private static final String f70072dc = "light";

    /* renamed from: ed  reason: collision with root package name */
    private static final int f70073ed = 10;

    /* renamed from: fd  reason: collision with root package name */
    private static final float f70074fd = 1000.0f;
    @NotNull

    /* renamed from: gd  reason: collision with root package name */
    private static final String f70075gd = "^rtt\\smin/avg/max/mdev\\s=\\s(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)/(\\d+(?:\\.\\d+)?)\\sms$";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: hd  reason: collision with root package name */
    public static final String[] f70076hd = {"United Arab Emirates - Dubai"};
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public static final String f70077i2 = "https://www.tp-link.com/vpn/ipvanish/?app=deco";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: id  reason: collision with root package name */
    public static final String[] f70078id = {"United Arab Emirates"};

    /* renamed from: jd  reason: collision with root package name */
    private static final int f70079jd = 1443;

    /* renamed from: kd  reason: collision with root package name */
    private static final int f70080kd = 1194;
    @NotNull

    /* renamed from: ld  reason: collision with root package name */
    private static final String f70081ld = "client\ndev tun\nproto %s\nremote %s %d\nresolv-retry infinite\nremote-random\nnobind\ntun-mtu 1500\ntun-mtu-extra 32\nmssfix 1450\npersist-key\npersist-tun\nping 15\nping-restart 0\nping-timer-rem\nreneg-sec 0\n\nremote-cert-tls server\n\nauth-user-pass\n\n#comp-lzo\nverb 3\npull\nfast-io\ncipher AES-256-CBC\n\nauth SHA512\n\n<ca>\n-----BEGIN CERTIFICATE-----\nMIIFTTCCAzWgAwIBAgIJAMs9S3fqwv+mMA0GCSqGSIb3DQEBCwUAMD0xCzAJBgNV\nBAYTAlZHMRIwEAYDVQQKDAlTdXJmc2hhcmsxGjAYBgNVBAMMEVN1cmZzaGFyayBS\nb290IENBMB4XDTE4MDMxNDA4NTkyM1oXDTI4MDMxMTA4NTkyM1owPTELMAkGA1UE\nBhMCVkcxEjAQBgNVBAoMCVN1cmZzaGFyazEaMBgGA1UEAwwRU3VyZnNoYXJrIFJv\nb3QgQ0EwggIiMA0GCSqGSIb3DQEBAQUAA4ICDwAwggIKAoICAQDEGMNj0aisM63o\nSkmVJyZPaYX7aPsZtzsxo6m6p5Wta3MGASoryRsBuRaH6VVa0fwbI1nw5ubyxkua\nNa4v3zHVwuSq6F1p8S811+1YP1av+jqDcMyojH0ujZSHIcb/i5LtaHNXBQ3qN48C\nc7sqBnTIIFpmb5HthQ/4pW+a82b1guM5dZHsh7q+LKQDIGmvtMtO1+NEnmj81BAp\nFayiaD1ggvwDI4x7o/Y3ksfWSCHnqXGyqzSFLh8QuQrTmWUm84YHGFxoI1/8AKdI\nyVoB6BjcaMKtKs/pbctk6vkzmYf0XmGovDKPQF6MwUekchLjB5gSBNnptSQ9kNgn\nTLqi0OpSwI6ixX52Ksva6UM8P01ZIhWZ6ua/T/tArgODy5JZMW+pQ1A6L0b7egIe\nghpwKnPRG+5CzgO0J5UE6gv000mqbmC3CbiS8xi2xuNgruAyY2hUOoV9/BuBev8t\ntE5ZCsJH3YlG6NtbZ9hPc61GiBSx8NJnX5QHyCnfic/X87eST/amZsZCAOJ5v4EP\nSaKrItt+HrEFWZQIq4fJmHJNNbYvWzCE08AL+5/6Z+lxb/Bm3dapx2zdit3x2e+m\niGHekuiE8lQWD0rXD4+T+nDRi3X+kyt8Ex/8qRiUfrisrSHFzVMRungIMGdO9O/z\nCINFrb7wahm4PqU2f12Z9TRCOTXciQIDAQABo1AwTjAdBgNVHQ4EFgQUYRpbQwyD\nahLMN3F2ony3+UqOYOgwHwYDVR0jBBgwFoAUYRpbQwyDahLMN3F2ony3+UqOYOgw\nDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQsFAAOCAgEAn9zV7F/XVnFNZhHFrt0Z\nS1Yqz+qM9CojLmiyblMFh0p7t+Hh+VKVgMwrz0LwDH4UsOosXA28eJPmech6/bjf\nymkoXISy/NUSTFpUChGO9RabGGxJsT4dugOw9MPaIVZffny4qYOc/rXDXDSfF2b+\n303lLPI43y9qoe0oyZ1vtk/UKG75FkWfFUogGNbpOkuz+et5Y0aIEiyg0yh6/l5Q\n5h8+yom0HZnREHhqieGbkaGKLkyu7zQ4D4tRK/mBhd8nv+09GtPEG+D5LPbabFVx\nKjBMP4Vp24WuSUOqcGSsURHevawPVBfgmsxf1UCjelaIwngdh6WfNCRXa5QQPQTK\nubQvkvXONCDdhmdXQccnRX1nJWhPYi0onffvjsWUfztRypsKzX4dvM9k7xnIcGSG\nEnCC4RCgt1UiZIj7frcCMssbA6vJ9naM0s7JF7N3VKeHJtqe1OCRHMYnWUZt9vrq\nX6IoIHlZCoLlv39wFW9QNxelcAOCVbD+19MZ0ZXt7LitjIqe7yF5WxDQN4xru087\nFzQ4Hfj7eH1SNLLyKZkA1eecjmRoi/OoqAt7afSnwtQLtMUc2bQDg6rHt5C0e4dC\nLqP/9PGZTSJiwmtRHJ/N5qYWIh9ju83APvLm/AGBTR2pXmj9G3KdVOkpIC7L35dI\n623cSEC3Q3UZutsEm/UplsM=\n-----END CERTIFICATE-----\n</ca>\nkey-direction 1\n<tls-auth>\n#\n# 2048 bit OpenVPN static key\n#\n-----BEGIN OpenVPN Static key V1-----\nb02cb1d7c6fee5d4f89b8de72b51a8d0\nc7b282631d6fc19be1df6ebae9e2779e\n6d9f097058a31c97f57f0c35526a44ae\n09a01d1284b50b954d9246725a1ead1f\nf224a102ed9ab3da0152a15525643b2e\nee226c37041dc55539d475183b889a10\ne18bb94f079a4a49888da566b9978346\n0ece01daaf93548beea6c827d9674897\ne7279ff1a19cb092659e8c1860fbad0d\nb4ad0ad5732f1af4655dbd66214e552f\n04ed8fd0104e1d4bf99c249ac229ce16\n9d9ba22068c6c0ab742424760911d463\n6aafb4b85f0c952a9ce4275bc821391a\na65fcd0d2394f006e3fba0fd34c4bc4a\nb260f4b45dec3285875589c97d3087c9\n134d3a3aa2f904512e85aa2dc2202498\n-----END OpenVPN Static key V1-----\n</tls-auth>\n";
    @NotNull

    /* renamed from: md  reason: collision with root package name */
    private static final String f70082md = "client\ndev tun\nproto %s\nremote %s\nresolv-retry infinite\nnobind\npersist-key\npersist-tun\npersist-remote-ip\nverify-x509-name %s name\nauth-user-pass\ncomp-lzo\nverb 3\nauth SHA256\ncipher AES-256-CBC\nkeysize 256\ntls-cipher TLS-DHE-RSA-WITH-AES-256-CBC-SHA:TLS-DHE-DSS-WITH-AES-256-CBC-SHA:TLS-RSA-WITH-AES-256-CBC-SHA\n<ca>\n-----BEGIN CERTIFICATE-----\nMIIErzCCA5egAwIBAgIJAMYKzSS8uPKDMA0GCSqGSIb3DQEBDQUAMIGVMQswCQYD\nVQQGEwJVUzELMAkGA1UECBMCRkwxFDASBgNVBAcTC1dpbnRlciBQYXJrMREwDwYD\nVQQKEwhJUFZhbmlzaDEVMBMGA1UECxMMSVBWYW5pc2ggVlBOMRQwEgYDVQQDEwtJ\nUFZhbmlzaCBDQTEjMCEGCSqGSIb3DQEJARYUc3VwcG9ydEBpcHZhbmlzaC5jb20w\nIBcNMjIwNTA5MjAyMDQ1WhgPMjA4MjA0MjQyMDIwNDVaMIGVMQswCQYDVQQGEwJV\nUzELMAkGA1UECBMCRkwxFDASBgNVBAcTC1dpbnRlciBQYXJrMREwDwYDVQQKEwhJ\nUFZhbmlzaDEVMBMGA1UECxMMSVBWYW5pc2ggVlBOMRQwEgYDVQQDEwtJUFZhbmlz\naCBDQTEjMCEGCSqGSIb3DQEJARYUc3VwcG9ydEBpcHZhbmlzaC5jb20wggEiMA0G\nCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQC30MFY2v8go65jdOYM/nHu9hlHQMbE\nttdTxPIDMFuNS0UUxuHGUeJdVCtkeaDOKH3jHsGBczu1amYwphVv6A1qox1YTrzR\nCbec7CaHL926VcOQQcDAPTmL+JPHhlpR21Xa+woHFGDW90LgASLAPtupXgc6LXfF\nwb3vVpDnkyPUp4J0DRo2+lq3UtbHaONbGx8jyzYu/kWSiLUc7X69OedoSwlmsGAC\nQteki2o/b0uKTf84Ei+QEjGUquGJU+LETmo2IP55I+KuyZE6+zIiiegm25jgPDkr\nqlw2UrJiLCjUg4VhTdjF9/AUmT5tJbhZUGGx1/l0bGr+44ea7PmB3DELAgMBAAGj\ngf0wgfowDAYDVR0TBAUwAwEB/zAdBgNVHQ4EFgQUS/0UJYkd58Fwg9f2nxEcJU4Z\n7q4wgcoGA1UdIwSBwjCBv4AUS/0UJYkd58Fwg9f2nxEcJU4Z7q6hgZukgZgwgZUx\nCzAJBgNVBAYTAlVTMQswCQYDVQQIEwJGTDEUMBIGA1UEBxMLV2ludGVyIFBhcmsx\nETAPBgNVBAoTCElQVmFuaXNoMRUwEwYDVQQLEwxJUFZhbmlzaCBWUE4xFDASBgNV\nBAMTC0lQVmFuaXNoIENBMSMwIQYJKoZIhvcNAQkBFhRzdXBwb3J0QGlwdmFuaXNo\nLmNvbYIJAMYKzSS8uPKDMA0GCSqGSIb3DQEBDQUAA4IBAQCc9JV7IR8BfBrF/BQT\nXg0SZMZyyMAxR2jfW9qMHKSeJuZVVjfHiqoynEgBCNbn71wZWv3OF/Thu9BJ4GiY\nJ2Bc9nIa90D1NGYgiOVYLGXfUUqy5FgfrsWh0Go5oYm9l7W9pWfIifwsaZynkY0r\nTIHn32FF0H3+wZrGrEUzVL6qi+KD8iR3cBbLT+xUzulMTBp4JYaQnxpV4fZNS0Zs\nNrWKFWz4Iz1SSBcsnvUhfWs1aKx4yOJQx33Pc+KwpUI+meTlMjoh+AoTriooKU2M\nbOqLQl32y3pR0MP3fX4HDVFRylxdckEc+VryGNHQLUJiIBKBCORih/YiRhtEhpoB\nxmkw\n-----END CERTIFICATE-----\n</ca>";
    @NotNull

    /* renamed from: nd  reason: collision with root package name */
    private static final String f70083nd = "auth-user-pass login.conf";
    @NotNull

    /* renamed from: od  reason: collision with root package name */
    private static final String f70084od = "auth-user-pass";
    @NotNull

    /* renamed from: pc  reason: collision with root package name */
    private static final String f70085pc = "dark";
    @NotNull

    /* renamed from: pd  reason: collision with root package name */
    private static final String f70086pd = "expired";
    @NotNull

    /* renamed from: qd  reason: collision with root package name */
    private static final String f70087qd = "WireGuard";
    @NotNull

    /* renamed from: rd  reason: collision with root package name */
    private static final String f70088rd = "TCP";
    @NotNull

    /* renamed from: sa  reason: collision with root package name */
    public static final String f70089sa = "https://www.tp-link.com/support/faq/3697/?app=deco";
    @NotNull

    /* renamed from: sd  reason: collision with root package name */
    private static final String f70090sd = "UDP";
    @NotNull

    /* renamed from: td  reason: collision with root package name */
    private static final String f70091td = "PrivateKey";
    @NotNull

    /* renamed from: ud  reason: collision with root package name */
    private static final String f70092ud = "Address";
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public static final String f70093v2 = "https://www.tp-link.com/vpn/ipvanish/pp/?app=deco";
    @NotNull

    /* renamed from: vd  reason: collision with root package name */
    private static final String f70094vd = "DNS";
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    public static final String f70095w2 = "https://www.tp-link.com/vpn/ipvanish/tou/?app=deco";
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final String f70096w3 = "https://www.tp-link.com/vpn/purevpn/support/?app=deco";
    @NotNull

    /* renamed from: wd  reason: collision with root package name */
    private static final String f70097wd = "MTU";
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    public static final String f70098x2 = "https://www.tp-link.com/vpn/ipvanish/support/?app=deco";
    @NotNull

    /* renamed from: xd  reason: collision with root package name */
    private static final String f70099xd = "PublicKey";
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final String f70100y2 = "https://www.tp-link.com/vpn/purevpn/?app=deco";
    @NotNull

    /* renamed from: yd  reason: collision with root package name */
    private static final String f70101yd = "PresharedKey";
    @NotNull

    /* renamed from: zd  reason: collision with root package name */
    private static final String f70102zd = "AllowedIPs";
    /* access modifiers changed from: private */
    @NotNull
    public volatile String A = "";
    /* access modifiers changed from: private */
    @NotNull
    public volatile String B = "";
    /* access modifiers changed from: private */
    @NotNull
    public volatile String C = "";
    @NotNull
    private String D = "";
    @NotNull
    private String E = "";
    /* access modifiers changed from: private */
    @NotNull
    public final b<Boolean> F = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<Integer> G = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<List<ThirdPartyServerBean>> H = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<Long> I = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<ServerSettingBean> J = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<Integer> K = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<Integer> L = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<Integer> M = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<Boolean> P = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<List<ThirdPartyServerBean>> Q = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final SingleLiveEvent2<Integer> S = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    /* access modifiers changed from: private */
    @NotNull
    public final h0 V1;
    /* access modifiers changed from: private */
    @NotNull
    public final b<List<ThirdPartyServerBean>> W = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final b<ServerSettingBean> X = new b<>();
    /* access modifiers changed from: private */
    @NotNull
    public final SingleLiveEvent2<Integer> Y = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    /* access modifiers changed from: private */
    @NotNull
    public final b<List<ThirdPartyServerBean>> Z = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public final b<ServerSettingBean> f70103b1 = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public final b<List<ThirdPartyServerBean>> f70104i1 = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public final b<Boolean> f70105v1 = new b<>();
    @Nullable

    /* renamed from: x1  reason: collision with root package name */
    private io.reactivex.disposables.b f70106x1;
    @NotNull

    /* renamed from: y1  reason: collision with root package name */
    private final io.reactivex.disposables.a f70107y1 = new io.reactivex.disposables.a();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    public volatile String f70108z = "";

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\b!\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u001f\u0010\bR\u0014\u0010 \u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b!\u0010\u0004R\u0014\u0010\"\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b#\u0010\u0004R\u0014\u0010$\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0019R\u0014\u0010'\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b'\u0010\u0004R\u0014\u0010(\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b(\u0010\u0004R\u0014\u0010)\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b)\u0010\u0004R\u0014\u0010*\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b*\u0010\u0004R\u0014\u0010+\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b+\u0010\u0004R\u0014\u0010,\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b,\u0010\u0004R\u0014\u0010-\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b-\u0010\u0004R\u0014\u0010.\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b.\u0010\bR\u0014\u0010/\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b/\u0010\bR\u0014\u00100\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b0\u0010\u0004R\u0014\u00101\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b1\u0010\u0004R\u0014\u00102\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b2\u0010\u0004R\u0014\u00103\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b3\u0010\u0004R\u0014\u00104\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b4\u0010\u0004R\u0014\u00105\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b5\u0010\u0004R\u0014\u00106\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b6\u0010\u0004R\u0014\u00107\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b7\u0010\bR\u0014\u00108\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b8\u0010\u0004R\u0014\u0010:\u001a\u0002098\u0002XT¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b<\u0010\u0004¨\u0006?"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/ThirdPartyVPNClientViewModel$a;", "", "", "ADDRESS", "Ljava/lang/String;", "ALLOWED_IPS", "", "CODE_VERIFIER_MAX_LENGTH", "I", "CODE_VERIFIER_MIN_LENGTH", "DEFAULT_KEEP_ALIVE", "DNS", "ENDPOINT", "INTERFACE_STYLE_DARK", "INTERFACE_STYLE_LIGHT", "IPVANISH_CONFIG_FILE_TEMPLATE", "IPVANISH_PRIVACY_POLICY", "IPVANISH_SUBSCRIBE", "IPVANISH_SUPPORT", "IPVANISH_TERM_OF_USE", "MTU", "NORD_VPN_DOWNLOAD_CONFIG_FILE", "NORD_VPN_GET_TOKEN", "", "NORD_VPN_LIMIT", "[Ljava/lang/String;", "NORD_VPN_PRIVACY_POLICY", "NORD_VPN_SUBSCRIBE", "NORD_VPN_SUPPORT", "NORD_VPN_TERM_OF_USE", "PERSISTENT_KEEP_ALIVE", "PING_TEST_COUNT", "PRE_SHARED_KEY", "PRIVATE_KEY", "PUBLIC_KEY", "PURE_VPN_AUTH_URL", "PURE_VPN_CLIENT_ID", "PURE_VPN_EXPIRED", "PURE_VPN_LIMIT", "PURE_VPN_NEW_CONFIG", "PURE_VPN_OLD_CONFIG", "PURE_VPN_PRIVACY_POLICY", "PURE_VPN_REDIRECT_URI", "PURE_VPN_SUBSCRIBE", "PURE_VPN_SUPPORT", "PURE_VPN_TERM_OF_USE", "REMOTE_TCP", "REMOTE_UDP", "RTT_REGEX", "SURF_SHARK_CONFIG_FILE_TEMPLATE", "SURF_SHARK_PRIVACY_POLICY", "SURF_SHARK_SUBSCRIBE", "SURF_SHARK_SUPPORT", "SURF_SHARK_TERM_OF_USE", "TCP", "THREAD_POOL_NUM", "UDP", "", "UN_ACCESSIBLE_RTT_MS", "F", "WIRE_GUARD", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ThirdPartyVPNClientViewModel(@NotNull Application application, @Nullable m0 m0Var, @Nullable c cVar) {
        super(application, m0Var, cVar);
        f0.p(application, "application");
        h0 b10 = io.reactivex.schedulers.b.b(Executors.newFixedThreadPool(10));
        f0.o(b10, "from(Executors.newFixedT…eadPool(THREAD_POOL_NUM))");
        this.V1 = b10;
    }

    /* access modifiers changed from: private */
    public static final void A4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final float D3(String str) {
        String group;
        String obj;
        String str2 = "/system/bin/ping -c 1 -i 1 -w 1 " + str;
        boolean z10 = false;
        float f10 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= 4) {
                break;
            }
            String H4 = H4(str2);
            if (H4 == null || !StringsKt__StringsKt.V2(H4, "rtt", false, 2, (Object) null)) {
                z11 = false;
            }
            float f11 = -1.0f;
            if (z11) {
                String substring = H4.substring(StringsKt__StringsKt.r3(H4, "rtt", 0, false, 6, (Object) null));
                f0.o(substring, "this as java.lang.String).substring(startIndex)");
                Matcher matcher = Pattern.compile(f70075gd).matcher(substring);
                if (!(!matcher.find() || (group = matcher.group(2)) == null || (obj = StringsKt__StringsKt.E5(group).toString()) == null)) {
                    f11 = Float.parseFloat(obj);
                }
            }
            if (f11 > 0.0f) {
                f10 += f11;
                i11++;
            }
            i10++;
        }
        if (f10 == 0.0f) {
            z10 = true;
        }
        return (z10 || i11 == 0) ? f70074fd : f10 / ((float) i11);
    }

    /* access modifiers changed from: private */
    public static final void E4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String H4(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x006e, all -> 0x0069 }
            java.lang.Process r12 = r1.exec(r12)     // Catch:{ IOException -> 0x006e, all -> 0x0069 }
            java.io.InputStream r1 = r12.getInputStream()     // Catch:{ IOException -> 0x0067 }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0067 }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0067 }
            r3.<init>(r1)     // Catch:{ IOException -> 0x0067 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0067 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0067 }
            r3.<init>()     // Catch:{ IOException -> 0x0067 }
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ IOException -> 0x0067 }
            r4.<init>()     // Catch:{ IOException -> 0x0067 }
        L_0x0021:
            java.lang.String r5 = r2.readLine()     // Catch:{ IOException -> 0x0067 }
            r4.element = r5     // Catch:{ IOException -> 0x0067 }
            if (r5 == 0) goto L_0x0059
            r3.append(r5)     // Catch:{ IOException -> 0x0067 }
            java.lang.String r5 = "\n"
            r3.append(r5)     // Catch:{ IOException -> 0x0067 }
            T r5 = r4.element     // Catch:{ IOException -> 0x0067 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x0067 }
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L_0x0044
            java.lang.String r9 = "rtt"
            boolean r5 = kotlin.text.StringsKt__StringsKt.V2(r5, r9, r8, r6, r0)     // Catch:{ IOException -> 0x0067 }
            if (r5 != r7) goto L_0x0044
            r5 = r7
            goto L_0x0045
        L_0x0044:
            r5 = r8
        L_0x0045:
            if (r5 == 0) goto L_0x0021
            T r5 = r4.element     // Catch:{ IOException -> 0x0067 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x0067 }
            if (r5 == 0) goto L_0x0056
            java.lang.String r9 = "min/avg/max/mdev"
            boolean r5 = kotlin.text.StringsKt__StringsKt.V2(r5, r9, r8, r6, r0)     // Catch:{ IOException -> 0x0067 }
            if (r5 != r7) goto L_0x0056
            goto L_0x0057
        L_0x0056:
            r7 = r8
        L_0x0057:
            if (r7 == 0) goto L_0x0021
        L_0x0059:
            r2.close()     // Catch:{ IOException -> 0x0067 }
            r1.close()     // Catch:{ IOException -> 0x0067 }
            java.lang.String r0 = r3.toString()     // Catch:{ IOException -> 0x0067 }
            r12.destroy()
            return r0
        L_0x0067:
            r1 = move-exception
            goto L_0x0070
        L_0x0069:
            r12 = move-exception
            r10 = r0
            r0 = r12
            r12 = r10
            goto L_0x007a
        L_0x006e:
            r1 = move-exception
            r12 = r0
        L_0x0070:
            r1.printStackTrace()     // Catch:{ all -> 0x0079 }
            if (r12 == 0) goto L_0x0078
            r12.destroy()
        L_0x0078:
            return r0
        L_0x0079:
            r0 = move-exception
        L_0x007a:
            if (r12 == 0) goto L_0x007f
            r12.destroy()
        L_0x007f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel.H4(java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: private */
    public static final void I3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void I4(List<ThirdPartyServerBean> list) {
        this.f70107y1.b(z.fromIterable(list).filter(new i(ThirdPartyVPNClientViewModel$pingServerList$1.f70110a)).flatMap(new j(new ThirdPartyVPNClientViewModel$pingServerList$2(this))).doFinally(new k(this, list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    /* access modifiers changed from: private */
    public static final d1 J3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean J4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final void K3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 K4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L4(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, List list) {
        f0.p(thirdPartyVPNClientViewModel, "this$0");
        f0.p(list, "$serverList");
        thirdPartyVPNClientViewModel.f70104i1.n(list);
        io.reactivex.disposables.b bVar = thirdPartyVPNClientViewModel.f70106x1;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    /* access modifiers changed from: private */
    public static final d1 O3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean O4(com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r4, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "$server"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.tplink.base.lib.b<java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean>> r4 = r4.H
            java.lang.Object r4 = r4.f()
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            if (r4 == 0) goto L_0x0039
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x001b:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x0037
            java.lang.Object r1 = r4.next()
            r2 = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r2 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r2
            java.lang.String r2 = r2.getDisplayName()
            java.lang.String r3 = r5.getThirdPartyDisplayName()
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r2 == 0) goto L_0x001b
            r0 = r1
        L_0x0037:
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r0 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r0
        L_0x0039:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel.O4(com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean):com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean");
    }

    /* access modifiers changed from: private */
    public static final void P3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean Q4(com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r4, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "$server"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.tplink.base.lib.b<java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean>> r4 = r4.Z
            java.lang.Object r4 = r4.f()
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            if (r4 == 0) goto L_0x0041
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x001b:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x003f
            java.lang.Object r1 = r4.next()
            r2 = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r2 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r2
            java.lang.String r2 = r2.getDisplayName()
            com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean r3 = r5.getVpnServerInfo()
            if (r3 == 0) goto L_0x0037
            java.lang.String r3 = r3.getCountry()
            goto L_0x0038
        L_0x0037:
            r3 = r0
        L_0x0038:
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r2 == 0) goto L_0x001b
            r0 = r1
        L_0x003f:
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r0 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r0
        L_0x0041:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel.Q4(com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean):com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean");
    }

    /* access modifiers changed from: private */
    public static final void R3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 R4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 S3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final d1 S4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final d1 T3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 U4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 V4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final d1 W4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Y2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel, String str) {
        f0.p(thirdPartyVPNClientViewModel, "this$0");
        f0.p(str, "$token");
        thirdPartyVPNClientViewModel.f70108z = str;
        thirdPartyVPNClientViewModel.L.n(204);
    }

    /* access modifiers changed from: private */
    public static final void Y3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean Y4(com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel r4, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r5) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "$server"
            kotlin.jvm.internal.f0.p(r5, r0)
            com.tplink.base.lib.b<java.util.List<com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean>> r4 = r4.W
            java.lang.Object r4 = r4.f()
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            if (r4 == 0) goto L_0x0039
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x001b:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x0037
            java.lang.Object r1 = r4.next()
            r2 = r1
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r2 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r2
            java.lang.String r2 = r2.getDisplayName()
            java.lang.String r3 = r5.getThirdPartyDisplayName()
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r3)
            if (r2 == 0) goto L_0x001b
            r0 = r1
        L_0x0037:
            com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean r0 = (com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean) r0
        L_0x0039:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel.Y4(com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel, com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean):com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean");
    }

    /* access modifiers changed from: private */
    public static final void Z2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 Z4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final d1 a5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (d1) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String d3(String str) {
        byte[] bytes = str.getBytes(d.f92872f);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        String encodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(bytes), 11);
        f0.o(encodeToString, "encodeToString(digest, B…ADDING or Base64.NO_WRAP)");
        return encodeToString;
    }

    /* access modifiers changed from: private */
    public static final void d4(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        f0.p(thirdPartyVPNClientViewModel, "this$0");
        thirdPartyVPNClientViewModel.f70107y1.e();
    }

    /* access modifiers changed from: private */
    public static final void d5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String e3() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        String encodeToString = Base64.encodeToString(bArr, 11);
        while (encodeToString.length() < 43) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(encodeToString);
            String encodeToString2 = Base64.encodeToString(bArr, 11);
            f0.o(encodeToString2, "encodeToString(randomByt…ADDING or Base64.NO_WRAP)");
            sb2.append(StringsKt___StringsKt.X8(encodeToString2, 43 - encodeToString.length()));
            encodeToString = sb2.toString();
        }
        f0.o(encodeToString, "codeVerifier");
        return StringsKt___StringsKt.X8(encodeToString, 128);
    }

    private final String e4() {
        return "nordvpn-surfshark-ipvanish-purevpn";
    }

    /* access modifiers changed from: private */
    public static final void f5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x01ed, code lost:
        r14 = r14;
        r12 = r12;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x02e7 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean g3(java.lang.String r52) {
        /*
            r51 = this;
            r0 = r52
            java.lang.String r1 = ","
            r2 = 1
            if (r0 == 0) goto L_0x0014
            int r4 = r52.length()
            if (r4 <= 0) goto L_0x000f
            r4 = r2
            goto L_0x0010
        L_0x000f:
            r4 = 0
        L_0x0010:
            if (r4 != r2) goto L_0x0014
            r4 = r2
            goto L_0x0015
        L_0x0014:
            r4 = 0
        L_0x0015:
            if (r4 == 0) goto L_0x02e7
            java.io.StringReader r4 = new java.io.StringReader
            r4.<init>(r0)
            java.util.List r0 = kotlin.io.TextStreamsKt.j(r4)     // Catch:{ all -> 0x02de }
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x02de }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x02de }
            java.lang.String r6 = ""
            r7 = 25
            r8 = r6
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
        L_0x0036:
            boolean r18 = r0.hasNext()     // Catch:{ all -> 0x02de }
            if (r18 == 0) goto L_0x01f6
            java.lang.Object r18 = r0.next()     // Catch:{ all -> 0x02de }
            r2 = r18
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x02de }
            kotlin.text.Regex r3 = new kotlin.text.Regex     // Catch:{ all -> 0x02de }
            java.lang.String r5 = "\\s"
            r3.<init>((java.lang.String) r5)     // Catch:{ all -> 0x02de }
            java.lang.String r2 = r3.replace((java.lang.CharSequence) r2, (java.lang.String) r6)     // Catch:{ all -> 0x02de }
            java.lang.String r3 = "PrivateKey"
            r5 = 2
            r52 = r0
            r19 = r6
            r0 = 0
            r6 = 0
            boolean r3 = kotlin.text.u.u2(r2, r3, r6, r5, r0)     // Catch:{ all -> 0x02de }
            r0 = 11
            java.lang.String r6 = "this as java.lang.String).substring(startIndex)"
            if (r3 == 0) goto L_0x007c
            int r3 = r2.length()     // Catch:{ all -> 0x02de }
            if (r3 <= r0) goto L_0x007c
            java.lang.String r0 = r2.substring(r0)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r8 = r0.toString()     // Catch:{ all -> 0x02de }
            r20 = r7
        L_0x0079:
            r7 = 0
            goto L_0x01ed
        L_0x007c:
            java.lang.String r3 = "Address"
            r20 = r7
            r0 = 0
            r7 = 0
            boolean r3 = kotlin.text.u.u2(r2, r3, r7, r5, r0)     // Catch:{ all -> 0x02de }
            if (r3 == 0) goto L_0x00a0
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            r3 = 8
            if (r0 <= r3) goto L_0x00a0
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r9 = r0.toString()     // Catch:{ all -> 0x02de }
            goto L_0x0079
        L_0x00a0:
            java.lang.String r0 = "DNS"
            r3 = 0
            r7 = 0
            boolean r0 = kotlin.text.u.u2(r2, r0, r7, r5, r3)     // Catch:{ all -> 0x02de }
            r3 = 4
            if (r0 == 0) goto L_0x00eb
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            if (r0 <= r3) goto L_0x00eb
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r14 = r0.toString()     // Catch:{ all -> 0x02de }
            r0 = 0
            r2 = 0
            boolean r3 = kotlin.text.StringsKt__StringsKt.V2(r14, r1, r2, r5, r0)     // Catch:{ all -> 0x02de }
            if (r3 == 0) goto L_0x0079
            java.lang.String[] r22 = new java.lang.String[]{r1}     // Catch:{ all -> 0x02de }
            r23 = 0
            r24 = 0
            r25 = 6
            r26 = 0
            r21 = r14
            java.util.List r0 = kotlin.text.StringsKt__StringsKt.T4(r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x02de }
            int r2 = r0.size()     // Catch:{ all -> 0x02de }
            r3 = 1
            if (r2 <= r3) goto L_0x0079
            r2 = 0
            java.lang.Object r14 = r0.get(r2)     // Catch:{ all -> 0x02de }
            java.lang.Object r15 = r0.get(r3)     // Catch:{ all -> 0x02de }
            goto L_0x0079
        L_0x00eb:
            java.lang.String r0 = "MTU"
            r3 = 0
            r7 = 0
            boolean r0 = kotlin.text.u.u2(r2, r0, r3, r5, r7)     // Catch:{ all -> 0x02de }
            if (r0 == 0) goto L_0x0111
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            r3 = 4
            if (r0 <= r3) goto L_0x0111
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x02de }
            java.lang.Integer r16 = kotlin.text.t.X0(r0)     // Catch:{ all -> 0x02de }
            goto L_0x0079
        L_0x0111:
            java.lang.String r0 = "PublicKey"
            r3 = 0
            r7 = 0
            boolean r0 = kotlin.text.u.u2(r2, r0, r7, r5, r3)     // Catch:{ all -> 0x02de }
            if (r0 == 0) goto L_0x0134
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            r3 = 10
            if (r0 <= r3) goto L_0x0134
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r10 = r0.toString()     // Catch:{ all -> 0x02de }
            goto L_0x0079
        L_0x0134:
            java.lang.String r0 = "PresharedKey"
            r3 = 0
            r7 = 0
            boolean r0 = kotlin.text.u.u2(r2, r0, r7, r5, r3)     // Catch:{ all -> 0x02de }
            if (r0 == 0) goto L_0x0157
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            r3 = 13
            if (r0 <= r3) goto L_0x0157
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r17 = r0.toString()     // Catch:{ all -> 0x02de }
            goto L_0x0079
        L_0x0157:
            java.lang.String r0 = "AllowedIPs"
            r3 = 0
            r7 = 0
            boolean r0 = kotlin.text.u.u2(r2, r0, r7, r5, r3)     // Catch:{ all -> 0x02de }
            if (r0 == 0) goto L_0x017a
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            r3 = 11
            if (r0 <= r3) goto L_0x017a
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r11 = r0.toString()     // Catch:{ all -> 0x02de }
            goto L_0x0079
        L_0x017a:
            java.lang.String r0 = "Endpoint"
            r3 = 0
            r7 = 0
            boolean r0 = kotlin.text.u.u2(r2, r0, r7, r5, r3)     // Catch:{ all -> 0x02de }
            if (r0 == 0) goto L_0x01bf
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            r3 = 9
            if (r0 <= r3) goto L_0x01bf
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r21 = r0.toString()     // Catch:{ all -> 0x02de }
            java.lang.String r0 = ":"
            java.lang.String[] r22 = new java.lang.String[]{r0}     // Catch:{ all -> 0x02de }
            r23 = 0
            r24 = 0
            r25 = 6
            r26 = 0
            java.util.List r0 = kotlin.text.StringsKt__StringsKt.T4(r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x02de }
            int r2 = r0.size()     // Catch:{ all -> 0x02de }
            if (r2 != r5) goto L_0x0079
            r2 = 0
            java.lang.Object r12 = r0.get(r2)     // Catch:{ all -> 0x02de }
            r3 = 1
            java.lang.Object r13 = r0.get(r3)     // Catch:{ all -> 0x02de }
            goto L_0x0079
        L_0x01bf:
            r3 = 1
            java.lang.String r0 = "PersistentKeepalive"
            r3 = 0
            r7 = 0
            boolean r0 = kotlin.text.u.u2(r2, r0, r7, r5, r3)     // Catch:{ all -> 0x02de }
            if (r0 == 0) goto L_0x01ed
            int r0 = r2.length()     // Catch:{ all -> 0x02de }
            r3 = 20
            if (r0 <= r3) goto L_0x01ed
            java.lang.String r0 = r2.substring(r3)     // Catch:{ all -> 0x02de }
            kotlin.jvm.internal.f0.o(r0, r6)     // Catch:{ all -> 0x02de }
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.E5(r0)     // Catch:{ all -> 0x02de }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x02de }
            java.lang.Integer r0 = kotlin.text.t.X0(r0)     // Catch:{ all -> 0x02de }
            if (r0 == 0) goto L_0x01ed
            int r0 = r0.intValue()     // Catch:{ all -> 0x02de }
            r20 = r0
        L_0x01ed:
            r0 = r52
            r6 = r19
            r7 = r20
            r2 = 1
            goto L_0x0036
        L_0x01f6:
            r20 = r7
            r7 = 0
            kotlin.d1 r0 = kotlin.d1.f92397a     // Catch:{ all -> 0x02de }
            r0 = 0
            kotlin.io.b.a(r4, r0)
            int r0 = r8.length()
            if (r0 != 0) goto L_0x0207
            r6 = 1
            goto L_0x0208
        L_0x0207:
            r6 = r7
        L_0x0208:
            if (r6 != 0) goto L_0x02dc
            int r0 = r9.length()
            if (r0 != 0) goto L_0x0212
            r6 = 1
            goto L_0x0213
        L_0x0212:
            r6 = r7
        L_0x0213:
            if (r6 != 0) goto L_0x02dc
            int r0 = r10.length()
            if (r0 != 0) goto L_0x021d
            r6 = 1
            goto L_0x021e
        L_0x021d:
            r6 = r7
        L_0x021e:
            if (r6 != 0) goto L_0x02dc
            int r0 = r11.length()
            if (r0 != 0) goto L_0x0228
            r6 = 1
            goto L_0x0229
        L_0x0228:
            r6 = r7
        L_0x0229:
            if (r6 != 0) goto L_0x02dc
            r0 = r12
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0236
            r6 = 1
            goto L_0x0237
        L_0x0236:
            r6 = r7
        L_0x0237:
            if (r6 != 0) goto L_0x02dc
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0244
            r2 = 1
            goto L_0x0245
        L_0x0244:
            r2 = r7
        L_0x0245:
            if (r2 == 0) goto L_0x0249
            goto L_0x02dc
        L_0x0249:
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r0 = new com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean
            r21 = r0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 134217727(0x7ffffff, float:3.8518597E-34)
            r50 = 0
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50)
            r0.setPrivateKey(r8)
            r0.setAddress(r9)
            java.lang.String r14 = (java.lang.String) r14
            r0.setFirstDnsServer(r14)
            java.lang.String r15 = (java.lang.String) r15
            r0.setSecondaryDnsServer(r15)
            r5 = r16
            r0.setMtuSize(r5)
            r0.setPublicKey(r10)
            r5 = r17
            if (r5 == 0) goto L_0x02af
            com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean r1 = new com.tplink.tpm5.component.more.vpn.repository.bo.ClientIpSecBean
            r1.<init>(r5)
            r0.setIpSec(r1)
        L_0x02af:
            r0.setAllowIps(r11)
            java.lang.String r12 = (java.lang.String) r12
            r0.setEndpointAddress(r12)
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Integer r1 = kotlin.text.t.X0(r13)
            r0.setEndpointPort(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r20)
            r0.setKeepAlive(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "WireGuardVPN Config = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            td.a.c(r1)
            return r0
        L_0x02dc:
            r0 = 0
            return r0
        L_0x02de:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x02e1 }
        L_0x02e1:
            r0 = move-exception
            r2 = r0
            kotlin.io.b.a(r4, r1)
            throw r2
        L_0x02e7:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel.g3(java.lang.String):com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean");
    }

    /* access modifiers changed from: private */
    public static final void g5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void k3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void k5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final ServerSettingBean m3(IPVanishWireGuardResult iPVanishWireGuardResult) {
        IPVanishWireGuardConfigPeerBean peerInfo;
        IPVanishWireGuardConfigInterfaceBean interfaceInfo;
        if (iPVanishWireGuardResult.getConfig() != null) {
            ServerSettingBean serverSettingBean = new ServerSettingBean((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (VpnServerConfigBean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ClientIpSecBean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 134217727, (u) null);
            IPVanishWireGuardConfigBean config = iPVanishWireGuardResult.getConfig();
            boolean z10 = false;
            if (!(config == null || (interfaceInfo = config.getInterfaceInfo()) == null)) {
                serverSettingBean.setAddress(interfaceInfo.getAddress());
                int size = interfaceInfo.getDns().size();
                if (size > 0) {
                    serverSettingBean.setFirstDnsServer(interfaceInfo.getDns().get(0));
                }
                if (size > 1) {
                    serverSettingBean.setSecondaryDnsServer(interfaceInfo.getDns().get(1));
                }
            }
            IPVanishWireGuardConfigBean config2 = iPVanishWireGuardResult.getConfig();
            if (!(config2 == null || (peerInfo = config2.getPeerInfo()) == null)) {
                serverSettingBean.setPublicKey(peerInfo.getPublicKey());
                serverSettingBean.setAllowIps(peerInfo.getAllowedIps().get(0));
                List T4 = StringsKt__StringsKt.T4(peerInfo.getEndPoint(), new String[]{":"}, false, 0, 6, (Object) null);
                serverSettingBean.setEndpointAddress((String) T4.get(0));
                serverSettingBean.setEndpointPort(t.X0((String) T4.get(1)));
            }
            td.a.c("IPVanishWireGuardVPN Config = " + serverSettingBean);
            String publicKey = serverSettingBean.getPublicKey();
            if (!(publicKey == null || publicKey.length() == 0)) {
                String firstDnsServer = serverSettingBean.getFirstDnsServer();
                if (!(firstDnsServer == null || firstDnsServer.length() == 0)) {
                    String address = serverSettingBean.getAddress();
                    if (!(address == null || address.length() == 0)) {
                        String allowIps = serverSettingBean.getAllowIps();
                        if (!(allowIps == null || allowIps.length() == 0)) {
                            String endpointAddress = serverSettingBean.getEndpointAddress();
                            if (endpointAddress == null || endpointAddress.length() == 0) {
                                z10 = true;
                            }
                            if (z10 || serverSettingBean.getEndpointPort() == null) {
                                return null;
                            }
                            return serverSettingBean;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final void m4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ArrayList n4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 s3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final LiveData<Integer> A3() {
        return this.G;
    }

    @NotNull
    public final LiveData<ServerSettingBean> B3() {
        return this.J;
    }

    @NotNull
    public final String C3() {
        return this.B;
    }

    public final void D4(@NotNull String str, @NotNull String str2) {
        f0.p(str, "username");
        f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        c0().j0(str, str2).doOnSubscribe(new d(new ThirdPartyVPNClientViewModel$loginSurfShark$1(this, str, str2))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new e(new ThirdPartyVPNClientViewModel$loginSurfShark$2(this)), new f(new ThirdPartyVPNClientViewModel$loginSurfShark$3(this)));
    }

    @NotNull
    public final LiveData<List<ThirdPartyServerBean>> E3() {
        return this.f70104i1;
    }

    @NotNull
    public final String F3() {
        return "https://auth.purevpn.com/oauth2/authorize?client_id=70047852-b9a9-4cba-9545-886d71804307&response_type=code&redirect_uri=https://download-app.tp-link.com/pure/deco&code_challenge=" + this.E + "&code_challenge_method=S256";
    }

    @NotNull
    public final LiveData<ServerSettingBean> G3() {
        return this.f70103b1;
    }

    public final void H3(@NotNull String str, @NotNull String str2) {
        f0.p(str, "token");
        f0.p(str2, "accountCode");
        c0().M(str, str2).doOnSubscribe(new z0(new ThirdPartyVPNClientViewModel$getPureVPNCountryList$1(this))).map(new a1(new ThirdPartyVPNClientViewModel$getPureVPNCountryList$2(this))).doOnError(new b1(new ThirdPartyVPNClientViewModel$getPureVPNCountryList$3(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final LiveData<List<ThirdPartyServerBean>> L3() {
        return this.Z;
    }

    @NotNull
    public final LiveData<Integer> M3() {
        return this.Y;
    }

    public final void M4() {
        String e32 = e3();
        this.D = e32;
        this.E = d3(e32);
    }

    public final void N3(@NotNull PureVpnTokenBean pureVpnTokenBean, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(pureVpnTokenBean, "info");
        f0.p(str, "countryCode");
        f0.p(str2, "protocol");
        f0.p(str3, "publicKey");
        String str4 = str2.length() == 0 ? f70087qd : f0.g("udp", str2) ? "UDP" : "TCP";
        c0().N(pureVpnTokenBean.getToken(), new PureVpnServerParams(pureVpnTokenBean.getAccountCode(), pureVpnTokenBean.getUsername(), pureVpnTokenBean.getPassword(), str, str4, str3)).map(new c0(new ThirdPartyVPNClientViewModel$getPureVPNServerList$1(str4, this))).doOnError(new d0(new ThirdPartyVPNClientViewModel$getPureVPNServerList$2(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final void N4(@NotNull ServerSettingBean serverSettingBean) {
        z zVar;
        g gVar;
        f0.p(serverSettingBean, "server");
        String vendors = serverSettingBean.getVendors();
        if (vendors != null) {
            int hashCode = vendors.hashCode();
            if (hashCode != -1896108446) {
                if (hashCode != -220784900) {
                    if (hashCode == 2127370337 && vendors.equals("nordvpn")) {
                        zVar = z.fromCallable(new m(this, serverSettingBean)).flatMap(new q(new ThirdPartyVPNClientViewModel$refreshServerInfo$2(this))).flatMap(new r(new ThirdPartyVPNClientViewModel$refreshServerInfo$3(this, serverSettingBean))).map(new s(new ThirdPartyVPNClientViewModel$refreshServerInfo$4(this)));
                        gVar = new t(new ThirdPartyVPNClientViewModel$refreshServerInfo$5(this));
                    } else {
                        return;
                    }
                } else if (vendors.equals("purevpn")) {
                    Gson a10 = rd.b.a();
                    VpnServerConfigBean vpnServerInfo = serverSettingBean.getVpnServerInfo();
                    PureVpnTokenBean pureVpnTokenBean = (PureVpnTokenBean) a10.n(vpnServerInfo != null ? vpnServerInfo.getToken() : null, PureVpnTokenBean.class);
                    zVar = z.fromCallable(new z(this, serverSettingBean)).flatMap(new n(new ThirdPartyVPNClientViewModel$refreshServerInfo$11(new PureVpnServerParams(pureVpnTokenBean.getAccountCode(), pureVpnTokenBean.getUsername(), pureVpnTokenBean.getPassword(), (String) null, (String) null, (String) null, 56, (u) null), serverSettingBean, this, pureVpnTokenBean))).map(new o(new ThirdPartyVPNClientViewModel$refreshServerInfo$12(this)));
                    gVar = new p(new ThirdPartyVPNClientViewModel$refreshServerInfo$13(this));
                } else {
                    return;
                }
            } else if (vendors.equals("ipvanish")) {
                zVar = z.fromCallable(new u(this, serverSettingBean)).flatMap(new v(new ThirdPartyVPNClientViewModel$refreshServerInfo$7(this, serverSettingBean))).map(new x(new ThirdPartyVPNClientViewModel$refreshServerInfo$8(this)));
                gVar = new y(new ThirdPartyVPNClientViewModel$refreshServerInfo$9(this));
            } else {
                return;
            }
            zVar.doOnError(gVar).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public final void Q3(@NotNull String str) {
        f0.p(str, "authorizationCode");
        c0().L(str, M3, this.D).doOnSubscribe(new n0(new ThirdPartyVPNClientViewModel$getPureVpnAccessToken$1(this))).flatMap(new o0(new ThirdPartyVPNClientViewModel$getPureVpnAccessToken$2(this))).map(new p0(new ThirdPartyVPNClientViewModel$getPureVpnAccessToken$3(this))).doOnError(new q0(new ThirdPartyVPNClientViewModel$getPureVpnAccessToken$4(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final String V3() {
        return new PureVpnTokenBean(this.f70108z, this.A, this.B, this.C).toString();
    }

    public final void W2(@NotNull String str, @NotNull String str2) {
        f0.p(str, "token");
        f0.p(str2, "otp");
        c0().E(str, str2).R(new j1(new ThirdPartyVPNClientViewModel$activeSurfSharkToken$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new b(this, str), new c(new ThirdPartyVPNClientViewModel$activeSurfSharkToken$3(this)));
    }

    public final void W3(long j10, long j11) {
        c0().P(j10, j11).doOnSubscribe(new w0(new ThirdPartyVPNClientViewModel$getServerInfo$1(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new x0(new ThirdPartyVPNClientViewModel$getServerInfo$2(this)), new y0(new ThirdPartyVPNClientViewModel$getServerInfo$3(this)));
    }

    public final void a3(@NotNull String str) {
        f0.p(str, "token");
        c0().H(str).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new h1(new ThirdPartyVPNClientViewModel$checkAccountSubscribeStatus$1(this, str)), new i1(new ThirdPartyVPNClientViewModel$checkAccountSubscribeStatus$2(this)));
    }

    @NotNull
    public final LiveData<Boolean> a4() {
        return this.F;
    }

    public final void b4(@NotNull List<ThirdPartyServerBean> list) {
        f0.p(list, "serverList");
        this.f70106x1 = z.timer(5, TimeUnit.SECONDS).doOnSubscribe(new g(new ThirdPartyVPNClientViewModel$getServersPingDelay$1(this, list))).doFinally(new h(this)).subscribe();
    }

    public final void b5(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "token");
        f0.p(str2, "name");
        f0.p(str3, "publicKey");
        MeshVPNClientRepository c02 = c0();
        c02.q0(str, "Deco_" + str2, str3).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new d1(new ThirdPartyVPNClientViewModel$registerPublicKey$1(this)), new g1(new ThirdPartyVPNClientViewModel$registerPublicKey$2(this)));
    }

    public final void e5(@NotNull String str, @NotNull String str2) {
        f0.p(str, "username");
        f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        c0().j0(str, str2).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new a0(new ThirdPartyVPNClientViewModel$resendSurfSharkMfaCode$1(this)), new b0(new ThirdPartyVPNClientViewModel$resendSurfSharkMfaCode$2(this)));
    }

    @NotNull
    public final String[] f3() {
        o0 o0Var = new o0();
        o0Var.a(new y(new SecureRandom(), 256));
        org.bouncycastle.crypto.c b10 = o0Var.b();
        org.bouncycastle.crypto.params.c a10 = b10.a();
        f0.n(a10, "null cannot be cast to non-null type org.bouncycastle.crypto.params.X25519PrivateKeyParameters");
        org.bouncycastle.crypto.params.c b11 = b10.b();
        f0.n(b11, "null cannot be cast to non-null type org.bouncycastle.crypto.params.X25519PublicKeyParameters");
        String f10 = xd.a.f(((m2) a10).getEncoded());
        f0.o(f10, "base64Encode(privateKeyParameters.encoded)");
        String f11 = xd.a.f(((n2) b11).getEncoded());
        f0.o(f11, "base64Encode(publicKeyParameters.encoded)");
        return new String[]{f10, f11};
    }

    @NotNull
    public final LiveData<Integer> f4() {
        return this.K;
    }

    @NotNull
    public final LiveData<Integer> g4() {
        return this.M;
    }

    @NotNull
    public final String h3(@NotNull String str, @NotNull String str2) {
        f0.p(str, "protocol");
        f0.p(str2, "connectionName");
        int i10 = f0.g(str, "tcp") ? f70079jd : f70080kd;
        s0 s0Var = s0.f92571a;
        String format = String.format(f70081ld, Arrays.copyOf(new Object[]{str, str2, Integer.valueOf(i10)}, 3));
        f0.o(format, "format(format, *args)");
        return format;
    }

    @NotNull
    public final LiveData<Integer> h4() {
        return this.L;
    }

    public final void h5(@NotNull ServerSettingBean serverSettingBean) {
        f0.p(serverSettingBean, "bean");
        c0().l0(serverSettingBean).J0();
    }

    public final void i3() {
        c0().I().doOnSubscribe(new k0(new ThirdPartyVPNClientViewModel$getCountryList$1(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new l0(new ThirdPartyVPNClientViewModel$getCountryList$2(this)), new m0(new ThirdPartyVPNClientViewModel$getCountryList$3(this)));
    }

    @NotNull
    public final LiveData<Boolean> i4() {
        return this.f70105v1;
    }

    public final void i5(@NotNull String str) {
        f0.p(str, "token");
        c0().G0(str).doOnSubscribe(new g0(new ThirdPartyVPNClientViewModel$verifyToken$1(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new i0(new ThirdPartyVPNClientViewModel$verifyToken$2(this, str)), new j0(new ThirdPartyVPNClientViewModel$verifyToken$3(this)));
    }

    @NotNull
    public final LiveData<List<ThirdPartyServerBean>> j4() {
        return this.Q;
    }

    @NotNull
    public final LiveData<Boolean> k4() {
        return this.P;
    }

    public final void l4() {
        c0().R().doOnSubscribe(new r0(new ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$1(this))).map(new t0(ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$2.f70109a)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new u0(new ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$3(this)), new v0(new ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$4(this)));
    }

    @NotNull
    public final String n3(@NotNull String str, @NotNull String str2) {
        f0.p(str, "protocol");
        f0.p(str2, "connectionName");
        s0 s0Var = s0.f92571a;
        String format = String.format(f70082md, Arrays.copyOf(new Object[]{str, str2, str2}, 3));
        f0.o(format, "format(format, *args)");
        return format;
    }

    @NotNull
    public final LiveData<Integer> o3() {
        return this.S;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f70107y1.e();
        io.reactivex.disposables.b bVar = this.f70106x1;
        boolean z10 = false;
        if (bVar != null && !bVar.isDisposed()) {
            z10 = true;
        }
        if (z10) {
            io.reactivex.disposables.b bVar2 = this.f70106x1;
            if (bVar2 != null) {
                bVar2.dispose();
            }
            this.f70106x1 = null;
        }
        this.V1.shutdown();
    }

    @NotNull
    public final LiveData<List<ThirdPartyServerBean>> p3() {
        return this.W;
    }

    public final void q3(@NotNull String str) {
        f0.p(str, "accessToken");
        c0().J(str).doOnSubscribe(new c1(new ThirdPartyVPNClientViewModel$getIPVanishVPNServerList$1(this))).flatMap(new e1(new ThirdPartyVPNClientViewModel$getIPVanishVPNServerList$2(this, str))).doOnError(new f1(new ThirdPartyVPNClientViewModel$getIPVanishVPNServerList$3(this))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final String q4(int i10) {
        String a10 = m.a(Locale.getDefault());
        f0.o(a10, "matchCloudEmailLocale(Locale.getDefault())");
        String k22 = u.k2(a10, "_", "-", false, 4, (Object) null);
        return "https://vpn-guide.tplinkcloud.com/#/?appType=deco&platform=Android&locale=" + k22 + "&supportVendor=" + e4() + "&interfaceStyle=" + ok.a.d(i10) + "&isHighContrastMode=" + AccessibilityManager.f58274a.l();
    }

    @NotNull
    public final String r4() {
        return this.f70108z;
    }

    @NotNull
    public final String s4() {
        return this.A;
    }

    public final void t4() {
        z.merge(c0().W(), (z<VPNClientInfoBean>) c0().S()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final void u3(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "accessToken");
        f0.p(str2, "publicKey");
        f0.p(str3, "server");
        MeshVPNClientRepository c02 = c0();
        String uuid = UUID.randomUUID().toString();
        f0.o(uuid, "randomUUID().toString()");
        c02.K(str, str3, str2, uuid).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new a(new ThirdPartyVPNClientViewModel$getIPVanishWireGuardConfig$1(this)), new l(new ThirdPartyVPNClientViewModel$getIPVanishWireGuardConfig$2(this)));
    }

    public final void u4(@NotNull String str, long j10) {
        f0.p(str, "token");
        c0().a0(str, j10).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new e0(new ThirdPartyVPNClientViewModel$getWireGuardConfig$1(this)), new f0(new ThirdPartyVPNClientViewModel$getWireGuardConfig$2(this)));
    }

    @NotNull
    public final LiveData<ServerSettingBean> x3() {
        return this.X;
    }

    public final boolean x4() {
        return z0() && B0();
    }

    @NotNull
    public final LiveData<List<ThirdPartyServerBean>> y3() {
        return this.H;
    }

    public final boolean y4() {
        return this.f60585c.v().f() != NetworkConnectionResult.CONNECTED;
    }

    @NotNull
    public final LiveData<Long> z3() {
        return this.I;
    }

    public final void z4(@NotNull String str, @NotNull String str2) {
        f0.p(str, "username");
        f0.p(str2, CaptivePortalAnalysisBean.AuthenticationType.PASSWORD);
        c0().i0(str, str2).doOnSubscribe(new w(new ThirdPartyVPNClientViewModel$loginIPVanish$1(this, str, str2))).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new h0(new ThirdPartyVPNClientViewModel$loginIPVanish$2(this)), new s0(new ThirdPartyVPNClientViewModel$loginIPVanish$3(this)));
    }
}
