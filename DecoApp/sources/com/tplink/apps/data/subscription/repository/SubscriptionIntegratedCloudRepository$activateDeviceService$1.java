package com.tplink.apps.data.subscription.repository;

import com.tplink.nbu.bean.billing.SubscriptionResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/billing/SubscriptionResult;", "result", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/billing/SubscriptionResult;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$activateDeviceService$1 extends Lambda implements l<SubscriptionResult, Integer> {
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$activateDeviceService$1(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final Integer invoke(@NotNull SubscriptionResult subscriptionResult) {
        f0.p(subscriptionResult, "result");
        int w02 = this.this$0.i1(subscriptionResult);
        this.this$0.K0(w02);
        return Integer.valueOf(w02);
    }
}
