package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.h;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareInsightHistoryResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareInsightHistoryResult;", "it", "Lcom/tplink/apps/data/parentalcontrols/athome/model/h;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareInsightHistoryResult;)Lcom/tplink/apps/data/parentalcontrols/athome/model/h;"}, k = 3, mv = {1, 7, 1})
final class TopoHomeCareParentControlRepository$getActivitiesHistory$1 extends Lambda implements l<HomeCareInsightHistoryResult, h> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoHomeCareParentControlRepository$getActivitiesHistory$1 f75533a = new TopoHomeCareParentControlRepository$getActivitiesHistory$1();

    TopoHomeCareParentControlRepository$getActivitiesHistory$1() {
        super(1);
    }

    /* renamed from: a */
    public final h invoke(@NotNull HomeCareInsightHistoryResult homeCareInsightHistoryResult) {
        f0.p(homeCareInsightHistoryResult, "it");
        return c1.t(homeCareInsightHistoryResult);
    }
}
