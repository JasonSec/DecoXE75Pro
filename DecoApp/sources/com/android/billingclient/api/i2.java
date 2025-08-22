package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzb;
import java.util.concurrent.Future;

public final /* synthetic */ class i2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Future f18283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18284b;

    public /* synthetic */ i2(Future future, Runnable runnable) {
        this.f18283a = future;
        this.f18284b = runnable;
    }

    public final void run() {
        Future future = this.f18283a;
        Runnable runnable = this.f18284b;
        if (!future.isDone() && !future.isCancelled()) {
            future.cancel(true);
            zzb.zzj("BillingClient", "Async task is taking too long, cancel it!");
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
