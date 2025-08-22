package com.tplink.apps.feature.smart.management.space.adapter;

import com.tplink.apps.feature.smart.management.space.bean.IotLocationBean;
import gm.a;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IotLocationBean f40711a;

    public /* synthetic */ b(IotLocationBean iotLocationBean) {
        this.f40711a = iotLocationBean;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.f40711a.isLocationSelected());
    }
}
