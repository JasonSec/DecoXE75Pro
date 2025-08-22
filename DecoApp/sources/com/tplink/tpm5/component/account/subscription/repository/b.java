package com.tplink.tpm5.component.account.subscription.repository;

import ol.a;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TopoSubscriptionRepository f59042a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59043b;

    public /* synthetic */ b(TopoSubscriptionRepository topoSubscriptionRepository, String str) {
        this.f59042a = topoSubscriptionRepository;
        this.f59043b = str;
    }

    public final void run() {
        TopoSubscriptionRepository.V1(this.f59042a, this.f59043b);
    }
}
