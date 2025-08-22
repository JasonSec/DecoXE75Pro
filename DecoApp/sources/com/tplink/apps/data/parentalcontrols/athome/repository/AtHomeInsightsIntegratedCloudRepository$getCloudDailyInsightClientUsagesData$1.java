package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import gm.l;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "kotlin.jvm.PlatformType", "it", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "a", "(Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightClientUsagesData$1 extends Lambda implements l<ProfileInsightsResult<DpiClientUsagesInfo>, ProfileDpiClientUsages> {
    final /* synthetic */ Date $date;
    final /* synthetic */ String $ownerId;
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightClientUsagesData$1(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository, Date date, String str) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
        this.$date = date;
        this.$ownerId = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        r5 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.d(r5);
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages invoke(@org.jetbrains.annotations.NotNull com.tplink.nbu.bean.homecare.ProfileInsightsResult<com.tplink.nbu.bean.homecare.DpiClientUsagesInfo> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.util.Date r0 = new java.util.Date
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository r1 = r4.this$0
            long r1 = r1.N2()
            r0.<init>(r1)
            java.util.Date r1 = r4.$date
            boolean r0 = pd.a.w(r0, r1)
            r1 = 0
            if (r0 != 0) goto L_0x0022
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository r0 = r4.this$0
            java.lang.String r2 = r4.$ownerId
            java.util.Date r3 = r4.$date
            r0.s3(r2, r3, r1, r5)
        L_0x0022:
            java.lang.Object r5 = r5.getResult()
            com.tplink.nbu.bean.homecare.DpiClientUsagesInfo r5 = (com.tplink.nbu.bean.homecare.DpiClientUsagesInfo) r5
            if (r5 == 0) goto L_0x0030
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages r5 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.d(r5)
            if (r5 != 0) goto L_0x0036
        L_0x0030:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages r5 = new com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages
            r0 = 1
            r5.<init>(r1, r0, r1)
        L_0x0036:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightClientUsagesData$1.invoke(com.tplink.nbu.bean.homecare.ProfileInsightsResult):com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages");
    }
}
