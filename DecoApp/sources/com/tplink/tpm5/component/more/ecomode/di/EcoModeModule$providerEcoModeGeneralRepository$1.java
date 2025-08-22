package com.tplink.tpm5.component.more.ecomode.di;

import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.ecomode.general.repository.TopoEcoModeGeneralRepository;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ls4/a;", "a", "()Ls4/a;"}, k = 3, mv = {1, 7, 1})
final class EcoModeModule$providerEcoModeGeneralRepository$1 extends Lambda implements a<s4.a> {
    final /* synthetic */ c $networkContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeModule$providerEcoModeGeneralRepository$1(c cVar) {
        super(0);
        this.$networkContext = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final s4.a invoke() {
        return new TopoEcoModeGeneralRepository(this.$networkContext);
    }
}
