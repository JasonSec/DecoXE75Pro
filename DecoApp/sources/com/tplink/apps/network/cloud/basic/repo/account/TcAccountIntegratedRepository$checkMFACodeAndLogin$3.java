package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "cloudResult", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/account/result/LoginV2Result;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$checkMFACodeAndLogin$3 extends Lambda implements l<CloudResult<LoginV2Result>, LoginV2Result> {
    final /* synthetic */ String $cloudPassword;
    final /* synthetic */ String $cloudUserName;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$checkMFACodeAndLogin$3(TcAccountIntegratedRepository tcAccountIntegratedRepository, String str, String str2) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
        this.$cloudUserName = str;
        this.$cloudPassword = str2;
    }

    /* renamed from: a */
    public final LoginV2Result invoke(@NotNull CloudResult<LoginV2Result> cloudResult) {
        f0.p(cloudResult, "cloudResult");
        TcAccountIntegratedRepository tcAccountIntegratedRepository = this.this$0;
        String str = this.$cloudUserName;
        String str2 = this.$cloudPassword;
        LoginV2Result result = cloudResult.getResult();
        f0.o(result, "cloudResult.result");
        tcAccountIntegratedRepository.C4(str, str2, result);
        this.this$0.i4();
        return cloudResult.getResult();
    }
}
