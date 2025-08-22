package com.tplink.apps.data.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisioneeInfoResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2ProvisioneeListResult;
import gm.l;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a.\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006 \u0002*\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/device/result/DeviceTSSV2ProvisioneeListResult;", "kotlin.jvm.PlatformType", "cloudResult", "", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Ljava/util/Map;"}, k = 3, mv = {1, 7, 1})
final class TssCloudIntegratedRepository$getCloudTssDevices$1 extends Lambda implements l<CloudResult<DeviceTSSV2ProvisioneeListResult>, Map<String, List<TssDeviceBean>>> {
    final /* synthetic */ TssCloudIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssCloudIntegratedRepository$getCloudTssDevices$1(TssCloudIntegratedRepository tssCloudIntegratedRepository) {
        super(1);
        this.this$0 = tssCloudIntegratedRepository;
    }

    /* renamed from: a */
    public final Map<String, List<TssDeviceBean>> invoke(@NotNull CloudResult<DeviceTSSV2ProvisioneeListResult> cloudResult) {
        f0.p(cloudResult, "cloudResult");
        HashMap hashMap = new HashMap();
        if (cloudResult.getResult() != null) {
            Collection provisionees = cloudResult.getResult().getProvisionees();
            if (!(provisionees == null || provisionees.isEmpty())) {
                TssCloudIntegratedRepository tssCloudIntegratedRepository = this.this$0;
                List<DeviceTSSV2ProvisioneeInfoResult> provisionees2 = cloudResult.getResult().getProvisionees();
                f0.o(provisionees2, "cloudResult.result.provisionees");
                tssCloudIntegratedRepository.I(provisionees2, hashMap);
            }
        }
        return hashMap;
    }
}
