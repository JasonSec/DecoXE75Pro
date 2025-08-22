package org.koin.dsl;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.KoinApplication;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u00012\u001b\u0010\u0005\u001a\u0017\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u0004*,\u0010\u0007\"\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00042\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0004¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "Lorg/koin/core/KoinApplication;", "Lkotlin/d1;", "Lorg/koin/dsl/KoinAppDeclaration;", "Lkotlin/ExtensionFunctionType;", "appDeclaration", "a", "KoinAppDeclaration", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class b {
    @NotNull
    public static final KoinApplication a(@NotNull l<? super KoinApplication, d1> lVar) {
        f0.q(lVar, "appDeclaration");
        KoinApplication a10 = KoinApplication.f103498c.a();
        lVar.invoke(a10);
        return a10;
    }
}
