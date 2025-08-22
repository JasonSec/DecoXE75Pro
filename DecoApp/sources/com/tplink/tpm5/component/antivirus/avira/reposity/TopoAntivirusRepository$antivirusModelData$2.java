package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.d0;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/d0;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusModel;", "c", "()Landroidx/lifecycle/d0;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$antivirusModelData$2 extends Lambda implements a<d0<AntivirusModel>> {
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$antivirusModelData$2(TopoAntivirusRepository topoAntivirusRepository) {
        super(0);
        this.this$0 = topoAntivirusRepository;
    }

    /* access modifiers changed from: private */
    public static final void d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    /* renamed from: c */
    public final d0<AntivirusModel> invoke() {
        d0<AntivirusModel> d0Var = new d0<>();
        TopoAntivirusRepository topoAntivirusRepository = this.this$0;
        d0Var.r(topoAntivirusRepository.A(), new d0(new TopoAntivirusRepository$antivirusModelData$2$1$1(d0Var, topoAntivirusRepository)));
        d0Var.r(topoAntivirusRepository.D3().e(), new e0(new TopoAntivirusRepository$antivirusModelData$2$1$2(d0Var, topoAntivirusRepository)));
        return d0Var;
    }
}
