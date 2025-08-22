package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerInfoBean;
import gm.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class MeshVPNServerRepository$disconnectVPNServerClient$3 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ MeshVPNServerRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeshVPNServerRepository$disconnectVPNServerClient$3(MeshVPNServerRepository meshVPNServerRepository) {
        super(1);
        this.this$0 = meshVPNServerRepository;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(Throwable th2) {
        MeshVPNServerRepository meshVPNServerRepository = this.this$0;
        Serializable a10 = a.a(meshVPNServerRepository.f69442b);
        f0.o(a10, "clone(vpnServerInfoCache)");
        meshVPNServerRepository.f69441a = (VPNServerInfoBean) a10;
        this.this$0.f69443c.n(this.this$0.f69441a);
    }
}
