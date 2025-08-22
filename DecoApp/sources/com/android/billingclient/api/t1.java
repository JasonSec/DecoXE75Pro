package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.Nullable;

final class t1 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f18344a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final s1 f18345b;

    t1(Context context, o oVar, d dVar, k0 k0Var) {
        this.f18344a = context;
        this.f18345b = new s1(this, oVar, dVar, k0Var, (q1) null);
    }

    t1(Context context, s0 s0Var, k0 k0Var) {
        this.f18344a = context;
        this.f18345b = new s1(this, (s0) null, k0Var, (q1) null);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final s0 b() {
        s0 unused = this.f18345b.f18339b;
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final o c() {
        return this.f18345b.f18338a;
    }

    /* access modifiers changed from: package-private */
    public final void d() {
        this.f18345b.d(this.f18344a);
    }

    /* access modifiers changed from: package-private */
    public final void e() {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        intentFilter.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f18345b.c(this.f18344a, intentFilter);
    }
}
