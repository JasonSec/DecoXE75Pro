package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.result.DeviceUserListResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceUserListResult;", "it", "", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TcDeviceIntegratedRepository$getDeviceUserNameList$1 extends Lambda implements l<CloudResult<DeviceUserListResult>, String> {
    final /* synthetic */ String $deviceId;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcDeviceIntegratedRepository$getDeviceUserNameList$1(String str) {
        super(1);
        this.$deviceId = str;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke(@NotNull CloudResult<DeviceUserListResult> cloudResult) {
        f0.p(cloudResult, "it");
        return this.$deviceId;
    }
}
