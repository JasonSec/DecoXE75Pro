package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientElapsedTime;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.model.c;
import com.tplink.apps.data.parentalcontrols.athome.model.f;
import com.tplink.apps.data.parentalcontrols.athome.model.k;
import com.tplink.nbu.bean.homecare.DpiAppUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiClientUsagesInfo;
import com.tplink.nbu.bean.homecare.DpiUsedAppBean;
import com.tplink.nbu.bean.homecare.DpiUsedCategoryBean;
import com.tplink.nbu.bean.homecare.DpiUsedClientBean;
import com.tplink.nbu.bean.homecare.ProfileAvatarInfoBean;
import com.tplink.nbu.bean.homecare.ProfileElapsedTimeInfo;
import com.tplink.nbu.bean.homecare.ProfileInsightsInfo;
import com.tplink.nbu.bean.homecare.WebsiteBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t\u001a\n\u0010\u000e\u001a\u00020\r*\u00020\f\u001a\n\u0010\u0011\u001a\u00020\u0010*\u00020\u000f\u001a\n\u0010\u0014\u001a\u00020\u0013*\u00020\u0012\u001a\n\u0010\u0017\u001a\u00020\u0016*\u00020\u0015\u001a\n\u0010\u001a\u001a\u00020\u0019*\u00020\u0018\u001a\n\u0010\u001d\u001a\u00020\u001c*\u00020\u001b\u001a\n\u0010 \u001a\u00020\u001f*\u00020\u001e¨\u0006!"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ProfileElapsedTimeInfo;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/f;", "e", "Lcom/tplink/nbu/bean/homecare/ProfileElapsedTimeInfo$ProfileSpendTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/k;", "k", "Lcom/tplink/nbu/bean/homecare/WebsiteBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite;", "i", "Lcom/tplink/nbu/bean/homecare/DpiUsedCategoryBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedAppCategory;", "g", "Lcom/tplink/nbu/bean/homecare/DpiUsedAppBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedApp;", "f", "Lcom/tplink/nbu/bean/homecare/DpiUsedClientBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedClient;", "h", "Lcom/tplink/nbu/bean/homecare/ProfileInsightsInfo;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "j", "Lcom/tplink/nbu/bean/homecare/DpiAppUsagesInfo;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppUsages;", "b", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientUsages;", "d", "Lcom/tplink/nbu/bean/homecare/DpiClientUsagesInfo$DpiClientElapsedBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientElapsedTime;", "c", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarInfoBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/c;", "a", "homeshield_release"}, k = 2, mv = {1, 7, 1})
public final class e0 {
    @NotNull
    public static final c a(@NotNull ProfileAvatarInfoBean profileAvatarInfoBean) {
        f0.p(profileAvatarInfoBean, "<this>");
        String profileId = profileAvatarInfoBean.getProfileId();
        f0.o(profileId, "profileId");
        String avatarId = profileAvatarInfoBean.getAvatarId();
        f0.o(avatarId, "avatarId");
        return new c(profileId, avatarId, (String) null, System.currentTimeMillis());
    }

    @NotNull
    public static final ProfileDpiAppUsages b(@NotNull DpiAppUsagesInfo dpiAppUsagesInfo) {
        f0.p(dpiAppUsagesInfo, "<this>");
        return new ProfileDpiAppUsages(dpiAppUsagesInfo.getElapsedTimeList(), dpiAppUsagesInfo.getTotalElapsedTime(), dpiAppUsagesInfo.getTotalTraffic());
    }

    @NotNull
    public static final ProfileDpiClientElapsedTime c(@NotNull DpiClientUsagesInfo.DpiClientElapsedBean dpiClientElapsedBean) {
        f0.p(dpiClientElapsedBean, "<this>");
        return new ProfileDpiClientElapsedTime(dpiClientElapsedBean.getClientId(), dpiClientElapsedBean.getClientName(), dpiClientElapsedBean.getTotalElapsedTime(), dpiClientElapsedBean.getElapsedTimeList(), dpiClientElapsedBean.getElapsedTimeVariation());
    }

    @NotNull
    public static final ProfileDpiClientUsages d(@NotNull DpiClientUsagesInfo dpiClientUsagesInfo) {
        f0.p(dpiClientUsagesInfo, "<this>");
        List<DpiClientUsagesInfo.DpiClientElapsedBean> clientsUsageList = dpiClientUsagesInfo.getClientsUsageList();
        f0.o(clientsUsageList, "clientsUsageList");
        Iterable<DpiClientUsagesInfo.DpiClientElapsedBean> iterable = clientsUsageList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (DpiClientUsagesInfo.DpiClientElapsedBean dpiClientElapsedBean : iterable) {
            f0.o(dpiClientElapsedBean, "it");
            arrayList.add(c(dpiClientElapsedBean));
        }
        return new ProfileDpiClientUsages(arrayList);
    }

    @NotNull
    public static final f e(@NotNull ProfileElapsedTimeInfo profileElapsedTimeInfo) {
        f0.p(profileElapsedTimeInfo, "<this>");
        List<ProfileElapsedTimeInfo.ProfileSpendTimeBean> profileSpendTimeList = profileElapsedTimeInfo.getProfileSpendTimeList();
        f0.o(profileSpendTimeList, "profileSpendTimeList");
        Iterable<ProfileElapsedTimeInfo.ProfileSpendTimeBean> iterable = profileSpendTimeList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (ProfileElapsedTimeInfo.ProfileSpendTimeBean profileSpendTimeBean : iterable) {
            f0.o(profileSpendTimeBean, "it");
            arrayList.add(k(profileSpendTimeBean));
        }
        return new f(arrayList);
    }

    @NotNull
    public static final ProfileInsightDpiUsedApp f(@NotNull DpiUsedAppBean dpiUsedAppBean) {
        f0.p(dpiUsedAppBean, "<this>");
        return new ProfileInsightDpiUsedApp(String.valueOf(dpiUsedAppBean.getAppId()), dpiUsedAppBean.getAppName(), dpiUsedAppBean.getElapsedTime());
    }

    @NotNull
    public static final ProfileInsightDpiUsedAppCategory g(@NotNull DpiUsedCategoryBean dpiUsedCategoryBean) {
        f0.p(dpiUsedCategoryBean, "<this>");
        return new ProfileInsightDpiUsedAppCategory(String.valueOf(dpiUsedCategoryBean.getCategoryId()), dpiUsedCategoryBean.getCategoryName(), dpiUsedCategoryBean.getElapsedTime());
    }

    @NotNull
    public static final ProfileInsightDpiUsedClient h(@NotNull DpiUsedClientBean dpiUsedClientBean) {
        f0.p(dpiUsedClientBean, "<this>");
        return new ProfileInsightDpiUsedClient(dpiUsedClientBean.getClientId(), dpiUsedClientBean.getClientName(), dpiUsedClientBean.getElapsedTime(), dpiUsedClientBean.getElapsedTimeVariation());
    }

    @NotNull
    public static final ProfileInsightWebsite i(@NotNull WebsiteBean websiteBean) {
        f0.p(websiteBean, "<this>");
        return new ProfileInsightWebsite(websiteBean.getUrl(), websiteBean.getCount(), websiteBean.getSpendTime(), (long) websiteBean.getFlow());
    }

    @NotNull
    public static final ProfileInsights j(@NotNull ProfileInsightsInfo profileInsightsInfo) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        f0.p(profileInsightsInfo, "<this>");
        int totalElapsedTime = profileInsightsInfo.getTotalElapsedTime();
        Integer elapsedTimeVariation = profileInsightsInfo.getElapsedTimeVariation();
        List<WebsiteBean> visitWebsiteList = profileInsightsInfo.getVisitWebsiteList();
        ArrayList arrayList5 = null;
        if (visitWebsiteList != null) {
            Iterable<WebsiteBean> iterable = visitWebsiteList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (WebsiteBean websiteBean : iterable) {
                f0.o(websiteBean, "it");
                arrayList.add(i(websiteBean));
            }
        } else {
            arrayList = null;
        }
        List<WebsiteBean> filterWebsiteList = profileInsightsInfo.getFilterWebsiteList();
        if (filterWebsiteList != null) {
            Iterable<WebsiteBean> iterable2 = filterWebsiteList;
            arrayList2 = new ArrayList(v.Z(iterable2, 10));
            for (WebsiteBean websiteBean2 : iterable2) {
                f0.o(websiteBean2, "it");
                arrayList2.add(i(websiteBean2));
            }
        } else {
            arrayList2 = null;
        }
        List<Integer> elapsedTimeList = profileInsightsInfo.getElapsedTimeList();
        String profileId = profileInsightsInfo.getProfileId();
        List<DpiUsedCategoryBean> mostUsedCategoryList = profileInsightsInfo.getMostUsedCategoryList();
        if (mostUsedCategoryList != null) {
            Iterable<DpiUsedCategoryBean> iterable3 = mostUsedCategoryList;
            arrayList3 = new ArrayList(v.Z(iterable3, 10));
            for (DpiUsedCategoryBean dpiUsedCategoryBean : iterable3) {
                f0.o(dpiUsedCategoryBean, "it");
                arrayList3.add(g(dpiUsedCategoryBean));
            }
        } else {
            arrayList3 = null;
        }
        List<DpiUsedAppBean> mostUsedAppList = profileInsightsInfo.getMostUsedAppList();
        if (mostUsedAppList != null) {
            Iterable<DpiUsedAppBean> iterable4 = mostUsedAppList;
            ArrayList arrayList6 = new ArrayList(v.Z(iterable4, 10));
            for (DpiUsedAppBean dpiUsedAppBean : iterable4) {
                f0.o(dpiUsedAppBean, "it");
                arrayList6.add(f(dpiUsedAppBean));
            }
            arrayList4 = arrayList6;
        } else {
            arrayList4 = null;
        }
        List<DpiUsedClientBean> clientElapsedTimeList = profileInsightsInfo.getClientElapsedTimeList();
        if (clientElapsedTimeList != null) {
            Iterable<DpiUsedClientBean> iterable5 = clientElapsedTimeList;
            arrayList5 = new ArrayList(v.Z(iterable5, 10));
            for (DpiUsedClientBean dpiUsedClientBean : iterable5) {
                f0.o(dpiUsedClientBean, "it");
                arrayList5.add(h(dpiUsedClientBean));
            }
        }
        return new ProfileInsights(totalElapsedTime, elapsedTimeVariation, arrayList, arrayList2, elapsedTimeList, profileId, arrayList3, arrayList4, arrayList5);
    }

    @NotNull
    public static final k k(@NotNull ProfileElapsedTimeInfo.ProfileSpendTimeBean profileSpendTimeBean) {
        f0.p(profileSpendTimeBean, "<this>");
        return new k(profileSpendTimeBean.getProfileId(), profileSpendTimeBean.getElapsedTimeList());
    }
}
