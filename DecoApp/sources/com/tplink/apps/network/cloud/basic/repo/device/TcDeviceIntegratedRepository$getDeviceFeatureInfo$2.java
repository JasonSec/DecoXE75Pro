package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.cloud.bean.device.result.DeviceFeatureResult;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;", "it", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceFeatureInfo$2 extends Lambda implements l<DeviceFeatureResult, List<TCGenericDevice>> {
    final /* synthetic */ List<TCGenericDevice> $deviceList;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getDeviceFeatureInfo$2(TcDeviceIntegratedRepository tcDeviceIntegratedRepository, List<TCGenericDevice> list) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
        this.$deviceList = list;
    }

    /* renamed from: a */
    public final List<TCGenericDevice> invoke(@NotNull DeviceFeatureResult deviceFeatureResult) {
        f0.p(deviceFeatureResult, "it");
        return this.this$0.j4(this.$deviceList, deviceFeatureResult);
    }
}
