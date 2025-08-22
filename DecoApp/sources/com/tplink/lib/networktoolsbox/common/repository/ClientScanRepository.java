package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import androidx.lifecycle.f0;
import com.tplink.base.entity.wireless.wirelessdata.DeviceListData;
import com.tplink.base.lib.b;
import com.tplink.base.module.w;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J#\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\b\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u0002H\u0016R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/repository/ClientScanRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/Repository;", "Lkotlin/d1;", "startScan", "stopScan", "startSuspiciousDeviceScan", "stopSuspiciousDeviceScan", "Landroid/content/Context;", "context", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "getWifiData", "(Landroid/content/Context;Lkotlin/coroutines/c;)Ljava/lang/Object;", "clear", "Lcom/tplink/base/module/w;", "wirelessModule", "Lcom/tplink/base/module/w;", "Landroidx/lifecycle/f0;", "Lcom/tplink/base/entity/wireless/wirelessdata/DeviceListData;", "deviceListLiveData", "Landroidx/lifecycle/f0;", "getDeviceListLiveData", "()Landroidx/lifecycle/f0;", "setDeviceListLiveData", "(Landroidx/lifecycle/f0;)V", "", "errorCodeLiveData", "getErrorCodeLiveData", "setErrorCodeLiveData", "suspiciousDeviceListLiveData", "getSuspiciousDeviceListLiveData", "setSuspiciousDeviceListLiveData", "<init>", "(Landroid/content/Context;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ClientScanRepository implements Repository {
    @Nullable
    private f0<DeviceListData> deviceListLiveData;
    @Nullable
    private f0<Integer> errorCodeLiveData;
    @Nullable
    private f0<DeviceListData> suspiciousDeviceListLiveData;
    @Nullable
    private w wirelessModule;

    public ClientScanRepository(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        w wVar = new w(context);
        this.wirelessModule = wVar;
        this.deviceListLiveData = wVar.q();
        w wVar2 = this.wirelessModule;
        b<DeviceListData> bVar = null;
        this.errorCodeLiveData = wVar2 != null ? wVar2.o() : null;
        w wVar3 = this.wirelessModule;
        this.suspiciousDeviceListLiveData = wVar3 != null ? wVar3.r() : bVar;
    }

    public void clear() {
        throw new NotImplementedError("An operation is not implemented: " + "Not yet implemented");
    }

    @Nullable
    public final f0<DeviceListData> getDeviceListLiveData() {
        return this.deviceListLiveData;
    }

    @Nullable
    public final f0<Integer> getErrorCodeLiveData() {
        return this.errorCodeLiveData;
    }

    @Nullable
    public final f0<DeviceListData> getSuspiciousDeviceListLiveData() {
        return this.suspiciousDeviceListLiveData;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    @android.annotation.SuppressLint({"NewApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object getWifiData(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super com.tplink.lib.networktoolsbox.common.model.GeneralResponse<com.tplink.base.entity.wireless.wirelessdata.WiFiData>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$1 r0 = (com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$1 r0 = new com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.d0.n(r7)
            goto L_0x0047
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            kotlin.d0.n(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$data$1 r2 = new com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository$getWifiData$data$1
            r4 = 0
            r2.<init>(r6, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L_0x0047
            return r1
        L_0x0047:
            com.tplink.base.entity.wireless.wirelessdata.WiFiData r7 = (com.tplink.base.entity.wireless.wirelessdata.WiFiData) r7
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r6 = new com.tplink.lib.networktoolsbox.common.model.GeneralResponse
            r6.<init>()
            com.tplink.lib.networktoolsbox.common.model.GeneralResponse r6 = r6.getDefaultNullableResponse(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.repository.ClientScanRepository.getWifiData(android.content.Context, kotlin.coroutines.c):java.lang.Object");
    }

    public final void setDeviceListLiveData(@Nullable f0<DeviceListData> f0Var) {
        this.deviceListLiveData = f0Var;
    }

    public final void setErrorCodeLiveData(@Nullable f0<Integer> f0Var) {
        this.errorCodeLiveData = f0Var;
    }

    public final void setSuspiciousDeviceListLiveData(@Nullable f0<DeviceListData> f0Var) {
        this.suspiciousDeviceListLiveData = f0Var;
    }

    public final void startScan() {
        w wVar = this.wirelessModule;
        if (wVar != null) {
            wVar.N();
        }
    }

    public final void startSuspiciousDeviceScan() {
        w wVar = this.wirelessModule;
        if (wVar != null) {
            wVar.O();
        }
    }

    public final void stopScan() {
        w wVar = this.wirelessModule;
        if (wVar != null) {
            wVar.W();
        }
    }

    public final void stopSuspiciousDeviceScan() {
        w wVar = this.wirelessModule;
        if (wVar != null) {
            wVar.X();
        }
    }
}
