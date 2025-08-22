package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult;
import gm.l;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerInfoBean;", "kotlin.jvm.PlatformType", "info", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerInfoBean;)V"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$getVPNServerInfo$1 extends Lambda implements l<VPNServerInfoBean, d1> {
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$getVPNServerInfo$1(MeshVPNServerRepository meshVPNServerRepository) {
        super(1);
        this.this$0 = meshVPNServerRepository;
    }

    public final void a(VPNServerInfoBean vPNServerInfoBean) {
        List<VPNServerBean> serverList = vPNServerInfoBean.getServerList();
        if (serverList != null) {
            MeshVPNServerRepository meshVPNServerRepository = this.this$0;
            Iterator<VPNServerBean> it2 = serverList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                VPNServerBean next = it2.next();
                if (next.getType() == null && next.getPrivateKey() != null && next.getPublicKey() != null) {
                    WireGuardKeyResult B = meshVPNServerRepository.f69444d;
                    String privateKey = next.getPrivateKey();
                    String str = "";
                    if (privateKey == null) {
                        privateKey = str;
                    }
                    B.setPrivateKey(privateKey);
                    WireGuardKeyResult B2 = meshVPNServerRepository.f69444d;
                    String publicKey = next.getPublicKey();
                    if (publicKey != null) {
                        str = publicKey;
                    }
                    B2.setPublicKey(str);
                    it2.remove();
                }
            }
        }
        List<VPNServerBean> serverList2 = vPNServerInfoBean.getServerList();
        if (serverList2 != null) {
            y.n0(serverList2, MeshVPNServerRepository.f69440h);
        }
        MeshVPNServerRepository meshVPNServerRepository2 = this.this$0;
        f0.o(vPNServerInfoBean, "info");
        meshVPNServerRepository2.f69441a = vPNServerInfoBean;
        MeshVPNServerRepository meshVPNServerRepository3 = this.this$0;
        Serializable a10 = a.a(meshVPNServerRepository3.f69441a);
        f0.o(a10, "clone(vpnServerInfo)");
        meshVPNServerRepository3.f69442b = (VPNServerInfoBean) a10;
        this.this$0.f69443c.n(this.this$0.f69441a);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((VPNServerInfoBean) obj);
        return d1.f92397a;
    }
}
