package com.tplink.apps.data.subscription.repository;

import com.tplink.apps.data.subscription.model.ProductDetails;
import com.tplink.apps.data.subscription.model.ProductDetailsResult;
import com.tplink.cloud.context.TCAccountBean;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/apps/data/subscription/model/ProductDetails;", "productDetails", "Lcom/tplink/apps/data/subscription/model/ProductDetailsResult;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lcom/tplink/apps/data/subscription/model/ProductDetailsResult;"}, k = 3, mv = {1, 7, 1})
final class SubscriptionIntegratedCloudRepository$getAccountProductDetails$1 extends Lambda implements l<List<? extends ProductDetails>, ProductDetailsResult> {
    final /* synthetic */ SubscriptionIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionIntegratedCloudRepository$getAccountProductDetails$1(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        super(1);
        this.this$0 = subscriptionIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final ProductDetailsResult invoke(@NotNull List<? extends ProductDetails> list) {
        f0.p(list, "productDetails");
        this.this$0.f29241r = list;
        ProductDetailsResult productDetailsResult = new ProductDetailsResult();
        TCAccountBean d10 = this.this$0.f29238o.d();
        f0.o(d10, "accountContext.account");
        if (d10.getAvatarUrl() != null) {
            String avatarUrl = d10.getAvatarUrl();
            f0.o(avatarUrl, "account.avatarUrl");
            if (avatarUrl.length() > 0) {
                productDetailsResult.setAvatarUrl(d10.getAvatarUrl());
            }
        }
        productDetailsResult.setConnectedDeviceId(this.this$0.a1());
        productDetailsResult.setProductList(list);
        productDetailsResult.setToken(d10.getToken());
        productDetailsResult.setAccount(d10.getCloudUserName());
        return productDetailsResult;
    }
}
