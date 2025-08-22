package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNServerAddResult;
import ol.o;

public final /* synthetic */ class y implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshVPNServerRepository f69481a;

    public /* synthetic */ y(MeshVPNServerRepository meshVPNServerRepository) {
        this.f69481a = meshVPNServerRepository;
    }

    public final Object apply(Object obj) {
        return MeshVPNServerRepository.s0(this.f69481a, (VPNServerAddResult) obj);
    }
}
