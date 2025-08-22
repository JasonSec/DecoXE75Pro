package com.tplink.apps.feature.smart.onboarding.adapter;

import com.tplink.apps.feature.smart.onboarding.adapter.f;
import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;
import gm.a;

public final /* synthetic */ class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f.a f40826a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotLocationBean f40827b;

    public /* synthetic */ e(f.a aVar, IotLocationBean iotLocationBean) {
        this.f40826a = aVar;
        this.f40827b = iotLocationBean;
    }

    public final Object invoke() {
        return com.tplink.apps.feature.smart.onboarding.util.a.b(this.f40826a.f13134a.getContext(), this.f40827b.getLocationInfo());
    }
}
