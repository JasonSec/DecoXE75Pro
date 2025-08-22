package com.tplink.tpm5.component.more.wireless.repository;

import ol.o;

public final /* synthetic */ class w implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71052a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f71053b;

    public /* synthetic */ w(MeshWirelessRepository meshWirelessRepository, long j10) {
        this.f71052a = meshWirelessRepository;
        this.f71053b = j10;
    }

    public final Object apply(Object obj) {
        return this.f71052a.u1(this.f71053b, (Boolean) obj);
    }
}
