package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import ol.o;

public final /* synthetic */ class m0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71018a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f71019b;

    public /* synthetic */ m0(MeshWirelessRepository meshWirelessRepository, long j10) {
        this.f71018a = meshWirelessRepository;
        this.f71019b = j10;
    }

    public final Object apply(Object obj) {
        return this.f71018a.m1(this.f71019b, (WirelessInfoBean) obj);
    }
}
