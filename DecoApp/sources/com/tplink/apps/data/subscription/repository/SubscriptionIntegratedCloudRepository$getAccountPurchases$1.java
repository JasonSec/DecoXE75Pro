package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/android/billingclient/api/Purchase;", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$getAccountPurchases$1 extends Lambda implements l<List<? extends Purchase>, Boolean> {
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$getAccountPurchases$1(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull List<? extends Purchase> list) {
        f0.p(list, "it");
        return Boolean.valueOf(!this.this$0.f29242s);
    }
}
