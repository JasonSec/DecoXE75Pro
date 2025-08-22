package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import gm.l;
import io.reactivex.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a*\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/android/billingclient/api/Purchase;", "purchases", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$getAccountPurchases$2 extends Lambda implements l<List<? extends Purchase>, e0<? extends VerifyReceiptResult>> {
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$getAccountPurchases$2(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends VerifyReceiptResult> invoke(@NotNull List<? extends Purchase> list) {
        f0.p(list, "purchases");
        return this.this$0.G1(list);
    }
}
