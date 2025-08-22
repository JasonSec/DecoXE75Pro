package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.DeviceSubscriptionResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00000\u00002\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/billing/BillingResult;", "Lcom/tplink/nbu/bean/billing/DeviceSubscriptionResult;", "kotlin.jvm.PlatformType", "result", "a", "(Lcom/tplink/nbu/bean/billing/BillingResult;)Lcom/tplink/nbu/bean/billing/BillingResult;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$retrieveDeviceSubscription$1 extends Lambda implements l<BillingResult<DeviceSubscriptionResult>, BillingResult<DeviceSubscriptionResult>> {
    final /* synthetic */ String $deviceId;
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$retrieveDeviceSubscription$1(NbuBillingIntegratedRepository nbuBillingIntegratedRepository, String str) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
        this.$deviceId = str;
    }

    /* renamed from: a */
    public final BillingResult<DeviceSubscriptionResult> invoke(@NotNull BillingResult<DeviceSubscriptionResult> billingResult) {
        List list;
        NbuBillingIntegratedRepository nbuBillingIntegratedRepository;
        d1 d1Var;
        f0.p(billingResult, "result");
        if (billingResult.getCode() != 0 || billingResult.getData() == null) {
            nbuBillingIntegratedRepository = this.this$0;
            list = new ArrayList();
        } else {
            nbuBillingIntegratedRepository = this.this$0;
            list = billingResult.getData().getSubscriptionList();
        }
        nbuBillingIntegratedRepository.v3(list, this.$deviceId);
        k kVar = (k) this.this$0.f44062l.f();
        if (kVar != null) {
            androidx.lifecycle.f0 X2 = this.this$0.f44062l;
            if (billingResult.getCode() == -11920) {
                kVar = k.f29754e.b(kVar.c(), new NbuCloudException(NbuBillingIntegratedRepository.f44054w, billingResult.getMessage()));
            }
            X2.n(kVar);
            d1Var = d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            this.this$0.f44062l.n(k.f29754e.g(new HashMap()));
        }
        return billingResult;
    }
}
