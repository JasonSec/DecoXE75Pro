package com.tplink.apps.feature.smart.management.client.viewmodel;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import td.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 7, 1})
final class PairingCodeViewModel$startTimer$1 extends Lambda implements l<Long, d1> {
    final /* synthetic */ PairingCodeViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PairingCodeViewModel$startTimer$1(PairingCodeViewModel pairingCodeViewModel) {
        super(1);
        this.this$0 = pairingCodeViewModel;
    }

    public final void a(Long l10) {
        Long l11 = (Long) this.this$0.f40370e.f();
        Long valueOf = l11 != null ? Long.valueOf(l11.longValue() - 1) : null;
        String l12 = PairingCodeViewModel.f40367i;
        a.l(l12, "change show time x: " + valueOf);
        this.this$0.f40370e.n(valueOf);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Long) obj);
        return d1.f92397a;
    }
}
