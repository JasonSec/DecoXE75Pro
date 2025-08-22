package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;)V"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$verifyAccountReceipt$2 extends Lambda implements l<VerifyReceiptResult, d1> {
    final /* synthetic */ Purchase $purchase;
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$verifyAccountReceipt$2(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository, Purchase purchase) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
        this.$purchase = purchase;
    }

    public final void a(VerifyReceiptResult verifyReceiptResult) {
        if (this.this$0.f29240q != null && verifyReceiptResult.getStatus() == 0) {
            SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository = this.this$0;
            String b02 = subscriptionIntegratedCloudRepository.b0();
            String accountId = this.this$0.f29238o.d().getAccountId();
            String r10 = this.this$0.r();
            if (r10 == null) {
                r10 = this.this$0.a1();
            }
            subscriptionIntegratedCloudRepository.C1(b02, accountId, r10).J0();
        }
        SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository2 = this.this$0;
        String i10 = this.$purchase.i();
        f0.o(i10, "purchase.purchaseToken");
        subscriptionIntegratedCloudRepository2.M0(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((VerifyReceiptResult) obj);
        return d1.f92397a;
    }
}
