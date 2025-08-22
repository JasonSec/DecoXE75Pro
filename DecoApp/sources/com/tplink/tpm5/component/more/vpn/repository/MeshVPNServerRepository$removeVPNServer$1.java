package com.tplink.tpm5.component.more.vpn.repository;

import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$removeVPNServer$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ String $vpnType;
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$removeVPNServer$1(MeshVPNServerRepository meshVPNServerRepository, String str) {
        super(1);
        this.this$0 = meshVPNServerRepository;
        this.$vpnType = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(io.reactivex.disposables.b r5) {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r5 = r4.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r5 = r5.f69441a
            java.util.List r5 = r5.getServerList()
            r0 = 0
            if (r5 == 0) goto L_0x002f
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.String r1 = r4.$vpnType
            java.util.Iterator r5 = r5.iterator()
        L_0x0015:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r5.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r3 = r3.getType()
            boolean r3 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r3 == 0) goto L_0x0015
            r0 = r2
        L_0x002d:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r0
        L_0x002f:
            if (r0 == 0) goto L_0x0069
            java.lang.String r5 = r4.$vpnType
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r1 = r4.this$0
            java.lang.String r2 = "wireguardvpn"
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r2)
            if (r5 == 0) goto L_0x005c
            com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult r5 = r1.f69444d
            java.lang.String r2 = r0.getPrivateKey()
            java.lang.String r3 = ""
            if (r2 != 0) goto L_0x004a
            r2 = r3
        L_0x004a:
            r5.setPrivateKey(r2)
            com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardKeyResult r5 = r1.f69444d
            java.lang.String r2 = r0.getPublicKey()
            if (r2 != 0) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r3 = r2
        L_0x0059:
            r5.setPublicKey(r3)
        L_0x005c:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r5 = r1.f69441a
            java.util.List r5 = r5.getServerList()
            if (r5 == 0) goto L_0x0069
            r5.remove(r0)
        L_0x0069:
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r5 = r4.this$0
            androidx.lifecycle.f0 r5 = r5.f69443c
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r0 = r4.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r0.f69441a
            r5.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository$removeVPNServer$1.invoke(io.reactivex.disposables.b):void");
    }
}
