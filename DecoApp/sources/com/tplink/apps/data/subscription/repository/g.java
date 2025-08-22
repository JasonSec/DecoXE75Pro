package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import ol.o;

public final /* synthetic */ class g implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubscriptionIntegratedCloudRepository f29252a;

    public /* synthetic */ g(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        this.f29252a = subscriptionIntegratedCloudRepository;
    }

    public final Object apply(Object obj) {
        return SubscriptionIntegratedCloudRepository.H1(this.f29252a, (Purchase) obj);
    }
}
