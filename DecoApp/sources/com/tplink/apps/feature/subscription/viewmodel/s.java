package com.tplink.apps.feature.subscription.viewmodel;

import com.android.billingclient.api.Purchase;
import ol.o;

public final /* synthetic */ class s implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingViewModel f43165a;

    public /* synthetic */ s(BillingViewModel billingViewModel) {
        this.f43165a = billingViewModel;
    }

    public final Object apply(Object obj) {
        return this.f43165a.M0((Purchase) obj);
    }
}
