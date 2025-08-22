package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.result.DeviceOwnerInfoResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceOwnerInfoResult;", "kotlin.jvm.PlatformType", "it", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/device/result/DeviceOwnerInfoResult;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceOwnerInfo$1 extends Lambda implements l<CloudResult<DeviceOwnerInfoResult>, DeviceOwnerInfoResult> {
    final /* synthetic */ String $deviceId;
    final /* synthetic */ TcDeviceIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getDeviceOwnerInfo$1(TcDeviceIntegratedRepository tcDeviceIntegratedRepository, String str) {
        super(1);
        this.this$0 = tcDeviceIntegratedRepository;
        this.$deviceId = str;
    }

    /* renamed from: a */
    public final DeviceOwnerInfoResult invoke(@NotNull CloudResult<DeviceOwnerInfoResult> cloudResult) {
        f0.p(cloudResult, "it");
        this.this$0.l4(this.$deviceId, cloudResult.getResult());
        return cloudResult.getResult();
    }
}
