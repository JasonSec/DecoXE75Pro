package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.d0;
import gm.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Pair;", "", "it", "Lkotlin/d1;", "a", "(Lkotlin/Pair;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$fSecurePpEventDataProxy$2$1$1 extends Lambda implements l<Pair<? extends Boolean, ? extends Boolean>, d1> {
    final /* synthetic */ d0<Boolean> $this_apply;
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$fSecurePpEventDataProxy$2$1$1(TopoAntivirusRepository topoAntivirusRepository, d0<Boolean> d0Var) {
        super(1);
        this.this$0 = topoAntivirusRepository;
        this.$this_apply = d0Var;
    }

    public final void a(@Nullable Pair<Boolean, Boolean> pair) {
        if (!this.this$0.f59704u && this.this$0.e()) {
            this.$this_apply.n(pair != null ? pair.getSecond() : null);
            this.this$0.f59704u = true;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Pair) obj);
        return d1.f92397a;
    }
}
