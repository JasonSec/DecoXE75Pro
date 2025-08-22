package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.result.DeviceUnbindFeatureResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceUnbindFeatureResult;", "kotlin.jvm.PlatformType", "it", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/device/result/DeviceUnbindFeatureResult;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$unbindDeviceListWithFeatureInfo$1 extends Lambda implements l<CloudResult<DeviceUnbindFeatureResult>, DeviceUnbindFeatureResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcDeviceIntegratedRepository$unbindDeviceListWithFeatureInfo$1 f43763a = new TcDeviceIntegratedRepository$unbindDeviceListWithFeatureInfo$1();

    TcDeviceIntegratedRepository$unbindDeviceListWithFeatureInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final DeviceUnbindFeatureResult invoke(@NotNull CloudResult<DeviceUnbindFeatureResult> cloudResult) {
        f0.p(cloudResult, "it");
        return cloudResult.getResult();
    }
}
