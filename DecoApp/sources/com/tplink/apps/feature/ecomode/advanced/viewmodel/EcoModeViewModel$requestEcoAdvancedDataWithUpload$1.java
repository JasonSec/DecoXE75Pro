package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.apps.feature.ecomode.analysis.EcoModeAdvancedAnalysisBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;)V"}, k = 3, mv = {1, 7, 1})
final class EcoModeViewModel$requestEcoAdvancedDataWithUpload$1 extends Lambda implements l<EcoModeAdvancedSettingsInfo, d1> {
    final /* synthetic */ EcoModeViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeViewModel$requestEcoAdvancedDataWithUpload$1(EcoModeViewModel ecoModeViewModel) {
        super(1);
        this.this$0 = ecoModeViewModel;
    }

    public final void a(EcoModeAdvancedSettingsInfo ecoModeAdvancedSettingsInfo) {
        EcoModeViewModel ecoModeViewModel = this.this$0;
        f0.o(ecoModeAdvancedSettingsInfo, "it");
        ecoModeViewModel.U4(ecoModeAdvancedSettingsInfo);
        this.this$0.e("CategoryEcoMode", "ActionEnter", new EcoModeAdvancedAnalysisBean(ecoModeAdvancedSettingsInfo.getPowerMode(), ecoModeAdvancedSettingsInfo.getEnable(), 2).toString());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((EcoModeAdvancedSettingsInfo) obj);
        return d1.f92397a;
    }
}
