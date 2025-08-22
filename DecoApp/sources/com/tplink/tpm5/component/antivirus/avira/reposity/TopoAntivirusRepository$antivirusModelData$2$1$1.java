package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.d0;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/security/homeshield/model/AntivirusDetail;)V"}, k = 3, mv = {1, 7, 1})
final class TopoAntivirusRepository$antivirusModelData$2$1$1 extends Lambda implements l<AntivirusDetail, d1> {
    final /* synthetic */ d0<AntivirusModel> $this_apply;
    final /* synthetic */ TopoAntivirusRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoAntivirusRepository$antivirusModelData$2$1$1(d0<AntivirusModel> d0Var, TopoAntivirusRepository topoAntivirusRepository) {
        super(1);
        this.$this_apply = d0Var;
        this.this$0 = topoAntivirusRepository;
    }

    public final void a(@Nullable AntivirusDetail antivirusDetail) {
        if (antivirusDetail != null) {
            this.$this_apply.n(antivirusDetail.getModulesStatus());
            this.this$0.R3();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((AntivirusDetail) obj);
        return d1.f92397a;
    }
}
