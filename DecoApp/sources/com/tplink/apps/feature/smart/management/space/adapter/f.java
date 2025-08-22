package com.tplink.apps.feature.smart.management.space.adapter;

import com.tplink.apps.feature.smart.management.space.adapter.g;
import com.tplink.apps.feature.smart.management.space.bean.IotLocationBean;
import gm.a;

public final /* synthetic */ class f implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g.a f40719a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotLocationBean f40720b;

    public /* synthetic */ f(g.a aVar, IotLocationBean iotLocationBean) {
        this.f40719a = aVar;
        this.f40720b = iotLocationBean;
    }

    public final Object invoke() {
        return com.tplink.apps.feature.smart.management.space.bean.a.b(this.f40719a.f13134a.getContext(), this.f40720b.getLocationInfo());
    }
}
