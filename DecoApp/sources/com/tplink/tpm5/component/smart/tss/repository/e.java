package com.tplink.tpm5.component.smart.tss.repository;

import com.tplink.apps.data.tss.model.b;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import com.tplink.tpm5.component.smart.client.repository.bo.IotExposeUtil;
import com.tplink.tpm5.component.smart.client.repository.bo.result.IotTssResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/IotTssResult;", "Lcom/tplink/apps/data/tss/model/b;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class e {
    @NotNull
    public static final b a(@NotNull IotTssResult iotTssResult) {
        f0.p(iotTssResult, "<this>");
        ArrayList arrayList = new ArrayList();
        if (iotTssResult.getIotDevices() != null) {
            for (BaseIotDeviceBean iotDeviceBean : iotTssResult.getIotDevices()) {
                arrayList.add(IotExposeUtil.toIotDeviceBean(iotDeviceBean));
            }
        }
        return new b(iotTssResult.getIotClients(), arrayList, iotTssResult.getWaitTime());
    }
}
