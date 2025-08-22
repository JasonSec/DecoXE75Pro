package com.tplink.apps.feature.smart.management.client.viewmodel;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import ol.g;

public final /* synthetic */ class c0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientViewModel f40396a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f40397b;

    public /* synthetic */ c0(SmartClientViewModel smartClientViewModel, IotClientBean iotClientBean) {
        this.f40396a = smartClientViewModel;
        this.f40397b = iotClientBean;
    }

    public final void accept(Object obj) {
        this.f40396a.C0(this.f40397b, (Long) obj);
    }
}
