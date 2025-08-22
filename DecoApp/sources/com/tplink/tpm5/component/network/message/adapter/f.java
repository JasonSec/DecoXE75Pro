package com.tplink.tpm5.component.network.message.adapter;

import com.google.android.material.badge.BadgeDrawable;
import com.tplink.tpm5.component.network.message.adapter.k;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.e f74073a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BadgeDrawable f74074b;

    public /* synthetic */ f(k.e eVar, BadgeDrawable badgeDrawable) {
        this.f74073a = eVar;
        this.f74074b = badgeDrawable;
    }

    public final void run() {
        k.x(this.f74073a, this.f74074b);
    }
}
