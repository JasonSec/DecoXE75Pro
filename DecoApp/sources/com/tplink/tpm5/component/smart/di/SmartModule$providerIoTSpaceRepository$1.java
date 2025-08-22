package com.tplink.tpm5.component.smart.di;

import com.tplink.tpm5.component.smart.repository.TopoIoTSpaceRepository;
import gm.a;
import k5.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lk5/c;", "a", "()Lk5/c;"}, k = 3, mv = {1, 7, 1})
final class SmartModule$providerIoTSpaceRepository$1 extends Lambda implements a<c> {
    final /* synthetic */ com.tplink.libtpnetwork.mesh.context.c $networkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SmartModule$providerIoTSpaceRepository$1(com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(0);
        this.$networkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final c invoke() {
        return new TopoIoTSpaceRepository(this.$networkContext);
    }
}
