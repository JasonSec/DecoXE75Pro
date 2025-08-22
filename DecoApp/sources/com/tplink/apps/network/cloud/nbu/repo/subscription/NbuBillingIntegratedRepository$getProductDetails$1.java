package com.tplink.apps.network.cloud.nbu.repo.subscription;

import android.content.Context;
import com.android.billingclient.api.ProductDetails;
import com.tplink.nbu.bean.billing.ProductListResult;
import gm.l;
import io.reactivex.e0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0007\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003 \u0005*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tplink/nbu/bean/billing/ProductListResult;", "productListResult", "Lio/reactivex/e0;", "", "Lcom/android/billingclient/api/ProductDetails;", "kotlin.jvm.PlatformType", "", "a", "(Lcom/tplink/nbu/bean/billing/ProductListResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$getProductDetails$1 extends Lambda implements l<ProductListResult, e0<? extends List<ProductDetails>>> {
    final /* synthetic */ Context $context;
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$getProductDetails$1(NbuBillingIntegratedRepository nbuBillingIntegratedRepository, Context context) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
        this.$context = context;
    }

    /* renamed from: a */
    public final e0<? extends List<ProductDetails>> invoke(@NotNull ProductListResult productListResult) {
        f0.p(productListResult, "productListResult");
        this.this$0.G3(productListResult);
        ArrayList arrayList = new ArrayList();
        HashSet b32 = this.this$0.f44058h;
        ArrayList arrayList2 = new ArrayList(v.Z(b32, 10));
        int i10 = 0;
        for (Object next : b32) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            arrayList2.add(Boolean.valueOf(arrayList.add((String) next)));
            i10 = i11;
        }
        return this.this$0.f44056f.L1(this.$context, "subs", CollectionsKt___CollectionsKt.Q5(this.this$0.f44058h));
    }
}
