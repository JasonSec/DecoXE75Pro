package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.b;
import com.tplink.apps.data.parentalcontrols.athome.model.d;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.data.parentalcontrols.athome.model.h;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.data.parentalcontrols.athome.model.j;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.data.parentalcontrols.athome.model.m;
import com.tplink.apps.data.parentalcontrols.athome.model.n;
import com.tplink.apps.data.parentalcontrols.athome.model.o;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppAllowBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppLimitBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppLimitItemBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareBedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareCategoryAppBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareClockTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareFilterCategoryBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOffTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareSafeSearchBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareTimeLimitsBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareWebsiteBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareWebsiteViewMoment;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareYoutubeRestrictedBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareInsightHistoryResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareInsightLocalDataResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0003\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0006\u001a\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\t\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\f\u001a\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u000f\u001a\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0012\u001a\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\u0015\u001a\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u0004\u0018\u00010\u0018\u001a\u000e\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u001b\u001a\u000e\u0010 \u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010\u001e\u001a\u000e\u0010!\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0001\u001a\u000e\u0010\"\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u0004\u001a\u000e\u0010#\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0007\u001a\u000e\u0010$\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\n\u001a\u000e\u0010%\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\r\u001a\u000e\u0010&\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u0010\u001a\u000e\u0010'\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0013\u001a\u000e\u0010(\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u0016\u001a\u000e\u0010)\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u0019\u001a\u000e\u0010*\u001a\u0004\u0018\u00010\u001b*\u0004\u0018\u00010\u001c\u001a\u000e\u0010+\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010\u001f\u001a\f\u0010.\u001a\u00020-*\u0004\u0018\u00010,\u001a\n\u00101\u001a\u000200*\u00020/\u001a\n\u00104\u001a\u000203*\u000202\u001a\n\u00107\u001a\u000206*\u000205\u001a\n\u0010:\u001a\u000209*\u000208\u001a\f\u0010=\u001a\u00020<*\u0004\u0018\u00010;\u001a\f\u0010@\u001a\u00020?*\u0004\u0018\u00010>¨\u0006A"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareOwnerBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "l", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareTimeLimitsBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/l;", "A", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareBedTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/d;", "o", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareClockTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "n", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareOffTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/i;", "y", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareSafeSearchBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/j;", "z", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareYoutubeRestrictedBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/o;", "C", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareFilterCategoryBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;", "s", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareAppLimitBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "q", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareAppLimitItemBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppLimitRule;", "r", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareAppAllowBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;", "p", "h", "j", "e", "f", "g", "i", "k", "b", "c", "d", "a", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareInsightLocalDataResult;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "v", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareWebsiteBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite;", "u", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareAppBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedApp;", "w", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareCategoryAppBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedAppCategory;", "x", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareAppBlockBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileAppMetadata;", "m", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/result/HomeCareInsightHistoryResult;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/h;", "t", "Lcom/tplink/tpm5/component/parentalcontrol/avira/homecare/repository/bo/HomeCareWebsiteViewMoment;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/n;", "B", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class c1 {
    @Nullable
    public static final l A(@Nullable HomeCareTimeLimitsBean homeCareTimeLimitsBean) {
        if (homeCareTimeLimitsBean == null) {
            return null;
        }
        return new l(homeCareTimeLimitsBean.getMode(), homeCareTimeLimitsBean.getEnable(), homeCareTimeLimitsBean.getDailyTime(), homeCareTimeLimitsBean.getWorkdayTimeLimit(), homeCareTimeLimitsBean.getWorkdayTime(), homeCareTimeLimitsBean.getWeekendTimeLimit(), homeCareTimeLimitsBean.getWeekendTime(), homeCareTimeLimitsBean.getEnableCustomDay(), homeCareTimeLimitsBean.getCustomTime());
    }

    @NotNull
    public static final n B(@Nullable HomeCareWebsiteViewMoment homeCareWebsiteViewMoment) {
        Long l10 = null;
        String website = homeCareWebsiteViewMoment != null ? homeCareWebsiteViewMoment.getWebsite() : null;
        if (homeCareWebsiteViewMoment != null) {
            l10 = Long.valueOf(homeCareWebsiteViewMoment.getTimestampWhenAccess());
        }
        return new n(website, l10);
    }

    @Nullable
    public static final o C(@Nullable HomeCareYoutubeRestrictedBean homeCareYoutubeRestrictedBean) {
        if (homeCareYoutubeRestrictedBean == null) {
            return null;
        }
        return new o(homeCareYoutubeRestrictedBean.isEnable());
    }

    @Nullable
    public static final HomeCareAppAllowBean a(@Nullable ProfileDpiAppAllow profileDpiAppAllow) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (profileDpiAppAllow == null) {
            return null;
        }
        List<String> categoryList = profileDpiAppAllow.getCategoryList();
        if (categoryList != null) {
            arrayList = new ArrayList();
            for (String X0 : categoryList) {
                Integer X02 = t.X0(X0);
                if (X02 != null) {
                    arrayList.add(X02);
                }
            }
        } else {
            arrayList = null;
        }
        List<String> appList = profileDpiAppAllow.getAppList();
        if (appList != null) {
            arrayList2 = new ArrayList();
            for (String X03 : appList) {
                Integer X04 = t.X0(X03);
                if (X04 != null) {
                    arrayList2.add(X04);
                }
            }
        }
        return new HomeCareAppAllowBean(arrayList, arrayList2);
    }

    @Nullable
    public static final HomeCareFilterCategoryBean b(@Nullable ProfileDpiFilterCategory profileDpiFilterCategory) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (profileDpiFilterCategory == null) {
            return null;
        }
        List<String> categoryList = profileDpiFilterCategory.getCategoryList();
        if (categoryList != null) {
            arrayList = new ArrayList();
            for (String X0 : categoryList) {
                Integer X02 = t.X0(X0);
                if (X02 != null) {
                    arrayList.add(X02);
                }
            }
        } else {
            arrayList = null;
        }
        List<String> appList = profileDpiFilterCategory.getAppList();
        if (appList != null) {
            arrayList2 = new ArrayList();
            for (String X03 : appList) {
                Integer X04 = t.X0(X03);
                if (X04 != null) {
                    arrayList2.add(X04);
                }
            }
        }
        return new HomeCareFilterCategoryBean(arrayList, arrayList2);
    }

    @Nullable
    public static final HomeCareAppLimitBean c(@Nullable e eVar) {
        ArrayList arrayList = null;
        if (eVar == null) {
            return null;
        }
        HomeCareAppLimitBean homeCareAppLimitBean = new HomeCareAppLimitBean();
        homeCareAppLimitBean.setEnable(eVar.e().booleanValue());
        List<ProfileDpiAppLimitRule> f10 = eVar.f();
        if (f10 != null) {
            Iterable<ProfileDpiAppLimitRule> iterable = f10;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (ProfileDpiAppLimitRule d10 : iterable) {
                HomeCareAppLimitItemBean d11 = d(d10);
                f0.m(d11);
                arrayList.add(d11);
            }
        }
        homeCareAppLimitBean.setLimitList(arrayList);
        return homeCareAppLimitBean;
    }

    @Nullable
    public static final HomeCareAppLimitItemBean d(@Nullable ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (profileDpiAppLimitRule == null) {
            return null;
        }
        HomeCareAppLimitItemBean homeCareAppLimitItemBean = new HomeCareAppLimitItemBean();
        String id2 = profileDpiAppLimitRule.getId();
        homeCareAppLimitItemBean.setId(id2 != null ? t.X0(id2) : null);
        homeCareAppLimitItemBean.setEnable(profileDpiAppLimitRule.getEnable());
        List<String> categoryList = profileDpiAppLimitRule.getCategoryList();
        if (categoryList != null) {
            arrayList = new ArrayList();
            for (String X0 : categoryList) {
                Integer X02 = t.X0(X0);
                if (X02 != null) {
                    arrayList.add(X02);
                }
            }
        } else {
            arrayList = null;
        }
        homeCareAppLimitItemBean.setCategoryList(arrayList);
        List<String> appList = profileDpiAppLimitRule.getAppList();
        if (appList != null) {
            arrayList2 = new ArrayList();
            for (String X03 : appList) {
                Integer X04 = t.X0(X03);
                if (X04 != null) {
                    arrayList2.add(X04);
                }
            }
        }
        homeCareAppLimitItemBean.setAppList(arrayList2);
        homeCareAppLimitItemBean.setMode(profileDpiAppLimitRule.getMode());
        homeCareAppLimitItemBean.setDailyTime(profileDpiAppLimitRule.getDailyTime());
        homeCareAppLimitItemBean.setWorkdayTimeLimit(profileDpiAppLimitRule.getWorkdayTimeLimit());
        homeCareAppLimitItemBean.setWorkdayTime(profileDpiAppLimitRule.getWorkdayTime());
        homeCareAppLimitItemBean.setWeekendTimeLimit(profileDpiAppLimitRule.getWeekendTimeLimit());
        homeCareAppLimitItemBean.setWeekendTime(profileDpiAppLimitRule.getWeekendTime());
        homeCareAppLimitItemBean.setEnableCustomDay(profileDpiAppLimitRule.getEnableCustomDay());
        homeCareAppLimitItemBean.setCustomTime(profileDpiAppLimitRule.getCustomTime());
        return homeCareAppLimitItemBean;
    }

    @Nullable
    public static final HomeCareBedTimeBean e(@Nullable d dVar) {
        ArrayList arrayList = null;
        if (dVar == null) {
            return null;
        }
        HomeCareBedTimeBean homeCareBedTimeBean = new HomeCareBedTimeBean();
        homeCareBedTimeBean.setMode(dVar.m());
        homeCareBedTimeBean.setEnable(dVar.l());
        ProfileBedClockTime k10 = dVar.k();
        homeCareBedTimeBean.setDailyBedTime(k10 != null ? f(k10) : null);
        ProfileBedClockTime o10 = dVar.o();
        homeCareBedTimeBean.setWorkdayBedTime(o10 != null ? f(o10) : null);
        ProfileBedClockTime n10 = dVar.n();
        homeCareBedTimeBean.setWeekendBedTime(n10 != null ? f(n10) : null);
        List<ProfileBedClockTime> j10 = dVar.j();
        if (j10 != null) {
            Iterable<ProfileBedClockTime> iterable = j10;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (ProfileBedClockTime f10 : iterable) {
                HomeCareClockTimeBean f11 = f(f10);
                f0.m(f11);
                arrayList.add(f11);
            }
        }
        homeCareBedTimeBean.setCustomBedTime(arrayList);
        return homeCareBedTimeBean;
    }

    @Nullable
    public static final HomeCareClockTimeBean f(@Nullable ProfileBedClockTime profileBedClockTime) {
        if (profileBedClockTime == null) {
            return null;
        }
        HomeCareClockTimeBean homeCareClockTimeBean = new HomeCareClockTimeBean();
        homeCareClockTimeBean.setEnable(profileBedClockTime.n());
        homeCareClockTimeBean.setBegin(profileBedClockTime.k());
        homeCareClockTimeBean.setEnd(profileBedClockTime.o());
        return homeCareClockTimeBean;
    }

    @Nullable
    public static final HomeCareOffTimeBean g(@Nullable i iVar) {
        if (iVar == null) {
            return null;
        }
        HomeCareOffTimeBean homeCareOffTimeBean = new HomeCareOffTimeBean();
        homeCareOffTimeBean.setMode(iVar.s());
        homeCareOffTimeBean.setEnable(iVar.o());
        homeCareOffTimeBean.setDailyOffTime(iVar.n());
        homeCareOffTimeBean.setEnableWorkday(iVar.r());
        homeCareOffTimeBean.setWorkdayOffTime(iVar.u());
        homeCareOffTimeBean.setEnableWeekend(iVar.q());
        homeCareOffTimeBean.setWeekendOffTime(iVar.t());
        homeCareOffTimeBean.setEnableCustomDay(iVar.p());
        homeCareOffTimeBean.setCustomOffTime(iVar.l());
        return homeCareOffTimeBean;
    }

    @Nullable
    public static final HomeCareOwnerBean h(@Nullable a aVar) {
        HomeCareAppAllowBean homeCareAppAllowBean = null;
        if (aVar == null) {
            return null;
        }
        HomeCareOwnerBean homeCareOwnerBean = new HomeCareOwnerBean(aVar.g0(), aVar.getName());
        homeCareOwnerBean.setClientList(aVar.P());
        homeCareOwnerBean.setInternetBlocked(aVar.T());
        homeCareOwnerBean.setTodayOnlineTime(aVar.t0());
        homeCareOwnerBean.setWorkday(aVar.A0());
        homeCareOwnerBean.setWeekend(aVar.y0());
        l i02 = aVar.i0();
        homeCareOwnerBean.setTimeLimitsBean(i02 != null ? j(i02) : null);
        d L = aVar.L();
        homeCareOwnerBean.setBedTimeBean(L != null ? e(L) : null);
        i V = aVar.V();
        homeCareOwnerBean.setOffTimeBean(V != null ? g(V) : null);
        m w02 = aVar.w0();
        homeCareOwnerBean.setCategoriesList(w02 != null ? w02.d() : null);
        homeCareOwnerBean.setWebsiteList(aVar.x0());
        homeCareOwnerBean.setWhiteList(aVar.z0());
        j h02 = aVar.h0();
        homeCareOwnerBean.setSafeSearchBean(h02 != null ? i(h02) : null);
        o B0 = aVar.B0();
        homeCareOwnerBean.setYoutubeRestrictedBean(B0 != null ? k(B0) : null);
        ProfileDpiFilterCategory S = aVar.S();
        homeCareOwnerBean.setDpiFilterCategory(S != null ? b(S) : null);
        e R = aVar.R();
        homeCareOwnerBean.setDpiAppLimit(R != null ? c(R) : null);
        ProfileDpiAppAllow Q = aVar.Q();
        if (Q != null) {
            homeCareAppAllowBean = a(Q);
        }
        homeCareOwnerBean.setDpiAppAllow(homeCareAppAllowBean);
        return homeCareOwnerBean;
    }

    @Nullable
    public static final HomeCareSafeSearchBean i(@Nullable j jVar) {
        if (jVar == null) {
            return null;
        }
        HomeCareSafeSearchBean homeCareSafeSearchBean = new HomeCareSafeSearchBean();
        homeCareSafeSearchBean.setEnable(jVar.d());
        return homeCareSafeSearchBean;
    }

    @Nullable
    public static final HomeCareTimeLimitsBean j(@Nullable l lVar) {
        if (lVar == null) {
            return null;
        }
        HomeCareTimeLimitsBean homeCareTimeLimitsBean = new HomeCareTimeLimitsBean();
        homeCareTimeLimitsBean.setMode(lVar.q());
        homeCareTimeLimitsBean.setEnable(lVar.o());
        homeCareTimeLimitsBean.setDailyTime(lVar.n());
        homeCareTimeLimitsBean.setWorkdayTimeLimit(lVar.u());
        homeCareTimeLimitsBean.setWorkdayTime(lVar.t());
        homeCareTimeLimitsBean.setWeekendTimeLimit(lVar.s());
        homeCareTimeLimitsBean.setWeekendTime(lVar.r());
        homeCareTimeLimitsBean.setEnableCustomDay(lVar.p());
        homeCareTimeLimitsBean.setCustomTime(lVar.l());
        return homeCareTimeLimitsBean;
    }

    @Nullable
    public static final HomeCareYoutubeRestrictedBean k(@Nullable o oVar) {
        if (oVar == null) {
            return null;
        }
        HomeCareYoutubeRestrictedBean homeCareYoutubeRestrictedBean = new HomeCareYoutubeRestrictedBean();
        homeCareYoutubeRestrictedBean.setEnable(oVar.d());
        return homeCareYoutubeRestrictedBean;
    }

    @Nullable
    public static final a l(@Nullable HomeCareOwnerBean homeCareOwnerBean) {
        ProfileDpiAppAllow profileDpiAppAllow = null;
        if (homeCareOwnerBean == null) {
            return null;
        }
        String ownerId = homeCareOwnerBean.getOwnerId();
        String name = homeCareOwnerBean.getName();
        List<String> clientList = homeCareOwnerBean.getClientList();
        Boolean bool = Boolean.TRUE;
        Boolean internetBlocked = homeCareOwnerBean.getInternetBlocked();
        Integer todayOnlineTime = homeCareOwnerBean.getTodayOnlineTime();
        Integer todayAllowMaxTime = homeCareOwnerBean.getTodayAllowMaxTime();
        Integer valueOf = Integer.valueOf(todayAllowMaxTime == null ? 1440 : todayAllowMaxTime.intValue());
        Byte workday = homeCareOwnerBean.getWorkday();
        Byte weekend = homeCareOwnerBean.getWeekend();
        HomeCareTimeLimitsBean timeLimitsBean = homeCareOwnerBean.getTimeLimitsBean();
        l A = timeLimitsBean != null ? A(timeLimitsBean) : null;
        HomeCareBedTimeBean bedTimeBean = homeCareOwnerBean.getBedTimeBean();
        d o10 = bedTimeBean != null ? o(bedTimeBean) : null;
        HomeCareOffTimeBean offTimeBean = homeCareOwnerBean.getOffTimeBean();
        i y10 = offTimeBean != null ? y(offTimeBean) : null;
        List<String> categoriesList = homeCareOwnerBean.getCategoriesList();
        List<String> websiteList = homeCareOwnerBean.getWebsiteList();
        List<String> whiteList = homeCareOwnerBean.getWhiteList();
        HomeCareSafeSearchBean safeSearchBean = homeCareOwnerBean.getSafeSearchBean();
        j z10 = safeSearchBean != null ? z(safeSearchBean) : null;
        HomeCareYoutubeRestrictedBean youtubeRestrictedBean = homeCareOwnerBean.getYoutubeRestrictedBean();
        o C = youtubeRestrictedBean != null ? C(youtubeRestrictedBean) : null;
        HomeCareFilterCategoryBean dpiFilterCategory = homeCareOwnerBean.getDpiFilterCategory();
        ProfileDpiFilterCategory s10 = dpiFilterCategory != null ? s(dpiFilterCategory) : null;
        HomeCareAppLimitBean dpiAppLimit = homeCareOwnerBean.getDpiAppLimit();
        e q10 = dpiAppLimit != null ? q(dpiAppLimit) : null;
        HomeCareAppAllowBean dpiAppAllow = homeCareOwnerBean.getDpiAppAllow();
        if (dpiAppAllow != null) {
            profileDpiAppAllow = p(dpiAppAllow);
        }
        ProfileDpiAppAllow profileDpiAppAllow2 = profileDpiAppAllow;
        m mVar = r0;
        m mVar2 = new m(homeCareOwnerBean.getCategoriesList());
        return new a(ownerId, name, (Integer) null, clientList, bool, internetBlocked, todayOnlineTime, valueOf, (Integer) null, workday, weekend, A, o10, y10, categoriesList, websiteList, whiteList, z10, C, (b) null, s10, q10, profileDpiAppAllow2, mVar);
    }

    @NotNull
    public static final ProfileAppMetadata m(@NotNull HomeCareAppBlockBean homeCareAppBlockBean) {
        f0.p(homeCareAppBlockBean, "<this>");
        return new ProfileAppMetadata(String.valueOf(homeCareAppBlockBean.getCategoryId()), homeCareAppBlockBean.getCategoryName(), String.valueOf(homeCareAppBlockBean.getAppId()), homeCareAppBlockBean.getAppName(), (String) null, (Map) null, 48, (u) null);
    }

    @Nullable
    public static final ProfileBedClockTime n(@Nullable HomeCareClockTimeBean homeCareClockTimeBean) {
        if (homeCareClockTimeBean == null) {
            return null;
        }
        return new ProfileBedClockTime(homeCareClockTimeBean.getEnable(), homeCareClockTimeBean.getBegin(), homeCareClockTimeBean.getEnd());
    }

    @Nullable
    public static final d o(@Nullable HomeCareBedTimeBean homeCareBedTimeBean) {
        ArrayList arrayList = null;
        if (homeCareBedTimeBean == null) {
            return null;
        }
        String mode = homeCareBedTimeBean.getMode();
        Boolean enable = homeCareBedTimeBean.getEnable();
        HomeCareClockTimeBean dailyBedTime = homeCareBedTimeBean.getDailyBedTime();
        ProfileBedClockTime n10 = dailyBedTime != null ? n(dailyBedTime) : null;
        HomeCareClockTimeBean workdayBedTime = homeCareBedTimeBean.getWorkdayBedTime();
        ProfileBedClockTime n11 = workdayBedTime != null ? n(workdayBedTime) : null;
        HomeCareClockTimeBean weekendBedTime = homeCareBedTimeBean.getWeekendBedTime();
        ProfileBedClockTime n12 = weekendBedTime != null ? n(weekendBedTime) : null;
        List<HomeCareClockTimeBean> customBedTime = homeCareBedTimeBean.getCustomBedTime();
        if (customBedTime != null) {
            Iterable<HomeCareClockTimeBean> iterable = customBedTime;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (HomeCareClockTimeBean n13 : iterable) {
                ProfileBedClockTime n14 = n(n13);
                f0.m(n14);
                arrayList.add(n14);
            }
        }
        return new d(mode, enable, n10, n11, n12, arrayList);
    }

    @Nullable
    public static final ProfileDpiAppAllow p(@Nullable HomeCareAppAllowBean homeCareAppAllowBean) {
        if (homeCareAppAllowBean == null) {
            return null;
        }
        List<Integer> categoryList = homeCareAppAllowBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf : iterable) {
            arrayList.add(String.valueOf(valueOf));
        }
        List<Integer> appList = homeCareAppAllowBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf2 : iterable2) {
            arrayList2.add(String.valueOf(valueOf2));
        }
        return new ProfileDpiAppAllow(arrayList, arrayList2);
    }

    @Nullable
    public static final e q(@Nullable HomeCareAppLimitBean homeCareAppLimitBean) {
        ArrayList arrayList = null;
        if (homeCareAppLimitBean == null) {
            return null;
        }
        Boolean enable = homeCareAppLimitBean.getEnable();
        List<HomeCareAppLimitItemBean> limitList = homeCareAppLimitBean.getLimitList();
        if (limitList != null) {
            Iterable<HomeCareAppLimitItemBean> iterable = limitList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (HomeCareAppLimitItemBean r10 : iterable) {
                ProfileDpiAppLimitRule r11 = r(r10);
                f0.m(r11);
                arrayList.add(r11);
            }
        }
        return new e(enable, arrayList);
    }

    @Nullable
    public static final ProfileDpiAppLimitRule r(@Nullable HomeCareAppLimitItemBean homeCareAppLimitItemBean) {
        if (homeCareAppLimitItemBean == null) {
            return null;
        }
        String valueOf = String.valueOf(homeCareAppLimitItemBean.getId());
        Boolean enable = homeCareAppLimitItemBean.getEnable();
        List<Integer> categoryList = homeCareAppLimitItemBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf2 : iterable) {
            arrayList.add(String.valueOf(valueOf2));
        }
        List<Integer> appList = homeCareAppLimitItemBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf3 : iterable2) {
            arrayList2.add(String.valueOf(valueOf3));
        }
        return new ProfileDpiAppLimitRule(valueOf, enable, arrayList, arrayList2, homeCareAppLimitItemBean.getMode(), homeCareAppLimitItemBean.getDailyTime(), homeCareAppLimitItemBean.getWorkdayTimeLimit(), homeCareAppLimitItemBean.getWorkdayTime(), homeCareAppLimitItemBean.getWeekendTimeLimit(), homeCareAppLimitItemBean.getWeekendTime(), homeCareAppLimitItemBean.getEnableCustomDay(), homeCareAppLimitItemBean.getCustomTime());
    }

    @Nullable
    public static final ProfileDpiFilterCategory s(@Nullable HomeCareFilterCategoryBean homeCareFilterCategoryBean) {
        if (homeCareFilterCategoryBean == null) {
            return null;
        }
        List<Integer> categoryList = homeCareFilterCategoryBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf : iterable) {
            arrayList.add(String.valueOf(valueOf));
        }
        List<Integer> appList = homeCareFilterCategoryBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf2 : iterable2) {
            arrayList2.add(String.valueOf(valueOf2));
        }
        return new ProfileDpiFilterCategory(arrayList, arrayList2);
    }

    @NotNull
    public static final h t(@Nullable HomeCareInsightHistoryResult homeCareInsightHistoryResult) {
        List<HomeCareWebsiteViewMoment> history;
        ArrayList arrayList = null;
        String ownerId = homeCareInsightHistoryResult != null ? homeCareInsightHistoryResult.getOwnerId() : null;
        if (!(homeCareInsightHistoryResult == null || (history = homeCareInsightHistoryResult.getHistory()) == null)) {
            Iterable<HomeCareWebsiteViewMoment> iterable = history;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (HomeCareWebsiteViewMoment B : iterable) {
                arrayList.add(B(B));
            }
        }
        return new h(ownerId, arrayList);
    }

    @NotNull
    public static final ProfileInsightWebsite u(@NotNull HomeCareWebsiteBean homeCareWebsiteBean) {
        f0.p(homeCareWebsiteBean, "<this>");
        return new ProfileInsightWebsite(homeCareWebsiteBean.getUrl(), homeCareWebsiteBean.getCount(), homeCareWebsiteBean.getSpendTime(), 0, 8, (u) null);
    }

    @NotNull
    public static final ProfileInsights v(@Nullable HomeCareInsightLocalDataResult homeCareInsightLocalDataResult) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List<HomeCareAppBean> usedAppList;
        List<HomeCareCategoryAppBean> usedCategoryList;
        List<HomeCareWebsiteBean> filterWebsiteList;
        List<HomeCareWebsiteBean> visitWebsiteList;
        int onlineTime = homeCareInsightLocalDataResult != null ? homeCareInsightLocalDataResult.getOnlineTime() : 0;
        ArrayList arrayList4 = null;
        if (homeCareInsightLocalDataResult == null || (visitWebsiteList = homeCareInsightLocalDataResult.getVisitWebsiteList()) == null) {
            arrayList = null;
        } else {
            Iterable<HomeCareWebsiteBean> iterable = visitWebsiteList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (HomeCareWebsiteBean homeCareWebsiteBean : iterable) {
                f0.o(homeCareWebsiteBean, "it");
                arrayList.add(u(homeCareWebsiteBean));
            }
        }
        if (homeCareInsightLocalDataResult == null || (filterWebsiteList = homeCareInsightLocalDataResult.getFilterWebsiteList()) == null) {
            arrayList2 = null;
        } else {
            Iterable<HomeCareWebsiteBean> iterable2 = filterWebsiteList;
            ArrayList arrayList5 = new ArrayList(v.Z(iterable2, 10));
            for (HomeCareWebsiteBean homeCareWebsiteBean2 : iterable2) {
                f0.o(homeCareWebsiteBean2, "it");
                arrayList5.add(u(homeCareWebsiteBean2));
            }
            arrayList2 = arrayList5;
        }
        if (homeCareInsightLocalDataResult == null || (usedCategoryList = homeCareInsightLocalDataResult.getUsedCategoryList()) == null) {
            arrayList3 = null;
        } else {
            Iterable<HomeCareCategoryAppBean> iterable3 = usedCategoryList;
            arrayList3 = new ArrayList(v.Z(iterable3, 10));
            for (HomeCareCategoryAppBean homeCareCategoryAppBean : iterable3) {
                f0.o(homeCareCategoryAppBean, "it");
                arrayList3.add(x(homeCareCategoryAppBean));
            }
        }
        if (!(homeCareInsightLocalDataResult == null || (usedAppList = homeCareInsightLocalDataResult.getUsedAppList()) == null)) {
            Iterable<HomeCareAppBean> iterable4 = usedAppList;
            arrayList4 = new ArrayList(v.Z(iterable4, 10));
            for (HomeCareAppBean homeCareAppBean : iterable4) {
                f0.o(homeCareAppBean, "it");
                arrayList4.add(w(homeCareAppBean));
            }
        }
        return new ProfileInsights(onlineTime, -1, arrayList, arrayList2, (List) null, (String) null, arrayList3, arrayList4, (List) null, 256, (u) null);
    }

    @NotNull
    public static final ProfileInsightDpiUsedApp w(@NotNull HomeCareAppBean homeCareAppBean) {
        f0.p(homeCareAppBean, "<this>");
        return new ProfileInsightDpiUsedApp(String.valueOf(homeCareAppBean.getAppId()), "", homeCareAppBean.getElapsedTime());
    }

    @NotNull
    public static final ProfileInsightDpiUsedAppCategory x(@NotNull HomeCareCategoryAppBean homeCareCategoryAppBean) {
        f0.p(homeCareCategoryAppBean, "<this>");
        return new ProfileInsightDpiUsedAppCategory(String.valueOf(homeCareCategoryAppBean.getCategoryId()), "", homeCareCategoryAppBean.getElapsedTime());
    }

    @Nullable
    public static final i y(@Nullable HomeCareOffTimeBean homeCareOffTimeBean) {
        if (homeCareOffTimeBean == null) {
            return null;
        }
        return new i(homeCareOffTimeBean.getMode(), homeCareOffTimeBean.getEnable(), homeCareOffTimeBean.getDailyOffTime(), homeCareOffTimeBean.getEnableWorkday(), homeCareOffTimeBean.getWorkdayOffTime(), homeCareOffTimeBean.getEnableWeekend(), homeCareOffTimeBean.getWeekendOffTime(), homeCareOffTimeBean.getEnableCustomDay(), homeCareOffTimeBean.getCustomOffTime());
    }

    @Nullable
    public static final j z(@Nullable HomeCareSafeSearchBean homeCareSafeSearchBean) {
        if (homeCareSafeSearchBean == null) {
            return null;
        }
        return new j(homeCareSafeSearchBean.isEnable());
    }
}
