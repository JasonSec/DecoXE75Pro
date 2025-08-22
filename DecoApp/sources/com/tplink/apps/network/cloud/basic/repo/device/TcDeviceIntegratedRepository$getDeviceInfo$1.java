package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "obj", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceInfo$1 extends Lambda implements l<CloudResult<DeviceInfoResult>, DeviceInfoResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcDeviceIntegratedRepository$getDeviceInfo$1 f43758a = new TcDeviceIntegratedRepository$getDeviceInfo$1();

    TcDeviceIntegratedRepository$getDeviceInfo$1() {
        super(1);
    }

    /* renamed from: a */
    public final DeviceInfoResult invoke(@NotNull CloudResult<DeviceInfoResult> cloudResult) {
        f0.p(cloudResult, "obj");
        return cloudResult.getResult();
    }
}
