package com.tplink.tpm5.component.account.subscription.repository;

import com.tplink.apps.data.subscription.model.ProductDetails;
import com.tplink.apps.data.subscription.model.ProductPurchase;
import com.tplink.apps.data.subscription.model.SubscriptionABTestBean;
import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import ha.a;
import ha.b;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\u0012\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lha/a;", "Lcom/tplink/apps/data/subscription/model/ProductDetails;", "b", "Lcom/tplink/apps/data/subscription/model/ProductPurchase;", "Lha/b;", "a", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "", "testId", "Lcom/tplink/apps/data/subscription/model/SubscriptionABTestBean;", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class e {
    @NotNull
    public static final b a(@NotNull ProductPurchase productPurchase) {
        f0.p(productPurchase, "<this>");
        b bVar = new b((String) null, (String) null, (String) null, 0, (String) null, 31, (u) null);
        bVar.o(productPurchase.getProductID());
        bVar.p(productPurchase.getProductType());
        bVar.n(productPurchase.getProductGroup());
        bVar.m(productPurchase.getDeviceId());
        bVar.q(productPurchase.getPurchasedProductId());
        return bVar;
    }

    @NotNull
    public static final ProductDetails b(@NotNull a aVar) {
        f0.p(aVar, "<this>");
        ProductDetails productDetails = new ProductDetails();
        productDetails.setProductID(aVar.H());
        productDetails.setProductType(aVar.I());
        productDetails.setProductGroup(aVar.G());
        productDetails.setCombinedProduct(aVar.u());
        productDetails.setPrice(aVar.D());
        productDetails.setOriginalPrice(aVar.C());
        productDetails.setUnitPrice(aVar.L());
        productDetails.setTitle(aVar.K());
        productDetails.setDescription(aVar.v());
        productDetails.setSubscriptionPeriod(aVar.J());
        productDetails.setFreeTrialPeriod(aVar.w());
        productDetails.setIntroductoryPrice(aVar.y());
        productDetails.setIntroductoryPricePeriod(aVar.A());
        productDetails.setIntroductoryPriceCycles(aVar.z());
        productDetails.setPriceAmountMicros(aVar.E());
        productDetails.setPriceCurrencyCode(aVar.F());
        productDetails.setIntroPriceAmountMicros(aVar.x());
        return productDetails;
    }

    @NotNull
    public static final SubscriptionABTestBean c(@NotNull AbTestInfoResult abTestInfoResult, @NotNull String str) {
        f0.p(abTestInfoResult, "<this>");
        f0.p(str, "testId");
        return new SubscriptionABTestBean(str, abTestInfoResult.getVariableList(), abTestInfoResult.isTracking());
    }
}
