package com.tplink.apps.feature.subscription.viewmodel;

import com.android.billingclient.api.Purchase;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingViewModel f43149a;

    public /* synthetic */ b(BillingViewModel billingViewModel) {
        this.f43149a = billingViewModel;
    }

    public final Object apply(Object obj) {
        return this.f43149a.N0((Purchase) obj);
    }
}
