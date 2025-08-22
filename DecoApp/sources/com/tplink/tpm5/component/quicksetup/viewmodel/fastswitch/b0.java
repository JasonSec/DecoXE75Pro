package com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.resource.lifecycle.d;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusBean;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.component.network.device.view.DeviceListActivity;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;

public class b0 extends com.tplink.tpm5.component.quicksetup.viewmodel.common.a {

    /* renamed from: g  reason: collision with root package name */
    private final String f78885g;

    /* renamed from: h  reason: collision with root package name */
    private final MeshNetworkManager f78886h = ((MeshNetworkManager) c.a(this.f60392b, MeshNetworkManager.class));

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f78887i = new SingleLiveEvent<>();

    class a extends d<Boolean> {
        a(Boolean bool, Bundle bundle) {
            super(bool, bundle);
        }

        /* renamed from: a */
        public void accept(@Nullable Throwable th2) throws Exception {
            super.accept(th2);
            td.a.c("MeshFastSwitchInternetDetectViewModel: remove failure!!!");
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f78889a;

        /* JADX WARNING: Can't wrap try/catch for region: R(92:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|(3:91|92|94)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(94:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|92|94) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f78889a = r0
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_STATIC     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_DYNAMIC     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_L2TP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPTP     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPPOE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPPOA     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_DISCONNECTED_MASTER     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_ONCE_ONLINE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_DYNAMIC     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOE_NO_RES     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOE     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOA_NO_RES     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITHOUT_IP_PPPOA     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WITH_IP_IPOA     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINING     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINED_ERROR     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINED_MISMATCH     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PIN_LOCK     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PUK_LOCK     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_BLOCKED     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SIGNAL     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SERVICE     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_ERROR     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_WAN_ERROR     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_DATA_DISABLE     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_DATA_LIMITED     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_ROAMING_DISABLE     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_MISSING     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN_SLAVE     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_MASTER_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WEAK     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_DISCONNECTED     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PLC     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_AUTH_FAILED     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01bc }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_AUTH_FAILED     // Catch:{ NoSuchFieldError -> 0x01bc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bc }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01bc }
            L_0x01bc:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01c8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_SERVER_OFFLINE     // Catch:{ NoSuchFieldError -> 0x01c8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c8 }
                r2 = 38
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01c8 }
            L_0x01c8:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01d4 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_OFFLINE     // Catch:{ NoSuchFieldError -> 0x01d4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d4 }
                r2 = 39
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01d4 }
            L_0x01d4:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01e0 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_NO_RESPOND_ERROR_STATIC_IP     // Catch:{ NoSuchFieldError -> 0x01e0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e0 }
                r2 = 40
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01e0 }
            L_0x01e0:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01ec }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_STATIC_IP     // Catch:{ NoSuchFieldError -> 0x01ec }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ec }
                r2 = 41
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01ec }
            L_0x01ec:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x01f8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP     // Catch:{ NoSuchFieldError -> 0x01f8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f8 }
                r2 = 42
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01f8 }
            L_0x01f8:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0204 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP     // Catch:{ NoSuchFieldError -> 0x0204 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0204 }
                r2 = 43
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0204 }
            L_0x0204:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0210 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_L2TP_ISP_SERVER_ERROR_VPN_NAME     // Catch:{ NoSuchFieldError -> 0x0210 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0210 }
                r2 = 44
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0210 }
            L_0x0210:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x021c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_ERROR_VPN_NAME     // Catch:{ NoSuchFieldError -> 0x021c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x021c }
                r2 = 45
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x021c }
            L_0x021c:
                int[] r0 = f78889a     // Catch:{ NoSuchFieldError -> 0x0228 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0228 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0228 }
                r2 = 46
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0228 }
            L_0x0228:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.b0.b.<clinit>():void");
        }
    }

    public b0(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        String str = "";
        if (meshOnboardingCriteria != null) {
            if (meshOnboardingCriteria.isTssV2Setup()) {
                if (meshOnboardingCriteria.getTssApDevice() != null) {
                    str = meshOnboardingCriteria.getTssApDevice().getDeviceId();
                }
            } else if (meshOnboardingCriteria.getNewFap() != null) {
                str = meshOnboardingCriteria.getNewFap().getDeviceId();
            }
        }
        this.f78885g = str;
    }

    private int A(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        switch (b.f78889a[enumDeviceInternetErrorType.ordinal()]) {
            case 20:
                return R.string.quicksetup_sim_pin_lock_message;
            case 21:
                return R.string.quicksetup_sim_puk_lock_message;
            case 22:
                return R.string.quicksetup_sim_blocked_message;
            case 23:
                return R.string.quicksetup_sim_no_signal_message;
            case 25:
                return R.string.quicksetup_sim_error_message;
            default:
                return R.string.quicksetup_sim_unplugged_message;
        }
    }

    private DeviceStatusBean B() {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_unable_to_connect_title);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage((int) R.string.quicksetup_hathway_ip_failed_hint));
        deviceStatusBean.setStatusType(1);
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 I(List list) throws Exception {
        if (!t().getDeviceId().equals(this.f78885g)) {
            return z.error((Throwable) new Exception());
        }
        this.f78887i.n(Boolean.valueOf(ld.b.s0(t())));
        return z.empty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f78887i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(com.tplink.libtpnetwork.mesh.context.c cVar) throws Exception {
        SingleLiveEvent<Boolean> singleLiveEvent;
        Boolean bool;
        if (cVar.B().equals(this.f78885g)) {
            this.f60585c = cVar;
            singleLiveEvent = this.f78887i;
            bool = Boolean.valueOf(ld.b.s0(t()));
        } else {
            singleLiveEvent = this.f78887i;
            bool = null;
        }
        singleLiveEvent.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 L(Throwable th2) throws Exception {
        return this.f78886h.M3(getApplication(), xd.a.r(this.f78885g), (String) null).doOnError(new x(this)).doOnNext(new y(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        new a(Boolean.TRUE, com.tplink.tpm5.component.core.lifecycle.c.f60602a.b(getApplication().getString(R.string.fast_switch_remove_device_failed), getApplication().getString(R.string.common_go_to_settings), DeviceListActivity.class));
    }

    private List<DeviceStatusMessage> i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_dsl_check_telephone_cable));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_reboot_main_deco));
        return arrayList;
    }

    private List<DeviceStatusMessage> j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip4));
        return arrayList;
    }

    private List<DeviceStatusMessage> k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage(this.f60585c.n3() ? R.string.trouble_shooting_dsl_check_telephone_cable : R.string.trouble_shooting_connect_to_computer_check_internet_well));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_call_isp_check_connect_type, (int) R.string.trouble_shooting_dynamic_connect_type, 3));
        return arrayList;
    }

    private List<DeviceStatusMessage> l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip3, (int) R.string.trouble_shooting_internet_connect_type_dynamic, 3));
        return arrayList;
    }

    private List<DeviceStatusMessage> m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_without_ip_dynamic_ip_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_ap_tip4));
        return arrayList;
    }

    private List<DeviceStatusMessage> n() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_with_ip_dynamic_ip_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_without_ip_dynamic_ip_router_tip3, (int) R.string.trouble_shooting_internet_connect_type_dynamic, 3));
        return arrayList;
    }

    private List<DeviceStatusMessage> o() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_ap_tip3));
        return arrayList;
    }

    private List<DeviceStatusMessage> p() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_once_online_router_tip3));
        return arrayList;
    }

    private List<DeviceStatusMessage> q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip1));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip2));
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_unplugged_router_tip3));
        return arrayList;
    }

    private List<Integer> r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.f60585c.u2() ? R.string.trouble_shooting_cpe_main_deco_something_went_wrong : R.string.trouble_shooting_main_deco_something_went_wrong));
        arrayList.add(Integer.valueOf(R.string.trouble_shooting_do_the_following));
        return arrayList;
    }

    private List<DeviceStatusMessage> s(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        DeviceStatusMessage deviceStatusMessage;
        ArrayList arrayList = new ArrayList();
        switch (b.f78889a[enumDeviceInternetErrorType.ordinal()]) {
            case 27:
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.trouble_shooting_internet_unavailable, (int) R.string.trouble_shooting_turn_on_mobile_data, 11);
                break;
            case 28:
                deviceStatusMessage = new DeviceStatusMessage((int) R.string.trouble_shooting_data_limited, (int) R.string.trouble_shooting_modify_data_usage_limit, 12);
                break;
            case 29:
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

    private LiveData<GenericNetwork> u() {
        return this.f60585c.w();
    }

    private List<DeviceStatusMessage> y(EnumDeviceInternetErrorType enumDeviceInternetErrorType, int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceStatusMessage((int) R.string.trouble_shooting_check_internet_contact_isp, (enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_DYNAMIC_IP || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_NO_RESPOND_ERROR_STATIC_IP || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_PPTP_ISP_SERVER_OFFLINE || enumDeviceInternetErrorType == EnumDeviceInternetErrorType.INTERNET_WITH_IP_PPTP) ? R.string.quicksetup_disconnected_connection_type_pptp : R.string.quicksetup_disconnected_connection_type_l2tp, 7));
        arrayList.add(new DeviceStatusMessage(i10));
        return arrayList;
    }

    public boolean C() {
        return this.f60585c.j6();
    }

    public boolean D() {
        return this.f60585c.S1();
    }

    public boolean E() {
        return this.f60585c.n3();
    }

    public boolean F() {
        return this.f60585c.o3();
    }

    public boolean G() {
        return this.f60585c.W4();
    }

    public boolean H() {
        return this.f60585c.X4();
    }

    public void N(List<String> list) {
        ((c0) t.a(this.f60585c, c0.class)).J0(list).O(new w(this)).J0();
    }

    public void h() {
        ((c0) t.a(this.f60585c, c0.class)).L().observeOn(io.reactivex.schedulers.b.d()).flatMap(new z(this)).onErrorResumeNext(new a0(this)).subscribe();
    }

    public GenericDevice t() {
        return this.f60585c.j();
    }

    public List<GenericDevice> v() {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.i()) {
            if (!next.isAgentDevice()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0075, code lost:
        r0 = y(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0079, code lost:
        r2.addAll(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0113, code lost:
        r1.setStatusCommentList(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x02ad, code lost:
        if (r12.f60585c.n3() != false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0058, code lost:
        if (r12.f60585c.n3() != false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02ea, code lost:
        r2.add(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x02ed, code lost:
        r1.setStatusType(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02f1, code lost:
        r0 = r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02f7, code lost:
        r1.setStatusMessages(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x02fa, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x005a, code lost:
        r1.setStatusComment(com.tplink.tpm5.R.string.trouble_shooting_do_the_following);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.tpm5.component.network.device.bean.DeviceStatusBean w() {
        /*
            r12 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.j()
            boolean r1 = ld.b.F0(r0)
            if (r1 == 0) goto L_0x0011
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r0 = r12.B()
            return r0
        L_0x0011:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r0 = ld.b.t(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusBean r1 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusBean
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 2131960485(0x7f1322a5, float:1.955764E38)
            r1.setStatusTitle(r3)
            r3 = 2131960425(0x7f132269, float:1.9557518E38)
            r1.setStatusComment(r3)
            int[] r4 = com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.b0.b.f78889a
            int r5 = r0.ordinal()
            r4 = r4[r5]
            r5 = 7
            r6 = 2131960449(0x7f132281, float:1.9557567E38)
            r7 = 2131960426(0x7f13226a, float:1.955752E38)
            r8 = 2131960450(0x7f132282, float:1.955757E38)
            r9 = 2131960397(0x7f13224d, float:1.9557462E38)
            r10 = 2131960406(0x7f132256, float:1.955748E38)
            r11 = 1
            switch(r4) {
                case 1: goto L_0x02d9;
                case 2: goto L_0x02b7;
                case 3: goto L_0x02b1;
                case 4: goto L_0x02b1;
                case 5: goto L_0x02b1;
                case 6: goto L_0x02b1;
                case 7: goto L_0x027d;
                case 8: goto L_0x0218;
                case 9: goto L_0x01fe;
                case 10: goto L_0x01bb;
                case 11: goto L_0x01a8;
                case 12: goto L_0x01a8;
                case 13: goto L_0x0194;
                case 14: goto L_0x0194;
                case 15: goto L_0x0180;
                case 16: goto L_0x0173;
                case 17: goto L_0x0156;
                case 18: goto L_0x0147;
                case 19: goto L_0x0121;
                case 20: goto L_0x0121;
                case 21: goto L_0x0121;
                case 22: goto L_0x0121;
                case 23: goto L_0x0121;
                case 24: goto L_0x0121;
                case 25: goto L_0x0121;
                case 26: goto L_0x0118;
                case 27: goto L_0x0118;
                case 28: goto L_0x0118;
                case 29: goto L_0x0118;
                case 30: goto L_0x00f2;
                case 31: goto L_0x00f2;
                case 32: goto L_0x00b5;
                case 33: goto L_0x00a5;
                case 34: goto L_0x0093;
                case 35: goto L_0x0093;
                case 36: goto L_0x007e;
                case 37: goto L_0x007e;
                case 38: goto L_0x0072;
                case 39: goto L_0x0072;
                case 40: goto L_0x006e;
                case 41: goto L_0x006e;
                case 42: goto L_0x0069;
                case 43: goto L_0x0069;
                case 44: goto L_0x005f;
                case 45: goto L_0x005f;
                default: goto L_0x0047;
            }
        L_0x0047:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r8)
            r2.add(r0)
            r1.setStatusType(r11)
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.n3()
            if (r0 == 0) goto L_0x02f1
        L_0x005a:
            r1.setStatusComment(r3)
            goto L_0x02f7
        L_0x005f:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960494(0x7f1322ae, float:1.9557658E38)
            r0.<init>((int) r9, (int) r3, (int) r5)
            goto L_0x02ea
        L_0x0069:
            java.util.List r0 = r12.y(r0, r10)
            goto L_0x0079
        L_0x006e:
            r3 = 2131960402(0x7f132252, float:1.9557472E38)
            goto L_0x0075
        L_0x0072:
            r3 = 2131960401(0x7f132251, float:1.955747E38)
        L_0x0075:
            java.util.List r0 = r12.y(r0, r3)
        L_0x0079:
            r2.addAll(r0)
            goto L_0x02ed
        L_0x007e:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960399(0x7f13224f, float:1.9557466E38)
            r4 = 2131960435(0x7f132273, float:1.9557539E38)
            r0.<init>((int) r3, (int) r4, (int) r5)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r10)
            goto L_0x02ea
        L_0x0093:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r6)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960463(0x7f13228f, float:1.9557595E38)
            r0.<init>((int) r3)
            goto L_0x02ea
        L_0x00a5:
            r0 = 2131960481(0x7f1322a1, float:1.9557632E38)
            r1.setStatusTitle(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960416(0x7f132260, float:1.95575E38)
            r0.<init>((int) r3)
            goto L_0x017b
        L_0x00b5:
            androidx.lifecycle.LiveData r0 = r12.u()
            java.lang.Object r0 = r0.f()
            if (r0 == 0) goto L_0x00e2
            androidx.lifecycle.LiveData r0 = r12.u()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.network.manager.model.GenericNetwork r0 = (com.tplink.apps.network.manager.model.GenericNetwork) r0
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.n()
            if (r0 == 0) goto L_0x00e2
            androidx.lifecycle.LiveData r0 = r12.u()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.network.manager.model.GenericNetwork r0 = (com.tplink.apps.network.manager.model.GenericNetwork) r0
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.n()
            java.lang.String r0 = r0.getDeviceNickname()
            goto L_0x00e4
        L_0x00e2:
            java.lang.String r0 = ""
        L_0x00e4:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r3 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r4 = 2131960488(0x7f1322a8, float:1.9557646E38)
            r5 = 0
            r3.<init>((int) r4, (java.lang.String) r0, (int) r5)
            r2.add(r3)
            goto L_0x02ed
        L_0x00f2:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r8)
            r2.add(r0)
            r1.setStatusType(r11)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4 = 2131960477(0x7f13229d, float:1.9557624E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.add(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
        L_0x0113:
            r1.setStatusCommentList(r0)
            goto L_0x02f7
        L_0x0118:
            java.util.List r0 = r12.s(r0)
            r2.addAll(r0)
            goto L_0x02f7
        L_0x0121:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SERVICE
            if (r3 != r0) goto L_0x0139
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131959163(0x7f131d7b, float:1.9554959E38)
            r0.<init>((int) r3)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131959162(0x7f131d7a, float:1.9554957E38)
            r0.<init>((int) r3)
            goto L_0x017b
        L_0x0139:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r3 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            int r0 = r12.A(r0)
            r3.<init>((int) r0)
            r2.add(r3)
            goto L_0x02f7
        L_0x0147:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960404(0x7f132254, float:1.9557476E38)
            r4 = 10
            r5 = 2131960428(0x7f13226c, float:1.9557524E38)
            r0.<init>((int) r5, (int) r3, (int) r4)
            goto L_0x02ea
        L_0x0156:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r7)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960423(0x7f132267, float:1.9557514E38)
            r0.<init>((int) r3)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960445(0x7f13227d, float:1.9557559E38)
            r0.<init>((int) r3)
            goto L_0x02ea
        L_0x0173:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960429(0x7f13226d, float:1.9557526E38)
            r0.<init>((int) r3)
        L_0x017b:
            r2.add(r0)
            goto L_0x02f7
        L_0x0180:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960400(0x7f132250, float:1.9557468E38)
            r4 = 8
            r0.<init>((int) r9, (int) r3, (int) r4)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r10)
            goto L_0x02ea
        L_0x0194:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960405(0x7f132255, float:1.9557478E38)
            r4 = 9
            r0.<init>((int) r9, (int) r3, (int) r4)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r10)
            goto L_0x02ea
        L_0x01a8:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960472(0x7f132298, float:1.9557614E38)
            r4 = 4
            r0.<init>((int) r9, (int) r3, (int) r4)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r10)
            goto L_0x02ea
        L_0x01bb:
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.Q0()
            if (r0 == 0) goto L_0x01c9
            java.util.List r0 = r12.m()
            goto L_0x0079
        L_0x01c9:
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.u7()
            if (r0 == 0) goto L_0x01d7
            java.util.List r0 = r12.n()
            goto L_0x0079
        L_0x01d7:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            com.tplink.libtpnetwork.mesh.context.c r3 = r12.f60585c
            boolean r3 = r3.n3()
            if (r3 == 0) goto L_0x01e2
            goto L_0x01e5
        L_0x01e2:
            r7 = 2131960403(0x7f132253, float:1.9557474E38)
        L_0x01e5:
            r0.<init>((int) r7)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960431(0x7f13226f, float:1.955753E38)
            r4 = 3
            r0.<init>((int) r9, (int) r3, (int) r4)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r10)
            goto L_0x02ea
        L_0x01fe:
            r0 = 2131960493(0x7f1322ad, float:1.9557656E38)
            r1.setStatusTitle(r0)
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.n3()
            if (r0 == 0) goto L_0x0212
            java.util.List r0 = r12.i()
            goto L_0x0079
        L_0x0212:
            java.util.List r0 = r12.q()
            goto L_0x0079
        L_0x0218:
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.Q0()
            if (r0 == 0) goto L_0x0228
            java.util.List r0 = r12.o()
        L_0x0224:
            r2.addAll(r0)
            goto L_0x0276
        L_0x0228:
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.u7()
            if (r0 == 0) goto L_0x0235
            java.util.List r0 = r12.p()
            goto L_0x0224
        L_0x0235:
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.u2()
            if (r0 == 0) goto L_0x024e
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960412(0x7f13225c, float:1.9557492E38)
            r4 = 11
            r5 = 2131960413(0x7f13225d, float:1.9557494E38)
            r0.<init>((int) r5, (int) r3, (int) r4)
        L_0x024a:
            r2.add(r0)
            goto L_0x0260
        L_0x024e:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            com.tplink.libtpnetwork.mesh.context.c r3 = r12.f60585c
            boolean r3 = r3.n3()
            if (r3 == 0) goto L_0x0259
            goto L_0x025c
        L_0x0259:
            r7 = 2131960458(0x7f13228a, float:1.9557585E38)
        L_0x025c:
            r0.<init>((int) r7)
            goto L_0x024a
        L_0x0260:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960487(0x7f1322a7, float:1.9557644E38)
            r0.<init>((int) r3)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960473(0x7f132299, float:1.9557616E38)
            r0.<init>((int) r3)
            r2.add(r0)
        L_0x0276:
            r0 = 13
            r1.setStatusType(r0)
            goto L_0x02f7
        L_0x027d:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r6)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r8)
            r2.add(r0)
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.R5()
            if (r0 == 0) goto L_0x02a4
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r4 = 2131960453(0x7f132285, float:1.9557575E38)
            r5 = 5
            r6 = 2131960454(0x7f132286, float:1.9557577E38)
            r0.<init>((int) r6, (int) r4, (int) r5)
            r2.add(r0)
        L_0x02a4:
            r1.setStatusType(r11)
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.n3()
            if (r0 == 0) goto L_0x02f1
            goto L_0x005a
        L_0x02b1:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r10)
            goto L_0x02ea
        L_0x02b7:
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.Q0()
            if (r0 == 0) goto L_0x02c5
            java.util.List r0 = r12.j()
            goto L_0x0079
        L_0x02c5:
            com.tplink.libtpnetwork.mesh.context.c r0 = r12.f60585c
            boolean r0 = r0.u7()
            if (r0 == 0) goto L_0x02d3
            java.util.List r0 = r12.l()
            goto L_0x0079
        L_0x02d3:
            java.util.List r0 = r12.k()
            goto L_0x0079
        L_0x02d9:
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r3 = 2131960478(0x7f13229e, float:1.9557626E38)
            r4 = 2
            r0.<init>((int) r9, (int) r3, (int) r4)
            r2.add(r0)
            com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage r0 = new com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage
            r0.<init>((int) r10)
        L_0x02ea:
            r2.add(r0)
        L_0x02ed:
            r1.setStatusType(r11)
            goto L_0x02f7
        L_0x02f1:
            java.util.List r0 = r12.r()
            goto L_0x0113
        L_0x02f7:
            r1.setStatusMessages(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.b0.w():com.tplink.tpm5.component.network.device.bean.DeviceStatusBean");
    }

    public LiveData<Boolean> x() {
        return this.f78887i;
    }

    public DeviceStatusBean z() {
        DeviceStatusBean deviceStatusBean = new DeviceStatusBean();
        ArrayList arrayList = new ArrayList();
        deviceStatusBean.setStatusTitle(R.string.trouble_shooting_can_not_find_deco);
        deviceStatusBean.setStatusComment(R.string.trouble_shooting_do_the_following);
        arrayList.add(new DeviceStatusMessage((int) R.string.fast_switch_switch_fap_error_tip_1_1));
        arrayList.add(new DeviceStatusMessage((int) R.string.fast_switch_switch_fap_error_tip_2_1));
        deviceStatusBean.setStatusMessages(arrayList);
        return deviceStatusBean;
    }
}
