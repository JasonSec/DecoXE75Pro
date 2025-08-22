package com.tplink.apps.network.cloud.nbu.repo.homecare;

import com.tplink.nbu.bean.homecare.AppInfoBean;
import com.tplink.nbu.bean.homecare.AppInfoListResult;
import gm.l;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AppInfoListResult;", "result", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/AppInfoListResult;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$2 extends Lambda implements l<AppInfoListResult, Integer> {
    final /* synthetic */ NbuHomeCareIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$2(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository) {
        super(1);
        this.this$0 = nbuHomeCareIntegratedRepository;
    }

    /* renamed from: a */
    public final Integer invoke(@NotNull AppInfoListResult appInfoListResult) {
        f0.p(appInfoListResult, "result");
        for (AppInfoBean next : appInfoListResult.getAppIconList()) {
            HashMap b32 = this.this$0.f43970h;
            Integer valueOf = Integer.valueOf(next.getAppId());
            f0.o(next, "iconBean");
            b32.put(valueOf, next);
        }
        return appInfoListResult.getVersion();
    }
}
