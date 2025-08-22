package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class v3 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkDeviceBean f73147a;

    public /* synthetic */ v3(NetworkDeviceBean networkDeviceBean) {
        this.f73147a = networkDeviceBean;
    }

    public final Object call() {
        return Boolean.valueOf(this.f73147a.isIotDevice());
    }
}
