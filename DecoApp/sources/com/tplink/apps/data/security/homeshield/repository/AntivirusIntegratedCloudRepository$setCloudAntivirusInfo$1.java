package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.AntivirusStateBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/AntivirusStateBean;", "antivirusStateBean", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/AntivirusStateBean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$setCloudAntivirusInfo$1 extends Lambda implements l<AntivirusStateBean, Boolean> {
    final /* synthetic */ boolean $isChecked;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$setCloudAntivirusInfo$1(boolean z10) {
        super(1);
        this.$isChecked = z10;
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull AntivirusStateBean antivirusStateBean) {
        f0.p(antivirusStateBean, "antivirusStateBean");
        return Boolean.valueOf(antivirusStateBean.isEnabled() == this.$isChecked);
    }
}
