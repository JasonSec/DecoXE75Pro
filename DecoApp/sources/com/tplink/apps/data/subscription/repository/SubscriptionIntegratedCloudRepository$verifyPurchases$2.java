package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/android/billingclient/api/Purchase;", "purchase", "", "a", "(Lcom/android/billingclient/api/Purchase;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$verifyPurchases$2 extends Lambda implements l<Purchase, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public static final SubscriptionIntegratedCloudRepository$verifyPurchases$2 f29244a = new SubscriptionIntegratedCloudRepository$verifyPurchases$2();

    SubscriptionIntegratedCloudRepository$verifyPurchases$2() {
        super(1);
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke(@NotNull Purchase purchase) {
        f0.p(purchase, "purchase");
        return Boolean.valueOf(!purchase.m());
    }
}
