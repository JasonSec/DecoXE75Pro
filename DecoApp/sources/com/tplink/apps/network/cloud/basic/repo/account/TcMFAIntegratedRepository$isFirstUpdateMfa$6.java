package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/mfa/result/MfaResult;", "result", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/common/CloudResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$isFirstUpdateMfa$6 extends Lambda implements l<CloudResult<MfaResult>, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TcMFAIntegratedRepository$isFirstUpdateMfa$6 f43658a = new TcMFAIntegratedRepository$isFirstUpdateMfa$6();

    TcMFAIntegratedRepository$isFirstUpdateMfa$6() {
        super(1);
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull CloudResult<MfaResult> cloudResult) {
        boolean z10;
        f0.p(cloudResult, "result");
        if (cloudResult.getResult() != null) {
            Boolean bool = Boolean.TRUE;
            MfaResult result = cloudResult.getResult();
            f0.m(result);
            if (f0.g(bool, result.getMfaFeatureEnabled())) {
                z10 = false;
                return Boolean.valueOf(z10);
            }
        }
        z10 = true;
        return Boolean.valueOf(z10);
    }
}
