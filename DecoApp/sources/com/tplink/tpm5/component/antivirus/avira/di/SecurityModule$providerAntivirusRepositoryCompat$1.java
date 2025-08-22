package com.tplink.tpm5.component.antivirus.avira.di;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.antivirus.avira.reposity.TopoAntivirusRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/avira/reposity/TopoAntivirusRepository;", "a", "()Lcom/tplink/tpm5/component/antivirus/avira/reposity/TopoAntivirusRepository;"}, k = 3, mv = {1, 7, 1})
final class SecurityModule$providerAntivirusRepositoryCompat$1 extends Lambda implements a<TopoAntivirusRepository> {
    final /* synthetic */ c $meshNetworkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SecurityModule$providerAntivirusRepositoryCompat$1(c cVar) {
        super(0);
        this.$meshNetworkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final TopoAntivirusRepository invoke() {
        return new TopoAntivirusRepository(this.$meshNetworkContext, com.tplink.tpm5.component.core.di.a.f60578a.b());
    }
}
