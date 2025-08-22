package com.tplink.tpm5.component.more.wireless.repository;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import ol.g;

public final /* synthetic */ class u implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWirelessRepository f71045a;

    public /* synthetic */ u(MeshWirelessRepository meshWirelessRepository) {
        this.f71045a = meshWirelessRepository;
    }

    public final void accept(Object obj) {
        this.f71045a.h1((WirelessInfoBean) obj);
    }
}
