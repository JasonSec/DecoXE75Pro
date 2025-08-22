package com.tplink.apps.feature.subscription.viewmodel;

import com.android.billingclient.api.Purchase;
import ol.o;

public final /* synthetic */ class r implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingViewModel f43164a;

    public /* synthetic */ r(BillingViewModel billingViewModel) {
        this.f43164a = billingViewModel;
    }

    public final Object apply(Object obj) {
        return this.f43164a.X0((Purchase) obj);
    }
}
