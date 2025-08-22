package com.tplink.apps.feature.subscription.view;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingFragment f43092a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Boolean f43093b;

    public /* synthetic */ j(BillingFragment billingFragment, Boolean bool) {
        this.f43092a = billingFragment;
        this.f43093b = bool;
    }

    public final void run() {
        this.f43092a.r2(this.f43093b);
    }
}
