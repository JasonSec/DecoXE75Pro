package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import gm.l;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsInfo;", "kotlin.jvm.PlatformType", "it", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "a", "(Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightData$1 extends Lambda implements l<ProfileInsightsResult<ProfileInsightsInfo>, ProfileInsights> {
    final /* synthetic */ Date $endDate;
    final /* synthetic */ String $ownerId;
    final /* synthetic */ Date $startDate;
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightData$1(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository, Date date, String str, Date date2) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
        this.$endDate = date;
        this.$ownerId = str;
        this.$startDate = date2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0035, code lost:
        r13 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.j(r13);
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights invoke(@org.jetbrains.annotations.NotNull com.tplink.nbu.bean.homecare.ProfileInsightsResult<com.tplink.nbu.bean.homecare.ProfileInsightsInfo> r13) {
        /*
            r12 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.f0.p(r13, r0)
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository r0 = r12.this$0
            long r0 = r0.N2()
            java.util.Date r2 = new java.util.Date
            r2.<init>(r0)
            java.util.Date r3 = r12.$endDate
            boolean r2 = pd.a.w(r2, r3)
            if (r2 != 0) goto L_0x002d
            java.util.Date r2 = r12.$endDate
            long r2 = r2.getTime()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x002d
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository r0 = r12.this$0
            java.lang.String r1 = r12.$ownerId
            java.util.Date r2 = r12.$startDate
            java.util.Date r3 = r12.$endDate
            r0.r3(r1, r2, r3, r13)
        L_0x002d:
            java.lang.Object r13 = r13.getResult()
            com.tplink.nbu.bean.homecare.ProfileInsightsInfo r13 = (com.tplink.nbu.bean.homecare.ProfileInsightsInfo) r13
            if (r13 == 0) goto L_0x003b
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r13 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.j(r13)
            if (r13 != 0) goto L_0x004d
        L_0x003b:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r13 = new com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 511(0x1ff, float:7.16E-43)
            r11 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L_0x004d:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository$getCloudPeriodInsightData$1.invoke(com.tplink.nbu.bean.homecare.ProfileInsightsResult):com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights");
    }
}
