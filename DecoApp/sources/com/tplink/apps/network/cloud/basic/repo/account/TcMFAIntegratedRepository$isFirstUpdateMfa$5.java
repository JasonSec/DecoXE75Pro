package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/mfa/result/MfaResult;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcMFAIntegratedRepository$isFirstUpdateMfa$5 extends Lambda implements l<Boolean, e0<? extends CloudResult<MfaResult>>> {
    final /* synthetic */ TcMFAIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcMFAIntegratedRepository$isFirstUpdateMfa$5(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        super(1);
        this.this$0 = tcMFAIntegratedRepository;
    }

    /* renamed from: a */
    public final e0<? extends CloudResult<MfaResult>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        return this.this$0.H();
    }
}
