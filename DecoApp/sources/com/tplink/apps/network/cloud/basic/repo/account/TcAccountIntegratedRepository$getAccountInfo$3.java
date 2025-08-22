package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.account.result.CloudUserResult;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/account/result/CloudUserResult;", "kotlin.jvm.PlatformType", "result", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/account/result/CloudUserResult;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$getAccountInfo$3 extends Lambda implements l<CloudResult<CloudUserResult>, CloudUserResult> {
    final /* synthetic */ String $cloudUserName;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$getAccountInfo$3(TcAccountIntegratedRepository tcAccountIntegratedRepository, String str) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
        this.$cloudUserName = str;
    }

    /* renamed from: a */
    public final CloudUserResult invoke(@NotNull CloudResult<CloudUserResult> cloudResult) {
        f0.p(cloudResult, "result");
        if (cloudResult.getErrorCode() == 0) {
            TcAccountIntegratedRepository tcAccountIntegratedRepository = this.this$0;
            String str = this.$cloudUserName;
            CloudUserResult result = cloudResult.getResult();
            f0.o(result, "result.result");
            tcAccountIntegratedRepository.B4(str, result);
            return cloudResult.getResult();
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }
}
