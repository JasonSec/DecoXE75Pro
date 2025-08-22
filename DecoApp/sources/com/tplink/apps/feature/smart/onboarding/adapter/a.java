package com.tplink.apps.feature.smart.onboarding.adapter;

import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;

public final /* synthetic */ class a implements gm.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IotLocationBean f40808a;

    public /* synthetic */ a(IotLocationBean iotLocationBean) {
        this.f40808a = iotLocationBean;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.f40808a.isLocationSelected());
    }
}
