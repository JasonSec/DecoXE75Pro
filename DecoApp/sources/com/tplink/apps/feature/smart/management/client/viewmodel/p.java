package com.tplink.apps.feature.smart.management.client.viewmodel;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import ol.g;

public final /* synthetic */ class p implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientViewModel f40421a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40422b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40423c;

    public /* synthetic */ p(SmartClientViewModel smartClientViewModel, IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        this.f40421a = smartClientViewModel;
        this.f40422b = iotClientBean;
        this.f40423c = iotClientBean2;
    }

    public final void accept(Object obj) {
        this.f40421a.v0(this.f40422b, this.f40423c, (Throwable) obj);
    }
}
