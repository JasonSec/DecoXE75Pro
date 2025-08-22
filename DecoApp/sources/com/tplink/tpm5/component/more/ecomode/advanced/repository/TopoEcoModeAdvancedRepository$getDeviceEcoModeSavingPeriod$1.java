package com.tplink.tpm5.component.more.ecomode.advanced.repository;

import ch.a;
import com.tplink.apps.data.ecomode.advanced.model.c;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.SavingPowerPeriodBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/SavingPowerPeriodBean;", "it", "Lcom/tplink/apps/data/ecomode/advanced/model/c;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/more/ecomode/advanced/repository/bo/SavingPowerPeriodBean;)Lcom/tplink/apps/data/ecomode/advanced/model/c;"}, k = 3, mv = {1, 7, 1})
final class TopoEcoModeAdvancedRepository$getDeviceEcoModeSavingPeriod$1 extends Lambda implements l<SavingPowerPeriodBean, c> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoEcoModeAdvancedRepository$getDeviceEcoModeSavingPeriod$1 f62683a = new TopoEcoModeAdvancedRepository$getDeviceEcoModeSavingPeriod$1();

    TopoEcoModeAdvancedRepository$getDeviceEcoModeSavingPeriod$1() {
        super(1);
    }

    /* renamed from: a */
    public final c invoke(@NotNull SavingPowerPeriodBean savingPowerPeriodBean) {
        f0.p(savingPowerPeriodBean, "it");
        return a.g(savingPowerPeriodBean);
    }
}
