package com.tplink.apps.network.cloud.nbu.repo.subscription;

import android.app.Activity;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "matchStatus", "Lio/reactivex/e0;", "Lcom/android/billingclient/api/Purchase;", "kotlin.jvm.PlatformType", "a", "(I)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$billProductDetails$1 extends Lambda implements l<Integer, e0<? extends Purchase>> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $offerToken;
    final /* synthetic */ Purchase $oldPurchase;
    final /* synthetic */ ProductDetails $productDetails;
    final /* synthetic */ String $sku;
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$billProductDetails$1(NbuBillingIntegratedRepository nbuBillingIntegratedRepository, Activity activity, ProductDetails productDetails, String str, String str2, Purchase purchase) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
        this.$activity = activity;
        this.$productDetails = productDetails;
        this.$offerToken = str;
        this.$sku = str2;
        this.$oldPurchase = purchase;
    }

    public final e0<? extends Purchase> a(int i10) {
        return this.this$0.f44056f.w1(this.$activity, this.this$0.mAccountContext.d().getAccountId(), this.$productDetails, this.$offerToken, this.this$0.C3(this.$sku, this.$oldPurchase, i10), 3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Number) obj).intValue());
    }
}
