package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.d0;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/d0;", "", "d", "()Landroidx/lifecycle/d0;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$clientIsolationData$2 extends Lambda implements a<d0<Integer>> {
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$clientIsolationData$2(TopoAntivirusRepository topoAntivirusRepository) {
        super(0);
        this.this$0 = topoAntivirusRepository;
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    /* renamed from: d */
    public final d0<Integer> invoke() {
        d0<Integer> d0Var = new d0<>();
        TopoAntivirusRepository topoAntivirusRepository = this.this$0;
        d0Var.r(topoAntivirusRepository.K3().m0(), new f0(new TopoAntivirusRepository$clientIsolationData$2$1$1(topoAntivirusRepository)));
        d0Var.r(topoAntivirusRepository.L3().b0(), new g0(new TopoAntivirusRepository$clientIsolationData$2$1$2(topoAntivirusRepository)));
        d0Var.r(topoAntivirusRepository.J3().i(), new h0(new TopoAntivirusRepository$clientIsolationData$2$1$3(d0Var, topoAntivirusRepository)));
        return d0Var;
    }
}
