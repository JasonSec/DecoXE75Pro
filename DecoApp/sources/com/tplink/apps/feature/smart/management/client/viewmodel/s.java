package com.tplink.apps.feature.smart.management.client.viewmodel;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import ol.g;

public final /* synthetic */ class s implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientViewModel f40427a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40428b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40429c;

    public /* synthetic */ s(SmartClientViewModel smartClientViewModel, IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        this.f40427a = smartClientViewModel;
        this.f40428b = iotClientBean;
        this.f40429c = iotClientBean2;
    }

    public final void accept(Object obj) {
        this.f40427a.x0(this.f40428b, this.f40429c, (Throwable) obj);
    }
}
