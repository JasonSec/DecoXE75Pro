package com.tplink.apps.network.cloud.basic.repo.account;

import android.util.Pair;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.AppServiceUrlBean;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/webservice/result/AppServiceUrlListResult;", "kotlin.jvm.PlatformType", "result", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Lcom/tplink/cloud/bean/webservice/result/AppServiceUrlListResult;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$refreshIsolationDomainUrl$1 extends Lambda implements l<CloudResult<AppServiceUrlListResult>, AppServiceUrlListResult> {
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$refreshIsolationDomainUrl$1(TcAccountIntegratedRepository tcAccountIntegratedRepository) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
    }

    /* renamed from: a */
    public final AppServiceUrlListResult invoke(@NotNull CloudResult<AppServiceUrlListResult> cloudResult) {
        f0.p(cloudResult, "result");
        if (cloudResult.getErrorCode() == 0) {
            for (AppServiceUrlBean next : cloudResult.getResult().getServiceList()) {
                if (f0.g("0", next.getErrorCode())) {
                    this.this$0.mAccountContext.n(next.getServiceId(), new Pair(next.getServiceUrl(), Long.valueOf(System.currentTimeMillis() + ((long) 86400000))));
                }
            }
            TcAccountIntegratedRepository tcAccountIntegratedRepository = this.this$0;
            tcAccountIntegratedRepository.s4(tcAccountIntegratedRepository.mAccountContext.d());
        }
        return cloudResult.getResult();
    }
}
