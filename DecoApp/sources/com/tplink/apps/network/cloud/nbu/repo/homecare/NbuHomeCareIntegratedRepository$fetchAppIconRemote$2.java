package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.AppInfoListResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AppInfoListResult;", "result", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/homecare/AppInfoListResult;)V"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$fetchAppIconRemote$2 extends Lambda implements l<AppInfoListResult, d1> {
    final /* synthetic */ NbuHomeCareIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuHomeCareIntegratedRepository$fetchAppIconRemote$2(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository) {
        super(1);
        this.this$0 = nbuHomeCareIntegratedRepository;
    }

    public final void a(@NotNull AppInfoListResult appInfoListResult) {
        f0.p(appInfoListResult, "result");
        this.this$0.z3(appInfoListResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((AppInfoListResult) obj);
        return d1.f92397a;
    }
}
