package com.tplink.tpm5.component.smart.tss.di;

import com.tplink.apps.data.tss.repository.f;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.smart.tss.repository.TopoTssLocalRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import yf.b;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/data/tss/repository/f;", "a", "()Lcom/tplink/apps/data/tss/repository/f;"}, k = 3, mv = {1, 7, 1})
final class TssModule$providerTssLocalRepository$1 extends Lambda implements a<f> {
    final /* synthetic */ c $networkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssModule$providerTssLocalRepository$1(c cVar) {
        super(0);
        this.$networkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final f invoke() {
        c cVar = this.$networkContext;
        b m10 = b.m();
        f0.o(m10, "getInstance()");
        return new TopoTssLocalRepository(cVar, m10);
    }
}
