package org.koin.dsl;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.module.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u001b\u0010\b\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006¢\u0006\u0002\b\u0007*,\u0010\n\"\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00072\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0007¨\u0006\u000b"}, d2 = {"", "createdAtStart", "override", "Lkotlin/Function1;", "Lorg/koin/core/module/a;", "Lkotlin/d1;", "Lorg/koin/dsl/ModuleDeclaration;", "Lkotlin/ExtensionFunctionType;", "moduleDeclaration", "a", "ModuleDeclaration", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class c {
    @NotNull
    public static final a a(boolean z10, boolean z11, @NotNull l<? super a, d1> lVar) {
        f0.q(lVar, "moduleDeclaration");
        a aVar = new a(z10, z11);
        lVar.invoke(aVar);
        return aVar;
    }

    @NotNull
    public static /* synthetic */ a b(boolean z10, boolean z11, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return a(z10, z11, lVar);
    }
}
