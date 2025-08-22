package com.tplink.apps.data.subscription.repository;

import com.android.billingclient.api.Purchase;
import ol.a;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubscriptionIntegratedCloudRepository f29248a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Purchase f29249b;

    public /* synthetic */ d(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository, Purchase purchase) {
        this.f29248a = subscriptionIntegratedCloudRepository;
        this.f29249b = purchase;
    }

    public final void run() {
        SubscriptionIntegratedCloudRepository.B0(this.f29248a, this.f29249b);
    }
}
