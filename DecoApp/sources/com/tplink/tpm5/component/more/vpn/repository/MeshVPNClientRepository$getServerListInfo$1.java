package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean;
import gm.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;", "kotlin.jvm.PlatformType", "info", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerListBean;)V"}, k = 3, mv = {1, 7, 1})
final class MeshVPNClientRepository$getServerListInfo$1 extends Lambda implements l<ServerListBean, d1> {
    final /* synthetic */ MeshVPNClientRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNClientRepository$getServerListInfo$1(MeshVPNClientRepository meshVPNClientRepository) {
        super(1);
        this.this$0 = meshVPNClientRepository;
    }

    public final void a(ServerListBean serverListBean) {
        MeshVPNClientRepository meshVPNClientRepository = this.this$0;
        f0.o(serverListBean, "info");
        meshVPNClientRepository.f69428d = serverListBean;
        MeshVPNClientRepository meshVPNClientRepository2 = this.this$0;
        Serializable a10 = a.a(meshVPNClientRepository2.f69428d);
        f0.o(a10, "clone(serverListInfo)");
        meshVPNClientRepository2.f69429e = (ServerListBean) a10;
        this.this$0.f69431g.n(this.this$0.f69428d);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ServerListBean) obj);
        return d1.f92397a;
    }
}
