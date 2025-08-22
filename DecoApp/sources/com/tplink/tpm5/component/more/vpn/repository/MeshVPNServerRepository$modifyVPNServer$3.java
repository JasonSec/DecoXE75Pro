package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$modifyVPNServer$3 extends Lambda implements l<b, d1> {
    final /* synthetic */ VPNServerBean $bean;
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$modifyVPNServer$3(MeshVPNServerRepository meshVPNServerRepository, VPNServerBean vPNServerBean) {
        super(1);
        this.this$0 = meshVPNServerRepository;
        this.$bean = vPNServerBean;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(io.reactivex.disposables.b r7) {
        /*
            r6 = this;
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r7 = r6.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r7 = r7.f69441a
            java.util.List r7 = r7.getServerList()
            r0 = 0
            if (r7 == 0) goto L_0x003a
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r1 = r6.$bean
            java.util.Iterator r7 = r7.iterator()
        L_0x0015:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L_0x0038
            java.lang.Object r2 = r7.next()
            r3 = r2
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r3 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r3
            java.lang.String r4 = r1.getType()
            r5 = 0
            if (r4 == 0) goto L_0x0035
            java.lang.String r3 = r3.getType()
            boolean r3 = r4.equals(r3)
            r4 = 1
            if (r3 != r4) goto L_0x0035
            r5 = r4
        L_0x0035:
            if (r5 == 0) goto L_0x0015
            r0 = r2
        L_0x0038:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r0 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r0
        L_0x003a:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r7 = r6.$bean
            java.io.Serializable r7 = com.tplink.libtputility.serialize.a.a(r7)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean r7 = (com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean) r7
            if (r0 == 0) goto L_0x006f
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r1 = r6.this$0
            java.util.List r2 = r0.getAccountList()
            r7.setAccountList(r2)
            java.util.List r2 = r0.getClientList()
            r7.setClientList(r2)
            java.lang.String r2 = r0.getPrivateKey()
            r7.setPrivateKey(r2)
            java.lang.String r2 = r0.getPublicKey()
            r7.setPublicKey(r2)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r1 = r1.f69441a
            java.util.List r1 = r1.getServerList()
            if (r1 == 0) goto L_0x006f
            r1.remove(r0)
        L_0x006f:
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r0 = r6.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r0.f69441a
            java.util.List r0 = r0.getServerList()
            if (r0 == 0) goto L_0x0083
            java.lang.String r1 = "server"
            kotlin.jvm.internal.f0.o(r7, r1)
            r0.add(r7)
        L_0x0083:
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r7 = r6.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r7 = r7.f69441a
            java.util.List r7 = r7.getServerList()
            if (r7 == 0) goto L_0x0096
            java.util.Comparator r0 = com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository.f69440h
            kotlin.collections.y.n0(r7, r0)
        L_0x0096:
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r7 = r6.this$0
            androidx.lifecycle.f0 r7 = r7.f69443c
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository r0 = r6.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean r0 = r0.f69441a
            r7.n(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNServerRepository$modifyVPNServer$3.invoke(io.reactivex.disposables.b):void");
    }
}
