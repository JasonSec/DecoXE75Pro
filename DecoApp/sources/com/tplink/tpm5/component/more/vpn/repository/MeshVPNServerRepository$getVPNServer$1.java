package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class MeshVPNServerRepository$getVPNServer$1 extends FunctionReferenceImpl implements l<VPNServerBean, d1> {
    MeshVPNServerRepository$getVPNServer$1(Object obj) {
        super(1, obj, MeshVPNServerRepository.class, "updateVPNInfo", "updateVPNInfo(Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;)V", 0);
    }

    public final void i(@NotNull VPNServerBean vPNServerBean) {
        f0.p(vPNServerBean, "p0");
        ((MeshVPNServerRepository) this.receiver).J0(vPNServerBean);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((VPNServerBean) obj);
        return d1.f92397a;
    }
}
