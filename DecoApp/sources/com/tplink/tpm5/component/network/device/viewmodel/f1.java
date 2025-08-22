package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuProviderRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceIdParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceGatewayResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceListResult;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceRebootResult;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.result.NegotiationResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import com.tplink.nbu.exception.NbuCloudException;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsMode;
import com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean;
import com.tplink.tpm5.component.more.easymesh.repository.d;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientSpeedListResult;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusBean;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import nj.e;

public class f1 extends h {
    public static final int E3 = 1;
    public static final int O2 = 8;
    public static final int V1 = 1;
    public static final int V2 = -1;

    /* renamed from: b2  reason: collision with root package name */
    public static final int f73805b2 = 2;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f73806i2 = 3;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f73807v1 = 2;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f73808v2 = 4;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f73809w2 = 5;

    /* renamed from: w3  reason: collision with root package name */
    public static final int f73810w3 = -2;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f73811x1 = 2;

    /* renamed from: x2  reason: collision with root package name */
    public static final int f73812x2 = 6;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f73813y1 = 0;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f73814y2 = 7;
    private final f0<Integer> A = new f0<>();
    private final d0<lj.a> B;
    private final d0<DeviceSpeedBean> C;
    private final f0<String> D;
    private final f0<Integer> E;
    private final d0<e> F;
    private final f0<Integer> G;
    private final f0<Boolean> H;
    private g0<k<NegotiationResult>> I;
    private final d0<lj.h> J;
    private final f0<Boolean> K;
    private final d0<Boolean> L;
    private boolean M;
    private boolean P;
    private List<GenericDevice> Q;
    private List<ClientBean> S;
    private final List<IotClientBean> W;
    private final List<ClientSpeedBean> X;
    private b Y;
    private b Z;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f73815b1;

    /* renamed from: e  reason: collision with root package name */
    protected GenericDevice f73816e = null;

    /* renamed from: f  reason: collision with root package name */
    private final List<IotClientBean> f73817f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final TCDeviceRepository f73818g;

    /* renamed from: h  reason: collision with root package name */
    private final MeshNetworkManager f73819h;

    /* renamed from: i  reason: collision with root package name */
    protected s1 f73820i;

    /* renamed from: i1  reason: collision with root package name */
    private String f73821i1;

    /* renamed from: j  reason: collision with root package name */
    protected c0 f73822j;

    /* renamed from: k  reason: collision with root package name */
    protected r f73823k;

    /* renamed from: l  reason: collision with root package name */
    private final com.tplink.tpm5.component.smart.space.repository.h f73824l;

    /* renamed from: m  reason: collision with root package name */
    private final k0 f73825m;

    /* renamed from: n  reason: collision with root package name */
    private final u0 f73826n;

    /* renamed from: o  reason: collision with root package name */
    private final com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 f73827o;

    /* renamed from: p  reason: collision with root package name */
    private final n0 f73828p;

    /* renamed from: q  reason: collision with root package name */
    private final NbuProviderRepository f73829q;

    /* renamed from: r  reason: collision with root package name */
    private final g f73830r;

    /* renamed from: s  reason: collision with root package name */
    private final q f73831s;

    /* renamed from: t  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.hybridmesh.repository.b f73832t;

    /* renamed from: u  reason: collision with root package name */
    private final j f73833u;

    /* renamed from: v  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.internetbackup.repository.k f73834v;

    /* renamed from: w  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.hybridmesh.repository.g f73835w;

    /* renamed from: x  reason: collision with root package name */
    private final d f73836x;

    /* renamed from: y  reason: collision with root package name */
    private final f0<Integer> f73837y = new f0<>();

    /* renamed from: z  reason: collision with root package name */
    protected f0<Integer> f73838z = new f0<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f73839a;

        /* JADX WARNING: Can't wrap try/catch for region: R(100:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|(3:99|100|102)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(102:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|102) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x0150 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x015c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x0168 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x0174 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0180 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x018c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0198 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x01a4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x01b0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x01bc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x01c8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:79:0x01d4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:81:0x01e0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:83:0x01ec */
        /* JADX WARNING: Missing exception handler attribute for start block: B:85:0x01f8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:87:0x0204 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:89:0x0210 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:91:0x021c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:93:0x0228 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:95:0x0234 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:97:0x0240 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:99:0x024c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f73839a = r0
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_AUTH_FAILED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_AUTH_FAILED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_SERVER_OFFLINE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_OFFLINE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_NO_RESPOND_ERROR_STATIC_IP     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_STATIC_IP     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_L2TP     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPTP     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_SERVER_ERROR_VPN_NAME     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_ERROR_VPN_NAME     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WELL     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_STATIC     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_DYNAMIC     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPPOE     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPPOA     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_DISCONNECTED_MASTER     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_ONCE_ONLINE     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_DYNAMIC     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOE_NO_RES     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOE     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOA_NO_RES     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOA     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_IPOA     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINING     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINED_ERROR     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINED_MISMATCH     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PIN_LOCK     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PUK_LOCK     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_BLOCKED     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SIGNAL     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SERVICE     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_ERROR     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01bc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_WAN_ERROR     // Catch:{ NoSuchFieldError -> 0x01bc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bc }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01bc }
            L_0x01bc:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01c8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_DATA_DISABLE     // Catch:{ NoSuchFieldError -> 0x01c8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c8 }
                r2 = 38
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01c8 }
            L_0x01c8:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01d4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_DATA_LIMITED     // Catch:{ NoSuchFieldError -> 0x01d4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d4 }
                r2 = 39
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01d4 }
            L_0x01d4:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01e0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_ROAMING_DISABLE     // Catch:{ NoSuchFieldError -> 0x01e0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e0 }
                r2 = 40
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01e0 }
            L_0x01e0:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01ec }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_MISSING     // Catch:{ NoSuchFieldError -> 0x01ec }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ec }
                r2 = 41
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01ec }
            L_0x01ec:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x01f8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN_SLAVE     // Catch:{ NoSuchFieldError -> 0x01f8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f8 }
                r2 = 42
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01f8 }
            L_0x01f8:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0204 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_MASTER_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0204 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0204 }
                r2 = 43
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0204 }
            L_0x0204:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0210 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WEAK     // Catch:{ NoSuchFieldError -> 0x0210 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0210 }
                r2 = 44
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0210 }
            L_0x0210:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x021c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x021c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x021c }
                r2 = 45
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x021c }
            L_0x021c:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0228 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_DISCONNECTED     // Catch:{ NoSuchFieldError -> 0x0228 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0228 }
                r2 = 46
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0228 }
            L_0x0228:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0234 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PLC     // Catch:{ NoSuchFieldError -> 0x0234 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0234 }
                r2 = 47
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0234 }
            L_0x0234:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0240 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.FIXED_WAN_PORT_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x0240 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0240 }
                r2 = 48
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0240 }
            L_0x0240:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x024c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP     // Catch:{ NoSuchFieldError -> 0x024c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x024c }
                r2 = 49
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x024c }
            L_0x024c:
                int[] r0 = f73839a     // Catch:{ NoSuchFieldError -> 0x0258 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0258 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0258 }
                r2 = 50
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0258 }
            L_0x0258:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.f1.a.<clinit>():void");
        }
    }

    public f1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<lj.a> d0Var = new d0<>();
        this.B = d0Var;
        d0<DeviceSpeedBean> d0Var2 = new d0<>();
        this.C = d0Var2;
        this.D = new f0<>();
        this.E = new f0<>();
        this.F = new d0<>();
        this.G = new f0<>();
        this.H = new f0<>();
        this.I = null;
        this.J = new d0<>();
        this.K = new f0<>();
        d0<Boolean> d0Var3 = new d0<>();
        this.L = d0Var3;
        this.M = false;
        this.P = false;
        this.Q = null;
        this.S = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = null;
        this.Z = null;
        this.f73815b1 = false;
        this.f73821i1 = null;
        this.f73819h = (MeshNetworkManager) com.tplink.apps.network.cloud.c.a(this.f60585c.g(), MeshNetworkManager.class);
        this.f73818g = (TCDeviceRepository) com.tplink.apps.network.cloud.c.a(this.f60585c.g(), TCDeviceRepository.class);
        this.f73822j = (c0) t.a(this.f60585c, c0.class);
        this.f73823k = (r) t.a(this.f60585c, r.class);
        this.f73824l = (com.tplink.tpm5.component.smart.space.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.smart.space.repository.h.class);
        this.f73820i = (s1) t.a(this.f60585c, s1.class);
        k0 k0Var = (k0) t.a(this.f60585c, k0.class);
        this.f73825m = k0Var;
        this.f73826n = (u0) t.a(this.f60585c, u0.class);
        this.f73827o = (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0) t.a(this.f60585c, com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.class);
        this.f73828p = (n0) t.a(this.f60585c, n0.class);
        this.f73829q = (NbuProviderRepository) com.tplink.apps.network.cloud.c.c(this.f60585c.g()).a(NbuProviderRepository.class);
        this.f73830r = (g) t.a(this.f60585c, g.class);
        this.f73831s = (q) t.a(this.f60585c, q.class);
        this.f73832t = (com.tplink.tpm5.component.more.hybridmesh.repository.b) t.a(this.f60585c, com.tplink.tpm5.component.more.hybridmesh.repository.b.class);
        j jVar = (j) t.a(this.f60585c, j.class);
        this.f73833u = jVar;
        com.tplink.tpm5.component.more.internetbackup.repository.k kVar = (com.tplink.tpm5.component.more.internetbackup.repository.k) t.a(this.f60585c, com.tplink.tpm5.component.more.internetbackup.repository.k.class);
        this.f73834v = kVar;
        com.tplink.tpm5.component.more.hybridmesh.repository.g gVar = (com.tplink.tpm5.component.more.hybridmesh.repository.g) t.a(this.f60585c, com.tplink.tpm5.component.more.hybridmesh.repository.g.class);
        this.f73835w = gVar;
        this.f73836x = (d) t.a(this.f60585c, d.class);
        d0Var3.r(kVar.r(), new i(this));
        d0Var3.r(jVar.u(), new j(this));
        d0Var3.r(gVar.Z(), new k(this));
        if (e2()) {
            d0Var.r(k0Var.m0(), new m(this));
        }
        if (q2()) {
            d0Var2.r(this.f73822j.R(), new n(this));
        }
        W1();
    }

    private String A0(String str, String str2, List<EnumConnectionType> list) {
        StringBuilder sb2;
        String string;
        if (list == null || list.isEmpty()) {
            return str;
        }
        EnumConnectionType enumConnectionType = EnumConnectionType.WIRED;
        if (list.contains(enumConnectionType) && com.tplink.tpm5.util.extensions.b.N(list)) {
            return u0(str, str2, list);
        }
        EnumConnectionType enumConnectionType2 = EnumConnectionType.PLC;
        if (list.contains(enumConnectionType2) && com.tplink.tpm5.util.extensions.b.N(list)) {
            return x0(str, list);
        }
        if (list.contains(enumConnectionType)) {
            sb2 = new StringBuilder();
            sb2.append(str);
            string = getApplication().getString(R.string.common_str_with_parenthesis, new Object[]{getApplication().getString(R.string.common_ethernet)});
        } else if (!list.contains(enumConnectionType2)) {
            return com.tplink.tpm5.util.extensions.b.N(list) ? C0(str, list) : str;
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            string = getApplication().getString(R.string.common_str_with_parenthesis, new Object[]{getApplication().getString(R.string.common_plc)});
        }
        sb2.append(string);
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z A3(Long l10) throws Exception {
        return this.f73822j.Q(Collections.singletonList(this.f73816e.getDeviceId()));
    }

    private List<DeviceStatusMessage> B0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.negotiation_speed_tips_1));
        arrayList.add(new DeviceStatusMessage((int) R.string.negotiation_speed_tips_2, (int) R.string.negotiation_speed_link, 14));
        return arrayList;
    }

    private List<DeviceStatusMessage> B1(EnumDeviceInternetErrorType enumDeviceInternetErrorType, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_STATIC_IP || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_OFFLINE || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPTP) ? R.string.quicksetup_disconnected_connection_type_pptp : R.string.quicksetup_disconnected_connection_type_l2tp, 7));
        arrayList.add(new DeviceStatusMessage(i10));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 B3(Throwable th2) throws Exception {
        if (!ta.a.f(th2)) {
            return z.just(Boolean.TRUE);
        }
        this.Y = null;
        return z.error(th2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0184  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String C0(java.lang.String r10, java.util.List<com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> r11) {
        /*
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            java.lang.String r10 = "("
            r0.append(r10)
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_4
            boolean r10 = r11.contains(r10)
            java.lang.String r1 = "/"
            if (r10 == 0) goto L_0x0028
            android.app.Application r10 = r9.getApplication()
            r2 = 2131961084(0x7f1324fc, float:1.9558855E38)
            java.lang.String r10 = r10.getString(r2)
            r0.append(r10)
            r0.append(r1)
        L_0x0028:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5
            boolean r2 = r11.contains(r10)
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L_0x0045
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_BAND6
            boolean r2 = r11.contains(r2)
            if (r2 != 0) goto L_0x0045
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5_BAND6
            boolean r2 = r11.contains(r2)
            if (r2 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r3
            goto L_0x0046
        L_0x0045:
            r2 = r4
        L_0x0046:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5
            boolean r5 = r11.contains(r5)
            if (r5 == 0) goto L_0x0068
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_1
            boolean r5 = r11.contains(r5)
            if (r5 != 0) goto L_0x0068
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_2
            boolean r5 = r11.contains(r5)
            if (r5 != 0) goto L_0x0068
            if (r2 != 0) goto L_0x0068
            android.app.Application r2 = r9.getApplication()
            r5 = 2131961096(0x7f132508, float:1.955888E38)
            goto L_0x0092
        L_0x0068:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_1
            boolean r5 = r11.contains(r5)
            if (r5 == 0) goto L_0x0083
            if (r2 != 0) goto L_0x0083
            android.app.Application r2 = r9.getApplication()
            r5 = 2131961100(0x7f13250c, float:1.9558887E38)
            java.lang.String r2 = r2.getString(r5)
            r0.append(r2)
            r0.append(r1)
        L_0x0083:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_2
            boolean r2 = r11.contains(r2)
            if (r2 == 0) goto L_0x009c
            android.app.Application r2 = r9.getApplication()
            r5 = 2131961102(0x7f13250e, float:1.9558891E38)
        L_0x0092:
            java.lang.String r2 = r2.getString(r5)
            r0.append(r2)
            r0.append(r1)
        L_0x009c:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND6
            boolean r5 = r11.contains(r2)
            if (r5 != 0) goto L_0x00b7
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_BAND6
            boolean r5 = r11.contains(r5)
            if (r5 != 0) goto L_0x00b7
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5_BAND6
            boolean r5 = r11.contains(r5)
            if (r5 == 0) goto L_0x00b5
            goto L_0x00b7
        L_0x00b5:
            r5 = r3
            goto L_0x00b8
        L_0x00b7:
            r5 = r4
        L_0x00b8:
            com.tplink.libtpnetwork.mesh.context.c r6 = r9.f60585c
            boolean r6 = r6.j9()
            if (r6 == 0) goto L_0x00eb
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6
            boolean r6 = r11.contains(r6)
            if (r6 == 0) goto L_0x00db
            if (r5 != 0) goto L_0x00db
            android.app.Application r5 = r9.getApplication()
            r6 = 2131961113(0x7f132519, float:1.9558914E38)
            java.lang.String r5 = r5.getString(r6)
            r0.append(r5)
            r0.append(r1)
        L_0x00db:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6_2
            boolean r5 = r11.contains(r5)
            if (r5 == 0) goto L_0x010e
            android.app.Application r5 = r9.getApplication()
            r6 = 2131961114(0x7f13251a, float:1.9558916E38)
            goto L_0x0104
        L_0x00eb:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6
            boolean r6 = r11.contains(r6)
            if (r6 != 0) goto L_0x00fb
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r6 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6_2
            boolean r6 = r11.contains(r6)
            if (r6 == 0) goto L_0x010e
        L_0x00fb:
            if (r5 != 0) goto L_0x010e
            android.app.Application r5 = r9.getApplication()
            r6 = 2131961107(0x7f132513, float:1.9558902E38)
        L_0x0104:
            java.lang.String r5 = r5.getString(r6)
            r0.append(r5)
            r0.append(r1)
        L_0x010e:
            boolean r10 = r11.contains(r10)
            r5 = 2131953655(0x7f1307f7, float:1.9543787E38)
            if (r10 == 0) goto L_0x0134
            android.app.Application r10 = r9.getApplication()
            java.lang.Object[] r6 = new java.lang.Object[r4]
            android.app.Application r7 = r9.getApplication()
            r8 = 2131961088(0x7f132500, float:1.9558863E38)
            java.lang.String r7 = r7.getString(r8)
            r6[r3] = r7
            java.lang.String r10 = r10.getString(r5, r6)
            r0.append(r10)
            r0.append(r1)
        L_0x0134:
            boolean r10 = r11.contains(r2)
            if (r10 == 0) goto L_0x0157
            android.app.Application r10 = r9.getApplication()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            android.app.Application r6 = r9.getApplication()
            r7 = 2131961094(0x7f132506, float:1.9558875E38)
            java.lang.String r6 = r6.getString(r7)
            r2[r3] = r6
            java.lang.String r10 = r10.getString(r5, r2)
            r0.append(r10)
            r0.append(r1)
        L_0x0157:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_BAND6
            boolean r10 = r11.contains(r10)
            if (r10 == 0) goto L_0x017c
            android.app.Application r10 = r9.getApplication()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            android.app.Application r6 = r9.getApplication()
            r7 = 2131961104(0x7f132510, float:1.9558895E38)
            java.lang.String r6 = r6.getString(r7)
            r2[r3] = r6
            java.lang.String r10 = r10.getString(r5, r2)
            r0.append(r10)
            r0.append(r1)
        L_0x017c:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r10 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_BAND5_BAND6
            boolean r10 = r11.contains(r10)
            if (r10 == 0) goto L_0x01a1
            android.app.Application r10 = r9.getApplication()
            java.lang.Object[] r11 = new java.lang.Object[r4]
            android.app.Application r2 = r9.getApplication()
            r4 = 2131961092(0x7f132504, float:1.9558871E38)
            java.lang.String r2 = r2.getString(r4)
            r11[r3] = r2
            java.lang.String r10 = r10.getString(r5, r11)
            r0.append(r10)
            r0.append(r1)
        L_0x01a1:
            int r10 = r0.lastIndexOf(r1)
            r0.deleteCharAt(r10)
            java.lang.String r10 = ")"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.f1.C0(java.lang.String, java.util.List):java.lang.String");
    }

    private boolean C2(HybridMeshInfoBean hybridMeshInfoBean) {
        return D2() && hybridMeshInfoBean != null && hybridMeshInfoBean.isEnable();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 C3(z zVar) throws Exception {
        return zVar.flatMap(new g(this));
    }

    private void C4(GenericDevice genericDevice, List<GenericDevice> list) {
        d0<lj.a> d0Var;
        lj.a aVar;
        d0<lj.a> d0Var2;
        lj.a aVar2;
        if (!q2() || this.f60585c.h6()) {
            d0Var = this.B;
            aVar = new lj.a(genericDevice);
        } else {
            if (genericDevice == null || (!genericDevice.hasTmpData() && !genericDevice.hasCloudData())) {
                d0Var2 = this.B;
                aVar2 = new lj.a(genericDevice, true);
            } else if (ld.b.C0(genericDevice) || m0(genericDevice, list) != null) {
                if (ld.b.C0(genericDevice)) {
                    m0(genericDevice, list);
                } else {
                    d0<DeviceSpeedBean> d0Var3 = this.C;
                    d0Var3.n(d0Var3.f());
                }
                d0Var2 = this.B;
                aVar2 = new lj.a(genericDevice, true);
            } else if (this.M || this.P) {
                d0Var = this.B;
                aVar = new lj.a(genericDevice);
            } else {
                d0Var2 = this.B;
                aVar2 = new lj.a(genericDevice, true);
            }
            d0Var2.n(aVar2);
            return;
        }
        d0Var.n(aVar);
    }

    private List<NetworkDeviceBean> D0(List<NetworkDeviceBean> list, String str) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (NetworkDeviceBean next : list) {
            if (Objects.equals(str, next.getLinkedDeviceId()) || (Objects.equals(str, C1()) && TextUtils.isEmpty(next.getLinkedDeviceId()))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 D3(z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(k kVar) {
        if (q2() && this.Y == null) {
            g4();
        } else if (!q2()) {
            s4();
        }
    }

    private void E4() {
        this.F.q(v4());
    }

    private List<Integer> F0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.f60585c.u2() ? R.string.trouble_shooting_cpe_main_deco_something_went_wrong : R.string.trouble_shooting_main_deco_something_went_wrong));
        arrayList.add(Integer.valueOf(R.string.trouble_shooting_do_the_following));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 F3(Long l10) throws Exception {
        return this.f73825m.Q0() > 0 ? this.f73825m.q0() : z.just(new ClientSpeedListResult());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 G3(long j10, Throwable th2) throws Exception {
        return ta.a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(2 - j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }

    private boolean H2(k<InternetBackupBean> kVar) {
        return I2() && kVar != null && kVar.c() != null && Boolean.TRUE.equals(kVar.c().isEnable());
    }

    private List<DeviceStatusMessage> J0(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        DeviceStatusMessage deviceStatusMessage;
        ArrayList arrayList = new ArrayList();
        switch (a.f73839a[enumDeviceInternetErrorType.ordinal()]) {
            case 38:
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.cpe_data_off_message);
                break;
            case 39:
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.trouble_shooting_data_limited, (int) R.string.trouble_shooting_modify_data_usage_limit, 12);
                break;
            case 40:
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.trouble_shooting_roaming_disable, (int) R.string.trouble_shooting_turn_on_roaming, 11);
                break;
            default:
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.common_placeholder_format, (int) R.string.quicksetup_cpe_wan_dial_failed_message, 11);
                break;
        }
        arrayList.add(deviceStatusMessage);
        if (!(enumDeviceInternetErrorType == EnumDeviceInternetErrorType.CPE_DATA_DISABLE || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.CPE_DATA_LIMITED || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.CPE_ROAMING_DISABLE)) {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_cpe_equipped_external_antenna));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_cpe_wan_error_message));
        }
        return arrayList;
    }

    private Map<String, String> J1() {
        return y2() ? this.f73828p.H0() : X1() ? this.f73827o.a1() : this.f73826n.L0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3() throws Exception {
        if (ld.b.I0(this.f73816e)) {
            this.f73823k.E().subscribe();
        }
        this.f73838z.n(0);
    }

    private String K1(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            return "";
        }
        return getApplication().getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i10 + 1)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(Throwable th2) throws Exception {
        this.f73838z.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(b bVar) throws Exception {
        this.f73838z.q(null);
    }

    @NonNull
    private List<String> M0() {
        return this.f73818g.u4(this.f60585c.u().i());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(String str, String str2) throws Exception {
        this.f73820i.q1(str, str2, l2()).N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3() throws Exception {
        if (!l2()) {
            this.f73820i.X0().subscribe();
        }
        this.f73838z.n(0);
    }

    private int O1(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        switch (a.f73839a[enumDeviceInternetErrorType.ordinal()]) {
            case 31:
                return R.string.quicksetup_sim_pin_lock_message;
            case 32:
                return R.string.quicksetup_sim_puk_lock_message;
            case 33:
                return R.string.quicksetup_sim_blocked_message;
            case 34:
                return R.string.quicksetup_sim_no_signal_message;
            case 36:
                return R.string.quicksetup_sim_error_message;
            default:
                return R.string.quicksetup_sim_unplugged_message;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(Throwable th2) throws Exception {
        f0<Integer> f0Var;
        int i10 = 1;
        if (!ta.a.f(th2) || !l2()) {
            f0Var = this.f73838z;
        } else {
            f0Var = this.f73838z;
            i10 = 0;
        }
        f0Var.n(i10);
    }

    private int P1(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        switch (a.f73839a[enumDeviceInternetErrorType.ordinal()]) {
            case 31:
                return R.string.quicksetup_sim_pin_lock_title;
            case 32:
                return R.string.cpe_profile_sim_status_puk_lock;
            case 33:
                return R.string.quicksetup_sim_blocked_title;
            case 34:
                return R.string.quicksetup_sim_no_signal_title;
            case 35:
                return R.string.sim_no_service;
            default:
                return R.string.quicksetup_sim_unplugged_title;
        }
    }

    private boolean P2() {
        return Objects.equals(this.f60585c.v().f(), NetworkConnectionResult.CONNECTED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean P3() throws Exception {
        return Boolean.valueOf(this.f60585c.P());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g Q3(Boolean bool) throws Exception {
        return bool.booleanValue() ? l0() : k0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g R3(io.reactivex.a aVar) {
        return this.f73815b1 ? aVar.l(j0()) : aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(b bVar) throws Exception {
        c cVar = (c) this.f73822j.getNetworkContext();
        this.f73815b1 = cVar.N() || cVar.O();
        this.f73838z.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3() throws Exception {
        this.f73838z.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(Throwable th2) throws Exception {
        f0<Integer> f0Var;
        int i10;
        if (ta.a.f(th2)) {
            f0Var = this.f73838z;
            i10 = 0;
        } else {
            f0Var = this.f73838z;
            i10 = 1;
        }
        f0Var.n(Integer.valueOf(i10));
    }

    private void V1(boolean z10, boolean z11, boolean z12) {
        boolean z13 = true;
        boolean z14 = I2() && !z10;
        boolean z15 = i2() && !z11;
        boolean z16 = D2() && !z12;
        d0<Boolean> d0Var = this.L;
        if (!z14 && !z15 && !z16) {
            z13 = false;
        }
        d0Var.n(Boolean.valueOf(z13));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(b bVar) throws Exception {
        this.K.n(null);
    }

    private void W1() {
        this.F.r(this.f73825m.m0(), new a(this));
        this.F.r(this.f73823k.b0(), new l(this));
        this.F.r(this.f73825m.r0(), new w(this));
        this.F.r(this.f73825m.g0(), new h0(this));
        this.F.r(this.f73825m.X0(), new s0(this));
        this.F.r(this.f60585c.v(), new a1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3() throws Exception {
        this.K.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(Throwable th2) throws Exception {
        this.K.n(Boolean.FALSE);
    }

    private boolean Y2() {
        return ld.b.G0(L0().f());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(DeviceGatewayResult deviceGatewayResult) throws Exception {
        this.G.n(Integer.valueOf(deviceGatewayResult.getWaitTime()));
    }

    private void Z0(DeviceStatusBean deviceStatusBean, EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(J0(enumDeviceInternetErrorType));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void Z2(DeviceBindResult deviceBindResult) throws Exception {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z3(Throwable th2) throws Exception {
        this.G.n(-1);
    }

    private void a1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        if (s2()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_replug_and_restart));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unknown_error);
        if (this.f60585c.n3()) {
            deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        } else {
            deviceStatusBean.setStatusCommentList(F0());
        }
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(Throwable th2) throws Exception {
        this.H.n(Boolean.valueOf((th2 instanceof NbuCloudException) && ((NbuCloudException) th2).getStatus() == 401));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(b bVar) throws Exception {
        this.G.q(null);
    }

    private void b1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_power_on));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_replug_and_restart));
        if (J2()) {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_swap_main_deco_comment, (int) R.string.trouble_shooting_main_deco_swap_main_deco, 5));
        }
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_main_deco_offline);
        if (this.f60585c.n3()) {
            deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        } else {
            deviceStatusBean.setStatusCommentList(F0());
        }
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean b3(Long l10) throws Exception {
        return !PlatformUtils.x(getApplication());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ GenericNetwork b4() throws Exception {
        return this.f60585c.u();
    }

    private void c1(DeviceStatusBean deviceStatusBean, boolean z10) {
        int i10;
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_device_power_on));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_move_closer_check_internet_device));
            i10 = R.string.trouble_shooting_can_not_find_device;
        } else {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_power_on));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_move_closer_check_internet));
            i10 = R.string.trouble_shooting_can_not_find_deco;
        }
        deviceStatusBean.setStatusTitle(i10);
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c4(GenericNetwork genericNetwork) throws Exception {
        if (genericNetwork != null) {
            p.t().h1(genericNetwork.j());
        }
    }

    private void d1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_check_telephone_cable));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_device_restart));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_isp_contact));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d3(Long l10) throws Exception {
        return PlatformUtils.t(getApplication());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(e eVar, String str) throws Exception {
        this.J.n(x4(eVar, str));
    }

    private void e1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_mode_reset, (int) R.string.trouble_shooting_connect_type_dsl, 10));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_dsl_mode_incorrect);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e3() throws Exception {
        this.f73822j.G0().J0();
    }

    private void f1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_dsl_mode_training_title);
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_mode_training));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean f3(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    private void g1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        String S1 = S1();
        if (S1 != null) {
            arrayList.add(new DeviceStatusMessage(S1));
        }
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusTitle(R.string.fixed_wan_port_not_connected_title);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private boolean g2() {
        return this.f73820i.isTMPAvailable();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Map g3(Map map) {
        if (this.f73829q.a()) {
            return map;
        }
        return null;
    }

    private void h1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.internet_unstable_connection);
        deviceStatusBean.setStatusComment(-1);
        arrayList.add(new DeviceStatusMessage(R.string.trouble_shooting_deco_unstable_connection, R.string.network_help_guide, true, false, 15));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private boolean h2(k<WorkingModeBean> kVar) {
        if (!i2() || kVar == null || kVar.c() == null || kVar.c().getBackupList() == null) {
            return false;
        }
        for (BackupBean next : kVar.c().getBackupList()) {
            if (kVar.c().getMode() == next.getMode()) {
                if (next.isEnable()) {
                    return "lte".equals(next.getType()) || BackupBean.BackupType.MOBILE_5G.equals(next.getType());
                }
                return false;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k h3(k kVar) {
        String u42 = u4(this.f60585c.v().f());
        this.f73821i1 = u42;
        return u42 != null ? k.m((DeviceListResult) kVar.c()) : kVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x005b, code lost:
        r7.setStatusMessages(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x005e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003a, code lost:
        r8 = B1(r8, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003e, code lost:
        r0.addAll(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0058, code lost:
        r7.setStatusType(1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i1(com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r7, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r8) {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int[] r1 = com.tplink.tpm5.component.network.device.viewmodel.f1.a.f73839a
            int r2 = r8.ordinal()
            r1 = r1[r2]
            r2 = 2131960406(0x7f132256, float:1.955748E38)
            r3 = 7
            r4 = 1
            switch(r1) {
                case 1: goto L_0x0042;
                case 2: goto L_0x0042;
                case 3: goto L_0x0037;
                case 4: goto L_0x0037;
                case 5: goto L_0x0033;
                case 6: goto L_0x0033;
                case 7: goto L_0x002e;
                case 8: goto L_0x002e;
                case 9: goto L_0x002e;
                case 10: goto L_0x002e;
                case 11: goto L_0x0016;
                case 12: goto L_0x0016;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x005b
        L_0x0016:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r8 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r1 = 2131960397(0x7f13224d, float:1.9557462E38)
            r2 = 2131960494(0x7f1322ae, float:1.9557658E38)
            r8.<init>((int) r1, (int) r2, (int) r3)
            r0.add(r8)
            r7.setStatusType(r4)
            r8 = 2131960433(0x7f132271, float:1.9557535E38)
            r7.setStatusTitle(r8)
            goto L_0x005b
        L_0x002e:
            java.util.List r8 = r6.B1(r8, r2)
            goto L_0x003e
        L_0x0033:
            r1 = 2131960402(0x7f132252, float:1.9557472E38)
            goto L_0x003a
        L_0x0037:
            r1 = 2131960401(0x7f132251, float:1.955747E38)
        L_0x003a:
            java.util.List r8 = r6.B1(r8, r1)
        L_0x003e:
            r0.addAll(r8)
            goto L_0x0058
        L_0x0042:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r8 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r1 = 2131960399(0x7f13224f, float:1.9557466E38)
            r5 = 2131960435(0x7f132273, float:1.9557539E38)
            r8.<init>((int) r1, (int) r5, (int) r3)
            r0.add(r8)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r8 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r8.<init>((int) r2)
            r0.add(r8)
        L_0x0058:
            r7.setStatusType(r4)
        L_0x005b:
            r7.setStatusMessages(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.f1.i1(com.tplink.tpm5.component.network.device.bean.DeviceStatusBean, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType):void");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean i3(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    private io.reactivex.a j0() {
        return z.intervalRange(0, 30, 0, 1000, TimeUnit.MILLISECONDS).filter(new y(this)).defaultIfEmpty(1L).take(1).flatMap(new z()).filter(new a0(this)).defaultIfEmpty(1L).take(1).ignoreElements();
    }

    private void j1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.internet_has_loop);
        deviceStatusBean.setStatusComment(-1);
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_internet_loop));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.S.clear();
            this.S.addAll((Collection) kVar.c());
            E4();
        }
    }

    private io.reactivex.a k0() {
        return this.f73820i.P(M0(), true);
    }

    private void k1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplug_main_with_location, (L0().f() == null || L0().f().n() == null) ? "" : L0().f().n().getDeviceNickname(), 0));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unknown_error);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(List list) {
        if (list != null) {
            this.W.clear();
            this.W.addAll(list);
            E4();
        }
    }

    private io.reactivex.a l0() {
        return !g2() ? this.f73820i.p1(this.f60585c.u().v()) : this.f60585c.P2() ? this.f73820i.b1() : this.f73820i.p1(this.f60585c.u().v()).M(new x0(this));
    }

    private void l1(DeviceStatusBean deviceStatusBean) {
        DeviceStatusMessage deviceStatusMessage;
        List<DeviceStatusMessage> w02;
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle((this.f60585c.Q0() || this.f60585c.u7()) ? R.string.trouble_shooting_once_online_router_title : R.string.trouble_shooting_unable_to_connect_title);
        if (s2()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        if (this.f60585c.Q0()) {
            w02 = v0();
        } else if (this.f60585c.u7()) {
            w02 = w0();
        } else {
            if (this.f60585c.u2()) {
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.trouble_shooting_cpe_wan_error_comment, (int) R.string.trouble_shooting_cpe_wan_error, 11);
            } else {
                deviceStatusMessage = new DeviceStatusMessage(this.f60585c.n3() ? R.string.trouble_shooting_dsl_check_telephone_cable : R.string.trouble_shooting_modem_power_on_work_well);
            }
            arrayList.add(deviceStatusMessage);
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplug_main_and_restart));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_problem_persists_contact_isp));
            deviceStatusBean.setStatusType(13);
            deviceStatusBean.setStatusMessages(arrayList);
        }
        arrayList.addAll(w02);
        deviceStatusBean.setStatusType(13);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private boolean l2() {
        GenericDevice genericDevice = this.f73816e;
        return genericDevice != null && genericDevice.isMasterDevice();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(ClientSpeedListResult clientSpeedListResult) {
        if (clientSpeedListResult != null) {
            this.X.clear();
            this.X.addAll(clientSpeedListResult.getClientSpeedList());
            e f10 = this.F.f();
            if (f10 == null) {
                E4();
                return;
            }
            boolean c72 = this.f60585c.c7();
            boolean Q0 = this.f60585c.Q0();
            boolean k22 = this.f60585c.k2();
            boolean l12 = this.f73825m.l1();
            k0 k0Var = this.f73825m;
            f10.l(c72, k22, Q0, this.f60585c.Q2() ? new ArrayList() : this.X, J1(), (l12 ? k0Var.X0() : k0Var.g0()).f(), l12, this.f73825m.g1());
            this.F.q(f10);
        }
    }

    private GenericDevice m0(GenericDevice genericDevice, List<GenericDevice> list) {
        GenericDevice genericDevice2;
        String F2 = ld.b.F(genericDevice);
        if (genericDevice.isMasterDevice() && ld.b.d0(genericDevice)) {
            F2 = this.f60585c.r0();
        }
        String K2 = ld.b.K(genericDevice);
        String str = null;
        if (F2 == null || F2.equals(genericDevice.getDeviceId())) {
            this.D.n(null);
            return null;
        }
        if (!TextUtils.isEmpty(K2)) {
            Iterator<GenericDevice> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                genericDevice2 = it2.next();
                if (K2.equals(genericDevice2.getDeviceId())) {
                    break;
                }
            }
        }
        genericDevice2 = null;
        for (GenericDevice next : list) {
            if (F2.equals(next.getDeviceId())) {
                String deviceNickname = next.getDeviceNickname();
                if (genericDevice2 != null) {
                    str = genericDevice2.getDeviceNickname();
                }
                this.D.n(A0(deviceNickname, str, ld.b.c(genericDevice)));
                return next;
            }
        }
        if (genericDevice.isMasterDevice()) {
            this.D.n(null);
        } else {
            this.D.n(getApplication().getString(R.string.device_signal_source_not_support));
        }
        return null;
    }

    private void m1(DeviceStatusBean deviceStatusBean, EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        DeviceStatusMessage deviceStatusMessage;
        ArrayList arrayList = new ArrayList();
        if (EnumDeviceInternetErrorType.SIM_NO_SERVICE == enumDeviceInternetErrorType) {
            arrayList.add(new DeviceStatusMessage((int) R.string.cpe_check_data_plan));
            arrayList.add(new DeviceStatusMessage((int) R.string.cpe_check_isp_profile, (int) R.string.cpe_view_isp_profile, 16));
            deviceStatusMessage = new DeviceStatusMessage((int) R.string.cpe_problem_still_exists, (int) R.string.common_reboot, 17);
        } else {
            deviceStatusMessage = new DeviceStatusMessage(O1(enumDeviceInternetErrorType));
        }
        arrayList.add(deviceStatusMessage);
        deviceStatusBean.setStatusTitle(P1(enumDeviceInternetErrorType));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(List list) {
        if (list != null) {
            E4();
        }
    }

    private void m4(CpeInternetInfoBean cpeInternetInfoBean) {
        this.f73831s.R0(cpeInternetInfoBean).R(new l0(this)).M(new m0(this)).O(new n0(this)).o(this.f73822j.L().observeOn(io.reactivex.schedulers.b.d()).delaySubscription(10000, TimeUnit.MILLISECONDS)).subscribe();
    }

    private void n1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_replug_and_restart));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unknown_error);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.string.trouble_shooting_something_wrong_with_this_deco));
        arrayList2.add(Integer.valueOf(R.string.trouble_shooting_do_the_following));
        deviceStatusBean.setStatusCommentList(arrayList2);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(List list) {
        if (list != null) {
            E4();
        }
    }

    private List<DeviceStatusMessage> o0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_check_telephone_cable));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_reboot_main_deco));
        return arrayList;
    }

    private void o1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle((this.f60585c.Q0() || this.f60585c.u7()) ? R.string.trouble_shooting_unplugged_router_title : R.string.trouble_shooting_main_deco_disconnected);
        arrayList.addAll(this.f60585c.n3() ? o0() : y0());
        if (this.f60585c.T7()) {
            arrayList.addAll(B0());
        }
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(NetworkConnectionResult networkConnectionResult) {
        this.f73821i1 = u4(networkConnectionResult);
    }

    private List<DeviceStatusMessage> p0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip4));
        return arrayList;
    }

    private void p1(DeviceStatusBean deviceStatusBean, boolean z10) {
        int i10;
        if (z10) {
            deviceStatusBean.setStatusTitle(R.string.trouble_shooting_device_health_check);
            i10 = R.string.trouble_shooting_device_working_well;
        } else {
            deviceStatusBean.setStatusTitle(R.string.device_heal_check);
            i10 = R.string.device_in_great_shape_notice;
        }
        deviceStatusBean.setStatusComment(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(k kVar) {
        V1(H2(kVar), h2(this.f73833u.u().f()), C2(this.f73835w.Z().f()));
    }

    private List<DeviceStatusMessage> q0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage(this.f60585c.n3() ? R.string.trouble_shooting_dsl_check_telephone_cable : R.string.trouble_shooting_connect_to_computer_check_internet_well));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_call_isp_check_connect_type, (int) R.string.trouble_shooting_dynamic_connect_type, 3));
        return arrayList;
    }

    private void q1(DeviceStatusBean deviceStatusBean) {
        List<DeviceStatusMessage> q02;
        ArrayList arrayList = new ArrayList();
        if (s2()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        if (this.f60585c.Q0()) {
            deviceStatusBean.setStatusTitle(R.string.trouble_shooting_with_ip_dynamic_ip_ap_title);
            q02 = p0();
        } else if (this.f60585c.u7()) {
            deviceStatusBean.setStatusTitle(R.string.trouble_shooting_with_ip_dynamic_ip_router_title);
            q02 = r0();
        } else {
            q02 = q0();
        }
        arrayList.addAll(q02);
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private boolean q2() {
        return this.f60585c.U2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(k kVar) {
        V1(H2(this.f73834v.r().f()), h2(kVar), C2(this.f73835w.Z().f()));
    }

    private List<DeviceStatusMessage> r0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip3, (int) R.string.trouble_shooting_internet_connect_type_dynamic, 3));
        return arrayList;
    }

    private void r1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        if (s2()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_static_connect_type, 2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(HybridMeshInfoBean hybridMeshInfoBean) {
        V1(H2(this.f73834v.r().f()), h2(this.f73833u.u().f()), C2(hybridMeshInfoBean));
    }

    private List<DeviceStatusMessage> s0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_without_ip_dynamic_ip_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip4));
        return arrayList;
    }

    private void s1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        if (s2()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private boolean s2() {
        return this.f60585c.j() != null && !this.f60585c.Q0() && this.f60585c.e3() && DnsMode.SECURE.equals(ld.b.i(this.f60585c.j()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.P = true;
            this.S.clear();
            this.S.addAll((Collection) kVar.c());
            if (!this.M && this.P) {
                C4(this.f73816e, this.Q);
            }
        }
    }

    private List<DeviceStatusMessage> t0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_without_ip_dynamic_ip_router_tip3, (int) R.string.trouble_shooting_internet_connect_type_dynamic, 3));
        return arrayList;
    }

    private void t1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_conenct_type_ipoa, 8));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(Map map) {
        GenericDevice genericDevice;
        if (map == null || (genericDevice = this.f73816e) == null || !ld.b.C0(genericDevice)) {
            this.C.n(null);
        } else {
            this.C.n((DeviceSpeedBean) map.get(this.f73816e.getDeviceId()));
        }
    }

    private String u0(String str, String str2, List<EnumConnectionType> list) {
        if (!xd.b.i(str2)) {
            return getApplication().getString(R.string.wireless_band_multi, new Object[]{str + getApplication().getString(R.string.common_str_with_parenthesis, new Object[]{getApplication().getString(R.string.common_ethernet)}), C0(str2, list)});
        }
        StringBuilder sb2 = new StringBuilder(C0(str, list));
        sb2.insert(sb2.lastIndexOf("(") + 1, getApplication().getString(R.string.common_ethernet) + com.tplink.tpm5.component.more.wan.b.K);
        return sb2.toString();
    }

    private void u1(DeviceStatusBean deviceStatusBean) {
        List<DeviceStatusMessage> t02;
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(this.f60585c.Q0() ? R.string.trouble_shooting_without_ip_dynamic_ip_ap_title : this.f60585c.u7() ? R.string.trouble_shooting_without_ip_dynamic_ip_router_title : R.string.trouble_shooting_unable_to_connect_title);
        if (this.f60585c.Q0()) {
            t02 = s0();
        } else if (this.f60585c.u7()) {
            t02 = t0();
        } else {
            arrayList.add(new DeviceStatusMessage(this.f60585c.n3() ? R.string.trouble_shooting_dsl_check_telephone_cable : R.string.trouble_shooting_connect_to_computer_check_internet_well));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_dynamic_connect_type, 3));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
            deviceStatusBean.setStatusType(1);
            deviceStatusBean.setStatusMessages(arrayList);
        }
        arrayList.addAll(t02);
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(b bVar) throws Exception {
        this.f73837y.q(null);
    }

    private String u4(NetworkConnectionResult networkConnectionResult) {
        if (networkConnectionResult == NetworkConnectionResult.INTERNET_UNAVAILABLE) {
            return com.tplink.tpm5.component.network.scaffold.viewmodel.s1.f75099x1;
        }
        if (networkConnectionResult == NetworkConnectionResult.UNREACHABLE) {
            return com.tplink.tpm5.component.network.scaffold.viewmodel.s1.f75101y1;
        }
        boolean K2 = this.f60585c.K();
        boolean R3 = this.f60585c.R3();
        if (K2 && R3) {
            return com.tplink.tpm5.component.network.scaffold.viewmodel.s1.f75094b2;
        }
        if (K2) {
            return com.tplink.tpm5.component.network.scaffold.viewmodel.s1.V1;
        }
        return null;
    }

    private List<DeviceStatusMessage> v0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip3));
        return arrayList;
    }

    private void v1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_connect_type_pppoa, 9));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(DeviceRebootResult deviceRebootResult) throws Exception {
        this.f73837y.n(Integer.valueOf(deviceRebootResult.getRebootTime()));
    }

    private e v4() {
        boolean c72 = this.f60585c.c7();
        boolean Q0 = this.f60585c.Q0();
        boolean k22 = this.f60585c.k2();
        boolean l12 = this.f73825m.l1();
        k0 k0Var = this.f73825m;
        List f10 = (l12 ? k0Var.X0() : k0Var.g0()).f();
        if (e2()) {
            y4();
        }
        return new e(c72, k22, Q0, this.S, this.f60585c.Q2() ? new ArrayList() : this.X, this.W, J1(), f10, this.f73822j.H(), l12, this.f73825m.g1());
    }

    private List<DeviceStatusMessage> w0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip3));
        return arrayList;
    }

    private void w1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_pppoe_connect_type, 4));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private boolean w2() {
        return (this.f73836x.h().f() == null || this.f73836x.h().f().c() == null || !((EasyMeshInfoBean) this.f73836x.h().f().c()).isEnable()) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3(Throwable th2) throws Exception {
        this.f73837y.n(1);
    }

    private List<NetworkDeviceBean> w4(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> q10 = this.f73830r.q();
        for (NetworkDeviceBean next : list) {
            NetworkDeviceBean networkDeviceBean = new NetworkDeviceBean();
            networkDeviceBean.setClientType(next.getClientType());
            networkDeviceBean.setCustomClientType(next.getCustomClientType());
            networkDeviceBean.setOnline(next.isOnline());
            networkDeviceBean.setDownSpeed(next.getDownSpeed());
            networkDeviceBean.setUpSpeed(next.getUpSpeed());
            networkDeviceBean.setEnablePriority(next.isEnablePriority());
            networkDeviceBean.setName(next.getName());
            networkDeviceBean.setSignalLevel(next.getSignalLevel());
            networkDeviceBean.setMac(next.getMac());
            networkDeviceBean.setIp(next.getIp());
            networkDeviceBean.setIpv6(next.getIpv6());
            networkDeviceBean.setClientBean(next.getClientBean());
            if (next.getClientBean() != null) {
                networkDeviceBean.getClientBean().setSpaceId(next.getSpaceId());
            }
            networkDeviceBean.setSpaceId(next.getSpaceId());
            networkDeviceBean.setInHnat(next.getInHnat());
            networkDeviceBean.setBlocked(next.isBlocked());
            networkDeviceBean.setIotDevice(next.isIotDevice());
            networkDeviceBean.setIotClient(next.getIotClient());
            networkDeviceBean.setCameraSecurityBlocked(q10.contains(next.getMac()));
            networkDeviceBean.setSpeedLimitEnabled(next.isSpeedLimitEnabled());
            networkDeviceBean.setLinkedAgentDevice(next.isLinkedAgentDevice());
            if (z2(next)) {
                arrayList.add(0, networkDeviceBean);
            } else if (next.isIotDevice()) {
                arrayList2.add(networkDeviceBean);
            } else {
                arrayList.add(networkDeviceBean);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private String x0(String str, List<EnumConnectionType> list) {
        StringBuilder sb2 = new StringBuilder(C0(str, list));
        sb2.insert(sb2.lastIndexOf("(") + 1, getApplication().getString(R.string.common_plc) + com.tplink.tpm5.component.more.wan.b.K);
        return sb2.toString();
    }

    private void x1(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_can_not_find_deco);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage((int) R.string.wifi_schedule_device_detail_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.wifi_schedule_device_detail_tip2));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(boolean z10, b bVar) throws Exception {
        if (this.f73825m.a1()) {
            this.E.n(1);
        } else {
            this.E.n(Integer.valueOf(z10 ? -1 : -2));
        }
    }

    private lj.h x4(e eVar, String str) {
        List<NetworkDeviceBean> D0 = D0(eVar == null ? null : eVar.b(), str);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!D0.isEmpty()) {
            for (NetworkDeviceBean next : D0) {
                if (TextUtils.isEmpty(next.getLinkedDeviceId())) {
                    arrayList2.add(next);
                } else {
                    arrayList.add(next);
                }
            }
        }
        return new lj.h(w4(arrayList), w4(arrayList2));
    }

    private List<DeviceStatusMessage> y0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip3));
        DeviceComboBean e10 = ld.b.e(this.f73816e);
        if (!(e10 == null || e10.getIndex() == -1)) {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip4));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3() throws Exception {
        this.M = true;
        this.E.n(1);
        C4(this.f73816e, this.Q);
    }

    private void y4() {
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : this.S) {
            if (next.isOnline()) {
                LinkedDeviceBean linkedDeviceInfo = next.getLinkedDeviceInfo();
                GenericDevice genericDevice = this.f73816e;
                boolean z10 = true;
                boolean z11 = (genericDevice == null || linkedDeviceInfo == null || !Objects.equals(genericDevice.getDeviceId(), linkedDeviceInfo.getDeviceId())) ? false : true;
                if (this.f73816e == null || ((linkedDeviceInfo != null && !TextUtils.isEmpty(linkedDeviceInfo.getDeviceId())) || !Objects.equals(C1(), this.f73816e.getDeviceId()))) {
                    z10 = false;
                }
                if (z11 || z10) {
                    arrayList.add(next);
                }
            }
        }
        this.S = arrayList;
    }

    private List<DeviceStatusMessage> z0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_main_deco_connect_modem));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_make_sure_connect_securely));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_try_another_cable));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_reboot_main_deco));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_make_sure_ethernet_port_well));
        return arrayList;
    }

    private boolean z2(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean == null || networkDeviceBean.isIotDevice()) {
            return false;
        }
        return ExtensionsKt.C(getApplication(), networkDeviceBean.getMac(), networkDeviceBean.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z3(Long l10) throws Exception {
        GenericDevice genericDevice = this.f73816e;
        return genericDevice != null && ld.b.C0(genericDevice);
    }

    public LiveData<CpeInternetBriefInfoBean> A1() {
        return r0.b(this.f73832t.E(), new f());
    }

    public boolean A2() {
        return this.f60585c.v4();
    }

    public void A4(String str) {
        GenericNetwork f10 = L0().f();
        if (f10 != null && str != null) {
            this.f73816e = f10.g(str);
        }
    }

    public boolean B2() {
        return this.f60585c.y4() && this.f60585c.I4();
    }

    public void B4(GenericNetwork genericNetwork, String str) {
        if (genericNetwork != null) {
            z4(genericNetwork.g(str));
            this.Q = genericNetwork.j();
            C4(this.f73816e, genericNetwork.j());
        }
    }

    public String C1() {
        return this.f60585c.B();
    }

    public LiveData<Boolean> D1() {
        return this.K;
    }

    public boolean D2() {
        return this.f60585c.M4();
    }

    public void D4(e eVar, String str) {
        io.reactivex.a.V(new c(this, eVar, str)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public LiveData<Boolean> E0() {
        return this.L;
    }

    public LiveData<lj.h> E1() {
        return this.J;
    }

    public boolean E2() {
        return this.f60585c.W4();
    }

    public LiveData<e> F1() {
        return this.F;
    }

    public boolean F2() {
        return this.f60585c.X4();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0065, code lost:
        if (r3.f73817f.isEmpty() != false) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0086, code lost:
        if (r3.f73817f.isEmpty() != false) goto L_0x006a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F4() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.GenericDevice r0 = r3.f73816e
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.util.List<com.tplink.apps.data.iot.client.model.base.IotClientBean> r0 = r3.f73817f
            r0.clear()
            com.tplink.tpm5.component.smart.client.repository.r r0 = r3.f73823k
            java.util.List r0 = r0.E0()
            if (r0 == 0) goto L_0x001d
            java.util.List<com.tplink.apps.data.iot.client.model.base.IotClientBean> r0 = r3.f73817f
            com.tplink.tpm5.component.smart.client.repository.r r1 = r3.f73823k
            java.util.List r1 = r1.E0()
            r0.addAll(r1)
        L_0x001d:
            com.tplink.libtpnetwork.mesh.repository.c0 r0 = r3.f73822j
            com.tplink.apps.network.tmp.v r0 = r0.getNetworkContext()
            com.tplink.libtpnetwork.mesh.context.c r0 = (com.tplink.libtpnetwork.mesh.context.c) r0
            com.tplink.libtpnetwork.mesh.global.MeshNetworkManager r1 = r3.f73819h
            boolean r1 = r1.isCloudAvailable()
            r2 = 1
            if (r1 == 0) goto L_0x0040
            int r0 = r0.v0()
            if (r0 != r2) goto L_0x0040
            androidx.lifecycle.f0<java.lang.Integer> r0 = r3.A
            r1 = 0
        L_0x0037:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x003b:
            r0.q(r1)
            goto L_0x00c1
        L_0x0040:
            boolean r0 = r3.l2()
            if (r0 == 0) goto L_0x0050
            boolean r0 = r3.J2()
            if (r0 == 0) goto L_0x0050
            androidx.lifecycle.f0<java.lang.Integer> r0 = r3.A
            r1 = 5
            goto L_0x0037
        L_0x0050:
            com.tplink.apps.network.manager.model.GenericDevice r0 = r3.f73816e
            boolean r0 = ld.b.I0(r0)
            r1 = 2
            if (r0 == 0) goto L_0x0071
            boolean r0 = r3.l2()
            if (r0 == 0) goto L_0x0071
            java.util.List<com.tplink.apps.data.iot.client.model.base.IotClientBean> r0 = r3.f73817f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x006a
        L_0x0067:
            androidx.lifecycle.f0<java.lang.Integer> r0 = r3.A
            goto L_0x0037
        L_0x006a:
            androidx.lifecycle.f0<java.lang.Integer> r0 = r3.A
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L_0x003b
        L_0x0071:
            com.tplink.apps.network.manager.model.GenericDevice r0 = r3.f73816e
            boolean r0 = ld.b.I0(r0)
            r2 = 4
            if (r0 == 0) goto L_0x0089
            boolean r0 = r3.l2()
            if (r0 != 0) goto L_0x0089
            java.util.List<com.tplink.apps.data.iot.client.model.base.IotClientBean> r0 = r3.f73817f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0067
            goto L_0x006a
        L_0x0089:
            com.tplink.apps.network.manager.model.GenericDevice r0 = r3.f73816e
            boolean r0 = ld.b.I0(r0)
            if (r0 != 0) goto L_0x0098
            boolean r0 = r3.l2()
            if (r0 == 0) goto L_0x0098
            goto L_0x0067
        L_0x0098:
            com.tplink.apps.network.manager.model.GenericDevice r0 = r3.f73816e
            boolean r0 = ld.b.I0(r0)
            if (r0 != 0) goto L_0x00c1
            boolean r0 = r3.l2()
            if (r0 != 0) goto L_0x00c1
            com.tplink.apps.network.manager.model.GenericDevice r0 = r3.f73816e
            boolean r0 = r0.isAgentDevice()
            if (r0 == 0) goto L_0x006a
            com.tplink.apps.network.manager.model.GenericDevice r0 = r3.f73816e
            boolean r0 = ld.b.Z(r0)
            if (r0 == 0) goto L_0x00bb
            androidx.lifecycle.f0<java.lang.Integer> r0 = r3.A
            r1 = 6
            goto L_0x0037
        L_0x00bb:
            androidx.lifecycle.f0<java.lang.Integer> r0 = r3.A
            r1 = 8
            goto L_0x0037
        L_0x00c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.f1.F4():void");
    }

    public String G0() {
        return this.f73821i1;
    }

    public DeviceStatusBean G1() {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.device_status_could_not_find_main_deco);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage((int) R.string.dashboard_unable_connect_deco_tip1));
        arrayList.add(new DeviceStatusMessage(getApplication().getString(R.string.dashboard_unable_connect_deco_tip2) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getApplication().getString(R.string.common_reconnect)));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    public boolean G2() {
        return this.f60585c.N() || this.f60585c.O();
    }

    public void G4() {
        p.t().D3(this.f60585c.z(), new InternetBackupAnalysisBean(i2(), D2(), I2()));
    }

    public void H0() {
        this.f73833u.t().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public DeviceStatusBean H1() {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.device_status_client_internet_unavailable);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage(R.string.dashboard_network_offline_helpful_hints_one, true));
        arrayList.add(new DeviceStatusMessage(R.string.dashboard_network_offline_helpful_hints_two, true));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    public LiveData<CpeInternetBriefInfoBean> I0() {
        return r0.b(this.f73831s.E(), new c1());
    }

    public DeviceStatusBean I1() {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.device_status_could_not_connect_deco);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage((int) R.string.dashboard_unable_connect_deco_tip1));
        arrayList.add(new DeviceStatusMessage(getApplication().getString(R.string.dashboard_unable_connect_deco_tip2) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getApplication().getString(R.string.common_reconnect)));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    public boolean I2() {
        return this.f60585c.d5();
    }

    public boolean J2() {
        return this.f60585c.R5();
    }

    public GenericDevice K0() {
        return this.f73816e;
    }

    public boolean K2() {
        return "lte".equals(this.f73833u.n());
    }

    public LiveData<GenericNetwork> L0() {
        return this.f60585c.w();
    }

    public n<Integer, Integer> L1() {
        return ((com.tplink.tpm5.component.more.wireless.repository.e) t.a(this.f60585c, com.tplink.tpm5.component.more.wireless.repository.e.class)).m();
    }

    public boolean L2() {
        c cVar = this.f60585c;
        return cVar != null && cVar.h6();
    }

    public void M1(String str) {
        if (W2()) {
            this.f73822j.Y(new DeviceIdParams(str)).subscribe();
        }
    }

    public boolean M2() {
        return this.f73833u.z();
    }

    public LiveData<Map<String, String>> N0() {
        return r0.b(this.f73829q.C(), new b1(this));
    }

    public LiveData<String> N1() {
        return this.D;
    }

    public boolean N2() {
        return this.f60585c.e5();
    }

    public int O0() {
        return this.f60585c.v0();
    }

    public boolean O2() {
        return this.f60585c.q6();
    }

    public LiveData<lj.a> P0() {
        return this.B;
    }

    public LiveData<Integer> Q0() {
        return this.E;
    }

    public List<SpaceBean> Q1() {
        return this.f73824l.s();
    }

    public boolean Q2() {
        return this.f60585c.P();
    }

    public String R0() {
        GenericDevice genericDevice = this.f73816e;
        if (genericDevice != null) {
            return genericDevice.getDeviceId();
        }
        return null;
    }

    public DeviceStatusBean R1() {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unable_to_connect_title);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage((int) R.string.quicksetup_hathway_ip_failed_hint));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean R2() {
        /*
            r3 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            java.util.List r0 = r0.i()
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x002a
            java.lang.Object r1 = r0.next()
            com.tplink.apps.network.manager.model.GenericDevice r1 = (com.tplink.apps.network.manager.model.GenericDevice) r1
            boolean r2 = ld.b.s0(r1)
            if (r2 == 0) goto L_0x0028
            boolean r2 = ld.b.q0(r1)
            if (r2 == 0) goto L_0x0028
            boolean r1 = ld.b.A0(r1)
            if (r1 != 0) goto L_0x000a
        L_0x0028:
            r0 = 0
            return r0
        L_0x002a:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.f1.R2():boolean");
    }

    public LiveData<k<DeviceListResult>> S0() {
        return r0.b(this.f73822j.M(), new h(this));
    }

    public String S1() {
        if (this.f60585c.j() == null) {
            return null;
        }
        int q10 = ld.b.q(this.f60585c.j());
        int G2 = ld.b.G(this.f60585c.j());
        return getApplication().getString(R.string.fixed_wan_port_not_connected_tip, new Object[]{K1(q10, G2)});
    }

    public boolean S2() {
        return r2() && ld.b.q0(this.f73816e);
    }

    public LiveData<Integer> T0() {
        return this.f73837y;
    }

    public LiveData<k<WorkingModeBean>> T1() {
        return this.f73833u.u();
    }

    public boolean T2() {
        return this.f60585c.m7();
    }

    public LiveData<Integer> U0() {
        return this.f73838z;
    }

    public List<IotClientBean> U1() {
        return this.f73817f;
    }

    public boolean U2() {
        return this.f60585c.k2();
    }

    public LiveData<Integer> V0() {
        return this.A;
    }

    public boolean V2(GenericDevice genericDevice) {
        lj.b bVar = new lj.b(genericDevice);
        bVar.C(this.f60585c.Z2(4) ? ld.b.p0(genericDevice) : OnboardingDeviceModel.fromModelOrDefault(genericDevice.getDeviceModel()).isDefaultSupportGateway());
        return this.f60585c.X2() && G2() && !bVar.l() && bVar.m() && bVar.q();
    }

    public LiveData<DeviceSpeedBean> W0() {
        return this.C;
    }

    public boolean W2() {
        return this.f73816e != null && !l2() && !this.f73816e.isAgentDevice() && ld.b.h(this.f73816e) != null && this.f60585c.s0() > 2;
    }

    public DeviceStatusBean X0(EnumDeviceInternetErrorType enumDeviceInternetErrorType, boolean z10) {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unable_to_connect_title);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        switch (a.f73839a[enumDeviceInternetErrorType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                i1(deviceStatusBean, enumDeviceInternetErrorType);
                break;
            case 13:
                p1(deviceStatusBean, z10);
                break;
            case 14:
                r1(deviceStatusBean);
                break;
            case 15:
                q1(deviceStatusBean);
                break;
            case 16:
            case 17:
                s1(deviceStatusBean);
                break;
            case 18:
                b1(deviceStatusBean);
                break;
            case 19:
                l1(deviceStatusBean);
                break;
            case 20:
                o1(deviceStatusBean);
                break;
            case 21:
                u1(deviceStatusBean);
                break;
            case 22:
            case 23:
                w1(deviceStatusBean);
                break;
            case 24:
            case 25:
                v1(deviceStatusBean);
                break;
            case 26:
                t1(deviceStatusBean);
                break;
            case 27:
                f1(deviceStatusBean);
                break;
            case 28:
                d1(deviceStatusBean);
                break;
            case 29:
                e1(deviceStatusBean);
                break;
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
                m1(deviceStatusBean, enumDeviceInternetErrorType);
                break;
            case 37:
            case 38:
            case 39:
            case 40:
                Z0(deviceStatusBean, enumDeviceInternetErrorType);
                break;
            case 41:
            case 42:
                n1(deviceStatusBean);
                break;
            case 43:
                k1(deviceStatusBean);
                break;
            case 44:
            case 45:
                h1(deviceStatusBean);
                break;
            case 46:
            case 47:
                c1(deviceStatusBean, z10);
                break;
            case 48:
                g1(deviceStatusBean);
                break;
            case 49:
                j1(deviceStatusBean);
                break;
            default:
                a1(deviceStatusBean);
                break;
        }
        if (Y2() && enumDeviceInternetErrorType != EnumDeviceInternetErrorType.INTERNET_WELL) {
            x1(deviceStatusBean);
        }
        return deviceStatusBean;
    }

    public boolean X1() {
        return this.f60585c.q1() || this.f60585c.p1();
    }

    public boolean X2() {
        return this.f60585c.e9() && "band24_off".equals(this.f60585c.J0());
    }

    public DeviceStatusBean Y0(EnumDeviceInternetErrorType enumDeviceInternetErrorType, boolean z10, boolean z11) {
        if (z10 || !L2()) {
            return X0(enumDeviceInternetErrorType, z11);
        }
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unable_to_connect_title);
        deviceStatusBean.setStatusComment(R.string.network_mesh_bridge_mode_tip);
        return deviceStatusBean;
    }

    public boolean Y1() {
        return this.f73833u.v();
    }

    public boolean Z1() {
        return this.f60585c.D1(2);
    }

    public boolean a2() {
        return this.f60585c.I1();
    }

    public boolean b2() {
        return this.f60585c.N1();
    }

    public boolean c2() {
        return (this.f60585c.S1() && this.f60585c.j6() && this.f60585c.u2()) || this.f60585c.b5();
    }

    public boolean d2() {
        return c2() || B2();
    }

    public boolean e2() {
        return this.f60585c.V1() || this.f73825m.b1() || this.f73823k.M0();
    }

    public void e4(String str) {
        this.f73822j.F0(Collections.singletonList(str), l2()).doOnSubscribe(new b0(this)).subscribe(new c0(this), new d0(this));
    }

    public boolean f2() {
        return this.f60585c.q2();
    }

    public void f4(boolean z10) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(this.f73822j.L());
        if (this.f60585c.l2()) {
            arrayList.add(this.f73825m.l0());
        }
        if (this.f60585c.m5()) {
            arrayList.add(this.f73823k.a0());
        }
        if (this.f60585c.d9()) {
            arrayList.add(this.f73825m.i0());
        }
        if (this.f73829q.a()) {
            arrayList.add(this.f73829q.c2(this.f60585c.u().h()));
        }
        z.mergeDelayError(arrayList, 1).doOnSubscribe(new v0(this, z10)).doFinally(new w0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void g4() {
        s4();
        this.Y = z.timer(2, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).filter(new e0(this)).flatMap(new f0(this)).retryWhen(new g0(this)).repeatWhen(new i0()).subscribe();
        if (this.I == null) {
            this.I = new j0(this);
            this.C.r(this.f73820i.e0(), this.I);
        }
    }

    public void h0(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, new DeviceBindBean(str, str2));
        HashMap hashMap2 = new HashMap();
        for (GenericDevice next : this.f60585c.i()) {
            if (next.getDeviceMac() != null) {
                String deviceId = next.getDeviceId();
                hashMap2.put(deviceId, new DeviceBindBean(deviceId, next.getDeviceMac()));
            }
        }
        this.f73829q.k0(hashMap, hashMap2).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new y0(), new z0(this));
    }

    public void h4() {
        if (c2()) {
            this.f73831s.F().subscribe();
        }
        if (B2()) {
            this.f73832t.F().subscribe();
        }
        this.f73822j.L().observeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public boolean i0(GenericDevice genericDevice) {
        List<GenericDevice> list;
        if (this.f60585c.x3() && !ld.b.f0(genericDevice) && w2() && (list = this.Q) != null) {
            for (GenericDevice next : list) {
                if (!next.isMasterDevice() && ld.b.j(next) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean i2() {
        return this.f73833u.y();
    }

    public void i4(long j10) {
        r4();
        if (this.f60585c.k2()) {
            this.Z = z.timer(j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new d1(this)).retryWhen(new e1(j10)).repeatWhen(new b(j10)).subscribe();
        }
    }

    public boolean j2() {
        return this.f60585c.t2();
    }

    public void j4(String str) {
        io.reactivex.a aVar;
        ol.g gVar;
        ol.a aVar2;
        String appServerUrl = this.f73816e.getAppServerUrl();
        if (this.f73822j.c0(str) || !this.f73819h.isCloudAvailable() || l2() || !P2()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            aVar = this.f73820i.a1(arrayList, false, l2()).R(new t(this)).M(new u(this, appServerUrl, str));
            aVar2 = new v(this);
            gVar = new x(this);
        } else {
            aVar = this.f73820i.q1(appServerUrl, str, false).N0(io.reactivex.schedulers.b.d());
            aVar2 = new r(this);
            gVar = new s(this);
        }
        aVar.L0(aVar2, gVar);
    }

    public boolean k2() {
        return this.f60585c.j6();
    }

    public void k4() {
        z.fromCallable(new o0(this)).flatMapCompletable(new p0(this)).x(new q0(this)).N0(io.reactivex.schedulers.b.d()).R(new r0(this)).L0(new t0(this), new u0(this));
    }

    public void l4() {
        this.f73825m.k2();
    }

    public boolean m2() {
        return this.f60585c.S1();
    }

    @Nullable
    public CharSequence n0(Context context, String str) {
        return com.tplink.tpm5.util.spannable.d.H().z(context, str, R.drawable.svg_warning_circle, false, 16, 16, (d.s) null);
    }

    public boolean n2(GenericDevice genericDevice) {
        return V2(genericDevice) && !L2();
    }

    public void n4(boolean z10) {
        CpeInternetInfoBean cpeInternetInfoBean = new CpeInternetInfoBean();
        cpeInternetInfoBean.setMobileData(Boolean.valueOf(z10));
        m4(cpeInternetInfoBean);
    }

    public boolean o2() {
        return this.f60585c.R2();
    }

    public void o4() {
        this.f73822j.O0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        s4();
        r4();
        super.onCleared();
    }

    public boolean p2(GenericDevice genericDevice) {
        if (this.f60585c.V2()) {
            return genericDevice.isAgentDevice() ? ld.b.q0(genericDevice) && ld.b.Y(genericDevice) : ld.b.q0(genericDevice);
        }
        return false;
    }

    public boolean p4() {
        if (!this.f60585c.C1()) {
            return false;
        }
        com.tplink.tpm5.component.more.wireless.repository.e eVar = (com.tplink.tpm5.component.more.wireless.repository.e) t.a(this.f60585c, com.tplink.tpm5.component.more.wireless.repository.e.class);
        n<Integer, Integer> n10 = eVar.n();
        return eVar.B((Integer) n10.f9452a, (Integer) n10.f9453b);
    }

    public void q4() {
        if (!this.S.isEmpty()) {
            i4(2);
        }
        if (a2()) {
            this.f73825m.k0().subscribe();
        }
        if (b2()) {
            this.f73830r.s().subscribe();
        }
        g4();
    }

    public boolean r2() {
        return this.f60585c.W2();
    }

    public void r4() {
        b bVar = this.Z;
        if (bVar != null && !bVar.isDisposed()) {
            this.Z.dispose();
            this.Z = null;
        }
    }

    public void s4() {
        b bVar = this.Y;
        if (bVar != null && !bVar.isDisposed()) {
            this.Y.dispose();
            this.Y = null;
        }
    }

    public void setGateway(String str) {
        this.f73822j.M0(str).doOnSubscribe(new o(this)).subscribe(new p(this), new q(this));
    }

    public boolean t2() {
        return this.f60585c.n3();
    }

    public void t4() {
        z.fromCallable(new d(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new e());
    }

    public boolean u2() {
        return this.f60585c.o3();
    }

    public boolean v2() {
        return this.f60585c.t3();
    }

    public boolean x2() {
        return this.f73822j.e0();
    }

    public LiveData<Boolean> y1() {
        return this.H;
    }

    public boolean y2() {
        return this.f60585c.e4() || this.f60585c.d4();
    }

    public LiveData<Integer> z1() {
        return this.G;
    }

    public void z4(GenericDevice genericDevice) {
        this.f73816e = genericDevice;
    }
}
