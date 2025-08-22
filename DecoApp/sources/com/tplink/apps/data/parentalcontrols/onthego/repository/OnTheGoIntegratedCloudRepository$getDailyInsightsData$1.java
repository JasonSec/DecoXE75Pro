package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.nbu.bean.kidshield.KidProfileInsightsListResult;
import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005 \u0002*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/KidShieldResult;", "Lcom/tplink/nbu/bean/kidshield/KidProfileInsightsListResult;", "kotlin.jvm.PlatformType", "it", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "a", "(Lcom/tplink/nbu/bean/kidshield/KidShieldResult;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class OnTheGoIntegratedCloudRepository$getDailyInsightsData$1 extends Lambda implements l<KidShieldResult<KidProfileInsightsListResult>, List<? extends ProfileInsights>> {

    /* renamed from: a  reason: collision with root package name */
    public static final OnTheGoIntegratedCloudRepository$getDailyInsightsData$1 f28858a = new OnTheGoIntegratedCloudRepository$getDailyInsightsData$1();

    OnTheGoIntegratedCloudRepository$getDailyInsightsData$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<ProfileInsights> invoke(@NotNull KidShieldResult<KidProfileInsightsListResult> kidShieldResult) {
        f0.p(kidShieldResult, "it");
        if (kidShieldResult.getCode() == 0) {
            KidProfileInsightsListResult result = kidShieldResult.getResult();
            f0.o(result, "it.result");
            return u0.b(result);
        }
        throw new NbuCloudException(kidShieldResult.getCode(), kidShieldResult.getMessage());
    }
}
