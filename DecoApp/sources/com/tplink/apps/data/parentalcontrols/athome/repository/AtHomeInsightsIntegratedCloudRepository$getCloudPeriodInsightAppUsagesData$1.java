package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages;
import com.tplink.nbu.bean.homecare.DpiAppUsagesInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import gm.l;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/DpiAppUsagesInfo;", "kotlin.jvm.PlatformType", "it", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;", "a", "(Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightAppUsagesData$1 extends Lambda implements l<ProfileInsightsResult<DpiAppUsagesInfo>, ProfileDpiAppUsages> {
    final /* synthetic */ Integer $appId;
    final /* synthetic */ Integer $categoryId;
    final /* synthetic */ Date $endDate;
    final /* synthetic */ String $ownerId;
    final /* synthetic */ Date $startDate;
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightAppUsagesData$1(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository, Date date, String str, Integer num, Integer num2, Date date2) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
        this.$endDate = date;
        this.$ownerId = str;
        this.$appId = num;
        this.$categoryId = num2;
        this.$startDate = date2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003a, code lost:
        r9 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.b(r9);
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages invoke(@org.jetbrains.annotations.NotNull com.tplink.nbu.bean.homecare.ProfileInsightsResult<com.tplink.nbu.bean.homecare.DpiAppUsagesInfo> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.f0.p(r9, r0)
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository r0 = r8.this$0
            long r0 = r0.N2()
            java.util.Date r2 = new java.util.Date
            r2.<init>(r0)
            java.util.Date r3 = r8.$endDate
            boolean r2 = pd.a.w(r2, r3)
            if (r2 != 0) goto L_0x0032
            java.util.Date r2 = r8.$endDate
            long r2 = r2.getTime()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x0032
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository r1 = r8.this$0
            java.lang.String r2 = r8.$ownerId
            java.lang.Integer r3 = r8.$appId
            java.lang.Integer r4 = r8.$categoryId
            java.util.Date r5 = r8.$startDate
            java.util.Date r6 = r8.$endDate
            r7 = r9
            r1.q3(r2, r3, r4, r5, r6, r7)
        L_0x0032:
            java.lang.Object r9 = r9.getResult()
            com.tplink.nbu.bean.homecare.DpiAppUsagesInfo r9 = (com.tplink.nbu.bean.homecare.DpiAppUsagesInfo) r9
            if (r9 == 0) goto L_0x0040
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages r9 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.b(r9)
            if (r9 != 0) goto L_0x004c
        L_0x0040:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages r9 = new com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 7
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r5, r6)
        L_0x004c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightAppUsagesData$1.invoke(com.tplink.nbu.bean.homecare.ProfileInsightsResult):com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages");
    }
}
