package com.tplink.libtpnetwork.mesh.repository;

import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceNickParams;
import java.util.concurrent.Callable;

public final /* synthetic */ class x implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c0 f56742a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceNickParams f56743b;

    public /* synthetic */ x(c0 c0Var, DeviceNickParams deviceNickParams) {
        this.f56742a = c0Var;
        this.f56743b = deviceNickParams;
    }

    public final Object call() {
        return this.f56742a.B0(this.f56743b);
    }
}
