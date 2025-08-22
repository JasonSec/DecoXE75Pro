package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.result.VPNServerAddResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNServerAddResult;", "kotlin.jvm.PlatformType", "result", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/VPNServerAddResult;)V"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$addAccount$1 extends Lambda implements l<VPNServerAddResult, d1> {
    final /* synthetic */ String $vpnType;
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$addAccount$1(MeshVPNServerRepository meshVPNServerRepository, String str) {
        super(1);
        this.this$0 = meshVPNServerRepository;
        this.$vpnType = str;
    }

    public final void a(VPNServerAddResult vPNServerAddResult) {
        MeshVPNServerRepository meshVPNServerRepository = this.this$0;
        String str = this.$vpnType;
        f0.o(vPNServerAddResult, "result");
        meshVPNServerRepository.Q(str, vPNServerAddResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((VPNServerAddResult) obj);
        return d1.f92397a;
    }
}
