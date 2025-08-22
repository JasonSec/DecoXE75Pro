package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/android/billingclient/api/Purchase;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/android/billingclient/api/Purchase;)V"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$billAccountProduct$1 extends Lambda implements l<Purchase, d1> {
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$billAccountProduct$1(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
    }

    public final void a(Purchase purchase) {
        this.this$0.f29242s = true;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Purchase) obj);
        return d1.f92397a;
    }
}
