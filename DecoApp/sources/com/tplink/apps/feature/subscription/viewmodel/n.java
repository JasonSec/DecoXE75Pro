package com.tplink.apps.feature.subscription.viewmodel;

import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import ol.o;

public final /* synthetic */ class n implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingViewModel f43160a;

    public /* synthetic */ n(BillingViewModel billingViewModel) {
        this.f43160a = billingViewModel;
    }

    public final Object apply(Object obj) {
        return this.f43160a.Y0((VerifyReceiptResult) obj);
    }
}
