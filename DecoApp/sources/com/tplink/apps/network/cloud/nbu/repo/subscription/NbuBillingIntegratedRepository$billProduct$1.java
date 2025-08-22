package com.tplink.apps.network.cloud.nbu.repo.subscription;

import android.app.Activity;
import com.android.billingclient.api.Purchase;
import gm.l;
import ha.b;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lha/b;", "productPurchaseInfo", "Lio/reactivex/e0;", "Lcom/android/billingclient/api/Purchase;", "kotlin.jvm.PlatformType", "a", "(Lha/b;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$billProduct$1 extends Lambda implements l<b, e0<? extends Purchase>> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$billProduct$1(NbuBillingIntegratedRepository nbuBillingIntegratedRepository, Activity activity) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
        this.$activity = activity;
    }

    /* renamed from: a */
    public final e0<? extends Purchase> invoke(@NotNull b bVar) {
        f0.p(bVar, "productPurchaseInfo");
        return this.this$0.w3(this.$activity, bVar);
    }
}
