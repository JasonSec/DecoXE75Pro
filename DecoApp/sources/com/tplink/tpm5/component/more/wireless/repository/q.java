package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessMloInfoBean;
import ol.o;

public final /* synthetic */ class q implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71031a;

    public /* synthetic */ q(MeshWirelessRepository meshWirelessRepository) {
        this.f71031a = meshWirelessRepository;
    }

    public final Object apply(Object obj) {
        return this.f71031a.d1((WirelessMloInfoBean) obj);
    }
}
