package com.tplink.tpm5.component.smart.client.di;

import com.tplink.tpm5.component.smart.client.repository.TopoIoTClientRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import q4.c;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lq4/c;", "a", "()Lq4/c;"}, k = 3, mv = {1, 7, 1})
final class IoTClientModule$providerClientRepository$1 extends Lambda implements a<c> {
    final /* synthetic */ com.tplink.libtpnetwork.mesh.context.c $meshNetworkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IoTClientModule$providerClientRepository$1(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(0);
        this.$meshNetworkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final c invoke() {
        return new TopoIoTClientRepository(this.$meshNetworkContext);
    }
}
