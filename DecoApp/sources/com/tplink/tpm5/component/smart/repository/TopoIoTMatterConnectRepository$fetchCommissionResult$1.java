package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.model.f;
import com.tplink.tpm5.component.smart.client.repository.bo.result.MatterFetchCompleteResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterFetchCompleteResult;", "it", "Lcom/tplink/apps/data/iot/onboarding/model/f;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/smart/client/repository/bo/result/MatterFetchCompleteResult;)Lcom/tplink/apps/data/iot/onboarding/model/f;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTMatterConnectRepository$fetchCommissionResult$1 extends Lambda implements l<MatterFetchCompleteResult, f> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIoTMatterConnectRepository$fetchCommissionResult$1 f79184a = new TopoIoTMatterConnectRepository$fetchCommissionResult$1();

    TopoIoTMatterConnectRepository$fetchCommissionResult$1() {
        super(1);
    }

    /* renamed from: a */
    public final f invoke(@NotNull MatterFetchCompleteResult matterFetchCompleteResult) {
        f0.p(matterFetchCompleteResult, "it");
        return a0.b(matterFetchCompleteResult);
    }
}
