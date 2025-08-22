package com.tplink.apps.data.parentalcontrols.onthego.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.nbu.bean.kidshield.KidProfileInsightsInfo;
import com.tplink.nbu.bean.kidshield.KidProfileInsightsListResult;
import com.tplink.nbu.bean.kidshield.TerminalInsightsBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/tplink/nbu/bean/kidshield/KidProfileInsightsListResult;", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "b", "Lcom/tplink/nbu/bean/kidshield/KidProfileInsightsInfo;", "a", "kidshield_release"}, k = 2, mv = {1, 7, 1})
public final class u0 {
    @NotNull
    public static final ProfileInsights a(@NotNull KidProfileInsightsInfo kidProfileInsightsInfo) {
        ArrayList arrayList;
        f0.p(kidProfileInsightsInfo, "<this>");
        int totalElapsedTime = kidProfileInsightsInfo.getTotalElapsedTime();
        Integer elapsedTimeVariation = kidProfileInsightsInfo.getElapsedTimeVariation();
        List<TerminalInsightsBean.WebsiteBean> visitWebsiteList = kidProfileInsightsInfo.getVisitWebsiteList();
        ArrayList arrayList2 = null;
        if (visitWebsiteList != null) {
            Iterable<TerminalInsightsBean.WebsiteBean> iterable = visitWebsiteList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (TerminalInsightsBean.WebsiteBean websiteBean : iterable) {
                arrayList.add(new ProfileInsightWebsite(websiteBean.getUrl(), websiteBean.getCount(), websiteBean.getSpendTime(), (long) websiteBean.getFlow()));
            }
        } else {
            arrayList = null;
        }
        List<TerminalInsightsBean.WebsiteBean> filterWebsiteList = kidProfileInsightsInfo.getFilterWebsiteList();
        if (filterWebsiteList != null) {
            Iterable<TerminalInsightsBean.WebsiteBean> iterable2 = filterWebsiteList;
            arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (TerminalInsightsBean.WebsiteBean websiteBean2 : iterable2) {
                arrayList2.add(new ProfileInsightWebsite(websiteBean2.getUrl(), websiteBean2.getCount(), websiteBean2.getSpendTime(), (long) websiteBean2.getFlow()));
            }
        }
        return new ProfileInsights(totalElapsedTime, elapsedTimeVariation, arrayList, arrayList2, kidProfileInsightsInfo.getElapsedTimeList(), kidProfileInsightsInfo.getProfileId(), (List) null, (List) null, (List) null, 448, (u) null);
    }

    @NotNull
    public static final List<ProfileInsights> b(@NotNull KidProfileInsightsListResult kidProfileInsightsListResult) {
        f0.p(kidProfileInsightsListResult, "<this>");
        List<KidProfileInsightsInfo> profileInsightsList = kidProfileInsightsListResult.getProfileInsightsList();
        if (profileInsightsList == null) {
            return CollectionsKt__CollectionsKt.F();
        }
        Iterable<KidProfileInsightsInfo> iterable = profileInsightsList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (KidProfileInsightsInfo kidProfileInsightsInfo : iterable) {
            f0.o(kidProfileInsightsInfo, "it");
            arrayList.add(a(kidProfileInsightsInfo));
        }
        return arrayList;
    }
}
