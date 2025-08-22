package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import ol.o;

public final /* synthetic */ class l0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71012a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f71013b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Boolean f71014c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Boolean f71015d;

    public /* synthetic */ l0(MeshWirelessRepository meshWirelessRepository, long j10, Boolean bool, Boolean bool2) {
        this.f71012a = meshWirelessRepository;
        this.f71013b = j10;
        this.f71014c = bool;
        this.f71015d = bool2;
    }

    public final Object apply(Object obj) {
        return this.f71012a.l1(this.f71013b, this.f71014c, this.f71015d, (WirelessHostBean) obj);
    }
}
