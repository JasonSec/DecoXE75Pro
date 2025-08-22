package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.result.DeviceWebTokenResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceWebTokenResult;", "result", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceWebToken$1 extends Lambda implements l<CloudResult<DeviceWebTokenResult>, String> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcDeviceIntegratedRepository$getDeviceWebToken$1 f43762a = new TcDeviceIntegratedRepository$getDeviceWebToken$1();

    TcDeviceIntegratedRepository$getDeviceWebToken$1() {
        super(1);
    }

    /* renamed from: a */
    public final String invoke(@NotNull CloudResult<DeviceWebTokenResult> cloudResult) {
        f0.p(cloudResult, "result");
        return cloudResult.getResult().getWebToken();
    }
}
