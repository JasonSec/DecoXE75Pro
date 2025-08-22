package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.android.billingclient.api.Purchase;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/android/billingclient/api/Purchase;", "purchase", "Lkotlin/d1;", "a", "(Lcom/android/billingclient/api/Purchase;)V"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$billProduct$2 extends Lambda implements l<Purchase, d1> {
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$billProduct$2(NbuBillingIntegratedRepository nbuBillingIntegratedRepository) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
    }

    public final void a(@Nullable Purchase purchase) {
        if (purchase != null) {
            this.this$0.f44060j.add(purchase);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Purchase) obj);
        return d1.f92397a;
    }
}
