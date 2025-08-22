package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.account.result.RegisterV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/account/result/RegisterV2Result;", "cloudResult", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/account/result/RegisterV2Result;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$registerCloudAccount$3 extends Lambda implements l<CloudResult<RegisterV2Result>, RegisterV2Result> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcAccountIntegratedRepository$registerCloudAccount$3 f43638a = new TcAccountIntegratedRepository$registerCloudAccount$3();

    TcAccountIntegratedRepository$registerCloudAccount$3() {
        super(1);
    }

    /* renamed from: a */
    public final RegisterV2Result invoke(@NotNull CloudResult<RegisterV2Result> cloudResult) {
        f0.p(cloudResult, "cloudResult");
        return cloudResult.getResult();
    }
}
