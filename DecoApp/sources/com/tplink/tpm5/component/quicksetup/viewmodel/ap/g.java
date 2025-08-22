package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f78582a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TssDeviceBean f78583b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f78584c;

    public /* synthetic */ g(h hVar, TssDeviceBean tssDeviceBean, List list) {
        this.f78582a = hVar;
        this.f78583b = tssDeviceBean;
        this.f78584c = list;
    }

    public final Object call() {
        return this.f78582a.g(this.f78583b, this.f78584c);
    }
}
