package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsResult;
import gm.l;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsInfo;", "kotlin.jvm.PlatformType", "it", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "a", "(Lcom/tplink/nbu/bean/homecare/ProfileInsightsResult;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightData$1 extends Lambda implements l<ProfileInsightsResult<ProfileInsightsInfo>, ProfileInsights> {
    final /* synthetic */ Date $date;
    final /* synthetic */ boolean $isToday;
    final /* synthetic */ String $ownerId;
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightData$1(boolean z10, AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository, String str, Date date) {
        super(1);
        this.$isToday = z10;
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
        this.$ownerId = str;
        this.$date = date;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002d, code lost:
        r13 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.j(r13);
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights invoke(@org.jetbrains.annotations.NotNull com.tplink.nbu.bean.homecare.ProfileInsightsResult<com.tplink.nbu.bean.homecare.ProfileInsightsInfo> r13) {
        /*
            r12 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.f0.p(r13, r0)
            boolean r0 = r12.$isToday
            if (r0 != 0) goto L_0x0012
            com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository r0 = r12.this$0
            java.lang.String r1 = r12.$ownerId
            java.util.Date r2 = r12.$date
            r0.p3(r1, r2, r13)
        L_0x0012:
            java.lang.Object r0 = r13.getResult()
            if (r0 != 0) goto L_0x0025
            boolean r0 = r12.$isToday
            if (r0 != 0) goto L_0x001d
            goto L_0x0025
        L_0x001d:
            com.tplink.nbu.exception.NbuCloudException r13 = new com.tplink.nbu.exception.NbuCloudException
            java.lang.String r0 = ""
            r13.<init>(r0)
            throw r13
        L_0x0025:
            java.lang.Object r13 = r13.getResult()
            com.tplink.nbu.bean.homecare.ProfileInsightsInfo r13 = (com.tplink.nbu.bean.homecare.ProfileInsightsInfo) r13
            if (r13 == 0) goto L_0x0033
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights r13 = com.tplink.apps.data.parentalcontrols.athome.repository.e0.j(r13)
            if (r13 != 0) goto L_0x0045
        L_0x0033:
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
        L_0x0045:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.repository.AtHomeInsightsIntegratedCloudRepository$getCloudDailyInsightData$1.invoke(com.tplink.nbu.bean.homecare.ProfileInsightsResult):com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights");
    }
}
