package com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel;

import android.app.Application;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.google.gson.Gson;
import com.tplink.base.entity.wireless.wirelessdata.DeviceData;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.cloud.bean.tool.result.LookupMacVendorResult;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.base.ClientTypeIconUtils;
import com.tplink.lib.networktoolsbox.common.model.camera_detection.CameraDevicesItem;
import com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.f;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAScanDeviceResult;
import com.tplink.libtputility.platform.PlatformUtils;
import ec.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.n0;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import up.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u0016\u0010\u0015\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH\u0002J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\u0018\u0010 \u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u0006H\u0002J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0002J\b\u0010$\u001a\u00020\u0006H\u0002J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\fH\u0002J\u000e\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010(\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\bJ\u0006\u0010,\u001a\u00020\u0006J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0-J\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0-R%\u00102\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u00010\u00130\u00130-8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R%\u00106\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u00010\u00020\u00020-8\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b6\u00105R%\u00107\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u00010\u00020\u00020-8\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R)\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013090-8\u0006¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u00105R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R-\u0010>\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0-8\u0006¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b?\u00105R\u0014\u0010A\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010H\u0002\u0004\n\u0002\b\u0019¨\u0006O"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/camera_detection/viewModel/CameraDetectionViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "isForSsid", "checkPermissionEnable", "connected", "Lkotlin/d1;", "getCameraList", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceListData;", "deviceListData", "handleDeviceList", "", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceData;", "list", "", "removeRepeatDevice", "item", "oriItem", "updateDeviceDataIfNeed", "", "macList", "updateDeviceVendor", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Lcom/tplink/cloud/bean/tool/result/LookupMacVendorResult;", "getVendorLookUpResponse", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "result", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/common/model/camera_detection/CameraDevicesItem;", "Lkotlin/collections/ArrayList;", "handleLookUpResult", "deviceData", "updateTerminalItem", "updateDeviceFoundStr", "mac", "getQueryMac", "reportScanResult", "data", "convertDeviceData2CameraData", "startDetect", "isWiFiConnected", "getSsid", "cameraList", "handleGetCameraList", "stopDetect", "Landroidx/lifecycle/f0;", "getCameraDeviceListLiveData", "", "getErrorCodeLiveData", "kotlin.jvm.PlatformType", "deviceFoundStr", "Landroidx/lifecycle/f0;", "getDeviceFoundStr", "()Landroidx/lifecycle/f0;", "isScanning", "playScaleAnim", "getPlayScaleAnim", "Lkotlin/Pair;", "wifiConnectStatus", "getWifiConnectStatus", "originDeviceList", "Ljava/util/List;", "cameraDeviceList", "getCameraDeviceList", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/ClientScanRepository;", "clientScanRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/ClientScanRepository;", "", "startTime", "J", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class CameraDetectionViewModel extends BaseViewModel {
    @NotNull
    private final f0<ArrayList<CameraDevicesItem>> cameraDeviceList;
    /* access modifiers changed from: private */
    @NotNull
    public final ClientScanRepository clientScanRepo;
    @NotNull
    private final CloudRepository cloudRepo;
    @NotNull
    private final f0<String> deviceFoundStr = new f0<>("");
    @NotNull
    private final f0<Boolean> isScanning;
    @NotNull
    private List<DeviceData> originDeviceList;
    @NotNull
    private final f0<Boolean> playScaleAnim;
    private long startTime;
    @NotNull
    private final f0<Pair<Boolean, String>> wifiConnectStatus;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CameraDetectionViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        Boolean bool = Boolean.FALSE;
        this.isScanning = new f0<>(bool);
        this.playScaleAnim = new f0<>(bool);
        this.wifiConnectStatus = new f0<>();
        this.originDeviceList = new ArrayList();
        f0<ArrayList<CameraDevicesItem>> f0Var = new f0<>();
        this.cameraDeviceList = f0Var;
        this.cloudRepo = (CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null);
        this.clientScanRepo = (ClientScanRepository) getKoin().y().t(n0.d(ClientScanRepository.class), (a) null, (gm.a<tp.a>) null);
        f0Var.q(new ArrayList());
    }

    private final boolean checkPermissionEnable(boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return true;
        }
        return (ContextCompat.checkSelfPermission(getApplication(), "android.permission.ACCESS_COARSE_LOCATION") == 0) && (ContextCompat.checkSelfPermission(getApplication(), "android.permission.ACCESS_FINE_LOCATION") == 0);
    }

    private final CameraDevicesItem convertDeviceData2CameraData(DeviceData deviceData) {
        String string = getString(c.r.tools_network_scanner_name_generic);
        String string2 = getString(c.r.tools_unknown);
        String str = deviceData.f45019ip;
        String str2 = str == null ? string2 : str;
        String str3 = deviceData.mac;
        String str4 = str3 == null ? string2 : str3;
        String str5 = deviceData.name;
        boolean z10 = false;
        if (!(str5 == null || str5.length() == 0)) {
            string = deviceData.name;
        }
        String vendor = deviceData.getVendor();
        if (vendor == null || vendor.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            string2 = deviceData.getVendor();
        }
        return new CameraDevicesItem(str2, str4, string, string2, ExtensionKt.C(this, ClientTypeIconUtils.f53952b.a().c(32)));
    }

    private final void getCameraList(boolean z10) {
        if (!isWiFiConnected(z10)) {
            updateDeviceFoundStr();
            return;
        }
        this.isScanning.q(Boolean.TRUE);
        this.clientScanRepo.stopSuspiciousDeviceScan();
        this.originDeviceList.clear();
        ArrayList f10 = this.cameraDeviceList.f();
        if (f10 != null) {
            f10.clear();
        }
        updateDeviceFoundStr();
        this.clientScanRepo.startSuspiciousDeviceScan();
    }

    private final String getQueryMac(String str) {
        return u.k2(StringsKt___StringsKt.O8(str, new l(0, 7)), ":", "-", false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0063 A[LOOP:0: B:19:0x005d->B:21:0x0063, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getVendorLookUpResponse(java.util.List<java.lang.String> r8, kotlin.coroutines.c<? super com.tplink.lib.networktoolsbox.common.model.GeneralResponse<com.tplink.cloud.bean.tool.result.LookupMacVendorResult>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$getVendorLookUpResponse$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$getVendorLookUpResponse$1 r0 = (com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$getVendorLookUpResponse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$getVendorLookUpResponse$1 r0 = new com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$getVendorLookUpResponse$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r8 = r0.L$0
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            kotlin.d0.n(r9)
            goto L_0x008f
        L_0x0030:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0038:
            java.lang.Object r8 = r0.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r2 = r0.L$0
            com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel r2 = (com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel) r2
            kotlin.d0.n(r9)
            goto L_0x0057
        L_0x0044:
            kotlin.d0.n(r9)
            com.tplink.lib.networktoolsbox.common.repository.CloudRepository r9 = r7.cloudRepo
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r9 = r9.lookupMacVendorLocal(r8, r0)
            if (r9 != r1) goto L_0x0056
            return r1
        L_0x0056:
            r2 = r7
        L_0x0057:
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            java.util.Iterator r4 = r9.iterator()
        L_0x005d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0071
            java.lang.Object r5 = r4.next()
            com.tplink.cloud.bean.tool.MacVendorBean r5 = (com.tplink.cloud.bean.tool.MacVendorBean) r5
            java.lang.String r5 = r5.getOui()
            r8.remove(r5)
            goto L_0x005d
        L_0x0071:
            com.tplink.lib.networktoolsbox.common.repository.CloudRepository r2 = r2.cloudRepo
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.Collection r8 = (java.util.Collection) r8
            r4.<init>(r8)
            io.reactivex.z r8 = r2.lookupMacVendorCloud(r4)
            r0.L$0 = r9
            r2 = 0
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.rx2.RxAwaitKt.awaitSingle(r8, r0)
            if (r8 != r1) goto L_0x008c
            return r1
        L_0x008c:
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x008f:
            com.tplink.cloud.bean.common.CloudResult r9 = (com.tplink.cloud.bean.common.CloudResult) r9
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r0 = new com.tplink.lib.networktoolsbox.common.model.GeneralResponse
            r0.<init>()
            java.lang.Object r9 = r9.getResult()
            java.lang.String r1 = "cloudResult.result"
            kotlin.jvm.internal.f0.o(r9, r1)
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r9 = r0.getDefaultSuccessResponse(r9)
            java.lang.Object r0 = r9.getResult()
            com.tplink.cloud.bean.tool.result.LookupMacVendorResult r0 = (com.tplink.cloud.bean.tool.result.LookupMacVendorResult) r0
            if (r0 == 0) goto L_0x00b8
            java.util.List r0 = r0.getVendors()
            if (r0 == 0) goto L_0x00b8
            boolean r8 = r0.addAll(r8)
            kotlin.coroutines.jvm.internal.a.a(r8)
        L_0x00b8:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel.getVendorLookUpResponse(java.util.List, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0071, code lost:
        if (r4 == null) goto L_0x0073;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void handleDeviceList(com.tplink.base.entity.wireless.wirelessdata.DeviceListData r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0073
            java.util.HashMap<java.lang.String, com.tplink.base.entity.wireless.wirelessdata.DeviceData> r4 = r4.deviceList
            if (r4 == 0) goto L_0x0073
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x0013:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x0041
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.tplink.base.entity.wireless.wirelessdata.DeviceData r2 = (com.tplink.base.entity.wireless.wirelessdata.DeviceData) r2
            java.lang.String r2 = r2.f45019ip
            if (r2 == 0) goto L_0x0032
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r2 = 0
            goto L_0x0033
        L_0x0032:
            r2 = 1
        L_0x0033:
            if (r2 != 0) goto L_0x0013
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto L_0x0013
        L_0x0041:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r1 = r0.size()
            r4.<init>(r1)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0052:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0068
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.tplink.base.entity.wireless.wirelessdata.DeviceData r1 = (com.tplink.base.entity.wireless.wirelessdata.DeviceData) r1
            r4.add(r1)
            goto L_0x0052
        L_0x0068:
            com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$handleDeviceList$$inlined$sortedBy$1 r0 = new com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel$handleDeviceList$$inlined$sortedBy$1
            r0.<init>()
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.p5(r4, r0)
            if (r4 != 0) goto L_0x0077
        L_0x0073:
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0077:
            java.util.List r4 = r3.removeRepeatDevice(r4)
            r3.originDeviceList = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.camera_detection.viewModel.CameraDetectionViewModel.handleDeviceList(com.tplink.base.entity.wireless.wirelessdata.DeviceListData):void");
    }

    /* access modifiers changed from: private */
    public final ArrayList<CameraDevicesItem> handleLookUpResult(LookupMacVendorResult lookupMacVendorResult) {
        ArrayList<CameraDevicesItem> f10 = this.cameraDeviceList.f();
        kotlin.jvm.internal.f0.m(f10);
        ArrayList<CameraDevicesItem> arrayList = new ArrayList<>();
        Iterator it2 = f10.iterator();
        while (it2.hasNext()) {
            CameraDevicesItem cameraDevicesItem = (CameraDevicesItem) it2.next();
            kotlin.jvm.internal.f0.o(cameraDevicesItem, "cameraItem");
            updateTerminalItem(lookupMacVendorResult, cameraDevicesItem);
            arrayList.add(cameraDevicesItem);
        }
        return arrayList;
    }

    private final List<DeviceData> removeRepeatDevice(List<? extends DeviceData> list) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.originDeviceList);
        if (list.isEmpty()) {
            return arrayList;
        }
        for (DeviceData deviceData : list) {
            Iterator<DeviceData> it2 = this.originDeviceList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                DeviceData next = it2.next();
                if (kotlin.jvm.internal.f0.g(next.f45019ip, deviceData.f45019ip)) {
                    updateDeviceDataIfNeed(deviceData, next);
                    arrayList.remove(next);
                    arrayList.add(deviceData);
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                arrayList.add(deviceData);
            }
        }
        return arrayList;
    }

    private final void reportScanResult() {
        ArrayList<CameraDevicesItem> f10 = this.cameraDeviceList.f();
        kotlin.jvm.internal.f0.m(f10);
        int size = f10.size();
        ArrayList<CameraDevicesItem> f11 = this.cameraDeviceList.f();
        kotlin.jvm.internal.f0.m(f11);
        int i10 = 0;
        int i11 = 0;
        for (CameraDevicesItem cameraDevicesItem : f11) {
            String name = cameraDevicesItem.getName();
            if ((name == null || name.length() == 0) || kotlin.jvm.internal.f0.g(cameraDevicesItem.getName(), "Generic")) {
                i11++;
            } else {
                i10++;
            }
        }
        sk.c.k().v(a.b.f66003i, "ActionScanSucceeded", new Gson().z(new GAScanDeviceResult(size, i10, i11, (int) (System.currentTimeMillis() - this.startTime))));
    }

    private final void updateDeviceDataIfNeed(DeviceData deviceData, DeviceData deviceData2) {
        String str = deviceData2.name;
        boolean z10 = false;
        if (!(str == null || str.length() == 0)) {
            deviceData.name = deviceData2.name;
        }
        int i10 = deviceData2.deviceType;
        if (i10 != 0) {
            deviceData.deviceType = i10;
        }
        String vendor = deviceData2.getVendor();
        if (vendor == null || vendor.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            deviceData.setVendor(deviceData2.getVendor());
        }
    }

    private final void updateDeviceFoundStr() {
        String str;
        int i10;
        int i11;
        f0<String> f0Var = this.deviceFoundStr;
        Boolean f10 = this.isScanning.f();
        kotlin.jvm.internal.f0.m(f10);
        int i12 = 1;
        if (f10.booleanValue()) {
            ArrayList<CameraDevicesItem> f11 = this.cameraDeviceList.f();
            kotlin.jvm.internal.f0.m(f11);
            int size = f11.size();
            if (size == 0) {
                i10 = c.r.tools_camera_detection_detecting;
            } else if (size != 1) {
                i11 = c.r.tools_camera_detection_cameras_found;
            } else {
                i10 = c.r.tools_camera_detection_one_found;
            }
            str = getString(i10);
            f0Var.q(str);
        }
        ArrayList<CameraDevicesItem> f12 = this.cameraDeviceList.f();
        kotlin.jvm.internal.f0.m(f12);
        int size2 = f12.size();
        if (size2 == 0) {
            i10 = c.r.tools_camera_detection_no_camera_found;
            str = getString(i10);
            f0Var.q(str);
        } else if (size2 != 1) {
            i11 = c.r.tools_camera_detection_done_found_tip;
        } else {
            i11 = c.r.tools_camera_detection_done_one_found_tip;
            str = getString(i11, i12);
            f0Var.q(str);
        }
        ArrayList<CameraDevicesItem> f13 = this.cameraDeviceList.f();
        kotlin.jvm.internal.f0.m(f13);
        i12 = f13.size();
        str = getString(i11, i12);
        f0Var.q(str);
    }

    private final void updateDeviceVendor(List<String> list) {
        if (!list.isEmpty()) {
            launchOnlyResult(new CameraDetectionViewModel$updateDeviceVendor$1(this, list, (kotlin.coroutines.c<? super CameraDetectionViewModel$updateDeviceVendor$1>) null), new CameraDetectionViewModel$updateDeviceVendor$2(this), CameraDetectionViewModel$updateDeviceVendor$3.INSTANCE, CameraDetectionViewModel$updateDeviceVendor$4.INSTANCE, false);
        }
    }

    private final void updateTerminalItem(LookupMacVendorResult lookupMacVendorResult, CameraDevicesItem cameraDevicesItem) {
        String string = getString(c.r.tools_unknown);
        String queryMac = getQueryMac(cameraDevicesItem.getMac());
        for (MacVendorBean next : lookupMacVendorResult.getVendors()) {
            if (kotlin.jvm.internal.f0.g(next.getOui(), queryMac)) {
                String vendor = next.getVendor();
                boolean z10 = false;
                if (!(vendor == null || vendor.length() == 0)) {
                    cameraDevicesItem.setBrand(next.getVendor());
                }
                String brand = cameraDevicesItem.getBrand();
                if (brand == null || brand.length() == 0) {
                    cameraDevicesItem.setBrand(string);
                }
                String name = cameraDevicesItem.getName();
                if (name == null || name.length() == 0) {
                    cameraDevicesItem.setName(cameraDevicesItem.getBrand());
                }
                String brand2 = cameraDevicesItem.getBrand();
                if (brand2 != null && u.s2(brand2, "TP-LINK", true)) {
                    z10 = true;
                }
                if (z10) {
                    cameraDevicesItem.setBrand("TP-Link");
                    return;
                }
                return;
            }
        }
    }

    @NotNull
    public final f0<ArrayList<CameraDevicesItem>> getCameraDeviceList() {
        return this.cameraDeviceList;
    }

    @NotNull
    public final f0<DeviceListData> getCameraDeviceListLiveData() {
        f0<DeviceListData> suspiciousDeviceListLiveData = this.clientScanRepo.getSuspiciousDeviceListLiveData();
        return suspiciousDeviceListLiveData == null ? new f0<>() : suspiciousDeviceListLiveData;
    }

    @NotNull
    public final f0<String> getDeviceFoundStr() {
        return this.deviceFoundStr;
    }

    @NotNull
    public final f0<Integer> getErrorCodeLiveData() {
        f0<Integer> errorCodeLiveData = this.clientScanRepo.getErrorCodeLiveData();
        return errorCodeLiveData == null ? new f0<>() : errorCodeLiveData;
    }

    @NotNull
    public final f0<Boolean> getPlayScaleAnim() {
        return this.playScaleAnim;
    }

    public final void getSsid(boolean z10) {
        if (!isWiFiConnected(z10)) {
            this.wifiConnectStatus.q(new Pair(Boolean.FALSE, getString(c.r.tools_network_scanner_no_wifi_connected)));
        }
        if (checkPermissionEnable(true)) {
            CoroutineLaunchExtensionKt.m(v0.a(this), new CameraDetectionViewModel$getSsid$1(this, (kotlin.coroutines.c<? super CameraDetectionViewModel$getSsid$1>) null), (gm.l) null, 2, (Object) null);
        } else {
            this.wifiConnectStatus.q(new Pair(Boolean.TRUE, getString(c.r.tools_network_scanner_current_wifi)));
        }
    }

    @NotNull
    public final f0<Pair<Boolean, String>> getWifiConnectStatus() {
        return this.wifiConnectStatus;
    }

    public final void handleGetCameraList(@NotNull DeviceListData deviceListData) {
        kotlin.jvm.internal.f0.p(deviceListData, "cameraList");
        handleDeviceList(deviceListData);
        ArrayList f10 = this.cameraDeviceList.f();
        if (f10 != null) {
            f10.clear();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DeviceData deviceData : this.originDeviceList) {
            if (f.f54087a.b(deviceData)) {
                arrayList.add(convertDeviceData2CameraData(deviceData));
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                for (Object next : arrayList) {
                    if (hashSet.add(((CameraDevicesItem) next).getIp())) {
                        arrayList3.add(next);
                    }
                }
                List unused = CollectionsKt___CollectionsKt.p5(arrayList3, new CameraDetectionViewModel$handleGetCameraList$lambda$2$$inlined$sortedBy$1());
                this.cameraDeviceList.q(arrayList);
                ArrayList<CameraDevicesItem> f11 = this.cameraDeviceList.f();
                kotlin.jvm.internal.f0.m(f11);
                if (f11.size() >= 1) {
                    Boolean f12 = this.playScaleAnim.f();
                    kotlin.jvm.internal.f0.m(f12);
                    if (!f12.booleanValue()) {
                        this.playScaleAnim.q(Boolean.TRUE);
                    }
                }
                String str = deviceData.mac;
                if (str != null && str.length() >= 8) {
                    String str2 = deviceData.mac;
                    kotlin.jvm.internal.f0.o(str2, "it.mac");
                    arrayList2.add(getQueryMac(str2));
                }
            }
        }
        if (deviceListData.progress == 100) {
            updateDeviceVendor(arrayList2);
        }
        updateDeviceFoundStr();
        if (deviceListData.progress == 100) {
            reportScanResult();
        }
    }

    @NotNull
    public final f0<Boolean> isScanning() {
        return this.isScanning;
    }

    public final boolean isWiFiConnected(boolean z10) {
        if (z10) {
            return true;
        }
        return PlatformUtils.x(getApplication()) && PlatformUtils.v(getApplication());
    }

    public final void startDetect(boolean z10) {
        this.startTime = System.currentTimeMillis();
        getCameraList(z10);
    }

    public final void stopDetect() {
        long currentTimeMillis = System.currentTimeMillis() - this.startTime;
        sk.c.k().v(a.b.f66003i, "ActionStop", "{\"time\":" + currentTimeMillis + '}');
        this.isScanning.q(Boolean.FALSE);
        updateDeviceFoundStr();
        this.clientScanRepo.stopSuspiciousDeviceScan();
    }
}
