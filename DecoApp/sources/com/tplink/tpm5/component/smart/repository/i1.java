package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import com.tplink.apps.network.tdp.bean.EncryptScheme;
import com.tplink.libtpnetwork.IoTNetwork.common.ALIoTDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTDeviceContext;", "Lcom/tplink/apps/network/tapo/TPIoTDeviceContext;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class i1 {
    @NotNull
    public static final TPIoTDeviceContext a(@NotNull com.tplink.libtpnetwork.IoTNetwork.TPIoTDeviceContext tPIoTDeviceContext) {
        f0.p(tPIoTDeviceContext, "<this>");
        ALIoTDevice ioTDevice = tPIoTDeviceContext.getIoTDevice();
        String deviceIdMD5 = tPIoTDeviceContext.getDeviceIdMD5();
        d accountContext = tPIoTDeviceContext.getAccountContext();
        String deviceId = ioTDevice.getTDPIoTDevice().getDeviceId();
        String ip2 = ioTDevice.getIp();
        int httpPort = ioTDevice.getTDPIoTDevice().getHttpPort();
        EncryptScheme encryptScheme = ioTDevice.getTDPIoTDevice().getEncryptScheme();
        return new TPIoTDeviceContext(deviceIdMD5, accountContext, deviceId, ip2, httpPort, String.valueOf(encryptScheme != null ? encryptScheme.getEncryptType() : null), ioTDevice.getMac(), ioTDevice.getTDPIoTDevice().isFactoryDefault());
    }
}
