package com.tplink.base.util.wireless.tdp.bean;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pe.i;
import pe.k;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/TDPTaskMetadata;", "", "Lcom/tplink/base/util/wireless/tdp/bean/TDPGenericDevice;", "T", "", "Lpe/i;", "tdpDevices", "", "", "filterTDPDevices", "Lpe/k;", "tdpParams", "Lpe/k;", "getTdpParams", "()Lpe/k;", "<init>", "(Lpe/k;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class TDPTaskMetadata {
    @NotNull
    private final k tdpParams;

    public TDPTaskMetadata(@NotNull k kVar) {
        f0.p(kVar, "tdpParams");
        this.tdpParams = kVar;
    }

    @NotNull
    public final <T extends TDPGenericDevice> Map<String, T> filterTDPDevices(@NotNull List<? extends i> list) {
        f0.p(list, "tdpDevices");
        HashMap hashMap = new HashMap();
        for (i iVar : list) {
            if (iVar instanceof TDPGenericDevice) {
                TDPGenericDevice tDPGenericDevice = (TDPGenericDevice) iVar;
                String deviceId = tDPGenericDevice.getDeviceId();
                boolean z10 = true;
                if (deviceId.length() == 0) {
                    if (tDPGenericDevice.getMac().length() > 0) {
                        if (tDPGenericDevice.getIp().length() > 0) {
                            tDPGenericDevice.setDeviceId(tDPGenericDevice.getMac());
                            deviceId = tDPGenericDevice.getMac();
                        }
                    }
                    deviceId = "";
                }
                if (deviceId.length() != 0) {
                    z10 = false;
                }
                if (!z10) {
                    hashMap.put(deviceId, tDPGenericDevice);
                }
            }
        }
        return hashMap;
    }

    @NotNull
    public final k getTdpParams() {
        return this.tdpParams;
    }
}
