package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.billing.AviraFeatures;
import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ServiceInfoResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u00002\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/billing/BillingResult;", "Lcom/tplink/nbu/bean/billing/ServiceInfoResult;", "kotlin.jvm.PlatformType", "result", "a", "(Lcom/tplink/nbu/bean/billing/BillingResult;)Lcom/tplink/nbu/bean/billing/BillingResult;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$getAccountServices$1 extends Lambda implements l<BillingResult<ServiceInfoResult>, BillingResult<ServiceInfoResult>> {
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$getAccountServices$1(NbuBillingIntegratedRepository nbuBillingIntegratedRepository) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
    }

    /* renamed from: a */
    public final BillingResult<ServiceInfoResult> invoke(@NotNull BillingResult<ServiceInfoResult> billingResult) {
        f0.p(billingResult, "result");
        if (billingResult.getCode() != 0 || billingResult.getData() == null) {
            this.this$0.x3(new HashMap());
            this.this$0.f44062l.n(billingResult.getCode() == -11920 ? k.f29754e.b(new HashMap(), new NbuCloudException(NbuBillingIntegratedRepository.f44054w, billingResult.getMessage())) : k.f29754e.g(new HashMap()));
            this.this$0.f44061k.clear();
        } else {
            HashMap hashMap = new HashMap();
            ServiceInfoResult data = billingResult.getData();
            f0.m(data);
            for (ProductGroupInfoBean next : data.getProductGroupInfoList()) {
                String subscriptionGroup = next.getSubscriptionGroup();
                f0.o(subscriptionGroup, "bean.subscriptionGroup");
                f0.o(next, "bean");
                hashMap.put(subscriptionGroup, next);
            }
            this.this$0.x3(hashMap);
            this.this$0.f44062l.n(k.f29754e.g(hashMap));
            if (billingResult.getData().getAviraServiceStatus() != null) {
                HashMap Y2 = this.this$0.f44061k;
                String aviraServiceStatus = billingResult.getData().getAviraServiceStatus();
                f0.o(aviraServiceStatus, "result.data.aviraServiceStatus");
                Y2.put(NbuBillingIntegratedRepository.f44050s, aviraServiceStatus);
            }
            AviraFeatures features = billingResult.getData().getFeatures();
            if (features != null) {
                HashMap Y22 = this.this$0.f44061k;
                String aviraLibAuc = features.getAviraLibAuc();
                f0.o(aviraLibAuc, "aviraFeatures.aviraLibAuc");
                Y22.put(NbuBillingIntegratedRepository.f44051t, aviraLibAuc);
                HashMap Y23 = this.this$0.f44061k;
                String aviraSafethings = features.getAviraSafethings();
                f0.o(aviraSafethings, "aviraFeatures.aviraSafethings");
                Y23.put(NbuBillingIntegratedRepository.f44052u, aviraSafethings);
                HashMap Y24 = this.this$0.f44061k;
                String aviraAucSecure = features.getAviraAucSecure();
                f0.o(aviraAucSecure, "aviraFeatures.aviraAucSecure");
                Y24.put(NbuBillingIntegratedRepository.f44053v, aviraAucSecure);
            }
        }
        return billingResult;
    }
}
