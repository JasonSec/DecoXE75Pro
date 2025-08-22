package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.b;
import com.tplink.apps.data.parentalcontrols.athome.model.d;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.data.parentalcontrols.athome.model.j;
import com.tplink.apps.data.parentalcontrols.athome.model.l;
import com.tplink.apps.data.parentalcontrols.athome.model.m;
import com.tplink.apps.data.parentalcontrols.athome.model.o;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.AppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.AppBlockListBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.ClockTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppAllowBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppLimitBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppLimitItemBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiFilterCategoryBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OffTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.SafeSearchBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.TimeLimitsBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.TpFilterCategoryBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.WebsiteBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.YoutubeRestrictedBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.InsightLocalDataResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0003\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0006\u001a\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\t\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\f\u001a\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u000f\u001a\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0012\u001a\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\u0015\u001a\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u0004\u0018\u00010\u0018\u001a\u000e\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u001b\u001a\u000e\u0010 \u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010\u001e\u001a\u000e\u0010#\u001a\u0004\u0018\u00010\"*\u0004\u0018\u00010!\u001a\u000e\u0010&\u001a\u0004\u0018\u00010%*\u0004\u0018\u00010$\u001a\u000e\u0010'\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0001\u001a\u000e\u0010(\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u0004\u001a\u000e\u0010)\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0007\u001a\u000e\u0010*\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\n\u001a\u000e\u0010+\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\r\u001a\u000e\u0010,\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u0010\u001a\u000e\u0010-\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0013\u001a\u000e\u0010.\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u0016\u001a\u000e\u0010/\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u0019\u001a\u000e\u00100\u001a\u0004\u0018\u00010\u001b*\u0004\u0018\u00010\u001c\u001a\u000e\u00101\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010\u001f\u001a\u000e\u00102\u001a\u0004\u0018\u00010!*\u0004\u0018\u00010\"\u001a\u000e\u00103\u001a\u0004\u0018\u00010$*\u0004\u0018\u00010%\u001a\n\u00106\u001a\u000205*\u000204\u001a\n\u00109\u001a\u000208*\u000207\u001a\n\u0010<\u001a\u00020;*\u00020:\u001a\n\u0010>\u001a\u00020;*\u00020=¨\u0006?"}, d2 = {"Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "j", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/TimeLimitsBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/l;", "x", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/BedTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/d;", "o", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/ClockTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "n", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OffTimeBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/i;", "v", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/SafeSearchBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/j;", "w", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/YoutubeRestrictedBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/o;", "z", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/AppBlockBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/b;", "k", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/DpiFilterCategoryBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;", "s", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/DpiAppLimitBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "q", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/DpiAppLimitItemBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppLimitRule;", "r", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/DpiAppAllowBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;", "p", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/TpFilterCategoryBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/m;", "y", "i", "B", "b", "c", "h", "A", "D", "a", "g", "e", "f", "d", "C", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/result/InsightLocalDataResult;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsights;", "u", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/WebsiteBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite;", "t", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/AppBlockListBean;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileAppMetadata;", "l", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/DpiAppBlockBean;", "m", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class v1 {
    @Nullable
    public static final SafeSearchBean A(@Nullable j jVar) {
        if (jVar == null) {
            return null;
        }
        SafeSearchBean safeSearchBean = new SafeSearchBean();
        safeSearchBean.setEnable(jVar.d());
        return safeSearchBean;
    }

    @Nullable
    public static final TimeLimitsBean B(@Nullable l lVar) {
        if (lVar == null) {
            return null;
        }
        TimeLimitsBean timeLimitsBean = new TimeLimitsBean();
        timeLimitsBean.setMode(lVar.q());
        timeLimitsBean.setEnable(lVar.o());
        timeLimitsBean.setDailyTime(lVar.n());
        timeLimitsBean.setWorkdayTimeLimit(lVar.u());
        timeLimitsBean.setWorkdayTime(lVar.t());
        timeLimitsBean.setWeekendTimeLimit(lVar.s());
        timeLimitsBean.setWeekendTime(lVar.r());
        timeLimitsBean.setEnableCustomDay(lVar.p());
        timeLimitsBean.setCustomTime(lVar.l());
        return timeLimitsBean;
    }

    @Nullable
    public static final TpFilterCategoryBean C(@Nullable m mVar) {
        if (mVar == null) {
            return null;
        }
        TpFilterCategoryBean tpFilterCategoryBean = new TpFilterCategoryBean();
        tpFilterCategoryBean.setCategoryList(mVar.d());
        return tpFilterCategoryBean;
    }

    @Nullable
    public static final YoutubeRestrictedBean D(@Nullable o oVar) {
        if (oVar == null) {
            return null;
        }
        YoutubeRestrictedBean youtubeRestrictedBean = new YoutubeRestrictedBean();
        youtubeRestrictedBean.setEnable(oVar.d());
        return youtubeRestrictedBean;
    }

    @Nullable
    public static final AppBlockBean a(@Nullable b bVar) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (bVar == null) {
            return null;
        }
        List<String> f10 = bVar.f();
        if (f10 != null) {
            arrayList = new ArrayList();
            for (String X0 : f10) {
                Integer X02 = t.X0(X0);
                if (X02 != null) {
                    arrayList.add(X02);
                }
            }
        } else {
            arrayList = null;
        }
        List<String> e10 = bVar.e();
        if (e10 != null) {
            arrayList2 = new ArrayList();
            for (String X03 : e10) {
                Integer X04 = t.X0(X03);
                if (X04 != null) {
                    arrayList2.add(X04);
                }
            }
        }
        return new AppBlockBean(arrayList, arrayList2);
    }

    @Nullable
    public static final BedTimeBean b(@Nullable d dVar) {
        ArrayList arrayList = null;
        if (dVar == null) {
            return null;
        }
        BedTimeBean bedTimeBean = new BedTimeBean();
        bedTimeBean.setMode(dVar.m());
        bedTimeBean.setEnable(dVar.l());
        ProfileBedClockTime k10 = dVar.k();
        bedTimeBean.setDailyBedTime(k10 != null ? c(k10) : null);
        ProfileBedClockTime o10 = dVar.o();
        bedTimeBean.setWorkdayBedTime(o10 != null ? c(o10) : null);
        ProfileBedClockTime n10 = dVar.n();
        bedTimeBean.setWeekendBedTime(n10 != null ? c(n10) : null);
        List<ProfileBedClockTime> j10 = dVar.j();
        if (j10 != null) {
            Iterable<ProfileBedClockTime> iterable = j10;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (ProfileBedClockTime c10 : iterable) {
                ClockTimeBean c11 = c(c10);
                f0.m(c11);
                arrayList.add(c11);
            }
        }
        bedTimeBean.setCustomBedTime(arrayList);
        return bedTimeBean;
    }

    @Nullable
    public static final ClockTimeBean c(@Nullable ProfileBedClockTime profileBedClockTime) {
        if (profileBedClockTime == null) {
            return null;
        }
        ClockTimeBean clockTimeBean = new ClockTimeBean();
        clockTimeBean.setEnable(profileBedClockTime.n());
        clockTimeBean.setBegin(profileBedClockTime.k());
        clockTimeBean.setEnd(profileBedClockTime.o());
        return clockTimeBean;
    }

    @Nullable
    public static final DpiAppAllowBean d(@Nullable ProfileDpiAppAllow profileDpiAppAllow) {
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
        return new DpiAppAllowBean(arrayList, arrayList2);
    }

    @Nullable
    public static final DpiAppLimitBean e(@Nullable e eVar) {
        ArrayList arrayList = null;
        if (eVar == null) {
            return null;
        }
        DpiAppLimitBean dpiAppLimitBean = new DpiAppLimitBean();
        dpiAppLimitBean.setEnable(eVar.e().booleanValue());
        List<ProfileDpiAppLimitRule> f10 = eVar.f();
        if (f10 != null) {
            Iterable<ProfileDpiAppLimitRule> iterable = f10;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (ProfileDpiAppLimitRule f11 : iterable) {
                DpiAppLimitItemBean f12 = f(f11);
                f0.m(f12);
                arrayList.add(f12);
            }
        }
        dpiAppLimitBean.setLimitList(arrayList);
        return dpiAppLimitBean;
    }

    @Nullable
    public static final DpiAppLimitItemBean f(@Nullable ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (profileDpiAppLimitRule == null) {
            return null;
        }
        DpiAppLimitItemBean dpiAppLimitItemBean = new DpiAppLimitItemBean();
        String id2 = profileDpiAppLimitRule.getId();
        dpiAppLimitItemBean.setId(id2 != null ? t.X0(id2) : null);
        dpiAppLimitItemBean.setEnable(profileDpiAppLimitRule.getEnable());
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
        dpiAppLimitItemBean.setCategoryList(arrayList);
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
        dpiAppLimitItemBean.setAppList(arrayList2);
        dpiAppLimitItemBean.setMode(profileDpiAppLimitRule.getMode());
        dpiAppLimitItemBean.setDailyTime(profileDpiAppLimitRule.getDailyTime());
        dpiAppLimitItemBean.setWorkdayTimeLimit(profileDpiAppLimitRule.getWorkdayTimeLimit());
        dpiAppLimitItemBean.setWorkdayTime(profileDpiAppLimitRule.getWorkdayTime());
        dpiAppLimitItemBean.setWeekendTimeLimit(profileDpiAppLimitRule.getWeekendTimeLimit());
        dpiAppLimitItemBean.setWeekendTime(profileDpiAppLimitRule.getWeekendTime());
        dpiAppLimitItemBean.setEnableCustomDay(profileDpiAppLimitRule.getEnableCustomDay());
        dpiAppLimitItemBean.setCustomTime(profileDpiAppLimitRule.getCustomTime());
        return dpiAppLimitItemBean;
    }

    @Nullable
    public static final DpiFilterCategoryBean g(@Nullable ProfileDpiFilterCategory profileDpiFilterCategory) {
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
        return new DpiFilterCategoryBean(arrayList, arrayList2);
    }

    @Nullable
    public static final OffTimeBean h(@Nullable i iVar) {
        if (iVar == null) {
            return null;
        }
        OffTimeBean offTimeBean = new OffTimeBean();
        offTimeBean.setMode(iVar.s());
        offTimeBean.setEnable(iVar.o());
        offTimeBean.setDailyOffTime(iVar.n());
        offTimeBean.setEnableWorkday(iVar.r());
        offTimeBean.setWorkdayOffTime(iVar.u());
        offTimeBean.setEnableWeekend(iVar.q());
        offTimeBean.setWeekendOffTime(iVar.t());
        offTimeBean.setEnableCustomDay(iVar.p());
        offTimeBean.setCustomOffTime(iVar.l());
        return offTimeBean;
    }

    @Nullable
    public static final OwnerBean i(@Nullable a aVar) {
        TpFilterCategoryBean tpFilterCategoryBean = null;
        if (aVar == null) {
            return null;
        }
        OwnerBean ownerBean = new OwnerBean(aVar.g0(), aVar.getName());
        ownerBean.setClientList(aVar.P());
        ownerBean.setAvailable(aVar.J());
        ownerBean.setInternetBlocked(aVar.T());
        ownerBean.setTodayOnlineTime(aVar.t0());
        ownerBean.setTodayAllowMaxTime(aVar.s0());
        ownerBean.setOnlineTimeDiff(aVar.f0());
        ownerBean.setWorkday(aVar.A0());
        l i02 = aVar.i0();
        ownerBean.setTimeLimitsBean(i02 != null ? B(i02) : null);
        d L = aVar.L();
        ownerBean.setBedTimeBean(L != null ? b(L) : null);
        i V = aVar.V();
        ownerBean.setOffTimeBean(V != null ? h(V) : null);
        ownerBean.setCategoriesList(aVar.O());
        ownerBean.setWebsiteList(aVar.x0());
        ownerBean.setWhiteList(aVar.z0());
        j h02 = aVar.h0();
        ownerBean.setSafeSearchBean(h02 != null ? A(h02) : null);
        o B0 = aVar.B0();
        ownerBean.setYoutubeRestrictedBean(B0 != null ? D(B0) : null);
        b I = aVar.I();
        ownerBean.setAppBlockBean(I != null ? a(I) : null);
        ProfileDpiFilterCategory S = aVar.S();
        ownerBean.setDpiFilterCategory(S != null ? g(S) : null);
        e R = aVar.R();
        ownerBean.setDpiAppLimit(R != null ? e(R) : null);
        ProfileDpiAppAllow Q = aVar.Q();
        ownerBean.setDpiAppAllow(Q != null ? d(Q) : null);
        m w02 = aVar.w0();
        if (w02 != null) {
            tpFilterCategoryBean = C(w02);
        }
        ownerBean.setTpFilterCategoryBean(tpFilterCategoryBean);
        return ownerBean;
    }

    @Nullable
    public static final a j(@Nullable OwnerBean ownerBean) {
        m mVar = null;
        if (ownerBean == null) {
            return null;
        }
        String ownerId = ownerBean.getOwnerId();
        String name = ownerBean.getName();
        List<String> clientList = ownerBean.getClientList();
        Boolean available = ownerBean.getAvailable();
        Boolean internetBlocked = ownerBean.getInternetBlocked();
        Integer todayOnlineTime = ownerBean.getTodayOnlineTime();
        Integer todayAllowMaxTime = ownerBean.getTodayAllowMaxTime();
        Integer onlineTimeDiff = ownerBean.getOnlineTimeDiff();
        Byte workday = ownerBean.getWorkday();
        TimeLimitsBean timeLimitsBean = ownerBean.getTimeLimitsBean();
        l x10 = timeLimitsBean != null ? x(timeLimitsBean) : null;
        BedTimeBean bedTimeBean = ownerBean.getBedTimeBean();
        d o10 = bedTimeBean != null ? o(bedTimeBean) : null;
        OffTimeBean offTimeBean = ownerBean.getOffTimeBean();
        i v10 = offTimeBean != null ? v(offTimeBean) : null;
        List<String> categoriesList = ownerBean.getCategoriesList();
        List<String> websiteList = ownerBean.getWebsiteList();
        List<String> whiteList = ownerBean.getWhiteList();
        SafeSearchBean safeSearchBean = ownerBean.getSafeSearchBean();
        j w10 = safeSearchBean != null ? w(safeSearchBean) : null;
        YoutubeRestrictedBean youtubeRestrictedBean = ownerBean.getYoutubeRestrictedBean();
        o z10 = youtubeRestrictedBean != null ? z(youtubeRestrictedBean) : null;
        AppBlockBean appBlockBean = ownerBean.getAppBlockBean();
        b k10 = appBlockBean != null ? k(appBlockBean) : null;
        DpiFilterCategoryBean dpiFilterCategory = ownerBean.getDpiFilterCategory();
        ProfileDpiFilterCategory s10 = dpiFilterCategory != null ? s(dpiFilterCategory) : null;
        DpiAppLimitBean dpiAppLimit = ownerBean.getDpiAppLimit();
        e q10 = dpiAppLimit != null ? q(dpiAppLimit) : null;
        DpiAppAllowBean dpiAppAllow = ownerBean.getDpiAppAllow();
        ProfileDpiAppAllow p10 = dpiAppAllow != null ? p(dpiAppAllow) : null;
        TpFilterCategoryBean tpFilterCategoryBean = ownerBean.getTpFilterCategoryBean();
        if (tpFilterCategoryBean != null) {
            mVar = y(tpFilterCategoryBean);
        }
        return new a(ownerId, name, (Integer) null, clientList, available, internetBlocked, todayOnlineTime, todayAllowMaxTime, onlineTimeDiff, workday, (Byte) null, x10, o10, v10, categoriesList, websiteList, whiteList, w10, z10, k10, s10, q10, p10, mVar);
    }

    @Nullable
    public static final b k(@Nullable AppBlockBean appBlockBean) {
        if (appBlockBean == null) {
            return null;
        }
        List<Integer> categoryList = appBlockBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf : iterable) {
            arrayList.add(String.valueOf(valueOf));
        }
        List<Integer> appList = appBlockBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf2 : iterable2) {
            arrayList2.add(String.valueOf(valueOf2));
        }
        return new b(arrayList, arrayList2);
    }

    @NotNull
    public static final ProfileAppMetadata l(@NotNull AppBlockListBean appBlockListBean) {
        f0.p(appBlockListBean, "<this>");
        return new ProfileAppMetadata(String.valueOf(appBlockListBean.getCategoryId()), appBlockListBean.getCategoryName(), String.valueOf(appBlockListBean.getAppId()), appBlockListBean.getAppName(), appBlockListBean.getAppIcon(), (Map) null, 32, (u) null);
    }

    @NotNull
    public static final ProfileAppMetadata m(@NotNull DpiAppBlockBean dpiAppBlockBean) {
        f0.p(dpiAppBlockBean, "<this>");
        return new ProfileAppMetadata(String.valueOf(dpiAppBlockBean.getCategoryId()), dpiAppBlockBean.getCategoryName(), String.valueOf(dpiAppBlockBean.getAppId()), dpiAppBlockBean.getAppName(), (String) null, (Map) null, 48, (u) null);
    }

    @Nullable
    public static final ProfileBedClockTime n(@Nullable ClockTimeBean clockTimeBean) {
        if (clockTimeBean == null) {
            return null;
        }
        return new ProfileBedClockTime(clockTimeBean.getEnable(), clockTimeBean.getBegin(), clockTimeBean.getEnd());
    }

    @Nullable
    public static final d o(@Nullable BedTimeBean bedTimeBean) {
        ArrayList arrayList = null;
        if (bedTimeBean == null) {
            return null;
        }
        String mode = bedTimeBean.getMode();
        Boolean enable = bedTimeBean.getEnable();
        ClockTimeBean dailyBedTime = bedTimeBean.getDailyBedTime();
        ProfileBedClockTime n10 = dailyBedTime != null ? n(dailyBedTime) : null;
        ClockTimeBean workdayBedTime = bedTimeBean.getWorkdayBedTime();
        ProfileBedClockTime n11 = workdayBedTime != null ? n(workdayBedTime) : null;
        ClockTimeBean weekendBedTime = bedTimeBean.getWeekendBedTime();
        ProfileBedClockTime n12 = weekendBedTime != null ? n(weekendBedTime) : null;
        List<ClockTimeBean> customBedTime = bedTimeBean.getCustomBedTime();
        if (customBedTime != null) {
            Iterable<ClockTimeBean> iterable = customBedTime;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (ClockTimeBean n13 : iterable) {
                ProfileBedClockTime n14 = n(n13);
                f0.m(n14);
                arrayList.add(n14);
            }
        }
        return new d(mode, enable, n10, n11, n12, arrayList);
    }

    @Nullable
    public static final ProfileDpiAppAllow p(@Nullable DpiAppAllowBean dpiAppAllowBean) {
        if (dpiAppAllowBean == null) {
            return null;
        }
        List<Integer> categoryList = dpiAppAllowBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf : iterable) {
            arrayList.add(String.valueOf(valueOf));
        }
        List<Integer> appList = dpiAppAllowBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf2 : iterable2) {
            arrayList2.add(String.valueOf(valueOf2));
        }
        return new ProfileDpiAppAllow(arrayList, arrayList2);
    }

    @Nullable
    public static final e q(@Nullable DpiAppLimitBean dpiAppLimitBean) {
        ArrayList arrayList = null;
        if (dpiAppLimitBean == null) {
            return null;
        }
        Boolean enable = dpiAppLimitBean.getEnable();
        List<DpiAppLimitItemBean> limitList = dpiAppLimitBean.getLimitList();
        if (limitList != null) {
            Iterable<DpiAppLimitItemBean> iterable = limitList;
            arrayList = new ArrayList(v.Z(iterable, 10));
            for (DpiAppLimitItemBean r10 : iterable) {
                ProfileDpiAppLimitRule r11 = r(r10);
                f0.m(r11);
                arrayList.add(r11);
            }
        }
        return new e(enable, arrayList);
    }

    @Nullable
    public static final ProfileDpiAppLimitRule r(@Nullable DpiAppLimitItemBean dpiAppLimitItemBean) {
        if (dpiAppLimitItemBean == null) {
            return null;
        }
        String valueOf = String.valueOf(dpiAppLimitItemBean.getId());
        Boolean enable = dpiAppLimitItemBean.getEnable();
        List<Integer> categoryList = dpiAppLimitItemBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf2 : iterable) {
            arrayList.add(String.valueOf(valueOf2));
        }
        List<Integer> appList = dpiAppLimitItemBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf3 : iterable2) {
            arrayList2.add(String.valueOf(valueOf3));
        }
        return new ProfileDpiAppLimitRule(valueOf, enable, arrayList, arrayList2, dpiAppLimitItemBean.getMode(), dpiAppLimitItemBean.getDailyTime(), dpiAppLimitItemBean.getWorkdayTimeLimit(), dpiAppLimitItemBean.getWorkdayTime(), dpiAppLimitItemBean.getWeekendTimeLimit(), dpiAppLimitItemBean.getWeekendTime(), dpiAppLimitItemBean.getEnableCustomDay(), dpiAppLimitItemBean.getCustomTime());
    }

    @Nullable
    public static final ProfileDpiFilterCategory s(@Nullable DpiFilterCategoryBean dpiFilterCategoryBean) {
        if (dpiFilterCategoryBean == null) {
            return null;
        }
        List<Integer> categoryList = dpiFilterCategoryBean.getCategoryList();
        f0.o(categoryList, "categoryList");
        Iterable<Integer> iterable = categoryList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (Integer valueOf : iterable) {
            arrayList.add(String.valueOf(valueOf));
        }
        List<Integer> appList = dpiFilterCategoryBean.getAppList();
        f0.o(appList, "appList");
        Iterable<Integer> iterable2 = appList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (Integer valueOf2 : iterable2) {
            arrayList2.add(String.valueOf(valueOf2));
        }
        return new ProfileDpiFilterCategory(arrayList, arrayList2);
    }

    @NotNull
    public static final ProfileInsightWebsite t(@NotNull WebsiteBean websiteBean) {
        f0.p(websiteBean, "<this>");
        return new ProfileInsightWebsite(websiteBean.getUrl(), websiteBean.getCount(), websiteBean.getSpendTime(), 0, 8, (u) null);
    }

    @NotNull
    public static final ProfileInsights u(@NotNull InsightLocalDataResult insightLocalDataResult) {
        f0.p(insightLocalDataResult, "<this>");
        int onlineTime = insightLocalDataResult.getOnlineTime();
        List<WebsiteBean> visitWebsiteList = insightLocalDataResult.getVisitWebsiteList();
        f0.o(visitWebsiteList, "visitWebsiteList");
        Iterable<WebsiteBean> iterable = visitWebsiteList;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (WebsiteBean websiteBean : iterable) {
            f0.o(websiteBean, "it");
            arrayList.add(t(websiteBean));
        }
        List<WebsiteBean> filterWebsiteList = insightLocalDataResult.getFilterWebsiteList();
        f0.o(filterWebsiteList, "filterWebsiteList");
        Iterable<WebsiteBean> iterable2 = filterWebsiteList;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (WebsiteBean websiteBean2 : iterable2) {
            f0.o(websiteBean2, "it");
            arrayList2.add(t(websiteBean2));
        }
        return new ProfileInsights(onlineTime, -1, arrayList, arrayList2, (List) null, (String) null, (List) null, (List) null, (List) null, 496, (u) null);
    }

    @Nullable
    public static final i v(@Nullable OffTimeBean offTimeBean) {
        if (offTimeBean == null) {
            return null;
        }
        return new i(offTimeBean.getMode(), offTimeBean.getEnable(), offTimeBean.getDailyOffTime(), offTimeBean.getEnableWorkday(), offTimeBean.getWorkdayOffTime(), offTimeBean.getEnableWeekend(), offTimeBean.getWeekendOffTime(), offTimeBean.getEnableCustomDay(), offTimeBean.getCustomOffTime());
    }

    @Nullable
    public static final j w(@Nullable SafeSearchBean safeSearchBean) {
        if (safeSearchBean == null) {
            return null;
        }
        return new j(safeSearchBean.isEnable());
    }

    @Nullable
    public static final l x(@Nullable TimeLimitsBean timeLimitsBean) {
        if (timeLimitsBean == null) {
            return null;
        }
        return new l(timeLimitsBean.getMode(), timeLimitsBean.getEnable(), timeLimitsBean.getDailyTime(), timeLimitsBean.getWorkdayTimeLimit(), timeLimitsBean.getWorkdayTime(), timeLimitsBean.getWeekendTimeLimit(), timeLimitsBean.getWeekendTime(), timeLimitsBean.getEnableCustomDay(), timeLimitsBean.getCustomTime());
    }

    @Nullable
    public static final m y(@Nullable TpFilterCategoryBean tpFilterCategoryBean) {
        if (tpFilterCategoryBean == null) {
            return null;
        }
        return new m(tpFilterCategoryBean.getCategoryList());
    }

    @Nullable
    public static final o z(@Nullable YoutubeRestrictedBean youtubeRestrictedBean) {
        if (youtubeRestrictedBean == null) {
            return null;
        }
        return new o(youtubeRestrictedBean.isEnable());
    }
}
