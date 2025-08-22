package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.model.f;
import com.tplink.tpm5.component.smart.client.repository.bo.result.MatterCompleteBean;
import com.tplink.tpm5.component.smart.client.repository.bo.result.MatterFetchCompleteResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003¨\u0006\u0006"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterFetchCompleteResult;", "Lcom/tplink/apps/data/iot/onboarding/model/f;", "b", "Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterCompleteBean;", "Lcom/tplink/apps/data/iot/onboarding/model/f$a;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class a0 {
    @NotNull
    public static final f.a a(@NotNull MatterCompleteBean matterCompleteBean) {
        f0.p(matterCompleteBean, "<this>");
        return new f.a(matterCompleteBean.getTypeName(), matterCompleteBean.getVendor(), matterCompleteBean.getVendorId(), matterCompleteBean.getProductId(), matterCompleteBean.getMac());
    }

    @NotNull
    public static final f b(@NotNull MatterFetchCompleteResult matterFetchCompleteResult) {
        f0.p(matterFetchCompleteResult, "<this>");
        String matterIotNodeId = matterFetchCompleteResult.getMatterIotNodeId();
        String state = matterFetchCompleteResult.getState();
        int innerErrorCode = matterFetchCompleteResult.getInnerErrorCode();
        MatterCompleteBean iotClient = matterFetchCompleteResult.getIotClient();
        return new f(matterIotNodeId, state, innerErrorCode, iotClient != null ? a(iotClient) : null);
    }
}
