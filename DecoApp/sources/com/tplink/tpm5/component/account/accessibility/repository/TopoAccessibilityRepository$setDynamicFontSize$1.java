package com.tplink.tpm5.component.account.accessibility.repository;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import p001if.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lif/a;", "it", "Lkotlin/d1;", "a", "(Lif/a;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAccessibilityRepository$setDynamicFontSize$1 extends Lambda implements l<a, d1> {
    final /* synthetic */ float $dynamicFontSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAccessibilityRepository$setDynamicFontSize$1(float f10) {
        super(1);
        this.$dynamicFontSize = f10;
    }

    public final void a(@NotNull a aVar) {
        f0.p(aVar, "it");
        aVar.i(this.$dynamicFontSize);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
