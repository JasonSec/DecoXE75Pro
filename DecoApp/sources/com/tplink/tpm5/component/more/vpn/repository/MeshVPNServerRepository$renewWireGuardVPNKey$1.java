package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardKeyResult;", "kotlin.jvm.PlatformType", "result", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardKeyResult;)V"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$renewWireGuardVPNKey$1 extends Lambda implements l<WireGuardKeyResult, d1> {
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$renewWireGuardVPNKey$1(MeshVPNServerRepository meshVPNServerRepository) {
        super(1);
        this.this$0 = meshVPNServerRepository;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult r6) {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r0 = r5.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r0.f69441a
            java.util.List r0 = r0.getServerList()
            r1 = 0
            if (r0 == 0) goto L_0x002f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0013:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r4 = "wireguardvpn"
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.f0.g(r4, r3)
            if (r3 == 0) goto L_0x0013
            r1 = r2
        L_0x002d:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r1 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r1
        L_0x002f:
            if (r1 == 0) goto L_0x003f
            java.lang.String r0 = r6.getPrivateKey()
            r1.setPrivateKey(r0)
            java.lang.String r6 = r6.getPublicKey()
            r1.setPublicKey(r6)
        L_0x003f:
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r6 = r5.this$0
            androidx.lifecycle.f0 r6 = r6.f69443c
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r0 = r5.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r0.f69441a
            r6.n(r0)
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r6 = r5.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r6.f69441a
            java.io.Serializable r0 = com.tplink.libtputility.serialize.a.a(r0)
            java.lang.String r1 = "clone(vpnServerInfo)"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean) r0
            r6.f69442b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository$renewWireGuardVPNKey$1.a(com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult):void");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((WireGuardKeyResult) obj);
        return d1.f92397a;
    }
}
