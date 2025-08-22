package com.tplink.apps.network.cloud.nbu.repo.abtest;

import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import com.tplink.nbu.bean.abtest.AbTestResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import rd.b;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/abtest/AbTestResult;", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "abTestInfoResult", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/abtest/AbTestResult;)V"}, k = 3, mv = {1, 7, 1})
final class NbuAbTestIntegratedRepository$getABTestTaskInfo$1 extends Lambda implements l<AbTestResult<AbTestInfoResult>, d1> {
    final /* synthetic */ NbuAbTestIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuAbTestIntegratedRepository$getABTestTaskInfo$1(NbuAbTestIntegratedRepository nbuAbTestIntegratedRepository) {
        super(1);
        this.this$0 = nbuAbTestIntegratedRepository;
    }

    public final void a(@NotNull AbTestResult<AbTestInfoResult> abTestResult) {
        f0.p(abTestResult, "abTestInfoResult");
        NbuAbTestIntegratedRepository nbuAbTestIntegratedRepository = this.this$0;
        AbTestInfoResult result = abTestResult.getResult();
        nbuAbTestIntegratedRepository.f43839g = result != null ? result.getNewToken() : null;
        if (abTestResult.getResult() != null) {
            NbuAbTestIntegratedRepository nbuAbTestIntegratedRepository2 = this.this$0;
            nbuAbTestIntegratedRepository2.I2(nbuAbTestIntegratedRepository2.mAccountContext.d().getAccountId() + NbuAbTestIntegratedRepository.f43834n, b.a().z(abTestResult));
            nbuAbTestIntegratedRepository2.f43841i = abTestResult.getResult();
            nbuAbTestIntegratedRepository2.f43838f.n(nbuAbTestIntegratedRepository2.f43841i);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((AbTestResult) obj);
        return d1.f92397a;
    }
}
