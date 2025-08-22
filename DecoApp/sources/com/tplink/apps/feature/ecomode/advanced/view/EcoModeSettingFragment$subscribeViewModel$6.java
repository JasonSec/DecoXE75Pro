package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.data.ecomode.advanced.model.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/c;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/ecomode/advanced/model/c;)V"}, k = 3, mv = {1, 7, 1})
final class EcoModeSettingFragment$subscribeViewModel$6 extends Lambda implements l<c, d1> {
    final /* synthetic */ EcoModeSettingFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeSettingFragment$subscribeViewModel$6(EcoModeSettingFragment ecoModeSettingFragment) {
        super(1);
        this.this$0 = ecoModeSettingFragment;
    }

    public final void a(@Nullable c cVar) {
        if (cVar != null) {
            EcoModeSettingFragment ecoModeSettingFragment = this.this$0;
            EcoModeSettingFragment.N1(ecoModeSettingFragment).f33543o.d0(cVar.h(), cVar.i());
            EcoModeSettingFragment.N1(ecoModeSettingFragment).f33543o.Y(cVar.j());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
