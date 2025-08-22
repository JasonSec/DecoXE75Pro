package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.cloud.bean.account.result.CloudUserResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import sk.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/cloud/bean/account/result/CloudUserResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/cloud/bean/account/result/CloudUserResult;)V"}, k = 3, mv = {1, 7, 1})
final class TCAccountRepository$getAccountInfo$1 extends Lambda implements l<CloudUserResult, d1> {
    final /* synthetic */ TCAccountRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TCAccountRepository$getAccountInfo$1(TCAccountRepository tCAccountRepository) {
        super(1);
        this.this$0 = tCAccountRepository;
    }

    public final void a(CloudUserResult cloudUserResult) {
        c.k().q(this.this$0.mAccountContext.d().getCloudUserName(), this.this$0.mAccountContext.d().getAccountId());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((CloudUserResult) obj);
        return d1.f92397a;
    }
}
