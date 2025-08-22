package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import gm.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;", "kotlin.jvm.PlatformType", "info", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNClientInfoBean;)V"}, k = 3, mv = {1, 7, 1})
final class MeshVPNClientRepository$getVPNClientInfo$1 extends Lambda implements l<VPNClientInfoBean, d1> {
    final /* synthetic */ MeshVPNClientRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNClientRepository$getVPNClientInfo$1(MeshVPNClientRepository meshVPNClientRepository) {
        super(1);
        this.this$0 = meshVPNClientRepository;
    }

    public final void a(VPNClientInfoBean vPNClientInfoBean) {
        MeshVPNClientRepository meshVPNClientRepository = this.this$0;
        f0.o(vPNClientInfoBean, "info");
        meshVPNClientRepository.f69426b = vPNClientInfoBean;
        Serializable a10 = a.a(meshVPNClientRepository.f69426b);
        f0.o(a10, "clone(vpnClientInfo)");
        meshVPNClientRepository.f69427c = (VPNClientInfoBean) a10;
        meshVPNClientRepository.f69430f.n(meshVPNClientRepository.f69426b);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((VPNClientInfoBean) obj);
        return d1.f92397a;
    }
}
