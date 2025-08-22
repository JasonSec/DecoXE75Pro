package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean;
import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MeshVPNClientRepository$setVPNClientInfo$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ VPNClientInfoBean $bean;
    final /* synthetic */ MeshVPNClientRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNClientRepository$setVPNClientInfo$1(MeshVPNClientRepository meshVPNClientRepository, VPNClientInfoBean vPNClientInfoBean) {
        super(1);
        this.this$0 = meshVPNClientRepository;
        this.$bean = vPNClientInfoBean;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002d, code lost:
        if (r0 == false) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(io.reactivex.disposables.b r3) {
        /*
            r2 = this;
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository r3 = r2.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r0 = r2.$bean
            r3.p0(r0)
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r3 = r2.$bean
            java.lang.Boolean r3 = r3.getEnable()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r0)
            if (r3 == 0) goto L_0x002f
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository r3 = r2.this$0
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerListBean r3 = r3.f69428d
            java.util.List r3 = r3.getServerList()
            r0 = 0
            if (r3 == 0) goto L_0x002d
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r1 = 1
            r3 = r3 ^ r1
            if (r3 != r1) goto L_0x002d
            r0 = r1
        L_0x002d:
            if (r0 != 0) goto L_0x0037
        L_0x002f:
            com.tplink.tpm5.component.more.vpn.repository.bo.VPNClientInfoBean r3 = r2.$bean
            com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean r3 = r3.getServerSetting()
            if (r3 == 0) goto L_0x0040
        L_0x0037:
            com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository r3 = r2.this$0
            long r0 = java.lang.System.currentTimeMillis()
            r3.f69435k = r0
        L_0x0040:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository$setVPNClientInfo$1.invoke(io.reactivex.disposables.b):void");
    }
}
