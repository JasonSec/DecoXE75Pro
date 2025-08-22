package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNAccountRemoveResult;
import gm.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNAccountRemoveResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNAccountRemoveResult;)V"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$removeAccount$2 extends Lambda implements l<VPNAccountRemoveResult, d1> {
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$removeAccount$2(MeshVPNServerRepository meshVPNServerRepository) {
        super(1);
        this.this$0 = meshVPNServerRepository;
    }

    public final void a(VPNAccountRemoveResult vPNAccountRemoveResult) {
        if (vPNAccountRemoveResult.getAccountList().get(0).getErrorCode() == 0) {
            MeshVPNServerRepository meshVPNServerRepository = this.this$0;
            Serializable a10 = a.a(meshVPNServerRepository.f69441a);
            f0.o(a10, "clone(vpnServerInfo)");
            meshVPNServerRepository.f69442b = (VPNServerInfoBean) a10;
            return;
        }
        MeshVPNServerRepository meshVPNServerRepository2 = this.this$0;
        Serializable a11 = a.a(meshVPNServerRepository2.f69442b);
        f0.o(a11, "clone(vpnServerInfoCache)");
        meshVPNServerRepository2.f69441a = (VPNServerInfoBean) a11;
        this.this$0.f69443c.n(this.this$0.f69441a);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((VPNAccountRemoveResult) obj);
        return d1.f92397a;
    }
}
