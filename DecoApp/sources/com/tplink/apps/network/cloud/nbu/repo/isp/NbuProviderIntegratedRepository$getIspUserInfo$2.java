package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.nbu.bean.provider.LoginResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/provider/LoginResult;", "kotlin.jvm.PlatformType", "loginResult", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/provider/LoginResult;)V"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$getIspUserInfo$2 extends Lambda implements l<LoginResult, d1> {
    final /* synthetic */ NbuProviderIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuProviderIntegratedRepository$getIspUserInfo$2(NbuProviderIntegratedRepository nbuProviderIntegratedRepository) {
        super(1);
        this.this$0 = nbuProviderIntegratedRepository;
    }

    public final void a(LoginResult loginResult) {
        NbuProviderIntegratedRepository nbuProviderIntegratedRepository = this.this$0;
        String cloudUserName = nbuProviderIntegratedRepository.mAccountContext.d().getCloudUserName();
        f0.o(cloudUserName, "mAccountContext.account.cloudUserName");
        String password = this.this$0.mAccountContext.d().getPassword();
        f0.o(password, "mAccountContext.account.password");
        f0.o(loginResult, "loginResult");
        nbuProviderIntegratedRepository.L3(cloudUserName, password, loginResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((LoginResult) obj);
        return d1.f92397a;
    }
}
