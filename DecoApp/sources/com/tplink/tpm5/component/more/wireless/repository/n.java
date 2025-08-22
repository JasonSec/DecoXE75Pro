package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class n implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71020a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f71021b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WirelessInfoBean f71022c;

    public /* synthetic */ n(MeshWirelessRepository meshWirelessRepository, long j10, WirelessInfoBean wirelessInfoBean) {
        this.f71020a = meshWirelessRepository;
        this.f71021b = j10;
        this.f71022c = wirelessInfoBean;
    }

    public final Object call() {
        return this.f71020a.X0(this.f71021b, this.f71022c);
    }
}
