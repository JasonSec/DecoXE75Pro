package com.tplink.lib.networktoolsbox.ui.terminal.viewModel;

import android.app.Application;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableInt;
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
import com.tplink.lib.networktoolsbox.common.model.terminal.TerminalItem;
import com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.f;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAScanDeviceResult;
import com.tplink.libtputility.platform.PlatformUtils;
import ec.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.n0;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import up.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010U\u001a\u00020T\u0012\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0016\u0010\u0012\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002J'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0002J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0012\u0010\"\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010%\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001fH\u0002J\u000e\u0010'\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001fJ\u000e\u0010(\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001fJ\u0006\u0010)\u001a\u00020\u0004J\u000e\u0010*\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010+\u001a\u00020\u0004J\b\u0010,\u001a\u00020\u0004H\u0014J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020-J\u0014\u00100\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u000e0\u000e0-J\u0014\u00101\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u001f0\u001f0-J\u0014\u00102\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u001f0\u001f0-J\u0018\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e030-J\u001c\u00105\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a0-R\u0014\u00107\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010<\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u000e0\u000e0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010>\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u001f0\u001f0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010=R\"\u0010?\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u001f0\u001f0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010=R&\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e030-8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010=R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR*\u0010C\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a0-8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010=R\"\u0010D\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bD\u0010F\"\u0004\bG\u0010HR\u0017\u0010J\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010S\u0002\u0004\n\u0002\b\u0019¨\u0006Z"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/terminal/viewModel/TerminalSearchViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceListData;", "deviceListData", "Lkotlin/d1;", "handleDeviceList", "", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceData;", "list", "", "removeRepeatedItem", "item", "oriItem", "updateDeviceDataIfNeed", "", "mac", "getQueryMac", "macList", "updateDeviceVendor", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Lcom/tplink/cloud/bean/tool/result/LookupMacVendorResult;", "getVendorLookUpResponse", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "result", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/common/model/terminal/TerminalItem;", "Lkotlin/collections/ArrayList;", "handleLookUpResult", "deviceData", "updateTerminalItem", "updateDeviceFoundStr", "", "isForSsid", "checkPermissionEnable", "reportScanResult", "data", "isCamera", "convertDeviceData2TerminalItem", "connected", "isWiFiConnected", "getSsid", "startScanClient", "handleGetDeviceList", "stopScanClient", "onCleared", "Landroidx/lifecycle/f0;", "getScanDeviceLiveData", "kotlin.jvm.PlatformType", "getDeviceFoundStrLiveData", "getIsScanningLiveData", "getPlayScaleAnimLiveData", "Lkotlin/Pair;", "getWifiConnectStatusLiveData", "getDeviceListLiveData", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/ClientScanRepository;", "clientScanRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/ClientScanRepository;", "deviceFoundStr", "Landroidx/lifecycle/f0;", "isScanning", "playScaleAnim", "wifiConnectStatus", "originDeviceList", "Ljava/util/List;", "deviceList", "isCameraFound", "Z", "()Z", "setCameraFound", "(Z)V", "Landroidx/databinding/ObservableInt;", "progress", "Landroidx/databinding/ObservableInt;", "getProgress", "()Landroidx/databinding/ObservableInt;", "Lio/reactivex/disposables/a;", "mCompositeDisposable", "Lio/reactivex/disposables/a;", "", "startTime", "J", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class TerminalSearchViewModel extends BaseViewModel {
    /* access modifiers changed from: private */
    @NotNull
    public final ClientScanRepository clientScanRepo = ((ClientScanRepository) getKoin().y().t(n0.d(ClientScanRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final CloudRepository cloudRepo = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final f0<String> deviceFoundStr = new f0<>("");
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<TerminalItem>> deviceList;
    private boolean isCameraFound;
    @NotNull
    private final f0<Boolean> isScanning;
    @NotNull
    private final io.reactivex.disposables.a mCompositeDisposable;
    @NotNull
    private List<DeviceData> originDeviceList;
    @NotNull
    private final f0<Boolean> playScaleAnim;
    @NotNull
    private final ObservableInt progress;
    private long startTime;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Pair<Boolean, String>> wifiConnectStatus;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TerminalSearchViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        Boolean bool = Boolean.FALSE;
        this.isScanning = new f0<>(bool);
        this.playScaleAnim = new f0<>(bool);
        this.wifiConnectStatus = new f0<>();
        this.originDeviceList = new ArrayList();
        f0<ArrayList<TerminalItem>> f0Var = new f0<>();
        this.deviceList = f0Var;
        this.progress = new ObservableInt();
        this.mCompositeDisposable = new io.reactivex.disposables.a();
        f0Var.q(new ArrayList());
    }

    private final boolean checkPermissionEnable(boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return true;
        }
        return (ContextCompat.checkSelfPermission(getApplication(), "android.permission.ACCESS_COARSE_LOCATION") == 0) && (ContextCompat.checkSelfPermission(getApplication(), "android.permission.ACCESS_FINE_LOCATION") == 0);
    }

    private final TerminalItem convertDeviceData2TerminalItem(DeviceData deviceData, boolean z10) {
        String string = getString(c.r.tools_network_scanner_name_generic);
        String string2 = getString(c.r.tools_unknown);
        int i10 = z10 ? 5 : deviceData.deviceType;
        String str = deviceData.f45019ip;
        String str2 = str == null ? string2 : str;
        String str3 = deviceData.mac;
        String str4 = str3 == null ? string2 : str3;
        String str5 = deviceData.name;
        boolean z11 = false;
        if (!(str5 == null || str5.length() == 0)) {
            string = deviceData.name;
        }
        String vendor = deviceData.getVendor();
        if (vendor == null || vendor.length() == 0) {
            z11 = true;
        }
        if (!z11) {
            string2 = deviceData.getVendor();
        }
        return new TerminalItem(str2, str4, string, string2, ExtensionKt.C(this, ClientTypeIconUtils.f53952b.a().c(Integer.valueOf(i10))), i10);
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
            boolean r0 = r9 instanceof com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$getVendorLookUpResponse$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$getVendorLookUpResponse$1 r0 = (com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$getVendorLookUpResponse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$getVendorLookUpResponse$1 r0 = new com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$getVendorLookUpResponse$1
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
            com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel r2 = (com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel) r2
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel.getVendorLookUpResponse(java.util.List, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r4 = r4.deviceList;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007b, code lost:
        if (r4 == null) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void handleDeviceList(com.tplink.base.entity.wireless.wirelessdata.DeviceListData r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x000b
            java.util.HashMap<java.lang.String, com.tplink.base.entity.wireless.wirelessdata.DeviceData> r4 = r4.deviceList
            if (r4 == 0) goto L_0x000b
            java.lang.Object r4 = r4.clone()
            goto L_0x000c
        L_0x000b:
            r4 = 0
        L_0x000c:
            java.util.HashMap r4 = (java.util.HashMap) r4
            if (r4 == 0) goto L_0x007d
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x001d:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x004b
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.tplink.base.entity.wireless.wirelessdata.DeviceData r2 = (com.tplink.base.entity.wireless.wirelessdata.DeviceData) r2
            java.lang.String r2 = r2.f45019ip
            if (r2 == 0) goto L_0x003c
            int r2 = r2.length()
            if (r2 != 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = 0
            goto L_0x003d
        L_0x003c:
            r2 = 1
        L_0x003d:
            if (r2 != 0) goto L_0x001d
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto L_0x001d
        L_0x004b:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r1 = r0.size()
            r4.<init>(r1)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x005c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0072
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.tplink.base.entity.wireless.wirelessdata.DeviceData r1 = (com.tplink.base.entity.wireless.wirelessdata.DeviceData) r1
            r4.add(r1)
            goto L_0x005c
        L_0x0072:
            com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$handleDeviceList$$inlined$sortedBy$1 r0 = new com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel$handleDeviceList$$inlined$sortedBy$1
            r0.<init>()
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.p5(r4, r0)
            if (r4 != 0) goto L_0x0081
        L_0x007d:
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0081:
            java.util.List r4 = r3.removeRepeatedItem(r4)
            r3.originDeviceList = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.terminal.viewModel.TerminalSearchViewModel.handleDeviceList(com.tplink.base.entity.wireless.wirelessdata.DeviceListData):void");
    }

    /* access modifiers changed from: private */
    public final ArrayList<TerminalItem> handleLookUpResult(LookupMacVendorResult lookupMacVendorResult) {
        ArrayList<TerminalItem> f10 = this.deviceList.f();
        kotlin.jvm.internal.f0.m(f10);
        ArrayList<TerminalItem> arrayList = new ArrayList<>();
        Iterator it2 = f10.iterator();
        while (it2.hasNext()) {
            TerminalItem terminalItem = (TerminalItem) it2.next();
            kotlin.jvm.internal.f0.o(terminalItem, "terminalItem");
            updateTerminalItem(lookupMacVendorResult, terminalItem);
            arrayList.add(terminalItem);
        }
        return arrayList;
    }

    private final List<DeviceData> removeRepeatedItem(List<? extends DeviceData> list) {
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
                    if (arrayList.contains(next)) {
                        arrayList.set(arrayList.indexOf(next), deviceData);
                    } else {
                        arrayList.add(deviceData);
                    }
                    z10 = true;
                }
            }
            if (!z10) {
                arrayList.add(deviceData);
            }
        }
        return arrayList;
    }

    private final void reportScanResult(DeviceListData deviceListData) {
        if (deviceListData != null) {
            int size = deviceListData.deviceList.size();
            HashMap<String, DeviceData> hashMap = deviceListData.deviceList;
            kotlin.jvm.internal.f0.o(hashMap, "it.deviceList");
            int i10 = 0;
            int i11 = 0;
            for (Map.Entry next : hashMap.entrySet()) {
                String str = ((DeviceData) next.getValue()).name;
                if (!(str == null || str.length() == 0) || ((DeviceData) next.getValue()).deviceType != 0) {
                    i10++;
                } else {
                    i11++;
                }
            }
            sk.c.k().v(a.b.f66002h, a.C0487a.D, new Gson().z(new GAScanDeviceResult(size, i10, i11, (int) (System.currentTimeMillis() - this.startTime))));
        }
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
        int i10;
        f0<String> f0Var = this.deviceFoundStr;
        Boolean f10 = this.isScanning.f();
        kotlin.jvm.internal.f0.m(f10);
        int i11 = 1;
        if (f10.booleanValue()) {
            ArrayList<TerminalItem> f11 = this.deviceList.f();
            kotlin.jvm.internal.f0.m(f11);
            if (f11.size() == 1) {
                i10 = c.r.tools_network_scanner_device_found_now;
                f0Var.q(getString(i10, i11));
            }
            i10 = c.r.tools_network_scanner_devices_found_now;
        } else {
            ArrayList<TerminalItem> f12 = this.deviceList.f();
            kotlin.jvm.internal.f0.m(f12);
            if (f12.size() == 1) {
                i10 = c.r.tools_network_scanner_device_found;
                f0Var.q(getString(i10, i11));
            }
            i10 = c.r.tools_network_scanner_devices_found;
        }
        ArrayList<TerminalItem> f13 = this.deviceList.f();
        kotlin.jvm.internal.f0.m(f13);
        i11 = f13.size();
        f0Var.q(getString(i10, i11));
    }

    private final void updateDeviceVendor(List<String> list) {
        if (!list.isEmpty()) {
            launchOnlyResult(new TerminalSearchViewModel$updateDeviceVendor$1(this, list, (kotlin.coroutines.c<? super TerminalSearchViewModel$updateDeviceVendor$1>) null), new TerminalSearchViewModel$updateDeviceVendor$2(this), TerminalSearchViewModel$updateDeviceVendor$3.INSTANCE, TerminalSearchViewModel$updateDeviceVendor$4.INSTANCE, false);
        }
    }

    private final void updateTerminalItem(LookupMacVendorResult lookupMacVendorResult, TerminalItem terminalItem) {
        String string = getString(c.r.tools_unknown);
        String queryMac = getQueryMac(terminalItem.getMac());
        for (MacVendorBean next : lookupMacVendorResult.getVendors()) {
            if (kotlin.jvm.internal.f0.g(next.getOui(), queryMac)) {
                String vendor = next.getVendor();
                boolean z10 = false;
                if (!(vendor == null || vendor.length() == 0)) {
                    terminalItem.setBrand(next.getVendor());
                }
                String brand = terminalItem.getBrand();
                if (brand == null || brand.length() == 0) {
                    terminalItem.setBrand(string);
                }
                String name = terminalItem.getName();
                if (name == null || name.length() == 0) {
                    terminalItem.setName(terminalItem.getBrand());
                }
                String brand2 = terminalItem.getBrand();
                if (brand2 != null && u.s2(brand2, "TP-LINK", true)) {
                    z10 = true;
                }
                if (z10) {
                    terminalItem.setBrand("TP-Link");
                    return;
                }
                return;
            }
        }
    }

    @NotNull
    public final f0<String> getDeviceFoundStrLiveData() {
        return this.deviceFoundStr;
    }

    @NotNull
    public final f0<ArrayList<TerminalItem>> getDeviceListLiveData() {
        return this.deviceList;
    }

    @NotNull
    public final f0<Boolean> getIsScanningLiveData() {
        return this.isScanning;
    }

    @NotNull
    public final f0<Boolean> getPlayScaleAnimLiveData() {
        return this.playScaleAnim;
    }

    @NotNull
    public final ObservableInt getProgress() {
        return this.progress;
    }

    @NotNull
    public final f0<DeviceListData> getScanDeviceLiveData() {
        f0<DeviceListData> deviceListLiveData = this.clientScanRepo.getDeviceListLiveData();
        return deviceListLiveData == null ? new f0<>() : deviceListLiveData;
    }

    public final void getSsid(boolean z10) {
        if (!isWiFiConnected(z10)) {
            this.wifiConnectStatus.q(new Pair(Boolean.FALSE, getString(c.r.tools_network_scanner_no_wifi_connected)));
        }
        if (checkPermissionEnable(true)) {
            CoroutineLaunchExtensionKt.m(v0.a(this), new TerminalSearchViewModel$getSsid$1(this, (kotlin.coroutines.c<? super TerminalSearchViewModel$getSsid$1>) null), (gm.l) null, 2, (Object) null);
        } else {
            this.wifiConnectStatus.q(new Pair(Boolean.TRUE, getString(c.r.tools_network_scanner_current_wifi)));
        }
    }

    @NotNull
    public final f0<Pair<Boolean, String>> getWifiConnectStatusLiveData() {
        return this.wifiConnectStatus;
    }

    public final void handleGetDeviceList(@NotNull DeviceListData deviceListData) {
        kotlin.jvm.internal.f0.p(deviceListData, "deviceListData");
        handleDeviceList(deviceListData);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = this.originDeviceList.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            DeviceData deviceData = (DeviceData) it2.next();
            if (f.f54087a.b(deviceData)) {
                this.isCameraFound = true;
            } else {
                z10 = false;
            }
            arrayList2.add(convertDeviceData2TerminalItem(deviceData, z10));
            String str = deviceData.mac;
            if (str != null && str.length() >= 8) {
                String str2 = deviceData.mac;
                kotlin.jvm.internal.f0.o(str2, "it.mac");
                arrayList.add(getQueryMac(str2));
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object next : arrayList2) {
            if (hashSet.add(((TerminalItem) next).getIp())) {
                arrayList3.add(next);
            }
        }
        List unused = CollectionsKt___CollectionsKt.p5(arrayList3, new TerminalSearchViewModel$handleGetDeviceList$$inlined$sortedBy$1());
        this.deviceList.q(arrayList2);
        ArrayList<TerminalItem> f10 = this.deviceList.f();
        kotlin.jvm.internal.f0.m(f10);
        if (f10.size() >= 1) {
            Boolean f11 = this.playScaleAnim.f();
            kotlin.jvm.internal.f0.m(f11);
            if (!f11.booleanValue()) {
                this.playScaleAnim.q(Boolean.TRUE);
            }
        }
        if (deviceListData.progress == 100) {
            updateDeviceVendor(arrayList);
        }
        updateDeviceFoundStr();
        if (deviceListData.progress == 100) {
            reportScanResult(deviceListData);
        }
    }

    public final boolean isCameraFound() {
        return this.isCameraFound;
    }

    public final boolean isWiFiConnected(boolean z10) {
        if (z10) {
            return true;
        }
        return PlatformUtils.x(getApplication()) && PlatformUtils.v(getApplication());
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.mCompositeDisposable.e();
    }

    public final void setCameraFound(boolean z10) {
        this.isCameraFound = z10;
    }

    public final void startScanClient() {
        this.startTime = System.currentTimeMillis();
        this.isScanning.q(Boolean.TRUE);
        this.isCameraFound = false;
        this.clientScanRepo.stopScan();
        this.originDeviceList.clear();
        ArrayList f10 = this.deviceList.f();
        if (f10 != null) {
            f10.clear();
        }
        updateDeviceFoundStr();
        this.clientScanRepo.startScan();
    }

    public final void stopScanClient() {
        Boolean f10 = this.isScanning.f();
        kotlin.jvm.internal.f0.m(f10);
        if (f10.booleanValue()) {
            long currentTimeMillis = System.currentTimeMillis() - this.startTime;
            sk.c.k().v(a.b.f66002h, "ActionStop", "{\"time\":" + currentTimeMillis + '}');
        }
        this.isScanning.q(Boolean.FALSE);
        updateDeviceFoundStr();
        this.clientScanRepo.stopScan();
    }
}
