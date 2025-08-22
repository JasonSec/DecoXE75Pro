package com.tplink.tpm5.component.more.afc.di;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.afc.repository.TopoAfcRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lg4/a;", "a", "()Lg4/a;"}, k = 3, mv = {1, 7, 1})
final class AfcModule$providerAfcRepository$1 extends Lambda implements a<g4.a> {
    final /* synthetic */ c $networkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AfcModule$providerAfcRepository$1(c cVar) {
        super(0);
        this.$networkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final g4.a invoke() {
        return new TopoAfcRepository(this.$networkContext);
    }
}
