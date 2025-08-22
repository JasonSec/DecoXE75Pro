package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNServerAddResult;
import ol.o;

public final /* synthetic */ class z implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VPNServerBean f69482a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MeshVPNServerRepository f69483b;

    public /* synthetic */ z(VPNServerBean vPNServerBean, MeshVPNServerRepository meshVPNServerRepository) {
        this.f69482a = vPNServerBean;
        this.f69483b = meshVPNServerRepository;
    }

    public final Object apply(Object obj) {
        return MeshVPNServerRepository.P(this.f69482a, this.f69483b, (VPNServerAddResult) obj);
    }
}
