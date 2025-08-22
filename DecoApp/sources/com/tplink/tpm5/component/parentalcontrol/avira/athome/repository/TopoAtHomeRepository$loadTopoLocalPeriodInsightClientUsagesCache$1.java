package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.apps.data.parentalcontrols.athome.repository.e0;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "it", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;"}, k = 3, mv = {1, 7, 1})
final class TopoAtHomeRepository$loadTopoLocalPeriodInsightClientUsagesCache$1 extends Lambda implements l<DpiClientUsagesInfo, ProfileDpiClientUsages> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoAtHomeRepository$loadTopoLocalPeriodInsightClientUsagesCache$1 f75349a = new TopoAtHomeRepository$loadTopoLocalPeriodInsightClientUsagesCache$1();

    TopoAtHomeRepository$loadTopoLocalPeriodInsightClientUsagesCache$1() {
        super(1);
    }

    /* renamed from: a */
    public final ProfileDpiClientUsages invoke(@NotNull DpiClientUsagesInfo dpiClientUsagesInfo) {
        f0.p(dpiClientUsagesInfo, "it");
        return e0.d(dpiClientUsagesInfo);
    }
}
