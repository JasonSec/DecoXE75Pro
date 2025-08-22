package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TssDeviceBean f78629a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TssNetworkBean f78630b;

    public /* synthetic */ m(TssDeviceBean tssDeviceBean, TssNetworkBean tssNetworkBean) {
        this.f78629a = tssDeviceBean;
        this.f78630b = tssNetworkBean;
    }

    public final Object call() {
        return o.n(this.f78629a, this.f78630b);
    }
}
