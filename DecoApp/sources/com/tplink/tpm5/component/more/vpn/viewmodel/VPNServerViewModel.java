package com.tplink.tpm5.component.more.vpn.viewmodel;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment;
import com.tplink.apps.network.kasa.util.g;
import com.tplink.base.lib.b;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.f;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository;
import com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.params.VPNAccountRemoveParams;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNCertResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ¯\u00012\u00020\u0001:\u0002°\u0001B+\u0012\b\u0010¨\u0001\u001a\u00030§\u0001\u0012\n\u0010ª\u0001\u001a\u0005\u0018\u00010©\u0001\u0012\n\u0010¬\u0001\u001a\u0005\u0018\u00010«\u0001¢\u0006\u0006\b­\u0001\u0010®\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J(\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u0016\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00170\u0016J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016J\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0016J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0016J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0016J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0016J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0016J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0016J\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0016J\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0016J\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u0016J\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u0016J\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u0016J\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0016J\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0016J\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0016J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0016J\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0016J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016J\u0006\u00103\u001a\u00020\rJ\u0006\u00104\u001a\u00020\u0004J\u0006\u00105\u001a\u00020\u0004J\u0006\u00106\u001a\u00020\u0004J\u000e\u00107\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u00020\rJ\u000e\u0010:\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010;\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010=\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\rJ\u0016\u0010?\u001a\u00020\u00042\u0006\u00108\u001a\u00020\r2\u0006\u0010>\u001a\u00020\rJ\u001c\u0010B\u001a\u00020\u00042\u0006\u00108\u001a\u00020\r2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020&0@J\u000e\u0010D\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020CJ\u001c\u0010E\u001a\u00020\u00042\u0006\u00108\u001a\u00020\r2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020&0@J\u0016\u0010F\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010G\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010H\u001a\u00020$J\u0006\u0010I\u001a\u00020\u0004J\u000e\u0010J\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\rJ\u001e\u0010M\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\r2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020\u000bJ\u000e\u0010N\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\rJ\u0006\u0010O\u001a\u00020\u0004J\u0014\u0010Q\u001a\u00020\r2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020&0PJ\u000e\u0010S\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rJ\u0018\u0010V\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010TJ\u001e\u0010X\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010W\u001a\u00020\rJ\u000e\u0010Y\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010[\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020\rJ\u0006\u0010\\\u001a\u00020\u000bJ\u0006\u0010]\u001a\u00020\u000bJ\u0006\u0010^\u001a\u00020\u000bJ\u0006\u0010_\u001a\u00020\u000bJ\u000e\u0010a\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\rJ\u0006\u0010b\u001a\u00020\u001cJ\u0006\u0010c\u001a\u00020\u001cJ\u0006\u0010d\u001a\u00020\u001cJ\u0006\u0010e\u001a\u00020\u001cJ\u0006\u0010f\u001a\u00020\u001cJ\u0006\u0010g\u001a\u00020\u001cJ\u0006\u0010h\u001a\u00020\u001cJ\u0006\u0010i\u001a\u00020\u000bJ\u0006\u0010j\u001a\u00020\u0004J\u0006\u0010k\u001a\u00020\u000bJ\b\u0010l\u001a\u00020\u0004H\u0014R\u001c\u0010q\u001a\n n*\u0004\u0018\u00010m0m8\u0002X\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001c\u0010u\u001a\n n*\u0004\u0018\u00010r0r8\u0002X\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u001c\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0v8\u0002X\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u001c0v8\u0002X\u0004¢\u0006\u0006\n\u0004\bz\u0010xR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u000b0v8\u0002X\u0004¢\u0006\u0006\n\u0004\b|\u0010xR\u001c\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0v8\u0002X\u0004¢\u0006\u0006\n\u0004\b~\u0010xR\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR \u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010&0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001e\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u001c\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0v8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010xR\u0018\u0010£\u0001\u001a\u00030 \u00018\u0002X\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010¦\u0001\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001¨\u0006±\u0001"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "Lcom/tplink/tpm5/component/core/h;", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "bean", "Lkotlin/d1;", "w0", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Lio/reactivex/z;", "", "W1", "", "cert", "o2", "pathUri", "fileName", "content", "p2", "ips", "B1", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/tpm5/component/more/ddns/repopsitory/bo/DDNSSettingBean;", "I0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerInfoBean;", "Y0", "", "R0", "T0", "U0", "D0", "E0", "F0", "K0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardKeyResult;", "t1", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/AccountBean;", "m1", "o1", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;", "p1", "i1", "r1", "u1", "x1", "w1", "v1", "S0", "V0", "L0", "H0", "t2", "W0", "q0", "vpnType", "d2", "L1", "O1", "id", "S1", "connectedId", "u0", "", "accountList", "m0", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/params/VPNAccountRemoveParams;", "a2", "I1", "A0", "J0", "s1", "k2", "g2", "isAddAccount", "isAccountPage", "a1", "Z0", "k1", "", "j1", "username", "G0", "Landroid/graphics/Bitmap;", "bitmap", "r2", "config", "q2", "A1", "allowedIps", "y1", "H1", "E1", "F1", "D1", "type", "C1", "O0", "Q0", "P0", "N0", "M0", "q1", "n1", "z1", "s2", "G1", "onCleared", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNServerRepository;", "kotlin.jvm.PlatformType", "e", "Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNServerRepository;", "vpnServerRepository", "Lcom/tplink/tpm5/component/more/ddns/repopsitory/f;", "f", "Lcom/tplink/tpm5/component/more/ddns/repopsitory/f;", "meshDDNSRepository", "Lcom/tplink/base/lib/b;", "g", "Lcom/tplink/base/lib/b;", "serverAddEvent", "h", "serverModifyEvent", "i", "serverRemoveEvent", "j", "accountAddEvent", "k", "accountModifyEvent", "l", "accountRemoveEvent", "m", "exportOpenVPNCertEvent", "n", "wireGuardKeyData", "Landroidx/lifecycle/f0;", "o", "Landroidx/lifecycle/f0;", "wireGuardAccountDefaultData", "p", "wireGuardAccountRenewKeyEvent", "q", "wireGuardAccountShareData", "r", "wireGuardAccountConfigData", "s", "wireGuardConfigData", "t", "wireGuardModifyConfigEvent", "u", "wireGuardSaveConfigInfoEvent", "v", "wireGuardModifyServerEvent", "w", "wireGuardModifyPeerEvent", "x", "serverModifyAndExportCertEvent", "y", "shareWireGuardConfigDialogEvent", "Lio/reactivex/disposables/a;", "z", "Lio/reactivex/disposables/a;", "compositeDisposable", "A", "Ljava/lang/String;", "filePath", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "stateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "B", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class VPNServerViewModel extends h {
    @NotNull
    public static final a B = new a((u) null);
    @NotNull
    private static final String C = "OpenVPN-Config_";
    private static final long D = 180000;
    @NotNull
    private static final String E = "wg";
    @NotNull
    private static final String F = "WireGuardShare_";
    @NotNull
    private static final String G = "127.0.0.1";
    @NotNull
    private static final ArrayList<String> H = CollectionsKt__CollectionsKt.s("128.0.0.0", "192.0.0.0", "224.0.0.0", "240.0.0.0", "248.0.0.0", "252.0.0.0", "254.0.0.0", SubnetMaskFragment.f32177y, "255.128.0.0", "255.192.0.0", "255.224.0.0", "255.240.0.0", "255.248.0.0", "255.252.0.0", "255.254.0.0", SubnetMaskFragment.f32176x, "255.255.128.0", "255.255.192.0", "255.255.224.0", "255.255.240.0", "255.255.248.0", SubnetMaskFragment.f32175w, "255.255.254.0", SubnetMaskFragment.f32174v, "255.255.255.128", "255.255.255.192", "255.255.255.224", "255.255.255.240", "255.255.255.248", "255.255.255.252", "255.255.255.254", "255.255.255.255");
    @NotNull
    private static final String I = "10.5.5.2";
    @NotNull
    private String A = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final MeshVPNServerRepository f70134e = ((MeshVPNServerRepository) t.a(this.f60585c, MeshVPNServerRepository.class));

    /* renamed from: f  reason: collision with root package name */
    private final f f70135f = ((f) t.a(this.f60585c, f.class));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final b<Integer> f70136g = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final b<Integer> f70137h = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final b<Boolean> f70138i = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final b<Integer> f70139j = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final b<Integer> f70140k = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final b<Boolean> f70141l = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final b<Boolean> f70142m = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final b<WireGuardKeyResult> f70143n = new b<>();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final f0<AccountBean> f70144o = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final b<Boolean> f70145p = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final b<WireGuardAccountConfigResult> f70146q = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final b<WireGuardAccountConfigResult> f70147r = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final b<WireGuardAccountConfigResult> f70148s = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final b<Integer> f70149t = new b<>();
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final b<Boolean> f70150u = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public final b<Integer> f70151v = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public final b<Integer> f70152w = new b<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public final b<Boolean> f70153x = new b<>();
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final b<Boolean> f70154y = new b<>();
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final io.reactivex.disposables.a f70155z = new io.reactivex.disposables.a();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel$a;", "", "", "DEFAULT_EXPORT_TIME", "J", "", "DEFAULT_OPENVPN_FILE_NAME", "Ljava/lang/String;", "DEFAULT_PEER_ADDRESS_START", "DEFAULT_WIRE_GUARD_FILE_NAME", "DEFAULT_WIRE_GUARD_QRCODE_NAME", "LOOP_BACK_ADDRESS", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "MASK_ARRAY", "Ljava/util/ArrayList;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VPNServerViewModel(@NotNull Application application, @Nullable m0 m0Var, @Nullable c cVar) {
        super(application, m0Var, cVar);
        kotlin.jvm.internal.f0.p(application, "application");
    }

    /* access modifiers changed from: private */
    public static final void B0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean B1(String str) {
        Integer X0;
        if ((str.length() > 0) && !StringsKt__StringsKt.V2(str, com.tplink.tpm5.component.more.wan.b.K, false, 2, (Object) null)) {
            return false;
        }
        List T4 = StringsKt__StringsKt.T4(str, new String[]{com.tplink.tpm5.component.more.wan.b.K}, false, 0, 6, (Object) null);
        if (T4.size() != 2) {
            return false;
        }
        String str2 = (String) T4.get(0);
        if (!vd.b.j(str2) || (X0 = t.X0((String) T4.get(1))) == null) {
            return false;
        }
        int intValue = X0.intValue();
        if (intValue == 0) {
            return kotlin.jvm.internal.f0.g(str2, "0.0.0.0");
        }
        int i10 = intValue - 1;
        ArrayList<String> arrayList = H;
        if (i10 >= arrayList.size()) {
            return false;
        }
        try {
            int a10 = vd.b.a(str2);
            String str3 = arrayList.get(i10);
            kotlin.jvm.internal.f0.o(str3, "MASK_ARRAY[it - 1]");
            return kotlin.jvm.internal.f0.g(str2, vd.b.b(vd.b.a(str3) & a10));
        } catch (Exception unused) {
            return false;
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J1(String str, VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(str, "$vpnType");
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        (kotlin.jvm.internal.f0.g(str, "wireguardvpn") ? vPNServerViewModel.f70152w : vPNServerViewModel.f70140k).n(0);
    }

    /* access modifiers changed from: private */
    public static final void K1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N1(VPNServerBean vPNServerBean, VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "$bean");
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        (kotlin.jvm.internal.f0.g(vPNServerBean.getType(), "wireguardvpn") ? vPNServerViewModel.f70151v : vPNServerViewModel.f70137h).n(0);
    }

    /* access modifiers changed from: private */
    public static final void P1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q1(VPNServerViewModel vPNServerViewModel, Context context, Uri uri) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        kotlin.jvm.internal.f0.p(context, "$context");
        kotlin.jvm.internal.f0.p(uri, "$uri");
        vPNServerViewModel.f70153x.n(Boolean.TRUE);
        vPNServerViewModel.A0(context, uri);
    }

    /* access modifiers changed from: private */
    public static final void R1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U1(VPNServerViewModel vPNServerViewModel, String str) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        kotlin.jvm.internal.f0.p(str, "$id");
        vPNServerViewModel.a1(str, true, false);
    }

    /* access modifiers changed from: private */
    public static final void V1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<Boolean> W1(Context context, Uri uri) {
        z<R> subscribeOn = this.f70134e.Z().flatMap(new b4(System.currentTimeMillis(), this, context, uri)).repeatWhen(new c4(VPNServerViewModel$pollingExportOpenVPNCertResult$2.f70156a)).doOnError(new d4(new VPNServerViewModel$pollingExportOpenVPNCertResult$3(this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun pollingExpor…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final void X0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 X1(long j10, VPNServerViewModel vPNServerViewModel, Context context, Uri uri, VPNCertResult vPNCertResult) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        kotlin.jvm.internal.f0.p(context, "$context");
        kotlin.jvm.internal.f0.p(uri, "$uri");
        kotlin.jvm.internal.f0.p(vPNCertResult, "result");
        if (kotlin.jvm.internal.f0.g(vPNCertResult.getStatus(), "generating")) {
            return System.currentTimeMillis() - j10 > D ? z.error((Throwable) new TPGeneralNetworkException(-1)) : z.just(Boolean.TRUE);
        }
        if (kotlin.jvm.internal.f0.g(vPNCertResult.getMd5(), g.Q(vPNCertResult.getCert()))) {
            String cert = vPNCertResult.getCert();
            if (cert == null) {
                cert = "";
            }
            vPNServerViewModel.o2(context, uri, cert);
        } else {
            vPNServerViewModel.f70142m.n(Boolean.FALSE);
        }
        return z.error((Throwable) new AppException());
    }

    /* access modifiers changed from: private */
    public static final e0 Y1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 b1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b2(VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        vPNServerViewModel.f70141l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void c1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void e2(VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        vPNServerViewModel.f70138i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void f1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i2(VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        vPNServerViewModel.f70145p.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void j2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l1(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void o0(VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        vPNServerViewModel.f70139j.n(0);
    }

    private final void o2(Context context, Uri uri, String str) {
        try {
            p2(context, uri, C + System.currentTimeMillis() + ".ovpn", str);
            this.f70142m.n(Boolean.TRUE);
        } catch (Exception e10) {
            td.a.g("## saveCertFile:", e10.getMessage());
            this.f70142m.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static final void p0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00a5, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00a6, code lost:
        kotlin.io.b.a(r7, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00a9, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00ad, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ae, code lost:
        kotlin.io.b.a(r9, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b1, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void p2(android.content.Context r7, android.net.Uri r8, java.lang.String r9, java.lang.String r10) {
        /*
            r6 = this;
            android.content.ContentResolver r0 = r7.getContentResolver()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r1 < r2) goto L_0x003f
            android.content.ContentValues r7 = new android.content.ContentValues
            r7.<init>()
            java.lang.String r8 = "_display_name"
            r7.put(r8, r9)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = android.os.Environment.DIRECTORY_DOWNLOADS
            r8.append(r9)
            java.lang.String r9 = java.io.File.separator
            r8.append(r9)
            java.lang.String r9 = "Deco"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "relative_path"
            r7.put(r9, r8)
            java.lang.String r8 = "external_primary"
            android.net.Uri r8 = android.provider.MediaStore.Downloads.getContentUri(r8)
            android.net.Uri r7 = r0.insert(r8, r7)
            kotlin.jvm.internal.f0.m(r7)
            goto L_0x0053
        L_0x003f:
            androidx.documentfile.provider.a r7 = androidx.documentfile.provider.a.j(r7, r8)
            kotlin.jvm.internal.f0.m(r7)
            java.lang.String r8 = "*/*"
            androidx.documentfile.provider.a r7 = r7.d(r8, r9)
            kotlin.jvm.internal.f0.m(r7)
            android.net.Uri r7 = r7.n()
        L_0x0053:
            java.lang.String r8 = "if (Build.VERSION.SDK_IN…       file.uri\n        }"
            kotlin.jvm.internal.f0.o(r7, r8)
            java.io.OutputStream r8 = r0.openOutputStream(r7)
            kotlin.jvm.internal.f0.m(r8)
            java.io.BufferedOutputStream r9 = new java.io.BufferedOutputStream
            r9.<init>(r8)
            java.nio.charset.Charset r8 = kotlin.text.d.f92868b     // Catch:{ all -> 0x00ab }
            byte[] r8 = r10.getBytes(r8)     // Catch:{ all -> 0x00ab }
            java.lang.String r10 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.f0.o(r8, r10)     // Catch:{ all -> 0x00ab }
            r9.write(r8)     // Catch:{ all -> 0x00ab }
            r9.close()     // Catch:{ all -> 0x00ab }
            kotlin.d1 r8 = kotlin.d1.f92397a     // Catch:{ all -> 0x00ab }
            r8 = 0
            kotlin.io.b.a(r9, r8)
            if (r1 < r2) goto L_0x00aa
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r7
            android.database.Cursor r7 = r0.query(r1, r2, r3, r4, r5)
            if (r7 == 0) goto L_0x00aa
            r7.moveToFirst()     // Catch:{ all -> 0x00a3 }
            java.lang.String r9 = "_data"
            int r9 = r7.getColumnIndexOrThrow(r9)     // Catch:{ all -> 0x00a3 }
            java.lang.String r9 = r7.getString(r9)     // Catch:{ all -> 0x00a3 }
            java.lang.String r10 = "it.getString(it.getColum…diaStore.Downloads.DATA))"
            kotlin.jvm.internal.f0.o(r9, r10)     // Catch:{ all -> 0x00a3 }
            r6.A = r9     // Catch:{ all -> 0x00a3 }
            r7.close()     // Catch:{ all -> 0x00a3 }
            kotlin.io.b.a(r7, r8)
            goto L_0x00aa
        L_0x00a3:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x00a5 }
        L_0x00a5:
            r9 = move-exception
            kotlin.io.b.a(r7, r8)
            throw r9
        L_0x00aa:
            return
        L_0x00ab:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x00ad }
        L_0x00ad:
            r8 = move-exception
            kotlin.io.b.a(r9, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel.p2(android.content.Context, android.net.Uri, java.lang.String, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public static final void r0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s0(VPNServerViewModel vPNServerViewModel, VPNServerBean vPNServerBean) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        kotlin.jvm.internal.f0.p(vPNServerBean, "$bean");
        vPNServerViewModel.w0(vPNServerBean);
    }

    /* access modifiers changed from: private */
    public static final void t0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v0(VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        vPNServerViewModel.W0();
    }

    private final void w0(VPNServerBean vPNServerBean) {
        VPNServerBean vPNServerBean2 = (VPNServerBean) com.tplink.libtputility.serialize.a.a(vPNServerBean);
        vPNServerBean2.setEnable(Boolean.TRUE);
        vPNServerBean2.setAccountList((List<AccountBean>) null);
        vPNServerBean2.setPrivateKey((String) null);
        vPNServerBean2.setPublicKey((String) null);
        MeshVPNServerRepository meshVPNServerRepository = this.f70134e;
        kotlin.jvm.internal.f0.o(vPNServerBean2, "params");
        meshVPNServerRepository.r0(vPNServerBean2).R(new w3(new VPNServerViewModel$enableVPNServer$1(vPNServerBean2, this))).L0(new x3(vPNServerBean2, this), new z3(new VPNServerViewModel$enableVPNServer$3(vPNServerBean2, this)));
    }

    /* access modifiers changed from: private */
    public static final void x0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y0(VPNServerBean vPNServerBean, VPNServerViewModel vPNServerViewModel) {
        kotlin.jvm.internal.f0.p(vPNServerViewModel, "this$0");
        if (kotlin.jvm.internal.f0.g(vPNServerBean.getType(), "wireguardvpn")) {
            vPNServerViewModel.f70136g.n(0);
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void A0(@NotNull Context context, @NotNull Uri uri) {
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(uri, "uri");
        this.f70155z.b(this.f70134e.V().R(new j3(new VPNServerViewModel$exportOpenVPNCert$1(this))).O(new k3(new VPNServerViewModel$exportOpenVPNCert$2(this))).o(W1(context, uri)).subscribe());
    }

    public final boolean A1(@NotNull String str) {
        Integer X0;
        kotlin.jvm.internal.f0.p(str, "ips");
        if ((str.length() > 0) && !StringsKt__StringsKt.V2(str, com.tplink.tpm5.component.more.wan.b.K, false, 2, (Object) null)) {
            return false;
        }
        List T4 = StringsKt__StringsKt.T4(str, new String[]{com.tplink.tpm5.component.more.wan.b.K}, false, 0, 6, (Object) null);
        if (T4.size() != 2) {
            return false;
        }
        String str2 = (String) T4.get(0);
        if (vd.b.j(str2) && !kotlin.jvm.internal.f0.g(str2, G)) {
            int parseInt = Integer.parseInt((String) CollectionsKt___CollectionsKt.w2(StringsKt__StringsKt.T4(str2, new String[]{com.alibaba.android.arouter.utils.b.f17338h}, false, 0, 6, (Object) null)));
            int parseInt2 = Integer.parseInt((String) CollectionsKt___CollectionsKt.k3(StringsKt__StringsKt.T4(str2, new String[]{com.alibaba.android.arouter.utils.b.f17338h}, false, 0, 6, (Object) null)));
            if (!(!(1 <= parseInt && parseInt < 224) || parseInt2 == 0 || parseInt2 == 255 || (X0 = t.X0((String) T4.get(1))) == null)) {
                int intValue = X0.intValue();
                return intValue >= 0 && intValue < 33;
            }
        }
        return false;
    }

    public final boolean C1(@NotNull String str) {
        List<VPNServerBean> list;
        kotlin.jvm.internal.f0.p(str, "type");
        VPNServerInfoBean f10 = Y0().f();
        if (f10 == null || (list = f10.getServerList()) == null) {
            list = new ArrayList<>();
        }
        for (VPNServerBean type : list) {
            if (kotlin.jvm.internal.f0.g(type.getType(), str)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final LiveData<Integer> D0() {
        b<Integer> bVar = this.f70139j;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int?>");
        return bVar;
    }

    public final boolean D1() {
        return this.f60585c.P8();
    }

    @NotNull
    public final LiveData<Integer> E0() {
        b<Integer> bVar = this.f70140k;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
        return bVar;
    }

    public final boolean E1() {
        return this.f60585c.Q8();
    }

    @NotNull
    public final LiveData<Boolean> F0() {
        b<Boolean> bVar = this.f70141l;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Boolean>");
        return bVar;
    }

    public final boolean F1() {
        return this.f60585c.R8();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String G0(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.f0.p(r7, r0)
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r0 = r6.f70134e
            androidx.lifecycle.LiveData r0 = r0.g0()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean) r0
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x006d
            java.util.List r0 = r0.getServerList()
            r2 = 0
            if (r0 == 0) goto L_0x003e
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0022:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x003c
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r4 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r4
            java.lang.String r4 = r4.getType()
            java.lang.String r5 = "wireguardvpn"
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x0022
            r2 = r3
        L_0x003c:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r2 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r2
        L_0x003e:
            if (r2 == 0) goto L_0x006d
            java.util.List r0 = r2.getAccountList()
            if (r0 != 0) goto L_0x004b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x004b:
            java.util.Iterator r0 = r0.iterator()
        L_0x004f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x006d
            java.lang.Object r2 = r0.next()
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r2 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r2
            java.lang.String r3 = r2.getUsername()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r7)
            if (r3 == 0) goto L_0x004f
            java.lang.String r7 = r2.getId()
            if (r7 != 0) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r1 = r7
        L_0x006d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel.G0(java.lang.String):java.lang.String");
    }

    public final boolean G1() {
        return this.f60585c.S8();
    }

    public final void H0() {
        this.f70135f.j().subscribe();
    }

    public final boolean H1() {
        return this.f60585c.g9();
    }

    @NotNull
    public final LiveData<k<DDNSSettingBean>> I0() {
        LiveData<k<DDNSSettingBean>> k10 = this.f70135f.k();
        kotlin.jvm.internal.f0.o(k10, "meshDDNSRepository.ddnsSettingData");
        return k10;
    }

    public final void I1(@NotNull String str, @NotNull List<AccountBean> list) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        kotlin.jvm.internal.f0.p(list, "accountList");
        this.f70134e.n0(str, list).L0(new h3(str, this), new i3(new VPNServerViewModel$modifyAccount$2(str, this)));
    }

    @Nullable
    public final Uri J0(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        File externalFilesDir = context.getExternalFilesDir((String) null);
        if (externalFilesDir == null) {
            return null;
        }
        Uri fromFile = Uri.fromFile(externalFilesDir);
        kotlin.jvm.internal.f0.o(fromFile, "fromFile(this)");
        return fromFile;
    }

    @NotNull
    public final LiveData<Boolean> K0() {
        b<Boolean> bVar = this.f70142m;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Boolean?>");
        return bVar;
    }

    @NotNull
    public final String L0() {
        return this.A;
    }

    public final void L1(@NotNull VPNServerBean vPNServerBean) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "bean");
        this.f70134e.r0(vPNServerBean).L0(new l3(vPNServerBean, this), new m3(new VPNServerViewModel$modifyVPNServer$2(vPNServerBean, this)));
    }

    public final int M0() {
        return this.f70134e.W();
    }

    public final int N0() {
        return this.f70134e.X();
    }

    public final int O0() {
        return this.f70134e.Y();
    }

    public final void O1(@NotNull VPNServerBean vPNServerBean, @NotNull Context context, @NotNull Uri uri) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "bean");
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(uri, "uri");
        this.f70134e.r0(vPNServerBean).R(new c3(new VPNServerViewModel$modifyVPNServerAndExportCert$1(this))).N0(io.reactivex.schedulers.b.d()).L0(new n3(this, context, uri), new y3(new VPNServerViewModel$modifyVPNServerAndExportCert$3(this)));
    }

    public final int P0() {
        return this.f70134e.a0();
    }

    public final int Q0() {
        return this.f70134e.b0();
    }

    @NotNull
    public final LiveData<Integer> R0() {
        b<Integer> bVar = this.f70136g;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int?>");
        return bVar;
    }

    @NotNull
    public final LiveData<Boolean> S0() {
        b<Boolean> bVar = this.f70153x;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Boolean?>");
        return bVar;
    }

    public final void S1(@NotNull VPNServerBean vPNServerBean, @NotNull String str) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "bean");
        kotlin.jvm.internal.f0.p(str, "id");
        this.f70134e.r0(vPNServerBean).R(new t3(new VPNServerViewModel$modifyVPNServerAndGetAccountConfig$1(this))).L0(new u3(this, str), new v3(new VPNServerViewModel$modifyVPNServerAndGetAccountConfig$3(this)));
    }

    @NotNull
    public final LiveData<Integer> T0() {
        b<Integer> bVar = this.f70137h;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
        return bVar;
    }

    @NotNull
    public final LiveData<Boolean> U0() {
        b<Boolean> bVar = this.f70138i;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Boolean>");
        return bVar;
    }

    @NotNull
    public final LiveData<Boolean> V0() {
        b<Boolean> bVar = this.f70154y;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Boolean>");
        return bVar;
    }

    public final void W0() {
        this.f70134e.e0().subscribe(new h4(new VPNServerViewModel$getVPNServerInfo$1(this)));
    }

    @NotNull
    public final LiveData<VPNServerInfoBean> Y0() {
        return this.f70134e.g0();
    }

    public final void Z0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "id");
        this.f70134e.h0(str).doOnSubscribe(new e3(new VPNServerViewModel$getWireGuardAccountConfig$5(this))).subscribe(new f3(new VPNServerViewModel$getWireGuardAccountConfig$6(this.f70146q)), new g3(new VPNServerViewModel$getWireGuardAccountConfig$7(this)));
    }

    public final void a1(@NotNull String str, boolean z10, boolean z11) {
        kotlin.jvm.internal.f0.p(str, "id");
        this.f70155z.b(z.timer(z10 ? 1 : 0, TimeUnit.SECONDS).flatMap(new w2(new VPNServerViewModel$getWireGuardAccountConfig$1(this, str))).doOnSubscribe(new x2(new VPNServerViewModel$getWireGuardAccountConfig$2(z11, this, z10))).subscribe(new y2(new VPNServerViewModel$getWireGuardAccountConfig$3(z11, this)), new z2(new VPNServerViewModel$getWireGuardAccountConfig$4(z11, this))));
    }

    public final void a2(@NotNull VPNAccountRemoveParams vPNAccountRemoveParams) {
        kotlin.jvm.internal.f0.p(vPNAccountRemoveParams, "bean");
        this.f70134e.w0(vPNAccountRemoveParams).L0(new r3(this), new s3(new VPNServerViewModel$removeAccount$2(this)));
    }

    public final void d2(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        this.f70134e.A0(str).L0(new j4(this), new s2(new VPNServerViewModel$removeVPNServer$2(this)));
    }

    public final void g2(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "id");
        this.f70134e.F0(str).R(new e4(new VPNServerViewModel$renewWireGuardAccountKey$1(this))).L0(new f4(this), new g4(new VPNServerViewModel$renewWireGuardAccountKey$3(this)));
    }

    @NotNull
    public final LiveData<WireGuardAccountConfigResult> i1() {
        b<WireGuardAccountConfigResult> bVar = this.f70147r;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult?>");
        return bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0029, code lost:
        r1 = kotlin.text.StringsKt__StringsKt.T4(r2, new java.lang.String[]{com.tplink.tpm5.component.more.wan.b.K}, false, 0, 6, (java.lang.Object) null);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String j1(@org.jetbrains.annotations.NotNull java.util.List<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "accountList"
            kotlin.jvm.internal.f0.p(r9, r0)
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L_0x000e
            java.lang.String r9 = "10.5.5.2/32"
            return r9
        L_0x000e:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r9 = r9.iterator()
        L_0x0017:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L_0x004e
            java.lang.Object r1 = r9.next()
            com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean) r1
            java.lang.String r2 = r1.getClientAddress()
            if (r2 == 0) goto L_0x0041
            java.lang.String r1 = "/"
            java.lang.String[] r3 = new java.lang.String[]{r1}
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            java.util.List r1 = kotlin.text.StringsKt__StringsKt.T4(r2, r3, r4, r5, r6, r7)
            if (r1 == 0) goto L_0x0041
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0042
        L_0x0041:
            r1 = 0
        L_0x0042:
            int r1 = vd.b.a(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L_0x0017
        L_0x004e:
            java.lang.String r9 = "10.5.5.2"
            int r9 = vd.b.a(r9)
            int r1 = r8.n1()
            int r1 = r1 + r9
            r2 = r9
        L_0x005a:
            java.lang.String r3 = "/32"
            if (r2 >= r1) goto L_0x007f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r4 = r0.contains(r4)
            if (r4 != 0) goto L_0x007c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = vd.b.b(r2)
            r9.append(r0)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            return r9
        L_0x007c:
            int r2 = r2 + 1
            goto L_0x005a
        L_0x007f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r8.n1()
            int r9 = r9 + r1
            java.lang.String r9 = vd.b.b(r9)
            r0.append(r9)
            r0.append(r3)
            java.lang.String r9 = r0.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel.j1(java.util.List):java.lang.String");
    }

    public final void k1() {
        this.f70134e.i0().subscribe(new i4(new VPNServerViewModel$getWireGuardAccountDefault$1(this.f70144o)));
    }

    public final void k2() {
        this.f70134e.G0().doOnSubscribe(new a3(new VPNServerViewModel$renewWireGuardVPNKey$1(this))).subscribe(new b3(new VPNServerViewModel$renewWireGuardVPNKey$2(this.f70143n)), new d3(new VPNServerViewModel$renewWireGuardVPNKey$3(this)));
    }

    public final void m0(@NotNull String str, @NotNull List<AccountBean> list) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        kotlin.jvm.internal.f0.p(list, "accountList");
        this.f70134e.M(str, list).R(new t2(new VPNServerViewModel$addAccount$1(this))).L0(new u2(this), new v2(new VPNServerViewModel$addAccount$3(this)));
    }

    @NotNull
    public final LiveData<AccountBean> m1() {
        f0<AccountBean> f0Var = this.f70144o;
        kotlin.jvm.internal.f0.n(f0Var, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.tplink.tpm5.component.more.vpn.repository.bo.AccountBean?>");
        return f0Var;
    }

    public final int n1() {
        return this.f70134e.j0();
    }

    @NotNull
    public final LiveData<Boolean> o1() {
        b<Boolean> bVar = this.f70145p;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Boolean?>");
        return bVar;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f70155z.e();
    }

    @NotNull
    public final LiveData<WireGuardAccountConfigResult> p1() {
        b<WireGuardAccountConfigResult> bVar = this.f70146q;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult?>");
        return bVar;
    }

    public final void q0(@NotNull VPNServerBean vPNServerBean) {
        kotlin.jvm.internal.f0.p(vPNServerBean, "bean");
        this.f70134e.O(vPNServerBean).R(new o3(new VPNServerViewModel$addVPNServer$1(this))).L0(new p3(this, vPNServerBean), new q3(new VPNServerViewModel$addVPNServer$3(this)));
    }

    public final int q1() {
        return this.f70134e.k0();
    }

    public final void q2(@NotNull Context context, @NotNull Uri uri, @NotNull String str) {
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(uri, "uri");
        kotlin.jvm.internal.f0.p(str, "config");
        String str2 = E + System.currentTimeMillis() + ".conf";
        try {
            this.f70150u.n(null);
            p2(context, uri, str2, str);
            this.f70150u.n(Boolean.TRUE);
        } catch (Exception e10) {
            td.a.g("## saveWireGuardConfigFile:", e10.getMessage());
            this.f70150u.n(Boolean.FALSE);
        }
    }

    @NotNull
    public final LiveData<WireGuardAccountConfigResult> r1() {
        b<WireGuardAccountConfigResult> bVar = this.f70148s;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult?>");
        return bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00ad, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        kotlin.io.b.a(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00b1, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00bc, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        kotlin.io.b.a(r4, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00c0, code lost:
        throw r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r2(@org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.Nullable android.graphics.Bitmap r10) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r9, r0)
            r0 = 0
            if (r10 == 0) goto L_0x00d4
            com.tplink.base.lib.b<java.lang.Boolean> r1 = r8.f70150u
            r1.n(r0)
            android.content.ContentResolver r2 = r9.getContentResolver()
            java.lang.String r9 = "context.contentResolver"
            kotlin.jvm.internal.f0.o(r2, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r1 = "WireGuardShare_"
            r9.append(r1)
            long r3 = java.lang.System.currentTimeMillis()
            r9.append(r3)
            java.lang.String r1 = ".png"
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            android.content.ContentValues r1 = new android.content.ContentValues
            r1.<init>()
            java.lang.String r3 = "_display_name"
            r1.put(r3, r9)
            java.lang.String r9 = "mime_type"
            java.lang.String r3 = "image/png"
            r1.put(r9, r3)
            int r9 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r9 < r3) goto L_0x0064
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = android.os.Environment.DIRECTORY_DCIM
            r4.append(r5)
            java.lang.String r5 = java.io.File.separator
            r4.append(r5)
            java.lang.String r5 = "Deco"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "relative_path"
            r1.put(r5, r4)
        L_0x0064:
            android.net.Uri r4 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch:{ Exception -> 0x00c1 }
            android.net.Uri r1 = r2.insert(r4, r1)     // Catch:{ Exception -> 0x00c1 }
            kotlin.jvm.internal.f0.m(r1)     // Catch:{ Exception -> 0x00c1 }
            java.io.OutputStream r4 = r2.openOutputStream(r1)     // Catch:{ Exception -> 0x00c1 }
            kotlin.jvm.internal.f0.m(r4)     // Catch:{ Exception -> 0x00c1 }
            android.graphics.Bitmap$CompressFormat r5 = android.graphics.Bitmap.CompressFormat.PNG     // Catch:{ all -> 0x00ba }
            r6 = 100
            r10.compress(r5, r6, r4)     // Catch:{ all -> 0x00ba }
            r4.close()     // Catch:{ all -> 0x00ba }
            kotlin.d1 r10 = kotlin.d1.f92397a     // Catch:{ all -> 0x00ba }
            kotlin.io.b.a(r4, r0)     // Catch:{ Exception -> 0x00c1 }
            if (r9 < r3) goto L_0x00b2
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r1
            android.database.Cursor r9 = r2.query(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00c1 }
            if (r9 == 0) goto L_0x00b2
            r9.moveToFirst()     // Catch:{ all -> 0x00ab }
            java.lang.String r10 = "_data"
            int r10 = r9.getColumnIndexOrThrow(r10)     // Catch:{ all -> 0x00ab }
            java.lang.String r10 = r9.getString(r10)     // Catch:{ all -> 0x00ab }
            java.lang.String r1 = "cursor.getString(cursor.…diaStore.Downloads.DATA))"
            kotlin.jvm.internal.f0.o(r10, r1)     // Catch:{ all -> 0x00ab }
            r8.A = r10     // Catch:{ all -> 0x00ab }
            r9.close()     // Catch:{ all -> 0x00ab }
            kotlin.io.b.a(r9, r0)     // Catch:{ Exception -> 0x00c1 }
            goto L_0x00b2
        L_0x00ab:
            r10 = move-exception
            throw r10     // Catch:{ all -> 0x00ad }
        L_0x00ad:
            r0 = move-exception
            kotlin.io.b.a(r9, r10)     // Catch:{ Exception -> 0x00c1 }
            throw r0     // Catch:{ Exception -> 0x00c1 }
        L_0x00b2:
            com.tplink.base.lib.b<java.lang.Boolean> r9 = r8.f70150u     // Catch:{ Exception -> 0x00c1 }
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00c1 }
            r9.n(r10)     // Catch:{ Exception -> 0x00c1 }
            goto L_0x00d2
        L_0x00ba:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x00bc }
        L_0x00bc:
            r10 = move-exception
            kotlin.io.b.a(r4, r9)     // Catch:{ Exception -> 0x00c1 }
            throw r10     // Catch:{ Exception -> 0x00c1 }
        L_0x00c1:
            r9 = move-exception
            java.lang.String r10 = "## saveWireGuardQrCode:"
            java.lang.String r9 = r9.getMessage()
            td.a.g(r10, r9)
            com.tplink.base.lib.b<java.lang.Boolean> r9 = r8.f70150u
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.n(r10)
        L_0x00d2:
            kotlin.d1 r0 = kotlin.d1.f92397a
        L_0x00d4:
            if (r0 != 0) goto L_0x00dd
            com.tplink.base.lib.b<java.lang.Boolean> r9 = r8.f70150u
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.n(r10)
        L_0x00dd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel.r2(android.content.Context, android.graphics.Bitmap):void");
    }

    @NotNull
    public final WireGuardKeyResult s1() {
        return this.f70134e.l0();
    }

    public final void s2() {
        this.f70134e.I0();
    }

    @NotNull
    public final LiveData<WireGuardKeyResult> t1() {
        b<WireGuardKeyResult> bVar = this.f70143n;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult?>");
        return bVar;
    }

    public final void t2() {
        this.f70154y.n(Boolean.TRUE);
    }

    public final void u0(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "vpnType");
        kotlin.jvm.internal.f0.p(str2, "connectedId");
        this.f70134e.R(str, str2).K0(new a4(this));
    }

    @NotNull
    public final LiveData<Integer> u1() {
        b<Integer> bVar = this.f70149t;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int?>");
        return bVar;
    }

    @NotNull
    public final LiveData<Integer> v1() {
        b<Integer> bVar = this.f70152w;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
        return bVar;
    }

    @NotNull
    public final LiveData<Integer> w1() {
        b<Integer> bVar = this.f70151v;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int?>");
        return bVar;
    }

    @NotNull
    public final LiveData<Boolean> x1() {
        b<Boolean> bVar = this.f70150u;
        kotlin.jvm.internal.f0.n(bVar, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Boolean?>");
        return bVar;
    }

    public final boolean y1(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "allowedIps");
        if (!StringsKt__StringsKt.V2(str, AppInfo.f17638o, false, 2, (Object) null)) {
            return B1(str);
        }
        List T4 = StringsKt__StringsKt.T4(str, new String[]{AppInfo.f17638o}, false, 0, 6, (Object) null);
        if (T4.size() > 8) {
            return false;
        }
        Iterable iterable = T4;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        boolean z10 = true;
        int i10 = 0;
        for (Object next : iterable) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            z10 = z10 && B1(StringsKt__StringsKt.E5((String) next).toString());
            arrayList.add(d1.f92397a);
            i10 = i11;
        }
        return z10;
    }

    public final boolean z1() {
        return this.f70134e.m0();
    }
}
