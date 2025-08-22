package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;)V"}, k = 3, mv = {1, 7, 1})
final class EcoModeSelectFragment$subscribeViewModel$1 extends Lambda implements l<EcoModeAdvancedSettingsInfo, d1> {
    final /* synthetic */ EcoModeSelectFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeSelectFragment$subscribeViewModel$1(EcoModeSelectFragment ecoModeSelectFragment) {
        super(1);
        this.this$0 = ecoModeSelectFragment;
    }

    public final void a(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        EcoModeSelectFragment ecoModeSelectFragment = this.this$0;
        PowerModeBean powerMode = ecoModeAdvancedSettingsInfo.getPowerMode();
        ecoModeSelectFragment.T1(powerMode != null ? powerMode.getType() : null);
        EcoModeViewModel.W4(this.this$0.H1(), (String) null, 1, (Object) null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((EcoModeAdvancedSettingsInfo) obj);
        return d1.f92397a;
    }
}
