package com.tplink.apps.feature.smart.onboarding.viewmodel.entrance;

import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class u implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f42074a;

    public /* synthetic */ u(List list) {
        this.f42074a = list;
    }

    public final Object call() {
        return IoTTPLinkDeviceCategoryViewModel.L(this.f42074a);
    }
}
