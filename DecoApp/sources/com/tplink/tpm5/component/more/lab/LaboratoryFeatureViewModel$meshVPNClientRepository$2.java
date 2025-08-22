package com.tplink.tpm5.component.more.lab;

import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.more.vpn.repository.MeshVPNClientRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;", "kotlin.jvm.PlatformType", "a", "()Lcom/tplink/tpm5/component/more/vpn/repository/MeshVPNClientRepository;"}, k = 3, mv = {1, 7, 1})
final class LaboratoryFeatureViewModel$meshVPNClientRepository$2 extends Lambda implements a<MeshVPNClientRepository> {
    final /* synthetic */ LaboratoryFeatureViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LaboratoryFeatureViewModel$meshVPNClientRepository$2(LaboratoryFeatureViewModel laboratoryFeatureViewModel) {
        super(0);
        this.this$0 = laboratoryFeatureViewModel;
    }

    /* renamed from: a */
    public final MeshVPNClientRepository invoke() {
        return (MeshVPNClientRepository) t.a(this.this$0.f60585c, MeshVPNClientRepository.class);
    }
}
