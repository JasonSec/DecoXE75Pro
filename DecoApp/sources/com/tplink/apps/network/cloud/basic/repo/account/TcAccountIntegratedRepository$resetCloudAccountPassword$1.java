package com.tplink.apps.network.cloud.basic.repo.account;

import com.tplink.cloud.bean.account.params.CloudUserEmailParams;
import com.tplink.cloud.bean.account.result.AccountStatusAndUrlResult;
import com.tplink.cloud.bean.common.CloudResult;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003 \u0005*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/cloud/bean/account/result/AccountStatusAndUrlResult;", "it", "Lio/reactivex/e0;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/cloud/bean/account/result/AccountStatusAndUrlResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TcAccountIntegratedRepository$resetCloudAccountPassword$1 extends Lambda implements l<AccountStatusAndUrlResult, e0<? extends CloudResult<Void>>> {
    final /* synthetic */ String $email;
    final /* synthetic */ String $locale;
    final /* synthetic */ TcAccountIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TcAccountIntegratedRepository$resetCloudAccountPassword$1(TcAccountIntegratedRepository tcAccountIntegratedRepository, String str, String str2) {
        super(1);
        this.this$0 = tcAccountIntegratedRepository;
        this.$email = str;
        this.$locale = str2;
    }

    /* renamed from: a */
    public final e0<? extends CloudResult<Void>> invoke(@NotNull AccountStatusAndUrlResult accountStatusAndUrlResult) {
        f0.p(accountStatusAndUrlResult, "it");
        return this.this$0.f43631c.s(this.this$0.mAccountContext.g(), new CloudUserEmailParams(this.$email, this.$locale));
    }
}
