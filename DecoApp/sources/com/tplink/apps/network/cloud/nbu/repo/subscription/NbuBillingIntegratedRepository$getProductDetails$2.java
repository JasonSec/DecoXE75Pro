package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.android.billingclient.api.ProductDetails;
import gm.l;
import ha.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005 \u0002*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u00032(\u0010\u0004\u001a$\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcom/android/billingclient/api/ProductDetails;", "kotlin.jvm.PlatformType", "", "skuDetails", "Lha/a;", "a", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$getProductDetails$2 extends Lambda implements l<List<ProductDetails>, List<? extends a>> {
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$getProductDetails$2(NbuBillingIntegratedRepository nbuBillingIntegratedRepository) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
    }

    /* renamed from: a */
    public final List<a> invoke(@NotNull List<ProductDetails> list) {
        f0.p(list, "skuDetails");
        return this.this$0.F3(list);
    }
}
