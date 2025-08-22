package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.cloud.basic.repo.app.TcProtocolIntegratedRepository;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.cloud.basic.repository.TCDeviceRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuProviderRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceRebootResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import com.tplink.nbu.exception.NbuCloudException;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsMode;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.d;
import com.tplink.tpm5.component.more.hybridmesh.repository.bo.HybridMeshInfoBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.repository.k;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.WorkingModeBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusBean;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.smart.client.repository.r;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

public class x2 extends h {
    private static final int I = 60;
    private static final int J = 2;
    private static final int K = 180;
    private final d0<Boolean> A;
    protected GenericDevice B;
    private boolean C;
    private b D;
    private b E;
    private b F;
    private boolean G;
    private String H;

    /* renamed from: e  reason: collision with root package name */
    private final TcProtocolIntegratedRepository f73988e;

    /* renamed from: f  reason: collision with root package name */
    private final TCDeviceRepository f73989f;

    /* renamed from: g  reason: collision with root package name */
    private final NbuProviderRepository f73990g;

    /* renamed from: h  reason: collision with root package name */
    private final c0 f73991h;

    /* renamed from: i  reason: collision with root package name */
    private final s1 f73992i;

    /* renamed from: j  reason: collision with root package name */
    private final k0 f73993j;

    /* renamed from: k  reason: collision with root package name */
    private final r f73994k;

    /* renamed from: l  reason: collision with root package name */
    private final q f73995l;

    /* renamed from: m  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.hybridmesh.repository.b f73996m;

    /* renamed from: n  reason: collision with root package name */
    private final MeshWirelessRepository f73997n;

    /* renamed from: o  reason: collision with root package name */
    private final j f73998o;

    /* renamed from: p  reason: collision with root package name */
    private final k f73999p;

    /* renamed from: q  reason: collision with root package name */
    private final g f74000q;

    /* renamed from: r  reason: collision with root package name */
    private final d f74001r;

    /* renamed from: s  reason: collision with root package name */
    private final f0<Boolean> f74002s = new f0<>();

    /* renamed from: t  reason: collision with root package name */
    private final f0<Integer> f74003t = new f0<>();

    /* renamed from: u  reason: collision with root package name */
    private final f0<Boolean> f74004u = new f0<>();

    /* renamed from: v  reason: collision with root package name */
    private final f0<Boolean> f74005v = new f0<>();

    /* renamed from: w  reason: collision with root package name */
    private final f0<Integer> f74006w = new f0<>();

    /* renamed from: x  reason: collision with root package name */
    private final d0<GenericNetwork> f74007x;

    /* renamed from: y  reason: collision with root package name */
    private final f0<Boolean> f74008y;

    /* renamed from: z  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f74009z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74010a;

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
                f74010a = r0
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_AUTH_FAILED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_AUTH_FAILED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_SERVER_OFFLINE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_OFFLINE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_NO_RESPOND_ERROR_STATIC_IP     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_STATIC_IP     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_L2TP     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPTP     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_SERVER_ERROR_VPN_NAME     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_ERROR_VPN_NAME     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WELL     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_STATIC     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_DYNAMIC     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPPOE     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPPOA     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_DISCONNECTED_MASTER     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_ONCE_ONLINE     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_DYNAMIC     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOE_NO_RES     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOE     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOA_NO_RES     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOA     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_IPOA     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINING     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINED_ERROR     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINED_MISMATCH     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PIN_LOCK     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PUK_LOCK     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_BLOCKED     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SIGNAL     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SERVICE     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_ERROR     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01bc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_WAN_ERROR     // Catch:{ NoSuchFieldError -> 0x01bc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bc }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01bc }
            L_0x01bc:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01c8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_DATA_DISABLE     // Catch:{ NoSuchFieldError -> 0x01c8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c8 }
                r2 = 38
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01c8 }
            L_0x01c8:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01d4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_DATA_LIMITED     // Catch:{ NoSuchFieldError -> 0x01d4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d4 }
                r2 = 39
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01d4 }
            L_0x01d4:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01e0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_ROAMING_DISABLE     // Catch:{ NoSuchFieldError -> 0x01e0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e0 }
                r2 = 40
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01e0 }
            L_0x01e0:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01ec }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_MISSING     // Catch:{ NoSuchFieldError -> 0x01ec }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ec }
                r2 = 41
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01ec }
            L_0x01ec:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x01f8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN_SLAVE     // Catch:{ NoSuchFieldError -> 0x01f8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f8 }
                r2 = 42
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01f8 }
            L_0x01f8:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0204 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_MASTER_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0204 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0204 }
                r2 = 43
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0204 }
            L_0x0204:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0210 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WEAK     // Catch:{ NoSuchFieldError -> 0x0210 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0210 }
                r2 = 44
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0210 }
            L_0x0210:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x021c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x021c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x021c }
                r2 = 45
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x021c }
            L_0x021c:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0228 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_DISCONNECTED     // Catch:{ NoSuchFieldError -> 0x0228 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0228 }
                r2 = 46
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0228 }
            L_0x0228:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0234 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PLC     // Catch:{ NoSuchFieldError -> 0x0234 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0234 }
                r2 = 47
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0234 }
            L_0x0234:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0240 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.FIXED_WAN_PORT_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x0240 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0240 }
                r2 = 48
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0240 }
            L_0x0240:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x024c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP     // Catch:{ NoSuchFieldError -> 0x024c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x024c }
                r2 = 49
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x024c }
            L_0x024c:
                int[] r0 = f74010a     // Catch:{ NoSuchFieldError -> 0x0258 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0258 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0258 }
                r2 = 50
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0258 }
            L_0x0258:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.x2.a.<clinit>():void");
        }
    }

    public x2(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<GenericNetwork> d0Var = new d0<>();
        this.f74007x = d0Var;
        this.f74008y = new f0<>();
        this.f74009z = new SingleLiveEvent2<>();
        d0<Boolean> d0Var2 = new d0<>();
        this.A = d0Var2;
        this.C = true;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = false;
        this.H = null;
        com.tplink.cloud.core.repository.b c10 = com.tplink.apps.network.cloud.c.c(this.f60585c.g());
        this.f73988e = (TcProtocolIntegratedRepository) c10.a(TcProtocolIntegratedRepository.class);
        this.f73989f = (TCDeviceRepository) c10.a(TCDeviceRepository.class);
        this.f73990g = (NbuProviderRepository) c10.a(NbuProviderRepository.class);
        this.f73991h = (c0) t.a(this.f60585c, c0.class);
        this.f73992i = (s1) t.a(this.f60585c, s1.class);
        k0 k0Var = (k0) t.a(this.f60585c, k0.class);
        this.f73993j = k0Var;
        this.f73994k = (r) t.a(this.f60585c, r.class);
        this.f73995l = (q) t.a(this.f60585c, q.class);
        this.f73996m = (com.tplink.tpm5.component.more.hybridmesh.repository.b) t.a(this.f60585c, com.tplink.tpm5.component.more.hybridmesh.repository.b.class);
        this.f73997n = (MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class);
        j jVar = (j) t.a(this.f60585c, j.class);
        this.f73998o = jVar;
        k kVar = (k) t.a(this.f60585c, k.class);
        this.f73999p = kVar;
        g gVar = (g) t.a(this.f60585c, g.class);
        this.f74000q = gVar;
        this.f74001r = (d) t.a(this.f60585c, d.class);
        d0Var2.r(kVar.r(), new i2(this));
        d0Var2.r(jVar.u(), new k2(this));
        d0Var2.r(gVar.Z(), new l2(this));
        d0Var.r(k0Var.m0(), new m2(this));
        this.B = this.f60585c.j();
        LiveData<GenericNetwork> w10 = this.f60585c.w();
        Objects.requireNonNull(d0Var);
        d0Var.r(w10, new n2(d0Var));
        d0Var.r(this.f60585c.v(), new o2(this));
        d0Var.q(this.f60585c.w().f());
    }

    private void A0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_mode_training));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2() throws Exception {
        this.f74008y.n(Boolean.TRUE);
    }

    private void B0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        String m12 = m1();
        if (m12 != null) {
            arrayList.add(new DeviceStatusMessage(m12));
        }
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusTitle(R.string.fixed_wan_port_not_connected_title);
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 B2(Long l10) throws Exception {
        return this.f73991h.L();
    }

    private void C0(DeviceStatusBean deviceStatusBean, int i10) {
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(-1);
        deviceStatusBean.setStatusComment(-1);
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_deco_devices_unstable_connection, Integer.toString(i10), 0));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 C2(long j10, Throwable th2) throws Exception {
        return ta.a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(60 - j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004c, code lost:
        r7.setStatusType(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002e, code lost:
        r8 = X0(r8, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0032, code lost:
        r0.addAll(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0049, code lost:
        r0.add(r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void D0(com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r7, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r8) {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int[] r1 = com.tplink.tpm5.component.network.device.viewmodel.x2.a.f74010a
            int r2 = r8.ordinal()
            r1 = r1[r2]
            r2 = 2131960406(0x7f132256, float:1.955748E38)
            r3 = 7
            r4 = 1
            switch(r1) {
                case 1: goto L_0x0036;
                case 2: goto L_0x0036;
                case 3: goto L_0x002b;
                case 4: goto L_0x002b;
                case 5: goto L_0x0027;
                case 6: goto L_0x0027;
                case 7: goto L_0x0022;
                case 8: goto L_0x0022;
                case 9: goto L_0x0022;
                case 10: goto L_0x0022;
                case 11: goto L_0x0016;
                case 12: goto L_0x0016;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x004f
        L_0x0016:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r8 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r1 = 2131960397(0x7f13224d, float:1.9557462E38)
            r2 = 2131960494(0x7f1322ae, float:1.9557658E38)
            r8.<init>((int) r1, (int) r2, (int) r3)
            goto L_0x0049
        L_0x0022:
            java.util.List r8 = r6.X0(r8, r2)
            goto L_0x0032
        L_0x0027:
            r1 = 2131960402(0x7f132252, float:1.9557472E38)
            goto L_0x002e
        L_0x002b:
            r1 = 2131960401(0x7f132251, float:1.955747E38)
        L_0x002e:
            java.util.List r8 = r6.X0(r8, r1)
        L_0x0032:
            r0.addAll(r8)
            goto L_0x004c
        L_0x0036:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r8 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r1 = 2131960399(0x7f13224f, float:1.9557466E38)
            r5 = 2131960435(0x7f132273, float:1.9557539E38)
            r8.<init>((int) r1, (int) r5, (int) r3)
            r0.add(r8)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r8 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r8.<init>((int) r2)
        L_0x0049:
            r0.add(r8)
        L_0x004c:
            r7.setStatusType(r4)
        L_0x004f:
            r7.setStatusMessages(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.x2.D0(com.tplink.tpm5.component.network.device.bean.DeviceStatusBean, com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType):void");
    }

    private boolean D1() {
        return this.f60585c.j() != null && !this.f60585c.Q0() && this.f60585c.e3() && DnsMode.SECURE.equals(ld.b.i(this.f60585c.j()));
    }

    private void E0(DeviceStatusBean deviceStatusBean, int i10) {
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(-1);
        deviceStatusBean.setStatusComment(-1);
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_deco_devices_internet_loop, Integer.toString(i10), 0));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private void F0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplug_main_with_location, (i0().f() == null || i0().f().n() == null) ? "" : i0().f().n().getDeviceNickname(), 0));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(AtomicBoolean atomicBoolean, List list) throws Exception {
        if (atomicBoolean.compareAndSet(true, false) && this.f73990g.a()) {
            this.f73990g.c2(this.f60585c.u().h()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    private void G0(DeviceStatusBean deviceStatusBean) {
        DeviceStatusMessage deviceStatusMessage;
        List<DeviceStatusMessage> Y;
        ArrayList arrayList = new ArrayList();
        if (D1()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        if (this.f60585c.Q0()) {
            Y = X();
        } else if (this.f60585c.u7()) {
            Y = Y();
        } else {
            if (this.f60585c.u2()) {
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.trouble_shooting_cpe_wan_error_comment, (int) R.string.trouble_shooting_cpe_wan_error, 11);
            } else {
                deviceStatusMessage = new DeviceStatusMessage(this.f60585c.n3() ? R.string.trouble_shooting_dsl_check_telephone_cable : R.string.trouble_shooting_modem_power_on_work_well);
            }
            arrayList.add(deviceStatusMessage);
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplug_main_and_restart));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_problem_persists_contact_isp));
            deviceStatusBean.setStatusMessages(arrayList);
            deviceStatusBean.setStatusType(13);
        }
        arrayList.addAll(Y);
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(13);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G2(Long l10) throws Exception {
        return this.f60585c.U2();
    }

    private void H0(DeviceStatusBean deviceStatusBean, EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        ArrayList arrayList = new ArrayList();
        if (EnumDeviceInternetErrorType.SIM_NO_SERVICE == enumDeviceInternetErrorType) {
            arrayList.add(new DeviceStatusMessage((int) R.string.cpe_check_data_plan));
            arrayList.add(new DeviceStatusMessage((int) R.string.cpe_check_isp_profile, (int) R.string.cpe_view_isp_profile, 16));
            arrayList.add(new DeviceStatusMessage((int) R.string.cpe_problem_still_exists, (int) R.string.common_reboot, 17));
        } else {
            arrayList.add(new DeviceStatusMessage(j1(enumDeviceInternetErrorType)));
        }
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z H2(List list, Long l10) throws Exception {
        return this.f73991h.Q(list);
    }

    private void I0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_replug_and_restart));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.string.trouble_shooting_something_wrong_with_this_deco));
        arrayList2.add(Integer.valueOf(R.string.trouble_shooting_do_the_following));
        deviceStatusBean.setStatusCommentList(arrayList2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 I2(Throwable th2) throws Exception {
        if (!ta.a.f(th2)) {
            return z.just(Boolean.TRUE);
        }
        this.D = null;
        return z.error(th2);
    }

    private void J0(DeviceStatusBean deviceStatusBean) {
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unplugged_router_title);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f60585c.n3() ? R() : Z());
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 J2(z zVar) throws Exception {
        return zVar.flatMap(new o1(this));
    }

    private void K0(DeviceStatusBean deviceStatusBean, int i10) {
        DeviceStatusMessage deviceStatusMessage;
        int i11;
        if (i10 == 0) {
            if (this.f73991h.f0()) {
                deviceStatusBean.setStatusTitle(R.string.trouble_shooting_device_health_check);
                i11 = R.string.trouble_shooting_device_working_well;
            } else {
                deviceStatusBean.setStatusTitle(R.string.device_heal_check);
                i11 = R.string.device_in_great_shape_notice;
            }
            deviceStatusBean.setStatusComment(i11);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f73991h.f0()) {
            deviceStatusBean.setStatusTitle(R.string.trouble_shooting_can_not_find_device);
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_device_power_on));
            deviceStatusMessage = i10 > 1 ? new DeviceStatusMessage((int) R.string.trouble_shooting_move_offline_devices_closer_check_internet) : new DeviceStatusMessage((int) R.string.trouble_shooting_move_closer_check_internet_device);
        } else {
            deviceStatusBean.setStatusTitle(R.string.trouble_shooting_can_not_find_deco);
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_power_on));
            deviceStatusMessage = i10 > 1 ? new DeviceStatusMessage((int) R.string.trouble_shooting_move_devices_closer_check_internet) : new DeviceStatusMessage((int) R.string.trouble_shooting_move_device_closer_check_internet);
        }
        arrayList.add(deviceStatusMessage);
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 K2(z zVar) throws Exception {
        return zVar;
    }

    private void L0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        if (D1()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        arrayList.addAll(this.f60585c.Q0() ? S() : this.f60585c.u7() ? U() : T());
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private boolean L2() {
        return X1() ? this.f60585c.P2() || this.f73988e.isCloudAvailable() : this.f73988e.isCloudAvailable();
    }

    private io.reactivex.a M() {
        return z.intervalRange(0, 30, 0, 1000, TimeUnit.MILLISECONDS).filter(new e2(this)).defaultIfEmpty(1L).take(1).flatMap(new f2()).filter(new g2(this)).defaultIfEmpty(1L).take(1).flatMapCompletable(new h2(this));
    }

    private void M0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        if (D1()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_static_connect_type, 2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private io.reactivex.a M2() {
        return z.just(Boolean.TRUE).flatMapCompletable(new p2(this));
    }

    private void N0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        if (D1()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private boolean N1(HybridMeshInfoBean hybridMeshInfoBean) {
        return O1() && hybridMeshInfoBean != null && hybridMeshInfoBean.isEnable();
    }

    private void O0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_conenct_type_ipoa, 8));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private io.reactivex.a P() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59137i0, a.c.D2);
        return this.f73992i.P(j0(), true);
    }

    private void P0(DeviceStatusBean deviceStatusBean) {
        List<DeviceStatusMessage> W;
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.Q0()) {
            W = V();
        } else if (this.f60585c.u7()) {
            W = W();
        } else {
            arrayList.add(new DeviceStatusMessage(this.f60585c.n3() ? R.string.trouble_shooting_dsl_check_telephone_cable : R.string.trouble_shooting_connect_to_computer_check_internet_well));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_dynamic_connect_type, 3));
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
            deviceStatusBean.setStatusMessages(arrayList);
            deviceStatusBean.setStatusType(1);
        }
        arrayList.addAll(W);
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private io.reactivex.a Q() {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.f59137i0, a.c.C2);
        return !w1() ? this.f73992i.p1(k0()) : this.f60585c.P2() ? this.f73992i.b1() : this.f73992i.p1(k0()).M(new u1(this));
    }

    private void Q0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_connect_type_pppoa, 9));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private boolean Q1(com.tplink.apps.extensions.resource.k<InternetBackupBean> kVar) {
        return R1() && kVar != null && kVar.c() != null && Boolean.TRUE.equals(kVar.c().isEnable());
    }

    private void Q2(long j10, AtomicBoolean atomicBoolean) {
        b bVar = this.E;
        if (bVar != null && !bVar.isDisposed()) {
            this.E.dispose();
            this.E = null;
        }
        this.E = z.timer(j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new t2(this)).retryWhen(new u2(j10)).repeatWhen(new v2(j10)).subscribe(new w2(this, atomicBoolean));
    }

    private List<DeviceStatusMessage> R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_check_telephone_cable));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_reboot_main_deco));
        return arrayList;
    }

    private void R0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (int) R.string.trouble_shooting_pppoe_connect_type, 4));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_contact_isp_ensure_internet_well));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private List<DeviceStatusMessage> S() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip4));
        return arrayList;
    }

    private List<DeviceStatusMessage> T() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage(this.f60585c.n3() ? R.string.trouble_shooting_dsl_check_telephone_cable : R.string.trouble_shooting_connect_to_computer_check_internet_well));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_call_isp_check_connect_type, (int) R.string.trouble_shooting_dynamic_connect_type, 3));
        return arrayList;
    }

    private List<DeviceStatusMessage> U() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip3, (int) R.string.trouble_shooting_internet_connect_type_dynamic, 3));
        return arrayList;
    }

    private List<DeviceStatusMessage> V() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_without_ip_dynamic_ip_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip4));
        return arrayList;
    }

    private List<DeviceStatusMessage> W() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_without_ip_dynamic_ip_router_tip3, (int) R.string.trouble_shooting_internet_connect_type_dynamic, 3));
        return arrayList;
    }

    private String W2(NetworkConnectionResult networkConnectionResult) {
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

    private List<DeviceStatusMessage> X() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip3));
        return arrayList;
    }

    private List<DeviceStatusMessage> X0(EnumDeviceInternetErrorType enumDeviceInternetErrorType, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_STATIC_IP || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_OFFLINE || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPTP) ? R.string.quicksetup_disconnected_connection_type_pptp : R.string.quicksetup_disconnected_connection_type_l2tp, 7));
        arrayList.add(new DeviceStatusMessage(i10));
        return arrayList;
    }

    private List<DeviceStatusMessage> Y() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip3));
        return arrayList;
    }

    private List<DeviceStatusMessage> Z() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip3));
        return arrayList;
    }

    private List<String> a0() {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.u().j()) {
            if (!next.isAgentDevice() || (!this.f60585c.t3() && ld.b.Y(next))) {
                if (ld.b.q0(next) || next.isMasterDevice()) {
                    arrayList.add(next.getDeviceId());
                }
            }
        }
        return arrayList;
    }

    private List<Integer> c0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.f60585c.u2() ? R.string.trouble_shooting_cpe_main_deco_something_went_wrong : R.string.trouble_shooting_main_deco_something_went_wrong));
        arrayList.add(Integer.valueOf(R.string.trouble_shooting_do_the_following));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(Throwable th2) throws Exception {
        this.f74005v.n(Boolean.valueOf((th2 instanceof NbuCloudException) && ((NbuCloudException) th2).getStatus() == 401));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d2(DeviceBindResult deviceBindResult) throws Exception {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean e2(Long l10) throws Exception {
        return !PlatformUtils.x(getApplication());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean g2(Long l10) throws Exception {
        return PlatformUtils.t(getApplication());
    }

    private List<DeviceStatusMessage> h0(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        DeviceStatusMessage deviceStatusMessage;
        ArrayList arrayList = new ArrayList();
        switch (a.f74010a[enumDeviceInternetErrorType.ordinal()]) {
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

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g h2(Long l10) throws Exception {
        this.f73988e.T2().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        return io.reactivex.a.w();
    }

    private String i1(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            return "";
        }
        return getApplication().getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i10 + 1)});
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g i2(Boolean bool) throws Exception {
        return bool.booleanValue() ? Q() : P();
    }

    @NonNull
    private List<String> j0() {
        return this.f73989f.u4(this.f60585c.u().i());
    }

    private int j1(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        switch (a.f74010a[enumDeviceInternetErrorType.ordinal()]) {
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
    public /* synthetic */ void j2(b bVar) throws Exception {
        this.G = P1();
        this.f74003t.q(null);
    }

    private List<String> k0() {
        return this.f60585c.u().v();
    }

    private int k1(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        switch (a.f74010a[enumDeviceInternetErrorType.ordinal()]) {
            case 31:
                return R.string.quicksetup_sim_pin_lock_title;
            case 32:
                return R.string.cpe_profile_sim_status_puk_lock;
            case 33:
                return R.string.quicksetup_sim_blocked_title;
            case 34:
                return R.string.quicksetup_sim_no_signal_title;
            case 35:
                return R.string.common_no_service;
            default:
                return R.string.quicksetup_sim_unplugged_title;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2() throws Exception {
        this.f74003t.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(Throwable th2) throws Exception {
        this.f74003t.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2() throws Exception {
        this.f73991h.G0().J0();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean n2(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Map o2(Map map) {
        if (this.f73990g.a()) {
            return map;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(Boolean bool) throws Exception {
        this.C = bool.booleanValue();
        this.f74009z.n(bool);
    }

    private void q1(boolean z10, boolean z11, boolean z12) {
        boolean z13 = true;
        boolean z14 = R1() && !z10;
        boolean z15 = y1() && !z11;
        boolean z16 = O1() && !z12;
        d0<Boolean> d0Var = this.A;
        if (!z14 && !z15 && !z16) {
            z13 = false;
        }
        d0Var.n(Boolean.valueOf(z13));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean q2(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ io.reactivex.g r2(Boolean bool) throws Exception {
        return this.G ? M() : io.reactivex.a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(com.tplink.apps.extensions.resource.k kVar) {
        q1(Q1(kVar), x1(this.f73998o.u().f()), N1(this.f74000q.Z().f()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(com.tplink.apps.extensions.resource.k kVar) {
        q1(Q1(this.f73999p.r().f()), x1(kVar), N1(this.f74000q.Z().f()));
    }

    private void u0(DeviceStatusBean deviceStatusBean, EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(h0(enumDeviceInternetErrorType));
        deviceStatusBean.setStatusMessages(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(HybridMeshInfoBean hybridMeshInfoBean) {
        q1(Q1(this.f73999p.r().f()), x1(this.f73998o.u().f()), N1(hybridMeshInfoBean));
    }

    private void v0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        if (D1()) {
            arrayList.add(new DeviceStatusMessage(R.string.advanced_dns_server_unavailable, R.string.advanced_dns_servers, true, false, 19));
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_replug_and_restart));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
        if (this.f60585c.n3()) {
            deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        } else {
            deviceStatusBean.setStatusCommentList(c0());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(com.tplink.apps.extensions.resource.k kVar) {
        this.f74007x.n(this.f60585c.u());
    }

    private void w0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_power_on));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_replug_and_restart));
        if (this.f60585c.R5()) {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_swap_main_deco_comment, (int) R.string.trouble_shooting_main_deco_swap_main_deco, 5));
        }
        deviceStatusBean.setStatusType(1);
        if (this.f60585c.n3()) {
            deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        } else {
            deviceStatusBean.setStatusCommentList(c0());
        }
        deviceStatusBean.setStatusMessages(arrayList);
    }

    private boolean w1() {
        return this.f73992i.isTMPAvailable();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(NetworkConnectionResult networkConnectionResult) {
        this.H = W2(networkConnectionResult);
        this.f74007x.n(this.f60585c.u());
    }

    private void x0(DeviceStatusBean deviceStatusBean, int i10) {
        DeviceStatusMessage deviceStatusMessage;
        ArrayList arrayList = new ArrayList();
        if (K1()) {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_device_power_on));
            deviceStatusMessage = i10 > 1 ? new DeviceStatusMessage((int) R.string.trouble_shooting_move_offline_devices_closer_check_internet) : new DeviceStatusMessage((int) R.string.trouble_shooting_move_closer_check_internet_device);
        } else {
            arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_main_deco_power_on));
            deviceStatusMessage = i10 > 1 ? new DeviceStatusMessage((int) R.string.trouble_shooting_move_devices_closer_check_internet) : new DeviceStatusMessage((int) R.string.trouble_shooting_move_device_closer_check_internet);
        }
        arrayList.add(deviceStatusMessage);
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    private boolean x1(com.tplink.apps.extensions.resource.k<WorkingModeBean> kVar) {
        if (!y1() || kVar == null || kVar.c() == null || kVar.c().getBackupList() == null) {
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
    public /* synthetic */ void x2(b bVar) throws Exception {
        this.f74006w.q(null);
    }

    private void y0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_check_telephone_cable));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_device_restart));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_isp_contact));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(DeviceRebootResult deviceRebootResult) throws Exception {
        this.f74006w.n(Integer.valueOf(deviceRebootResult.getRebootTime()));
    }

    private void z0(DeviceStatusBean deviceStatusBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_mode_reset, (int) R.string.trouble_shooting_connect_type_dsl, 10));
        deviceStatusBean.setStatusMessages(arrayList);
        deviceStatusBean.setStatusType(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(Throwable th2) throws Exception {
        this.f74006w.n(1);
    }

    public boolean A1() {
        return this.f60585c.R2();
    }

    public boolean B1() {
        return this.f60585c.U2();
    }

    public boolean C1() {
        return this.f60585c.X2();
    }

    public boolean E1() {
        return this.f60585c.t3();
    }

    public boolean F1() {
        return this.f73997n.w0();
    }

    public boolean G1() {
        return X1() && this.f73997n.x0() && this.f73997n.w0();
    }

    public boolean H1() {
        return this.f73991h.e0();
    }

    public boolean I1() {
        return this.f60585c.M3();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = ((com.tplink.tpm5.component.more.fixedwanport.repository.d) com.tplink.libtpnetwork.mesh.context.base.t.a(r3.f60585c, com.tplink.tpm5.component.more.fixedwanport.repository.d.class)).i().f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean J1() {
        /*
            r3 = this;
            boolean r0 = r3.I1()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            java.lang.Class<com.tplink.tpm5.component.more.fixedwanport.repository.d> r2 = com.tplink.tpm5.component.more.fixedwanport.repository.d.class
            com.tplink.libtpnetwork.mesh.context.base.d r0 = com.tplink.libtpnetwork.mesh.context.base.t.a(r0, r2)
            com.tplink.tpm5.component.more.fixedwanport.repository.d r0 = (com.tplink.tpm5.component.more.fixedwanport.repository.d) r0
            androidx.lifecycle.LiveData r0 = r0.i()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean r0 = (com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean) r0
            if (r0 == 0) goto L_0x002b
            java.lang.String r2 = "fixed"
            java.lang.String r0 = r0.getWanPortType()
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x002b
            r1 = 1
        L_0x002b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.x2.J1():boolean");
    }

    public boolean K1() {
        return this.f73991h.f0();
    }

    public void L(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, new DeviceBindBean(str, str2));
        HashMap hashMap2 = new HashMap();
        for (GenericDevice next : this.f60585c.i()) {
            String deviceId = next.getDeviceId();
            hashMap2.put(deviceId, new DeviceBindBean(deviceId, next.getDeviceMac()));
        }
        this.f73990g.k0(hashMap, hashMap2).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new s1(), new t1(this));
    }

    public boolean L1() {
        return this.f60585c.v4();
    }

    public boolean M1() {
        return this.f60585c.y4() && this.f60585c.I4();
    }

    public void N() {
        this.f74002s.q(Boolean.valueOf(L2()));
    }

    public void N2() {
        if (this.f73990g.a()) {
            HashMap hashMap = new HashMap();
            for (GenericDevice next : this.f60585c.i()) {
                String deviceId = next.getDeviceId();
                if (!xd.b.i(deviceId)) {
                    hashMap.put(deviceId, new DeviceBindBean(deviceId, next.getDeviceMac()));
                }
            }
            this.f73990g.i(hashMap).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public void O() {
        if (!L2()) {
            this.f74003t.q(-99);
        } else {
            z.just(Boolean.valueOf(X1())).flatMapCompletable(new y1(this)).l(M2()).N0(io.reactivex.schedulers.b.d()).R(new j2(this)).M(new q2(this)).O(new r2(this)).J0();
        }
    }

    public boolean O1() {
        return this.f60585c.M4();
    }

    public void O2() {
        this.f73991h.F0(a0(), true).doOnSubscribe(new w1(this)).subscribe(new x1(this), new z1(this));
    }

    public boolean P1() {
        return this.f60585c.N() || this.f60585c.O();
    }

    public void P2() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(this.f73991h.L());
        if (this.f60585c.l2()) {
            arrayList.add(this.f73993j.l0());
        }
        if (s1()) {
            arrayList.add(this.f73995l.F());
        }
        if (M1()) {
            arrayList.add(this.f73996m.F());
        }
        z.mergeDelayError(arrayList, 1).subscribeOn(io.reactivex.schedulers.b.d()).doFinally(new p1(this)).subscribe();
    }

    public boolean R1() {
        return this.f60585c.d5();
    }

    public void R2(List<String> list) {
        if (this.f60585c.U2() && list != null) {
            V2();
            this.D = z.timer(2, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).filter(new a2(this)).flatMap(new b2(this, list)).retryWhen(new c2(this)).repeatWhen(new d2()).subscribe();
        }
    }

    public LiveData<Boolean> S0() {
        return this.f74005v;
    }

    public boolean S1() {
        return "lte".equals(this.f73998o.n());
    }

    public void S2(boolean z10) {
        this.C = z10;
        this.f73992i.d1(z10);
    }

    public LiveData<Boolean> T0() {
        return this.f74004u;
    }

    public boolean T1() {
        return this.f60585c.h6();
    }

    public void T2(boolean z10) {
        Q2(0, new AtomicBoolean(z10));
    }

    public LiveData<FixedWanPortBean> U0() {
        return this.f74001r.i();
    }

    public boolean U1() {
        c cVar = this.f60585c;
        return cVar != null && cVar.h6();
    }

    public void U2() {
        b bVar = this.E;
        if (bVar != null && !bVar.isDisposed()) {
            this.E.dispose();
            this.E = null;
        }
    }

    public GenericDevice V0() {
        return this.f60585c.j();
    }

    public boolean V1() {
        return this.f73998o.z();
    }

    public void V2() {
        b bVar = this.D;
        if (bVar != null && !bVar.isDisposed()) {
            this.D.dispose();
            this.D = null;
        }
    }

    public LiveData<CpeInternetBriefInfoBean> W0() {
        return r0.b(this.f73996m.E(), new v1());
    }

    public boolean W1() {
        return this.f60585c.q6();
    }

    public boolean X1() {
        return this.f60585c.P();
    }

    public void X2(DeviceInfoItem deviceInfoItem, boolean z10) {
        if (deviceInfoItem.isInetAvailable() && !z10) {
            deviceInfoItem.setInetAvailable(false);
        }
    }

    public DeviceStatusBean Y0(String str, int i10) {
        if (i10 != 1) {
            return t0(EnumDeviceInternetErrorType.LOOP, i10);
        }
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(-1);
        deviceStatusBean.setStatusComment(-1);
        if (str == null) {
            str = "";
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_deco_device_internet_loop, str, 0));
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Y1() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.viewmodel.x2.Y1():boolean");
    }

    public void Y2() {
        p.t().D3(this.f60585c.z(), new InternetBackupAnalysisBean(y1(), O1(), R1()));
    }

    public String Z0() {
        c cVar = this.f60585c;
        if (cVar != null) {
            return cVar.r();
        }
        return null;
    }

    public boolean Z1() {
        return this.f60585c.m7();
    }

    public MeshOnboardingAttachmentBean a1() {
        return this.f73997n.h0();
    }

    public boolean a2() {
        return this.f60585c.e9() && "band24_off".equals(this.f60585c.J0());
    }

    public LiveData<Boolean> b0() {
        return this.A;
    }

    public LiveData<Boolean> b1() {
        return this.f74002s;
    }

    public boolean b2() {
        return this.f60585c.j9();
    }

    public LiveData<Integer> c1() {
        return this.f74003t;
    }

    public String d0() {
        return this.H;
    }

    public DeviceStatusBean d1() {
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

    public String e0() {
        return this.f60585c.r0();
    }

    public DeviceStatusBean e1() {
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

    public void f0() {
        this.f73998o.t().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public DeviceStatusBean f1() {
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

    public LiveData<CpeInternetBriefInfoBean> g0() {
        return r0.b(this.f73995l.E(), new s2());
    }

    public int g1() {
        return this.f73993j.Q0();
    }

    public EnumOperationMode h1() {
        c cVar = this.f60585c;
        if (cVar != null) {
            return cVar.F0();
        }
        return null;
    }

    public LiveData<GenericNetwork> i0() {
        return this.f74007x;
    }

    public LiveData<Map<String, String>> l0() {
        return r0.b(this.f73990g.C(), new n1(this));
    }

    public DeviceStatusBean l1() {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unable_to_connect_title);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage((int) R.string.quicksetup_hathway_ip_failed_hint));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    public Map<String, Integer> m0() {
        HashMap hashMap = new HashMap();
        for (ClientBean next : this.f73993j.d0()) {
            if (next.isOnline()) {
                String B2 = (next.getLinkedDeviceInfo() == null || TextUtils.isEmpty(next.getLinkedDeviceInfo().getDeviceId())) ? this.f60585c.B() : next.getLinkedDeviceInfo().getDeviceId();
                Integer num = (Integer) hashMap.get(B2);
                hashMap.put(B2, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
            }
        }
        for (IotClientBean next2 : this.f73994k.K()) {
            if (next2.isOnline()) {
                String B3 = next2.getLinked_device_info() == null ? this.f60585c.B() : next2.getLinked_device_info().getDeviceId();
                Integer num2 = (Integer) hashMap.get(B3);
                hashMap.put(B3, num2 == null ? 1 : Integer.valueOf(num2.intValue() + 1));
            }
        }
        return hashMap;
    }

    public String m1() {
        GenericDevice genericDevice = this.B;
        if (genericDevice == null) {
            return null;
        }
        int q10 = ld.b.q(genericDevice);
        int G2 = ld.b.G(this.B);
        return getApplication().getString(R.string.fixed_wan_port_not_connected_tip, new Object[]{i1(q10, G2)});
    }

    public String n0() {
        return this.f60585c.z0();
    }

    public DeviceStatusBean n1(String str, int i10) {
        if (i10 != 1) {
            return t0(EnumDeviceInternetErrorType.INTERNET_WEAK, i10);
        }
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(-1);
        deviceStatusBean.setStatusComment(-1);
        if (str == null) {
            str = "";
        }
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_deco_device_unstable_connection, str, 0));
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    public LiveData<Boolean> o0() {
        return this.f74008y;
    }

    public LiveData<com.tplink.apps.extensions.resource.k<WorkingModeBean>> o1() {
        return this.f73998o.u();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        U2();
        V2();
        b bVar = this.F;
        if (bVar != null && !bVar.isDisposed()) {
            this.F.dispose();
            this.F = null;
        }
    }

    public LiveData<Boolean> p0() {
        return this.f74009z;
    }

    public void p1(DeviceInfoItem deviceInfoItem, Map<String, DeviceInfoItem> map) {
        if (deviceInfoItem != null && map != null && !map.isEmpty()) {
            while (deviceInfoItem != null && !deviceInfoItem.isGatewayDevice()) {
                deviceInfoItem.setBackupConnectionLine(true);
                deviceInfoItem = map.get(deviceInfoItem.getParentDeviceId());
            }
        }
    }

    public void q0() {
        this.F = this.f73992i.i0().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new r1(this)).subscribe();
    }

    public LiveData<Integer> r0() {
        return this.f74006w;
    }

    public boolean r1() {
        return this.f73998o.v();
    }

    public LiveData<Map<String, DeviceSpeedBean>> s0() {
        return this.f73991h.R();
    }

    public boolean s1() {
        return (this.f60585c.S1() && this.f60585c.j6() && this.f60585c.u2()) || this.f60585c.b5();
    }

    public DeviceStatusBean t0(EnumDeviceInternetErrorType enumDeviceInternetErrorType, int i10) {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unable_to_connect_title);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        switch (a.f74010a[enumDeviceInternetErrorType.ordinal()]) {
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
                D0(deviceStatusBean, enumDeviceInternetErrorType);
                break;
            case 13:
                K0(deviceStatusBean, i10);
                break;
            case 14:
                M0(deviceStatusBean);
                break;
            case 15:
                L0(deviceStatusBean);
                break;
            case 16:
            case 17:
                N0(deviceStatusBean);
                break;
            case 18:
                w0(deviceStatusBean);
                break;
            case 19:
                G0(deviceStatusBean);
                break;
            case 20:
                J0(deviceStatusBean);
                break;
            case 21:
                P0(deviceStatusBean);
                break;
            case 22:
            case 23:
                R0(deviceStatusBean);
                break;
            case 24:
            case 25:
                Q0(deviceStatusBean);
                break;
            case 26:
                O0(deviceStatusBean);
                break;
            case 27:
                A0(deviceStatusBean);
                break;
            case 28:
                y0(deviceStatusBean);
                break;
            case 29:
                z0(deviceStatusBean);
                break;
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
                H0(deviceStatusBean, enumDeviceInternetErrorType);
                break;
            case 37:
            case 38:
            case 39:
            case 40:
                u0(deviceStatusBean, enumDeviceInternetErrorType);
                break;
            case 41:
            case 42:
                I0(deviceStatusBean);
                break;
            case 43:
                F0(deviceStatusBean);
                break;
            case 44:
            case 45:
                C0(deviceStatusBean, i10);
                break;
            case 46:
            case 47:
                x0(deviceStatusBean, i10);
                break;
            case 48:
                B0(deviceStatusBean);
                break;
            case 49:
                E0(deviceStatusBean, i10);
                break;
            default:
                v0(deviceStatusBean);
                break;
        }
        return deviceStatusBean;
    }

    public boolean t1() {
        return s1() || M1();
    }

    public boolean u1() {
        return this.f60585c.V1() || this.f73993j.b1() || this.f73994k.M0();
    }

    public boolean v1() {
        return this.f60585c.q2();
    }

    public boolean y1() {
        return this.f73998o.y();
    }

    public boolean z1() {
        return this.C;
    }
}
