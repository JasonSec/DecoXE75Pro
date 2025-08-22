package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.FamilyTimeBean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0000*\u00020\u0001¨\u0006\u0004"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/FamilyTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/FamilyTime;", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class z1 {
    @NotNull
    public static final FamilyTime a(@NotNull FamilyTimeBean familyTimeBean) {
        f0.p(familyTimeBean, "<this>");
        return new FamilyTime(familyTimeBean.getEnable(), familyTimeBean.getTime(), familyTimeBean.getRemainingTime(), familyTimeBean.getEndTimestamp(), familyTimeBean.getClientList());
    }

    @NotNull
    public static final FamilyTimeBean b(@NotNull FamilyTime familyTime) {
        f0.p(familyTime, "<this>");
        FamilyTimeBean familyTimeBean = new FamilyTimeBean();
        familyTimeBean.setEnable(familyTime.getEnable());
        familyTimeBean.setTime(familyTime.getTime());
        familyTimeBean.setRemainingTime(familyTime.getRemainingTime());
        familyTimeBean.setEndTimestamp(familyTime.getEndTimestamp());
        familyTimeBean.setClientList(familyTime.getClientList());
        return familyTimeBean;
    }
}
