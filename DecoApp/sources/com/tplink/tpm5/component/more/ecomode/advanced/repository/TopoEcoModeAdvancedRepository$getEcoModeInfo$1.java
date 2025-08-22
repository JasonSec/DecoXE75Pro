package com.tplink.tpm5.component.more.ecomode.advanced.repository;

import ch.a;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeAdvancedSettingsInfo;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/EcoModeAdvancedBean;", "it", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/EcoModeAdvancedBean;)Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeAdvancedSettingsInfo;"}, k = 3, mv = {1, 7, 1})
final class TopoEcoModeAdvancedRepository$getEcoModeInfo$1 extends Lambda implements l<EcoModeAdvancedBean, EcoModeAdvancedSettingsInfo> {
    final /* synthetic */ TopoEcoModeAdvancedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoEcoModeAdvancedRepository$getEcoModeInfo$1(TopoEcoModeAdvancedRepository topoEcoModeAdvancedRepository) {
        super(1);
        this.this$0 = topoEcoModeAdvancedRepository;
    }

    /* renamed from: a */
    public final EcoModeAdvancedSettingsInfo invoke(@NotNull EcoModeAdvancedBean ecoModeAdvancedBean) {
        f0.p(ecoModeAdvancedBean, "it");
        return a.d(ecoModeAdvancedBean, this.this$0.f62679a.i());
    }
}
