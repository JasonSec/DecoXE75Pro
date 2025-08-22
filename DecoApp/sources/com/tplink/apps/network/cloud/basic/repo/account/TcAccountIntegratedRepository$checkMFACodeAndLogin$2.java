package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.account.params.CheckMFACodeParams;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003 \u0005*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "accountUrl", "Lio/reactivex/e0;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$checkMFACodeAndLogin$2 extends Lambda implements l<String, e0<? extends CloudResult<LoginV2Result>>> {
    final /* synthetic */ CheckMFACodeParams $params;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$checkMFACodeAndLogin$2(TcAccountIntegratedRepository tcAccountIntegratedRepository, CheckMFACodeParams checkMFACodeParams) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
        this.$params = checkMFACodeParams;
    }

    /* renamed from: a */
    public final e0<? extends CloudResult<LoginV2Result>> invoke(@NotNull String str) {
        f0.p(str, "accountUrl");
        return this.this$0.f43631c.o(str, this.$params);
    }
}
