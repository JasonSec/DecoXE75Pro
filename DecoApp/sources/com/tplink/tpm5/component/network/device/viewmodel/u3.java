package com.tplink.tpm5.component.network.device.viewmodel;

import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceIdParams;
import io.reactivex.disposables.b;
import ol.g;

public final /* synthetic */ class u3 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x3 f73969a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceIdParams f73970b;

    public /* synthetic */ u3(x3 x3Var, DeviceIdParams deviceIdParams) {
        this.f73969a = x3Var;
        this.f73970b = deviceIdParams;
    }

    public final void accept(Object obj) {
        this.f73969a.p(this.f73970b, (b) obj);
    }
}
