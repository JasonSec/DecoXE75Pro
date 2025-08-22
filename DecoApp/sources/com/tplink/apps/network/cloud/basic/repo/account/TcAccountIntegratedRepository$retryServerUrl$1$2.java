package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.common.CloudBusinessResult;
import com.tplink.cloud.define.CloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Lcom/tplink/cloud/bean/common/CloudBusinessResult;", "throwable", "", "invoke", "(Ljava/lang/Throwable;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class TcAccountIntegratedRepository$retryServerUrl$1$2 extends Lambda implements l<Throwable, Boolean> {
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$retryServerUrl$1$2(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
    }

    @NotNull
    public final Boolean invoke(@NotNull Throwable th2) {
        CloudBusinessResult cloudBusinessResult;
        f0.p(th2, "throwable");
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            if (!(cloudException.getErrCode() != -20212 || (cloudBusinessResult = (CloudBusinessResult) b.a().n(cloudException.getMsg(), CloudBusinessResult.class)) == null || cloudBusinessResult.getAppServerUrl() == null)) {
                this.this$0.mAccountContext.m(cloudBusinessResult.getAppServerUrl());
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
