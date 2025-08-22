package com.tplink.tpm5.component.network.client.di;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.network.client.repository.TopoParentalControlsClientRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/tpm5/component/network/client/repository/TopoParentalControlsClientRepository;", "a", "()Lcom/tplink/tpm5/component/network/client/repository/TopoParentalControlsClientRepository;"}, k = 3, mv = {1, 7, 1})
final class ClientModule$providerParentalControlsClientRepository$1 extends Lambda implements a<TopoParentalControlsClientRepository> {
    final /* synthetic */ c $meshNetworkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientModule$providerParentalControlsClientRepository$1(c cVar) {
        super(0);
        this.$meshNetworkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final TopoParentalControlsClientRepository invoke() {
        return new TopoParentalControlsClientRepository(this.$meshNetworkContext);
    }
}
