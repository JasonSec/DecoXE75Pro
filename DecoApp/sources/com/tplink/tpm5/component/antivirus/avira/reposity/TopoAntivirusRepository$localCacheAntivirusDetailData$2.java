package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.d0;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/d0;", "Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "b", "()Landroidx/lifecycle/d0;"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$localCacheAntivirusDetailData$2 extends Lambda implements a<d0<AntivirusDetail>> {
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$localCacheAntivirusDetailData$2(TopoAntivirusRepository topoAntivirusRepository) {
        super(0);
        this.this$0 = topoAntivirusRepository;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    /* renamed from: b */
    public final d0<AntivirusDetail> invoke() {
        d0<AntivirusDetail> d0Var = new d0<>();
        TopoAntivirusRepository topoAntivirusRepository = this.this$0;
        d0Var.r(topoAntivirusRepository.J1(), new k0(new TopoAntivirusRepository$localCacheAntivirusDetailData$2$1$1(d0Var, topoAntivirusRepository)));
        return d0Var;
    }
}
