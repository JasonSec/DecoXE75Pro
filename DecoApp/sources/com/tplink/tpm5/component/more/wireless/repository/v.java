package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import java.util.concurrent.Callable;

public final /* synthetic */ class v implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71047a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f71048b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WirelessInfoBean f71049c;

    public /* synthetic */ v(MeshWirelessRepository meshWirelessRepository, long j10, WirelessInfoBean wirelessInfoBean) {
        this.f71047a = meshWirelessRepository;
        this.f71048b = j10;
        this.f71049c = wirelessInfoBean;
    }

    public final Object call() {
        return this.f71047a.t1(this.f71048b, this.f71049c);
    }
}
