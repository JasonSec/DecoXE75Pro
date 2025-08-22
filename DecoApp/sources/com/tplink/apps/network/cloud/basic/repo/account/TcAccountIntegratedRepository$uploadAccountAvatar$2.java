package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import gm.l;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/webservice/result/AccountAvatarResult;", "kotlin.jvm.PlatformType", "result", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/webservice/result/AccountAvatarResult;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$uploadAccountAvatar$2 extends Lambda implements l<CloudResult<AccountAvatarResult>, AccountAvatarResult> {
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$uploadAccountAvatar$2(File file, TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        super(1);
        this.$cacheDir = file;
        this.this$0 = tcAccountIntegratedRepository;
    }

    /* renamed from: a */
    public final AccountAvatarResult invoke(@NotNull CloudResult<AccountAvatarResult> cloudResult) {
        f0.p(cloudResult, "result");
        File file = this.$cacheDir;
        if (file != null) {
            TcAccountIntegratedRepository tcAccountIntegratedRepository = this.this$0;
            AccountAvatarResult result = cloudResult.getResult();
            f0.o(result, "result.result");
            tcAccountIntegratedRepository.y4(result, file);
        }
        return cloudResult.getResult();
    }
}
