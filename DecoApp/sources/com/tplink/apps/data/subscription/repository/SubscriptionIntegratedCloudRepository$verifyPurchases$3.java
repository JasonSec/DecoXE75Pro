package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/android/billingclient/api/Purchase;", "purchase", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/android/billingclient/api/Purchase;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$verifyPurchases$3 extends Lambda implements l<Purchase, e0<? extends VerifyReceiptResult>> {
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$verifyPurchases$3(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends VerifyReceiptResult> invoke(@NotNull Purchase purchase) {
        f0.p(purchase, "purchase");
        SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository = this.this$0;
        String str = purchase.f().get(0);
        f0.o(str, "purchase.products[0]");
        return subscriptionIntegratedCloudRepository.d0(str, purchase).subscribeOn(b.d());
    }
}
