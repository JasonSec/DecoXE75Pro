package com.tplink.apps.feature.nat.scaffold.viewmodel;

import com.tplink.apps.data.nat.scaffold.model.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/nat/scaffold/model/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/nat/scaffold/model/a;)V"}, k = 3, mv = {1, 7, 1})
final class NatViewModel$setNatEnable$2 extends Lambda implements l<a, d1> {
    final /* synthetic */ NatViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NatViewModel$setNatEnable$2(NatViewModel natViewModel) {
        super(1);
        this.this$0 = natViewModel;
    }

    public final void a(a aVar) {
        this.this$0.k().n(Boolean.TRUE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
