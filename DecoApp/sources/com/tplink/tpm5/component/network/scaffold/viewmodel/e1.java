package com.tplink.tpm5.component.network.scaffold.viewmodel;

import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import java.util.List;
import ol.g;

public final /* synthetic */ class e1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f75030a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceIotTssBean f75031b;

    public /* synthetic */ e1(s1 s1Var, DeviceIotTssBean deviceIotTssBean) {
        this.f75030a = s1Var;
        this.f75031b = deviceIotTssBean;
    }

    public final void accept(Object obj) {
        this.f75030a.t3(this.f75031b, (List) obj);
    }
}
