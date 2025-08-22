package com.tplink.apps.data.report.model;

import com.tplink.nbu.bean.homecare.AntivirusClientBean;
import com.tplink.nbu.bean.homecare.AntivirusDefenseBean;
import com.tplink.nbu.bean.homecare.AntivirusScanBean;
import com.tplink.nbu.bean.homecare.DpiMonthlyReportResult;
import com.tplink.nbu.bean.homecare.DpiProfileReportBean;
import com.tplink.nbu.bean.homecare.DpiReportAppInfo;
import com.tplink.nbu.bean.homecare.ElapsedTimeInfo;
import com.tplink.nbu.bean.homecare.FamilyCareAnalysisBean;
import com.tplink.nbu.bean.homecare.FamilyCareProfileBean;
import com.tplink.nbu.bean.homecare.FamilyCareRankingBean;
import com.tplink.nbu.bean.homecare.MonthlyReportResult;
import com.tplink.nbu.bean.homecare.SmartAnalysisBean;
import com.tplink.nbu.bean.homecare.SmartBean;
import com.tplink.nbu.bean.homecare.SmartInfoBean;
import com.tplink.nbu.bean.homecare.TrafficInfo;
import com.tplink.nbu.bean.homecare.WebsiteBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0003\u001a\f\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0006\u001a\f\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\t\u001a\f\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\f\u001a\f\u0010\u0011\u001a\u00020\u0010*\u0004\u0018\u00010\u000f\u001a\n\u0010\u0014\u001a\u00020\u0013*\u00020\u0012\u001a\n\u0010\u0017\u001a\u00020\u0016*\u00020\u0015\u001a\f\u0010\u001a\u001a\u00020\u0019*\u0004\u0018\u00010\u0018\u001a\f\u0010\u001d\u001a\u00020\u001c*\u0004\u0018\u00010\u001b\u001a\f\u0010 \u001a\u00020\u001f*\u0004\u0018\u00010\u001e\u001a\f\u0010#\u001a\u00020\"*\u0004\u0018\u00010!\u001a\f\u0010&\u001a\u00020%*\u0004\u0018\u00010$\u001a\f\u0010)\u001a\u00020(*\u0004\u0018\u00010'\u001a\f\u0010,\u001a\u00020+*\u0004\u0018\u00010*\u001a\f\u0010/\u001a\u00020.*\u0004\u0018\u00010-\u001a\f\u00102\u001a\u000201*\u0004\u0018\u000100\u001a\f\u00105\u001a\u000204*\u0004\u0018\u000103\u001a\f\u00108\u001a\u000207*\u0004\u0018\u000106\u001a\f\u0010;\u001a\u00020:*\u0004\u0018\u000109\u001a\f\u0010>\u001a\u00020=*\u0004\u0018\u00010<\u001a\f\u0010A\u001a\u00020@*\u0004\u0018\u00010?¨\u0006B"}, d2 = {"Lcom/tplink/nbu/bean/homecare/MonthlyReportResult;", "Lcom/tplink/apps/data/report/model/MonthlyReportResult;", "n", "Lcom/tplink/nbu/bean/homecare/DpiMonthlyReportResult;", "Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "h", "Lcom/tplink/nbu/bean/homecare/AntivirusAnalysisBean;", "Lcom/tplink/apps/data/report/model/AntivirusReportBean;", "a", "Lcom/tplink/nbu/bean/homecare/AntivirusDefenseBean;", "Lcom/tplink/apps/data/report/model/AntivirusDefenseBean;", "c", "Lcom/tplink/nbu/bean/homecare/AntivirusScanBean;", "Lcom/tplink/apps/data/report/model/AntivirusScanBean;", "d", "Lcom/tplink/nbu/bean/homecare/AntivirusClientBean;", "Lcom/tplink/apps/data/report/model/AntivirusClientBean;", "b", "Lcom/tplink/nbu/bean/homecare/AntivirusClientBean$NewConnectClient;", "Lcom/tplink/apps/data/report/model/NewConnectClient;", "e", "Lcom/tplink/nbu/bean/homecare/AntivirusClientBean$Type;", "Lcom/tplink/apps/data/report/model/Type;", "u", "Lcom/tplink/nbu/bean/homecare/FamilyCareAnalysisBean;", "Lcom/tplink/apps/data/report/model/ParentControlReportBean;", "l", "Lcom/tplink/nbu/bean/homecare/DpiProfileReportBean;", "Lcom/tplink/apps/data/report/model/DpiProfileReportBean;", "f", "Lcom/tplink/nbu/bean/homecare/TrafficInfo;", "Lcom/tplink/apps/data/report/model/TrafficInfo;", "t", "Lcom/tplink/nbu/bean/homecare/ElapsedTimeInfo;", "Lcom/tplink/apps/data/report/model/ElapsedTimeInfo;", "i", "Lcom/tplink/nbu/bean/homecare/DpiReportAppInfo;", "Lcom/tplink/apps/data/report/model/DpiReportAppInfo;", "g", "Lcom/tplink/nbu/bean/homecare/WebsiteBean;", "Lcom/tplink/apps/data/report/model/WebsiteBean;", "v", "Lcom/tplink/nbu/bean/homecare/FamilyCareRankingBean;", "Lcom/tplink/apps/data/report/model/FamilyCareRankingBean;", "k", "Lcom/tplink/nbu/bean/homecare/FamilyCareRankingBean$SpentTimeBean;", "Lcom/tplink/apps/data/report/model/SpentTimeBean;", "r", "Lcom/tplink/nbu/bean/homecare/FamilyCareRankingBean$FlowBean;", "Lcom/tplink/apps/data/report/model/FlowBean;", "m", "Lcom/tplink/nbu/bean/homecare/FamilyCareProfileBean;", "Lcom/tplink/apps/data/report/model/FamilyCareProfileBean;", "j", "Lcom/tplink/nbu/bean/homecare/FamilyCareProfileBean$SpentTimeSlotBean;", "Lcom/tplink/apps/data/report/model/SpentTimeSlotBean;", "s", "Lcom/tplink/nbu/bean/homecare/SmartAnalysisBean;", "Lcom/tplink/apps/data/report/model/SmartReportBean;", "p", "Lcom/tplink/nbu/bean/homecare/SmartBean;", "Lcom/tplink/apps/data/report/model/SmartBean;", "o", "Lcom/tplink/nbu/bean/homecare/SmartInfoBean;", "Lcom/tplink/apps/data/report/model/SmartInfoBean;", "q", "report_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r2 = r4.getDefense();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.data.report.model.AntivirusReportBean a(@org.jetbrains.annotations.Nullable com.tplink.nbu.bean.homecare.AntivirusAnalysisBean r4) {
        /*
            com.tplink.apps.data.report.model.AntivirusReportBean r0 = new com.tplink.apps.data.report.model.AntivirusReportBean
            r1 = 0
            if (r4 == 0) goto L_0x0010
            com.tplink.nbu.bean.homecare.AntivirusDefenseBean r2 = r4.getDefense()
            if (r2 == 0) goto L_0x0010
            com.tplink.apps.data.report.model.AntivirusDefenseBean r2 = c(r2)
            goto L_0x0011
        L_0x0010:
            r2 = r1
        L_0x0011:
            if (r4 == 0) goto L_0x001e
            com.tplink.nbu.bean.homecare.AntivirusScanBean r3 = r4.getScan()
            if (r3 == 0) goto L_0x001e
            com.tplink.apps.data.report.model.AntivirusScanBean r3 = d(r3)
            goto L_0x001f
        L_0x001e:
            r3 = r1
        L_0x001f:
            if (r4 == 0) goto L_0x002b
            com.tplink.nbu.bean.homecare.AntivirusClientBean r4 = r4.getClient()
            if (r4 == 0) goto L_0x002b
            com.tplink.apps.data.report.model.AntivirusClientBean r1 = b(r4)
        L_0x002b:
            r0.<init>(r2, r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.report.model.a.a(com.tplink.nbu.bean.homecare.AntivirusAnalysisBean):com.tplink.apps.data.report.model.AntivirusReportBean");
    }

    @NotNull
    public static final AntivirusClientBean b(@Nullable AntivirusClientBean antivirusClientBean) {
        List<Integer> list;
        List<AntivirusClientBean.Type> typeList;
        List<AntivirusClientBean.NewConnectClient> newConnectList;
        ArrayList arrayList = new ArrayList();
        if (!(antivirusClientBean == null || (newConnectList = antivirusClientBean.getNewConnectList()) == null)) {
            for (AntivirusClientBean.NewConnectClient newConnectClient : newConnectList) {
                f0.o(newConnectClient, "it");
                arrayList.add(e(newConnectClient));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!(antivirusClientBean == null || (typeList = antivirusClientBean.getTypeList()) == null)) {
            for (AntivirusClientBean.Type type : typeList) {
                f0.o(type, "it");
                arrayList2.add(u(type));
            }
        }
        if (antivirusClientBean == null || (list = antivirusClientBean.getDailyConnectCountList()) == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        return new AntivirusClientBean(arrayList, arrayList2, list);
    }

    @NotNull
    public static final AntivirusDefenseBean c(@Nullable AntivirusDefenseBean antivirusDefenseBean) {
        List<Integer> list;
        int i10 = 0;
        int totalCount = antivirusDefenseBean != null ? antivirusDefenseBean.getTotalCount() : 0;
        if (antivirusDefenseBean != null) {
            i10 = antivirusDefenseBean.getLastTotalCount();
        }
        if (antivirusDefenseBean == null || (list = antivirusDefenseBean.getDailyCountList()) == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        return new AntivirusDefenseBean(totalCount, i10, list);
    }

    @NotNull
    public static final AntivirusScanBean d(@Nullable AntivirusScanBean antivirusScanBean) {
        int i10 = 0;
        int scanCount = antivirusScanBean != null ? antivirusScanBean.getScanCount() : 0;
        if (antivirusScanBean != null) {
            i10 = antivirusScanBean.getOptimizationCount();
        }
        return new AntivirusScanBean(scanCount, i10);
    }

    @NotNull
    public static final NewConnectClient e(@NotNull AntivirusClientBean.NewConnectClient newConnectClient) {
        f0.p(newConnectClient, "<this>");
        String name = newConnectClient.getName();
        f0.o(name, "name");
        String type = newConnectClient.getType();
        f0.o(type, "type");
        String mac = newConnectClient.getMac();
        f0.o(mac, "mac");
        return new NewConnectClient(name, type, mac, newConnectClient.getTimestamp(), (Boolean) null, (Boolean) null, (Integer) null, 112, (u) null);
    }

    @NotNull
    public static final DpiProfileReportBean f(@Nullable DpiProfileReportBean dpiProfileReportBean) {
        List<WebsiteBean> mostBlockedWebsites;
        List<WebsiteBean> mostVisitedWebsites;
        List<DpiReportAppInfo> mostUsedAppsByTime;
        List<DpiReportAppInfo> mostUsedAppsByTraffic;
        List<DpiReportAppInfo> mostUsedCategoriesByTime;
        List<DpiReportAppInfo> mostUsedCategoriesByTraffic;
        ArrayList arrayList = new ArrayList();
        if (!(dpiProfileReportBean == null || (mostUsedCategoriesByTraffic = dpiProfileReportBean.getMostUsedCategoriesByTraffic()) == null)) {
            for (DpiReportAppInfo g10 : mostUsedCategoriesByTraffic) {
                arrayList.add(g(g10));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!(dpiProfileReportBean == null || (mostUsedCategoriesByTime = dpiProfileReportBean.getMostUsedCategoriesByTime()) == null)) {
            for (DpiReportAppInfo g11 : mostUsedCategoriesByTime) {
                arrayList2.add(g(g11));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!(dpiProfileReportBean == null || (mostUsedAppsByTraffic = dpiProfileReportBean.getMostUsedAppsByTraffic()) == null)) {
            for (DpiReportAppInfo g12 : mostUsedAppsByTraffic) {
                arrayList3.add(g(g12));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (!(dpiProfileReportBean == null || (mostUsedAppsByTime = dpiProfileReportBean.getMostUsedAppsByTime()) == null)) {
            for (DpiReportAppInfo g13 : mostUsedAppsByTime) {
                arrayList4.add(g(g13));
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!(dpiProfileReportBean == null || (mostVisitedWebsites = dpiProfileReportBean.getMostVisitedWebsites()) == null)) {
            for (WebsiteBean v10 : mostVisitedWebsites) {
                arrayList5.add(v(v10));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        if (!(dpiProfileReportBean == null || (mostBlockedWebsites = dpiProfileReportBean.getMostBlockedWebsites()) == null)) {
            for (WebsiteBean v11 : mostBlockedWebsites) {
                arrayList6.add(v(v11));
            }
        }
        ElapsedTimeInfo elapsedTimeInfo = null;
        String profileId = dpiProfileReportBean != null ? dpiProfileReportBean.getProfileId() : null;
        String profileName = dpiProfileReportBean != null ? dpiProfileReportBean.getProfileName() : null;
        TrafficInfo t10 = t(dpiProfileReportBean != null ? dpiProfileReportBean.getTrafficInfo() : null);
        if (dpiProfileReportBean != null) {
            elapsedTimeInfo = dpiProfileReportBean.getElapsedTimeInfo();
        }
        return new DpiProfileReportBean(profileId, profileName, t10, i(elapsedTimeInfo), arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6);
    }

    @NotNull
    public static final DpiReportAppInfo g(@Nullable DpiReportAppInfo dpiReportAppInfo) {
        String str = null;
        Integer categoryId = dpiReportAppInfo != null ? dpiReportAppInfo.getCategoryId() : null;
        int intValue = categoryId == null ? 0 : categoryId.intValue();
        String categoryName = dpiReportAppInfo != null ? dpiReportAppInfo.getCategoryName() : null;
        Integer appId = dpiReportAppInfo != null ? dpiReportAppInfo.getAppId() : null;
        int intValue2 = appId == null ? 0 : appId.intValue();
        if (dpiReportAppInfo != null) {
            str = dpiReportAppInfo.getAppName();
        }
        return new DpiReportAppInfo(intValue, categoryName, intValue2, str, dpiReportAppInfo != null ? dpiReportAppInfo.getElapsedTime() : 0, dpiReportAppInfo != null ? dpiReportAppInfo.getTraffic() : 0);
    }

    @NotNull
    public static final DpiMonthlyReportResult h(@Nullable DpiMonthlyReportResult dpiMonthlyReportResult) {
        List<DpiProfileReportBean> dpiProfileReportList;
        DpiProfileReportBean f10;
        ArrayList arrayList = new ArrayList();
        if (!(dpiMonthlyReportResult == null || (dpiProfileReportList = dpiMonthlyReportResult.getDpiProfileReportList()) == null)) {
            for (DpiProfileReportBean dpiProfileReportBean : dpiProfileReportList) {
                if (!(dpiProfileReportBean == null || (f10 = f(dpiProfileReportBean)) == null)) {
                    arrayList.add(f10);
                }
            }
        }
        SmartAnalysisBean smartAnalysisBean = null;
        AntivirusReportBean a10 = a(dpiMonthlyReportResult != null ? dpiMonthlyReportResult.getAntivirusAnalysis() : null);
        if (dpiMonthlyReportResult != null) {
            smartAnalysisBean = dpiMonthlyReportResult.getSmart();
        }
        return new DpiMonthlyReportResult(a10, arrayList, p(smartAnalysisBean));
    }

    @NotNull
    public static final ElapsedTimeInfo i(@Nullable ElapsedTimeInfo elapsedTimeInfo) {
        int elapsedTimeInfo2 = elapsedTimeInfo != null ? elapsedTimeInfo.getElapsedTimeInfo() : 0;
        List<Integer> list = null;
        List<Integer> weekDayList = elapsedTimeInfo != null ? elapsedTimeInfo.getWeekDayList() : null;
        if (weekDayList == null) {
            weekDayList = CollectionsKt__CollectionsKt.F();
        }
        if (elapsedTimeInfo != null) {
            list = elapsedTimeInfo.getWeekEndList();
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        return new ElapsedTimeInfo(elapsedTimeInfo2, weekDayList, list);
    }

    @NotNull
    public static final FamilyCareProfileBean j(@Nullable FamilyCareProfileBean familyCareProfileBean) {
        List<WebsiteBean> filterWebsiteList;
        List<WebsiteBean> visitWebsiteList;
        ArrayList arrayList = new ArrayList();
        if (!(familyCareProfileBean == null || (visitWebsiteList = familyCareProfileBean.getVisitWebsiteList()) == null)) {
            for (WebsiteBean v10 : visitWebsiteList) {
                arrayList.add(v(v10));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!(familyCareProfileBean == null || (filterWebsiteList = familyCareProfileBean.getFilterWebsiteList()) == null)) {
            for (WebsiteBean v11 : filterWebsiteList) {
                arrayList2.add(v(v11));
            }
        }
        FamilyCareProfileBean.SpentTimeSlotBean spentTimeSlotBean = null;
        String profileId = familyCareProfileBean != null ? familyCareProfileBean.getProfileId() : null;
        String profileName = familyCareProfileBean != null ? familyCareProfileBean.getProfileName() : null;
        if (familyCareProfileBean != null) {
            spentTimeSlotBean = familyCareProfileBean.getSpendTimeSlot();
        }
        return new FamilyCareProfileBean(profileId, profileName, s(spentTimeSlotBean), arrayList, arrayList2);
    }

    @NotNull
    public static final FamilyCareRankingBean k(@Nullable FamilyCareRankingBean familyCareRankingBean) {
        List<FamilyCareRankingBean.FlowBean> flowList;
        List<FamilyCareRankingBean.SpentTimeBean> spendTimeList;
        ArrayList arrayList = new ArrayList();
        if (!(familyCareRankingBean == null || (spendTimeList = familyCareRankingBean.getSpendTimeList()) == null)) {
            for (FamilyCareRankingBean.SpentTimeBean r10 : spendTimeList) {
                arrayList.add(r(r10));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!(familyCareRankingBean == null || (flowList = familyCareRankingBean.getFlowList()) == null)) {
            for (FamilyCareRankingBean.FlowBean m10 : flowList) {
                arrayList2.add(m(m10));
            }
        }
        return new FamilyCareRankingBean(arrayList, arrayList2);
    }

    @NotNull
    public static final ParentControlReportBean l(@Nullable FamilyCareAnalysisBean familyCareAnalysisBean) {
        List<FamilyCareProfileBean> profileList;
        ArrayList arrayList = new ArrayList();
        if (!(familyCareAnalysisBean == null || (profileList = familyCareAnalysisBean.getProfileList()) == null)) {
            for (FamilyCareProfileBean j10 : profileList) {
                arrayList.add(j(j10));
            }
        }
        return new ParentControlReportBean(k(familyCareAnalysisBean != null ? familyCareAnalysisBean.getRanking() : null), arrayList);
    }

    @NotNull
    public static final FlowBean m(@Nullable FamilyCareRankingBean.FlowBean flowBean) {
        String str = null;
        String profileId = flowBean != null ? flowBean.getProfileId() : null;
        if (flowBean != null) {
            str = flowBean.getProfileName();
        }
        return new FlowBean(profileId, str, flowBean != null ? flowBean.getFlow() : 0);
    }

    @NotNull
    public static final MonthlyReportResult n(@Nullable MonthlyReportResult monthlyReportResult) {
        SmartAnalysisBean smart;
        SmartReportBean smartReportBean = null;
        AntivirusReportBean a10 = a(monthlyReportResult != null ? monthlyReportResult.getAntivirusAnalysis() : null);
        ParentControlReportBean l10 = l(monthlyReportResult != null ? monthlyReportResult.getFamilyCareAnalysis() : null);
        if (!(monthlyReportResult == null || (smart = monthlyReportResult.getSmart()) == null)) {
            smartReportBean = p(smart);
        }
        return new MonthlyReportResult(a10, l10, smartReportBean);
    }

    @NotNull
    public static final SmartBean o(@Nullable SmartBean smartBean) {
        List<SmartInfoBean> ruleList;
        ArrayList arrayList = new ArrayList();
        if (!(smartBean == null || (ruleList = smartBean.getRuleList()) == null)) {
            for (SmartInfoBean q10 : ruleList) {
                arrayList.add(q(q10));
            }
        }
        return new SmartBean(smartBean != null ? smartBean.getTotalCount() : 0, arrayList);
    }

    @NotNull
    public static final SmartReportBean p(@Nullable SmartAnalysisBean smartAnalysisBean) {
        SmartBean smartBean;
        SmartBean smartBean2;
        SmartBean automation;
        SmartBean shortcut;
        if (smartAnalysisBean == null || (shortcut = smartAnalysisBean.getShortcut()) == null || (smartBean = o(shortcut)) == null) {
            smartBean = new SmartBean(0, (List) null, 2, (u) null);
        }
        if (smartAnalysisBean == null || (automation = smartAnalysisBean.getAutomation()) == null || (smartBean2 = o(automation)) == null) {
            smartBean2 = new SmartBean(0, (List) null, 2, (u) null);
        }
        return new SmartReportBean(smartBean, smartBean2);
    }

    @NotNull
    public static final SmartInfoBean q(@Nullable SmartInfoBean smartInfoBean) {
        String str = null;
        String smartId = smartInfoBean != null ? smartInfoBean.getSmartId() : null;
        String str2 = "";
        if (smartId == null) {
            smartId = str2;
        }
        if (smartInfoBean != null) {
            str = smartInfoBean.getSmartName();
        }
        if (str != null) {
            str2 = str;
        }
        return new SmartInfoBean(smartId, str2, smartInfoBean != null ? smartInfoBean.getCount() : 0);
    }

    @NotNull
    public static final SpentTimeBean r(@Nullable FamilyCareRankingBean.SpentTimeBean spentTimeBean) {
        String str = null;
        String profileId = spentTimeBean != null ? spentTimeBean.getProfileId() : null;
        if (spentTimeBean != null) {
            str = spentTimeBean.getProfileName();
        }
        return new SpentTimeBean(profileId, str, spentTimeBean != null ? spentTimeBean.getSpendTime() : 0);
    }

    @NotNull
    public static final SpentTimeSlotBean s(@Nullable FamilyCareProfileBean.SpentTimeSlotBean spentTimeSlotBean) {
        List<Integer> list;
        List<Integer> list2;
        if (spentTimeSlotBean == null || (list = spentTimeSlotBean.getWeekdayList()) == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        if (spentTimeSlotBean == null || (list2 = spentTimeSlotBean.getWeekendList()) == null) {
            list2 = CollectionsKt__CollectionsKt.F();
        }
        return new SpentTimeSlotBean(list, list2);
    }

    @NotNull
    public static final TrafficInfo t(@Nullable TrafficInfo trafficInfo) {
        int totalTraffic = trafficInfo != null ? trafficInfo.getTotalTraffic() : 0;
        List<Integer> list = null;
        List<Integer> weekDayList = trafficInfo != null ? trafficInfo.getWeekDayList() : null;
        if (weekDayList == null) {
            weekDayList = CollectionsKt__CollectionsKt.F();
        }
        if (trafficInfo != null) {
            list = trafficInfo.getWeekEndList();
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        return new TrafficInfo(totalTraffic, weekDayList, list);
    }

    @NotNull
    public static final Type u(@NotNull AntivirusClientBean.Type type) {
        f0.p(type, "<this>");
        String type2 = type.getType();
        f0.o(type2, "type");
        return new Type(type2, type.getCount());
    }

    @NotNull
    public static final WebsiteBean v(@Nullable WebsiteBean websiteBean) {
        String url = websiteBean != null ? websiteBean.getUrl() : null;
        int i10 = 0;
        int count = websiteBean != null ? websiteBean.getCount() : 0;
        int spendTime = websiteBean != null ? websiteBean.getSpendTime() : 0;
        if (websiteBean != null) {
            i10 = websiteBean.getFlow();
        }
        return new WebsiteBean(url, count, spendTime, i10);
    }
}
