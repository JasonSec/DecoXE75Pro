package com.tplink.tpm5.component.more.location.view;

import java.util.List;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocationOptimizeActivity f63737a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f63738b;

    public /* synthetic */ d(LocationOptimizeActivity locationOptimizeActivity, List list) {
        this.f63737a = locationOptimizeActivity;
        this.f63738b = list;
    }

    public final void run() {
        this.f63737a.y2(this.f63738b);
    }
}
