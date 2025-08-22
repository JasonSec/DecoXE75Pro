package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuHomeCareCloudRepository;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.nbu.bean.homecare.AppInfoBean;
import com.tplink.nbu.bean.homecare.AppNameBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.AppBlockListBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppLimitBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppLimitItemBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.FamilyTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OffTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.TimeLimitsBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.AppBlockParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.AppLimitRemoveParam;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.DpiAppBlockParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.IgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.InsightLocalDataParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.InsightTimeUsageParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.OwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.OwnerRemoveParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.WhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AppBlockResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AviraFeatureLimitResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppBlockResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.DpiAppLimitAddResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.InsightLocalDataResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.InsightTimeUsageResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerAddResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import io.reactivex.a;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.w;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import rd.b;

public class u0 extends d {
    private static final String A = "defaultDpiAppBlock";
    private static final String B = "aviraOwnerList";
    private static final String C = "aviraOwnerInfo";
    private static final List<Integer> D;
    private static final int E = -5000;
    private static final int F = -5013;
    private static final int G = -5015;
    private static final String H = "1.0.3";
    private static final int I = 1;

    /* renamed from: w  reason: collision with root package name */
    private static final String f75462w = "familyCareModel";

    /* renamed from: x  reason: collision with root package name */
    private static final String f75463x = "defaultAppBlockList";

    /* renamed from: y  reason: collision with root package name */
    private static final String f75464y = "appBlockVersion";

    /* renamed from: z  reason: collision with root package name */
    private static final String f75465z = "appBlockList";

    /* renamed from: a  reason: collision with root package name */
    private final List<OwnerBean> f75466a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<AppBlockListBean> f75467b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final AppBlockResult f75468c = new AppBlockResult();

    /* renamed from: d  reason: collision with root package name */
    private final List<DpiAppBlockBean> f75469d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final DpiAppBlockResult f75470e = new DpiAppBlockResult();

    /* renamed from: f  reason: collision with root package name */
    private final f0<List<OwnerBean>> f75471f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<k<AviraFeatureLimitResult>> f75472g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<k<AppBlockResult>> f75473h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<k<DpiAppBlockResult>> f75474i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, n<List<String>, Boolean>> f75475j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private int f75476k = 16;

    /* renamed from: l  reason: collision with root package name */
    private int f75477l = 16;

    /* renamed from: m  reason: collision with root package name */
    private int f75478m = 32;

    /* renamed from: n  reason: collision with root package name */
    private int f75479n = 32;

    /* renamed from: o  reason: collision with root package name */
    private int f75480o = 16;

    /* renamed from: p  reason: collision with root package name */
    private boolean f75481p;

    /* renamed from: q  reason: collision with root package name */
    private AviraFeatureLimitResult f75482q;

    /* renamed from: r  reason: collision with root package name */
    private final List<DpiAppBlockBean> f75483r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private final Map<Integer, DpiAppBlockBean> f75484s = new HashMap();

    /* renamed from: t  reason: collision with root package name */
    private final Map<Integer, String> f75485t = new HashMap();

    /* renamed from: u  reason: collision with root package name */
    private final Map<Integer, Map<String, String>> f75486u = new HashMap();

    /* renamed from: v  reason: collision with root package name */
    private final Map<String, ProfileBasicInfoBean> f75487v = new HashMap();

    static {
        ArrayList arrayList = new ArrayList();
        D = arrayList;
        arrayList.add(0);
        arrayList.add(1);
    }

    protected u0(c cVar) {
        super(cVar);
        loadFromDatabase(C, OwnerListResult.class).p1(new m(this));
        loadListFromDatabase(B, OwnerBean.class).e0(new n(this)).J0();
    }

    private void C2(OwnerBean ownerBean) {
        Iterator<OwnerBean> it2 = this.f75466a.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().getOwnerId().equals(ownerBean.getOwnerId())) {
                    it2.remove();
                    break;
                }
            } else {
                break;
            }
        }
        this.f75471f.n(this.f75466a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(String str, DpiAppLimitAddResult dpiAppLimitAddResult) throws Exception {
        OwnerBean V0 = V0(str);
        if (V0 != null) {
            if (V0.getDpiAppLimit() == null) {
                V0.setDpiAppLimit(new DpiAppLimitBean());
            }
            V0.getDpiAppLimit().setEnable(true);
            if (V0.getDpiAppLimit().getLimitList() == null) {
                V0.getDpiAppLimit().setLimitList(new ArrayList());
            }
            V0.getDpiAppLimit().getLimitList().addAll(dpiAppLimitAddResult.getDpiAppLimitBean().getLimitList());
        }
        m1(str);
        this.f75471f.n(this.f75466a);
    }

    private void D2(OwnerBean ownerBean) {
        if (ownerBean.getClientList() != null) {
            for (int size = ownerBean.getClientList().size() - 1; size >= 0; size--) {
                String str = ownerBean.getClientList().get(size);
                for (OwnerBean next : this.f75466a) {
                    if (!Objects.equals(next.getOwnerId(), ownerBean.getOwnerId())) {
                        next.getClientList().remove(str);
                    }
                }
            }
        }
    }

    private Map<Integer, List<Integer>> F0() {
        DpiAppBlockResult dpiAppBlockResult;
        HashMap hashMap = new HashMap();
        if (!(this.f75474i.f() == null || (dpiAppBlockResult = (DpiAppBlockResult) this.f75474i.f().c()) == null || dpiAppBlockResult.getAppBlockList() == null || dpiAppBlockResult.getAppBlockList().isEmpty())) {
            for (DpiAppBlockBean dpiAppBlockBean : new ArrayList(dpiAppBlockResult.getAppBlockList())) {
                if (!D.contains(Integer.valueOf(dpiAppBlockBean.getCategoryId()))) {
                    List list = (List) hashMap.get(Integer.valueOf(dpiAppBlockBean.getCategoryId()));
                    if (list == null) {
                        list = new ArrayList();
                    }
                    list.add(Integer.valueOf(dpiAppBlockBean.getAppId()));
                    hashMap.put(Integer.valueOf(dpiAppBlockBean.getCategoryId()), list);
                }
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(WhiteListParams whiteListParams) throws Exception {
        h3(whiteListParams, true);
    }

    private void G2(OwnerBean ownerBean) {
        this.f75466a.add(ownerBean);
        Collections.sort(this.f75466a);
        this.f75471f.n(this.f75466a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(Context context, AppBlockParams appBlockParams, Throwable th2) throws Exception {
        this.f75467b.clear();
        u1(context);
        appBlockParams.setStartIndex(-1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean I1(AppBlockParams appBlockParams) throws Exception {
        return appBlockParams.getStartIndex() == -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(Context context, DpiAppBlockParams dpiAppBlockParams, Throwable th2) throws Exception {
        this.f75469d.clear();
        v1(context);
        dpiAppBlockParams.setStartIndex(-1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean L1(DpiAppBlockParams dpiAppBlockParams) throws Exception {
        return dpiAppBlockParams.getStartIndex() == -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M1(Long l10) throws Exception {
        return l10.longValue() == 0 ? this.mNetworkDataStoreDAO.T() : z.just(l10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AviraFeatureLimitResult N1(AviraFeatureLimitResult aviraFeatureLimitResult) throws Exception {
        this.f75482q = aviraFeatureLimitResult;
        return aviraFeatureLimitResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(boolean z10, InsightLocalDataParams insightLocalDataParams, InsightLocalDataResult insightLocalDataResult) throws Exception {
        if (insightLocalDataResult != null && z10) {
            for (OwnerBean next : this.f75466a) {
                if (insightLocalDataParams.getOwnerId().equals(next.getOwnerId())) {
                    next.setTodayOnlineTime(Integer.valueOf(insightLocalDataResult.getOnlineTime()));
                    next.setTodayAllowMaxTime(Integer.valueOf(insightLocalDataResult.getTotalTime()));
                    this.f75471f.n(this.f75466a);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P1(String str, String str2, String str3) throws Exception {
        if (!TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str2;
        }
        I2(str, str3);
        return str3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer Q1(String str, Integer num, Integer num2) throws Exception {
        if (num.intValue() != -1 || num2.intValue() == -1) {
            return num;
        }
        K2(str, num.intValue());
        return num2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean R1(OwnerBean ownerBean) throws Exception {
        return (ownerBean == null || ownerBean.getOwnerId() == null) ? false : true;
    }

    private z<ProfileBasicInfoBean> S0(String str) {
        return T0(str).flatMap(new u(this, str)).doOnNext(new v(this, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 S1(OwnerBean ownerBean) throws Exception {
        return S0(ownerBean.getOwnerId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String T1(String str, String str2, String str3) throws Exception {
        if (!TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str2;
        }
        O2(str, str3);
        return str3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ProfileBasicInfoBean U1(String str, String str2, Integer num, String str3) throws Exception {
        ProfileBasicInfoBean profileBasicInfoBean = new ProfileBasicInfoBean(str2, num);
        if (!TextUtils.isEmpty(str3)) {
            profileBasicInfoBean.setCustomPath(str3);
        }
        T2(str, b.a().z(profileBasicInfoBean));
        return profileBasicInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 V1(String str, String str2) throws Exception {
        return !TextUtils.isEmpty(str2) ? z.just((ProfileBasicInfoBean) b.a().n(str2, ProfileBasicInfoBean.class)) : z.zip(O0(str), P0(str), R0(str), new k(this, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(String str, ProfileBasicInfoBean profileBasicInfoBean) throws Exception {
        this.f75487v.put(str, profileBasicInfoBean);
    }

    /* access modifiers changed from: private */
    /* renamed from: W2 */
    public void G1(Context context, AppBlockParams appBlockParams, AppBlockResult appBlockResult) {
        String version = appBlockResult.getVersion();
        if (!appBlockResult.isNeedToUpdate()) {
            if (!Objects.equals(this.f75468c.getVersion(), version) && H.equals(version)) {
                u1(context);
            }
            a3(this.f75468c.getVersion(), (List<AppBlockListBean>) null);
        } else if (appBlockResult.getAllReturn() == null) {
            a3(version, appBlockResult.getAppBlockList());
        } else if (Boolean.TRUE.equals(appBlockResult.getAllReturn())) {
            this.f75467b.addAll(appBlockResult.getAppBlockList());
            a3(version, this.f75467b);
            appBlockParams.setStartIndex(-1);
            this.f75467b.clear();
            return;
        } else {
            this.f75467b.addAll(appBlockResult.getAppBlockList());
            appBlockParams.setStartIndex(appBlockParams.getStartIndex() + appBlockResult.getAmount());
            return;
        }
        appBlockParams.setStartIndex(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 X1(String str, String str2) throws Exception {
        return TextUtils.isEmpty(str2) ? this.mNetworkDataStoreDAO.S(str) : z.just(str2);
    }

    /* access modifiers changed from: private */
    /* renamed from: X2 */
    public void J1(Context context, DpiAppBlockParams dpiAppBlockParams, DpiAppBlockResult dpiAppBlockResult) {
        int version = dpiAppBlockResult.getVersion();
        if (!dpiAppBlockResult.isNeedToUpdate()) {
            if (this.f75470e.getVersion() != version && 1 == version) {
                v1(context);
            }
            Z2(this.f75470e.getVersion(), (List<DpiAppBlockBean>) null);
        } else if (dpiAppBlockResult.getAllReturn() == null) {
            Z2(version, dpiAppBlockResult.getAppBlockList());
        } else if (dpiAppBlockResult.getAllReturn().booleanValue()) {
            this.f75469d.addAll(dpiAppBlockResult.getAppBlockList());
            Z2(version, this.f75469d);
            dpiAppBlockParams.setStartIndex(-1);
            this.f75469d.clear();
            return;
        } else {
            this.f75469d.addAll(dpiAppBlockResult.getAppBlockList());
            dpiAppBlockParams.setStartIndex(dpiAppBlockParams.getStartIndex() + dpiAppBlockResult.getAmount());
            return;
        }
        dpiAppBlockParams.setStartIndex(-1);
    }

    private void Y(List<OwnerBean> list) {
        ArrayList arrayList = new ArrayList();
        for (OwnerBean next : list) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        this.f75466a.clear();
        this.f75466a.addAll(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(Throwable th2) throws Exception {
        this.f75471f.n(this.f75466a);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ InsightLocalDataResult Z1(InsightTimeUsageResult insightTimeUsageResult) throws Exception {
        InsightLocalDataResult insightLocalDataResult = new InsightLocalDataResult();
        insightLocalDataResult.setOnlineTime(insightTimeUsageResult.getOnlineTime());
        insightLocalDataResult.setTotalTime(insightTimeUsageResult.getMaxOnlineTime());
        return insightLocalDataResult;
    }

    private void Z2(int i10, List<DpiAppBlockBean> list) {
        if (list != null) {
            this.f75470e.setVersion(i10);
            this.f75470e.getAppBlockList().clear();
            this.f75470e.getAppBlockList().addAll(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(String str, InsightLocalDataResult insightLocalDataResult) throws Exception {
        if (insightLocalDataResult != null) {
            for (OwnerBean next : this.f75466a) {
                if (str.equals(next.getOwnerId())) {
                    next.setTodayOnlineTime(Integer.valueOf(insightLocalDataResult.getOnlineTime()));
                    next.setTodayAllowMaxTime(Integer.valueOf(insightLocalDataResult.getTotalTime()));
                    this.f75471f.n(this.f75466a);
                    return;
                }
            }
        }
    }

    private void a3(String str, List<AppBlockListBean> list) {
        if (list != null) {
            this.f75468c.setVersion(str);
            this.f75468c.getAppBlockList().clear();
            this.f75468c.getAppBlockList().addAll(list);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: b0 */
    public void E1(OwnerAddResult ownerAddResult, OwnerBean ownerBean) {
        if (ownerAddResult != null) {
            ownerBean.setOwnerId(ownerAddResult.getOwnerId());
            ownerBean.setAvailable(Boolean.TRUE);
            ownerBean.setInternetBlocked(Boolean.FALSE);
            ownerBean.setTodayAllowMaxTime(Integer.valueOf(h0(ownerBean)));
            ownerBean.setTodayOnlineTime(0);
            this.f75466a.add(ownerBean);
            Collections.sort(this.f75466a);
            this.f75471f.n(this.f75466a);
            saveToDatabase(B, new ArrayList(this.f75466a));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(Map map) throws Exception {
        for (AppInfoBean appInfoBean : map.values()) {
            this.f75485t.put(Integer.valueOf(appInfoBean.getAppId()), appInfoBean.getAppIconUrl());
            if (appInfoBean.getLocalAppNames() != null) {
                HashMap hashMap = new HashMap();
                for (AppNameBean next : appInfoBean.getLocalAppNames()) {
                    hashMap.put(next.getLocale(), next.getLocalAppName());
                }
                this.f75486u.put(Integer.valueOf(appInfoBean.getAppId()), hashMap);
            }
        }
    }

    private int c1(Integer num, int i10) {
        int i11 = 1440;
        if (i10 == -1) {
            i10 = 1440;
        } else if (num != null) {
            i10 += num.intValue();
        }
        if (i10 <= 1440) {
            i11 = i10;
        }
        if (i11 <= 0) {
            return 0;
        }
        return i11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(String str, DpiAppLimitBean dpiAppLimitBean) throws Exception {
        for (OwnerBean next : this.f75466a) {
            if (str.equals(next.getOwnerId())) {
                if (dpiAppLimitBean.getLimitList() != null) {
                    o1(dpiAppLimitBean.getLimitList(), next);
                }
                next.getDpiAppLimit().setEnable(dpiAppLimitBean.getEnable().booleanValue());
            }
        }
        m1(str);
        this.f75471f.n(this.f75466a);
    }

    private OwnerBean c3(OwnerBean ownerBean, boolean z10) {
        OwnerBean ownerBean2 = new OwnerBean(ownerBean.getOwnerId());
        Iterator<OwnerBean> it2 = this.f75466a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            OwnerBean next = it2.next();
            if (next.getOwnerId().equals(ownerBean.getOwnerId())) {
                if (ownerBean.getName() != null) {
                    ownerBean2.setName(next.getName());
                    next.setName(ownerBean.getName());
                    Collections.sort(this.f75466a);
                }
                if (ownerBean.getInternetBlocked() != null) {
                    ownerBean2.setInternetBlocked(next.getInternetBlocked());
                    next.setInternetBlocked(ownerBean.getInternetBlocked());
                }
                if (ownerBean.getWorkday() != null) {
                    ownerBean2.setWorkday(next.getWorkday());
                    next.setWorkday(ownerBean.getWorkday());
                }
                if (ownerBean.getTimeLimitsBean() != null) {
                    ownerBean2.setTimeLimitsBean(new TimeLimitsBean());
                    g3(ownerBean2, next.getTimeLimitsBean());
                    g3(next, ownerBean.getTimeLimitsBean());
                }
                if (ownerBean.getBedTimeBean() != null) {
                    ownerBean2.setBedTimeBean(new BedTimeBean());
                    d3(ownerBean2, next.getBedTimeBean());
                    d3(next, ownerBean.getBedTimeBean());
                }
                if (ownerBean.getOffTimeBean() != null) {
                    ownerBean2.setOffTimeBean(new OffTimeBean());
                    e3(ownerBean2, next.getOffTimeBean());
                    e3(next, ownerBean.getOffTimeBean());
                }
                if (ownerBean.getCategoriesList() != null) {
                    ownerBean2.setCategoriesList(next.getCategoriesList());
                    next.setCategoriesList(ownerBean.getCategoriesList());
                }
                if (ownerBean.getWebsiteList() != null) {
                    ownerBean2.setWebsiteList(next.getWebsiteList());
                    next.setWebsiteList(ownerBean.getWebsiteList());
                }
                if (ownerBean.getWhiteList() != null) {
                    ownerBean2.setWhiteList(next.getWhiteList());
                    next.setWhiteList(ownerBean.getWhiteList());
                }
                if (ownerBean.getClientList() != null) {
                    ownerBean2.setClientList(next.getClientList());
                    next.setClientList(ownerBean.getClientList());
                }
                if (ownerBean.getSafeSearchBean() != null) {
                    ownerBean2.setSafeSearchBean(next.getSafeSearchBean());
                    next.setSafeSearchBean(ownerBean.getSafeSearchBean());
                }
                if (ownerBean.getYoutubeRestrictedBean() != null) {
                    ownerBean2.setYoutubeRestrictedBean(next.getYoutubeRestrictedBean());
                    next.setYoutubeRestrictedBean(ownerBean.getYoutubeRestrictedBean());
                }
                if (ownerBean.getAppBlockBean() != null) {
                    ownerBean2.setAppBlockBean(ownerBean.getAppBlockBean());
                    next.setAppBlockBean(ownerBean.getAppBlockBean());
                }
                if (ownerBean.getDpiFilterCategory() != null) {
                    ownerBean2.setDpiFilterCategory(ownerBean.getDpiFilterCategory());
                    next.setDpiFilterCategory(ownerBean.getDpiFilterCategory());
                }
                if (ownerBean.getDpiAppAllow() != null) {
                    ownerBean2.setDpiAppAllow(next.getDpiAppAllow());
                    next.setDpiAppAllow(ownerBean.getDpiAppAllow());
                }
                if (ownerBean.getDpiAppLimit() != null) {
                    ownerBean2.setDpiAppLimit(next.getDpiAppLimit());
                    next.setDpiAppLimit(ownerBean.getDpiAppLimit());
                }
                if (ownerBean.getTpFilterCategoryBean() != null) {
                    ownerBean2.setTpFilterCategoryBean(ownerBean.getTpFilterCategoryBean());
                    next.setTpFilterCategoryBean(ownerBean.getTpFilterCategoryBean());
                }
                if (z10) {
                    this.f75471f.n(this.f75466a);
                }
            }
        }
        return ownerBean2;
    }

    private OwnerRemoveParams d0(String str) {
        return new OwnerRemoveParams(Collections.singletonList(str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(OwnerBean ownerBean, io.reactivex.disposables.b bVar) throws Exception {
        if (ownerBean.getInternetBlocked() == null) {
            this.f75471f.n(this.f75466a);
        }
    }

    private void d3(OwnerBean ownerBean, BedTimeBean bedTimeBean) {
        if (bedTimeBean.getEnable() != null) {
            ownerBean.getBedTimeBean().setEnable(bedTimeBean.getEnable());
        }
        if (bedTimeBean.getMode() != null) {
            ownerBean.getBedTimeBean().setMode(bedTimeBean.getMode());
        }
        if (bedTimeBean.getDailyBedTime() != null) {
            ownerBean.getBedTimeBean().setDailyBedTime(bedTimeBean.getDailyBedTime());
        }
        if (bedTimeBean.getWorkdayBedTime() != null) {
            ownerBean.getBedTimeBean().setWorkdayBedTime(bedTimeBean.getWorkdayBedTime());
        }
        if (bedTimeBean.getWeekendBedTime() != null) {
            ownerBean.getBedTimeBean().setWeekendBedTime(bedTimeBean.getWeekendBedTime());
        }
        if (bedTimeBean.getCustomBedTime() != null) {
            ownerBean.getBedTimeBean().setCustomBedTime(bedTimeBean.getCustomBedTime());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r1.f75482q;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean e0() {
        /*
            r1 = this;
            T r0 = r1.networkContext
            com.tplink.libtpnetwork.mesh.context.c r0 = (com.tplink.libtpnetwork.mesh.context.c) r0
            boolean r0 = r0.W3()
            if (r0 == 0) goto L_0x0016
            com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AviraFeatureLimitResult r0 = r1.f75482q
            if (r0 == 0) goto L_0x0016
            com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.AviraFeatureLimitResult$FamilyCareFeature r0 = r0.getFamilyCare()
            if (r0 == 0) goto L_0x0016
            r0 = 1
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.e0():boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(OwnerBean ownerBean) throws Exception {
        if (ownerBean.getInternetBlocked() != null) {
            this.f75471f.n(this.f75466a);
        }
        if (ownerBean.getDpiFilterCategory() != null) {
            n1(ownerBean.getOwnerId(), ownerBean.getDpiFilterCategory().getCategoryList(), ownerBean.getDpiFilterCategory().getAppList());
        }
        D2(ownerBean);
    }

    private void e3(OwnerBean ownerBean, OffTimeBean offTimeBean) {
        if (offTimeBean.getEnable() != null) {
            ownerBean.getOffTimeBean().setEnable(offTimeBean.getEnable());
        }
        if (offTimeBean.getMode() != null) {
            ownerBean.getOffTimeBean().setMode(offTimeBean.getMode());
        }
        if (offTimeBean.getDailyOffTime() != null) {
            ownerBean.getOffTimeBean().setDailyOffTime(offTimeBean.getDailyOffTime());
        }
        if (offTimeBean.getEnableWorkday() != null) {
            ownerBean.getOffTimeBean().setEnableWorkday(offTimeBean.getEnableWorkday());
        }
        if (offTimeBean.getWorkdayOffTime() != null) {
            ownerBean.getOffTimeBean().setWorkdayOffTime(offTimeBean.getWorkdayOffTime());
        }
        if (offTimeBean.getEnableWeekend() != null) {
            ownerBean.getOffTimeBean().setEnableWeekend(offTimeBean.getEnableWeekend());
        }
        if (offTimeBean.getWeekendOffTime() != null) {
            ownerBean.getOffTimeBean().setWeekendOffTime(offTimeBean.getWeekendOffTime());
        }
        if (offTimeBean.getEnableCustomDay() != null) {
            ownerBean.getOffTimeBean().setEnableCustomDay(offTimeBean.getEnableCustomDay());
        }
        if (offTimeBean.getCustomOffTime() != null) {
            ownerBean.getOffTimeBean().setCustomOffTime(offTimeBean.getCustomOffTime());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(OwnerBean ownerBean, Throwable th2) throws Exception {
        c3(ownerBean, true);
    }

    private void f3(String str, int i10) {
        if (str != null) {
            for (OwnerBean next : this.f75466a) {
                if (next.getOwnerId().equals(str)) {
                    next.setTodayAllowMaxTime(Integer.valueOf(c1(next.getTodayAllowMaxTime(), i10)));
                    this.f75471f.n(this.f75466a);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2() throws Exception {
        Z0().subscribe();
    }

    private void g3(OwnerBean ownerBean, TimeLimitsBean timeLimitsBean) {
        if (timeLimitsBean.getEnable() != null) {
            ownerBean.getTimeLimitsBean().setEnable(timeLimitsBean.getEnable());
        }
        if (timeLimitsBean.getMode() != null) {
            ownerBean.getTimeLimitsBean().setMode(timeLimitsBean.getMode());
        }
        if (timeLimitsBean.getDailyTime() != null) {
            ownerBean.getTimeLimitsBean().setDailyTime(timeLimitsBean.getDailyTime());
        }
        if (timeLimitsBean.getWorkdayTimeLimit() != null) {
            ownerBean.getTimeLimitsBean().setWorkdayTimeLimit(timeLimitsBean.getWorkdayTimeLimit());
        }
        if (timeLimitsBean.getWorkdayTime() != null) {
            ownerBean.getTimeLimitsBean().setWorkdayTime(timeLimitsBean.getWorkdayTime());
        }
        if (timeLimitsBean.getWeekendTimeLimit() != null) {
            ownerBean.getTimeLimitsBean().setWeekendTimeLimit(timeLimitsBean.getWeekendTimeLimit());
        }
        if (timeLimitsBean.getWeekendTime() != null) {
            ownerBean.getTimeLimitsBean().setWeekendTime(timeLimitsBean.getWeekendTime());
        }
        if (timeLimitsBean.getEnableCustomDay() != null) {
            ownerBean.getTimeLimitsBean().setEnableCustomDay(timeLimitsBean.getEnableCustomDay());
        }
        if (timeLimitsBean.getCustomTime() != null) {
            ownerBean.getTimeLimitsBean().setCustomTime(timeLimitsBean.getCustomTime());
        }
    }

    private int h0(OwnerBean ownerBean) {
        Integer num;
        if (!((c) this.networkContext).p1()) {
            return 1440;
        }
        byte b10 = (byte) (Calendar.getInstance().get(7) - 1);
        if (b10 < 0) {
            b10 = 0;
        }
        byte b11 = (byte) (b10 - 2);
        if (b11 < 0) {
            b11 = 6;
        }
        if (ownerBean.getTimeLimitsBean() != null) {
            TimeLimitsBean timeLimitsBean = ownerBean.getTimeLimitsBean();
            if ("daily".equals(timeLimitsBean.getMode())) {
                num = timeLimitsBean.getDailyTime();
            } else if ("workday".equals(timeLimitsBean.getMode())) {
                if (((ownerBean.getWorkday().byteValue() >> b11) & 1) == 1) {
                    if (!Boolean.TRUE.equals(timeLimitsBean.getWorkdayTimeLimit())) {
                        return 1440;
                    }
                    num = timeLimitsBean.getWorkdayTime();
                } else if (!Boolean.TRUE.equals(timeLimitsBean.getWeekendTimeLimit())) {
                    return 1440;
                } else {
                    num = timeLimitsBean.getWeekendTime();
                }
            } else if (timeLimitsBean.getCustomTime() != null && timeLimitsBean.getCustomTime().size() == 7) {
                if (((timeLimitsBean.getEnableCustomDay().byteValue() >> b11) & 1) != 1) {
                    return 1440;
                }
                num = timeLimitsBean.getCustomTime().get(b11);
            }
            return num.intValue();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(OwnerListResult ownerListResult) throws Exception {
        if (ownerListResult != null) {
            this.f75476k = ownerListResult.getOwnerMaxCount();
            this.f75477l = ownerListResult.getClientOwnerMaxCount();
            this.f75478m = ownerListResult.getWhiteListMaxCount();
            this.f75479n = ownerListResult.getBlackListMaxCount();
            this.f75480o = ownerListResult.getDpiAppLimitListMaxCount();
            this.f75481p = ownerListResult.isAdjustTimeSupport();
        }
    }

    private void h3(WhiteListParams whiteListParams, boolean z10) {
        for (OwnerBean next : this.f75466a) {
            if (next.getOwnerId().equals(whiteListParams.getOwnerId())) {
                for (String next2 : whiteListParams.getWebsites()) {
                    List<String> whiteList = next.getWhiteList();
                    if (z10) {
                        whiteList.add(next2);
                    } else {
                        whiteList.remove(next2);
                    }
                }
                this.f75471f.n(this.f75466a);
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(List list) throws Exception {
        if (!list.isEmpty()) {
            Y(list);
            this.f75471f.n(this.f75466a);
            return;
        }
        this.f75471f.n(new ArrayList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g j2(List list) throws Exception {
        return Q0(list).M(new e(this, list));
    }

    private void j3(List<OwnerBean> list) {
        List<ClientBean> d02 = ((k0) t.a((c) this.networkContext, k0.class)).d0();
        for (OwnerBean next : list) {
            if (next != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                ArrayList arrayList2 = new ArrayList();
                for (ClientBean next2 : d02) {
                    if (next.getOwnerId().equals(next2.getOwnerId())) {
                        arrayList.add(next2.getName());
                    } else if (!next2.isDefaultName()) {
                        arrayList2.add(next2.getName());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str : arrayList) {
                    if (arrayList2.contains(str)) {
                        arrayList3.add(str);
                    }
                }
                n nVar = this.f75475j.get(next.getOwnerId());
                if (nVar == null) {
                    this.f75475j.put(next.getOwnerId(), n.a(arrayList3, Boolean.TRUE));
                } else {
                    this.f75475j.put(next.getOwnerId(), n.a(arrayList3, (Boolean) nVar.f9453b));
                }
            }
        }
    }

    private a k0(Context context, int i10) {
        return n0(context, new DpiAppBlockParams(i10, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(String str, List list) throws Exception {
        for (OwnerBean next : this.f75466a) {
            if (str.equals(next.getOwnerId())) {
                q1(next.getDpiAppLimit().getLimitList(), list);
            }
        }
        this.f75471f.n(this.f75466a);
    }

    private a l0(Context context, String str) {
        return m0(context, new AppBlockParams(0, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(OwnerBean ownerBean, io.reactivex.disposables.b bVar) throws Exception {
        C2(ownerBean);
    }

    private a m0(Context context, AppBlockParams appBlockParams) {
        return postRequestForGet(r.f56362m4, appBlockParams, AppBlockResult.class).V(new d0(this, context, appBlockParams)).S(new e0(this, context, appBlockParams)).c1(new f0(appBlockParams)).n3();
    }

    private void m1(String str) {
        V0(str).filterBlock(F0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(OwnerBean ownerBean, Boolean bool) throws Exception {
        O2(ownerBean.getOwnerId(), "");
        I2(ownerBean.getOwnerId(), "");
        K2(ownerBean.getOwnerId(), -1);
        T2(ownerBean.getOwnerId(), "");
        saveToDatabase(B, this.f75466a);
    }

    private a n0(Context context, DpiAppBlockParams dpiAppBlockParams) {
        return postRequestForGet(r.D7, dpiAppBlockParams, DpiAppBlockResult.class).V(new h0(this, context, dpiAppBlockParams)).S(new o0(this, context, dpiAppBlockParams)).c1(new p0(dpiAppBlockParams)).n3();
    }

    private void n1(String str, List<Integer> list, List<Integer> list2) {
        OwnerBean V0 = V0(str);
        if (V0 != null && V0.getDpiAppLimit() != null && V0.getDpiAppLimit().getLimitList() != null) {
            V0.filterLimit(F0(), list, list2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(OwnerBean ownerBean, Throwable th2) throws Exception {
        G2(ownerBean);
    }

    private void o1(List<DpiAppLimitItemBean> list, OwnerBean ownerBean) {
        if (list != null && !list.isEmpty() && ownerBean.getDpiAppLimit() != null && ownerBean.getDpiAppLimit().getLimitList() != null) {
            for (DpiAppLimitItemBean next : list) {
                for (int i10 = 0; i10 < ownerBean.getDpiAppLimit().getLimitList().size(); i10++) {
                    DpiAppLimitItemBean dpiAppLimitItemBean = ownerBean.getDpiAppLimit().getLimitList().get(i10);
                    if (next.getId() != null && next.getId().equals(ownerBean.getDpiAppLimit().getLimitList().get(i10).getId())) {
                        dpiAppLimitItemBean.merge(next);
                        ownerBean.getDpiAppLimit().getLimitList().set(i10, dpiAppLimitItemBean);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(WhiteListParams whiteListParams) throws Exception {
        h3(whiteListParams, false);
    }

    /* access modifiers changed from: private */
    public void p1(OwnerListResult ownerListResult) {
        this.f75476k = ownerListResult.getOwnerMaxCount();
        this.f75477l = ownerListResult.getClientOwnerMaxCount();
        this.f75478m = ownerListResult.getWhiteListMaxCount();
        this.f75479n = ownerListResult.getBlackListMaxCount();
        this.f75480o = ownerListResult.getDpiAppLimitListMaxCount();
        this.f75481p = ownerListResult.isAdjustTimeSupport();
        Y(ownerListResult.getOwnerList());
        j3(ownerListResult.getOwnerList());
        Collections.sort(this.f75466a);
        this.f75471f.n(this.f75466a);
        saveToDatabase(B, this.f75466a);
        saveToDatabase(C, ownerListResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(OwnerBonusParams ownerBonusParams) throws Exception {
        f3(ownerBonusParams.getOwnerId(), ownerBonusParams.getTime());
    }

    private void q1(List<DpiAppLimitItemBean> list, List<Integer> list2) {
        if (list != null && list2 != null) {
            for (Integer next : list2) {
                Iterator<DpiAppLimitItemBean> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    DpiAppLimitItemBean next2 = it2.next();
                    if (next != null && next2.getId() != null && next.equals(next2.getId())) {
                        list.remove(next2);
                        break;
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(AppBlockResult appBlockResult) throws Exception {
        saveToDatabase(f75463x, appBlockResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ w r2(Context context, boolean z10, AppBlockResult appBlockResult) throws Exception {
        if (!appBlockResult.getAppBlockList().isEmpty() && this.f75468c.getAppBlockList().isEmpty()) {
            this.f75468c.merge(appBlockResult);
        }
        if (this.f75468c.getAppBlockList().isEmpty()) {
            u1(context);
            deleteFromDatabase(f75464y);
            deleteFromDatabase(f75465z);
        }
        return z10 ? l0(context, this.f75468c.getVersion()).n(q.v0(this.f75468c)).X0(this.f75468c).V(new o(this)) : q.v0(this.f75468c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(AppBlockResult appBlockResult) throws Exception {
        this.f75473h.n(k.m(appBlockResult));
    }

    private void t1(Context context) {
        AppBlockResult appBlockResult = (AppBlockResult) kk.a.a(context, "mesh/parentalcontrol/app_block_list.json", AppBlockResult.class);
        if (appBlockResult != null && appBlockResult.getAppBlockList() != null) {
            this.f75468c.getAppBlockList().addAll(appBlockResult.getAppBlockList());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(DpiAppBlockResult dpiAppBlockResult) throws Exception {
        saveToDatabase(A, dpiAppBlockResult);
    }

    private void u1(Context context) {
        this.f75468c.getAppBlockList().clear();
        t1(context);
        this.f75468c.setVersion(H);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ w u2(Context context, boolean z10, DpiAppBlockResult dpiAppBlockResult) throws Exception {
        if (!dpiAppBlockResult.getAppBlockList().isEmpty() && this.f75470e.getAppBlockList().isEmpty()) {
            this.f75470e.merge(dpiAppBlockResult);
        }
        if (this.f75470e.getAppBlockList().isEmpty()) {
            v1(context);
            deleteFromDatabase(A);
        }
        this.f75483r.clear();
        this.f75483r.addAll(this.f75470e.getAppBlockList());
        for (DpiAppBlockBean next : this.f75483r) {
            this.f75484s.put(Integer.valueOf(next.getAppId()), next);
        }
        if (!z10) {
            return q.v0(this.f75470e);
        }
        this.f75474i.n(k.m(this.f75470e));
        return k0(context, this.f75470e.getVersion()).n(q.v0(this.f75470e)).X0(this.f75470e).V(new j(this));
    }

    private void v1(Context context) {
        this.f75470e.getAppBlockList().clear();
        w1(context);
        this.f75470e.setVersion(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(DpiAppBlockResult dpiAppBlockResult) throws Exception {
        this.f75483r.clear();
        this.f75483r.addAll(dpiAppBlockResult.getAppBlockList());
        for (DpiAppBlockBean next : this.f75483r) {
            this.f75484s.put(Integer.valueOf(next.getAppId()), next);
        }
        this.f75474i.n(k.m(dpiAppBlockResult));
    }

    private void w1(Context context) {
        DpiAppBlockResult dpiAppBlockResult = (DpiAppBlockResult) kk.a.a(context, "mesh/parentalcontrol/dpi_app_block_list.json", DpiAppBlockResult.class);
        if (dpiAppBlockResult != null && dpiAppBlockResult.getAppBlockList() != null) {
            this.f75470e.getAppBlockList().addAll(dpiAppBlockResult.getAppBlockList());
        }
    }

    private void x1(Context context) {
        if (this.f75485t.isEmpty()) {
            ((NbuHomeCareCloudRepository) com.tplink.apps.network.cloud.c.a(((c) this.networkContext).g(), NbuHomeCareCloudRepository.class)).I1(context).subscribe(new n0(this));
        }
    }

    public LiveData<k<DpiAppBlockResult>> A0() {
        return this.f75474i;
    }

    public boolean A1() {
        return this.mAppDataStoreDAO.h0();
    }

    public void A2() {
        this.f75471f.n(this.f75466a);
    }

    public Map<Integer, DpiAppBlockBean> B0() {
        return this.f75484s;
    }

    public boolean B1() {
        AviraFeatureLimitResult aviraFeatureLimitResult = this.f75482q;
        return aviraFeatureLimitResult != null && "nzvdf".equals(aviraFeatureLimitResult.getProvider());
    }

    public a B2(String str, List<Integer> list) {
        AppLimitRemoveParam appLimitRemoveParam = new AppLimitRemoveParam();
        appLimitRemoveParam.setOwnerId(str);
        appLimitRemoveParam.setDpiAppLimitIdList(list);
        return postRequestForSet(r.G7, appLimitRemoveParam, Boolean.class).Q(new c0(this, str, list)).t0();
    }

    public Map<Integer, String> C0() {
        return this.f75485t;
    }

    public z<Boolean> C1(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        return aVar.u(((c) this.networkContext).x() + str);
    }

    public int D0() {
        return this.f75480o;
    }

    public List<DpiAppBlockBean> E0() {
        return this.f75483r;
    }

    public a E2(OwnerBean ownerBean) {
        return postRequestForSet(r.f56460v3, d0(ownerBean.getOwnerId()), Boolean.class).U(new g(this, ownerBean)).V(new h(this, ownerBean)).S(new i(this, ownerBean)).t0();
    }

    public a F2(WhiteListParams whiteListParams) {
        return postRequestForSet(r.E3, whiteListParams, Boolean.class).t0().M(new f(this, whiteListParams));
    }

    public Map<Integer, Map<String, String>> G0() {
        return this.f75486u;
    }

    public String H0(Integer num) {
        Map map = this.f75486u.get(num);
        if (map == null) {
            return null;
        }
        String locale = Locale.getDefault().toString();
        if (locale.length() >= 5) {
            locale = locale.substring(0, 5);
        }
        return (String) map.get(locale);
    }

    public void H2(int i10) {
        this.mNetworkDataStoreDAO.n1(i10);
    }

    public z<FamilyTimeBean> I0() {
        return postRequestForGet(r.B3, null, FamilyTimeBean.class).N1();
    }

    public void I2(String str, String str2) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.K0(((c) this.networkContext).x() + str, str2);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAvatarType(str2);
        this.f75487v.put(str, profileBasicInfoBean);
    }

    public int J0() {
        if (e0()) {
            return this.f75482q.getFamilyCare().getFamilyTimeFeatureFlag();
        }
        return 3;
    }

    public void J2(long j10) {
        this.mAccountDataStoreDAO.R(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), j10);
    }

    public int K0() {
        if (e0()) {
            return this.f75482q.getFamilyCare().getInsightDateFeatureFlag();
        }
        return 3;
    }

    public void K2(String str, int i10) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.L0(((c) this.networkContext).x() + str, i10);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAgeWheelPosition(Integer.valueOf(i10));
        this.f75487v.put(str, profileBasicInfoBean);
    }

    public z<Boolean> L0(int i10) {
        return this.mNetworkDataStoreDAO.F(i10);
    }

    public void L2(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        aVar.D(((c) this.networkContext).x() + str);
    }

    public z<String> M0() {
        return this.mAppDataStoreDAO.G();
    }

    public void M2(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        aVar.E(((c) this.networkContext).x() + str);
    }

    public z<InsightLocalDataResult> N0(InsightLocalDataParams insightLocalDataParams, boolean z10) {
        return postRequestForGet(r.f56504z3, insightLocalDataParams, InsightLocalDataResult.class).V(new l(this, z10, insightLocalDataParams)).N1();
    }

    public void N2() {
        this.mAppDataStoreDAO.Q0();
    }

    public z<String> O0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<String> N = appDataStoreDAO.N(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(N, appDataStoreDAO2.N(((c) this.networkContext).z() + str), new q0(this, str));
    }

    public void O2(String str, String str2) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.V0(((c) this.networkContext).x() + str, str2);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setCustomPath(str2);
        this.f75487v.put(str, profileBasicInfoBean);
    }

    public z<Integer> P0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<Integer> O = appDataStoreDAO.O(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(O, appDataStoreDAO2.O(((c) this.networkContext).z() + str), new k0(this, str));
    }

    public a P2(FamilyTimeBean familyTimeBean) {
        return postRequestForSet(r.C3, familyTimeBean, Boolean.class).t0();
    }

    public a Q0(List<OwnerBean> list) {
        return z.fromIterable(list).filter(new a0()).flatMap(new b0(this)).ignoreElements();
    }

    public void Q2(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        aVar.K(((c) this.networkContext).x() + str);
    }

    public z<String> R0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<String> P = appDataStoreDAO.P(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(P, appDataStoreDAO2.P(((c) this.networkContext).z() + str), new p(this, str));
    }

    public a R2(OwnerBonusParams ownerBonusParams) {
        return postRequestForSet(r.f56482x3, ownerBonusParams, Boolean.class).t0().M(new x(this, ownerBonusParams));
    }

    public void S2(int i10, String str) {
        this.mNetworkDataStoreDAO.m1(i10, str);
    }

    public z<String> T0(String str) {
        return this.mAccountDataStoreDAO.p(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), str).flatMap(new r0(this, str));
    }

    public void T2(String str, String str2) {
        this.mAccountDataStoreDAO.Q(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), str, str2);
        this.f75487v.put(str, (ProfileBasicInfoBean) b.a().n(str2, ProfileBasicInfoBean.class));
    }

    public int U0() {
        if (e0()) {
            return this.f75482q.getFamilyCare().getOfftimeFeatureFlag();
        }
        return 3;
    }

    public void U2(String str, List<String> list) {
        n nVar = this.f75475j.get(str);
        if (nVar != null) {
            this.f75475j.put(str, n.a(list, (Boolean) nVar.f9453b));
        }
    }

    public OwnerBean V0(String str) {
        for (OwnerBean next : this.f75466a) {
            if (next.getOwnerId().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public void V2(int i10, boolean z10) {
        this.mNetworkDataStoreDAO.X0(i10, Boolean.valueOf(z10));
    }

    public z<String> W0(int i10) {
        return this.mNetworkDataStoreDAO.U(i10);
    }

    public List<OwnerBean> X0() {
        return this.f75466a;
    }

    public LiveData<List<OwnerBean>> Y0() {
        return this.f75471f;
    }

    public a Y2(Context context, boolean z10) {
        return loadFromDatabase(f75463x, AppBlockResult.class).F(this.f75468c).b0(new y(this, context, z10)).V(new z(this)).t0().N0(io.reactivex.schedulers.b.d());
    }

    public a Z(String str, DpiAppLimitBean dpiAppLimitBean) {
        OwnerBean ownerBean = new OwnerBean();
        ownerBean.setOwnerId(str);
        ownerBean.setDpiAppLimit(dpiAppLimitBean);
        return postRequestForSet(r.E7, ownerBean, DpiAppLimitAddResult.class).V(new w(this, str)).t0();
    }

    public z<OwnerListResult> Z0() {
        return postRequestForGet(r.f56438t3, null, OwnerListResult.class).S(new c(this)).V(new d(this)).N1();
    }

    public z<OwnerAddResult> a0(OwnerBean ownerBean) {
        return postRequestForSet(r.f56449u3, ownerBean, OwnerAddResult.class).V(new b(this, ownerBean)).N1();
    }

    public Map<String, String> a1() {
        HashMap hashMap = new HashMap();
        for (OwnerBean next : this.f75466a) {
            hashMap.put(next.getOwnerId(), next.getName());
        }
        return hashMap;
    }

    public int b1() {
        return this.f75476k;
    }

    public a b3(Context context, boolean z10) {
        x1(context);
        return loadFromDatabase(A, DpiAppBlockResult.class).F(this.f75470e).b0(new s0(this, context, z10)).V(new t0(this)).t0().N0(io.reactivex.schedulers.b.d());
    }

    public a c0(WhiteListParams whiteListParams) {
        return postRequestForSet(r.D3, whiteListParams, Boolean.class).t0().M(new q(this, whiteListParams));
    }

    public z<InsightLocalDataResult> d1(String str) {
        return postRequestForGet(r.f56493y3, new InsightTimeUsageParams(str), InsightTimeUsageResult.class).x0(new l0()).V(new m0(this, str)).N1();
    }

    public String e1(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        if (profileBasicInfoBean == null) {
            return null;
        }
        return b.a().z(profileBasicInfoBean);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r3 = r2.f75475j.get(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean f0(java.lang.String r3) {
        /*
            r2 = this;
            java.util.List r0 = r2.g1(r3)
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            return r1
        L_0x000c:
            java.util.Map<java.lang.String, androidx.core.util.n<java.util.List<java.lang.String>, java.lang.Boolean>> r0 = r2.f75475j
            java.lang.Object r3 = r0.get(r3)
            androidx.core.util.n r3 = (androidx.core.util.n) r3
            if (r3 == 0) goto L_0x0021
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            S r3 = r3.f9453b
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0021
            r1 = 1
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.f0(java.lang.String):boolean");
    }

    public int f1() {
        if (e0()) {
            return this.f75482q.getFamilyCare().getRewardFeatureFlag();
        }
        return 1;
    }

    public void g0(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (String next : g1(str)) {
            if (!str2.equalsIgnoreCase(next)) {
                arrayList.add(next);
            }
        }
        U2(str, arrayList);
    }

    public List<String> g1(String str) {
        n nVar = this.f75475j.get(str);
        return nVar == null ? Collections.emptyList() : (List) nVar.f9452a;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f75462w;
    }

    public List<String> h1() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f75475j.entrySet()) {
            n nVar = (n) next.getValue();
            F f10 = nVar.f9452a;
            if (f10 != null && !((List) f10).isEmpty() && Boolean.TRUE.equals(nVar.f9453b)) {
                arrayList.add((String) next.getKey());
            }
        }
        return arrayList;
    }

    public String i0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        return profileBasicInfoBean == null ? "default" : profileBasicInfoBean.getAvatarType();
    }

    public int i1() {
        if (e0()) {
            return this.f75482q.getFamilyCare().getSubscriptionFeatureFlag();
        }
        return 0;
    }

    public void i3(String str, String str2, String str3, String str4, long j10) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAvatarType(str2);
        profileBasicInfoBean.setCustomPath(str4);
        profileBasicInfoBean.setCustomAvatarBase64(str3);
        profileBasicInfoBean.setAvatarTimestamp(j10);
        this.mAccountDataStoreDAO.Q(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), str, b.a().z(profileBasicInfoBean));
        this.f75487v.put(str, profileBasicInfoBean);
    }

    public Map<String, Integer> j0() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f75487v.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) next.getKey()) && next.getValue() != null) {
                hashMap.put((String) next.getKey(), ((ProfileBasicInfoBean) next.getValue()).getAgeWheelPosition());
            }
        }
        return hashMap;
    }

    public int j1() {
        if (e0()) {
            return this.f75482q.getFamilyCare().getTimeLimitsFeatureFlag();
        }
        return 3;
    }

    public int k1() {
        return this.f75478m;
    }

    public DpiAppBlockResult l1() {
        return this.f75470e;
    }

    public z<Long> o0() {
        return this.mAccountDataStoreDAO.q(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x()).flatMap(new a(this));
    }

    public Map<String, String> p0() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f75487v.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) next.getKey()) && next.getValue() != null) {
                hashMap.put((String) next.getKey(), ((ProfileBasicInfoBean) next.getValue()).getAvatarType());
            }
        }
        return hashMap;
    }

    public int q0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        if (profileBasicInfoBean == null || profileBasicInfoBean.getAgeWheelPosition() == null) {
            return -1;
        }
        return profileBasicInfoBean.getAgeWheelPosition().intValue();
    }

    public z<AviraFeatureLimitResult> r0() {
        return postRequestForGet(r.A5, null, AviraFeatureLimitResult.class, new s(this), (ol.g<Throwable>) null, (String) null, this.f75472g).N1();
    }

    public a r1(IgnoreRequestParams ignoreRequestParams) {
        return postRequestForSet(r.A3, ignoreRequestParams, Boolean.class).t0();
    }

    public String s0() {
        AviraFeatureLimitResult aviraFeatureLimitResult = this.f75482q;
        if (aviraFeatureLimitResult != null) {
            return aviraFeatureLimitResult.getProvider();
        }
        return null;
    }

    public void s1(String str) {
        n nVar = this.f75475j.get(str);
        if (nVar != null && Boolean.TRUE.equals(nVar.f9453b)) {
            this.f75475j.put(str, n.a((List) nVar.f9452a, Boolean.FALSE));
            this.f75471f.n(this.f75466a);
        }
    }

    public z<Long> t0(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        return aVar.g(((c) this.networkContext).x() + str);
    }

    public String u0(String str) {
        if (str == null || this.f75466a.isEmpty()) {
            return "";
        }
        for (OwnerBean ownerBean : new ArrayList(this.f75466a)) {
            if (str.equals(ownerBean.getOwnerId())) {
                return ownerBean.getName();
            }
        }
        return "";
    }

    public int v0() {
        if (e0()) {
            return this.f75482q.getFamilyCare().getBedtimeFeatureFlag();
        }
        return 7;
    }

    public int w0() {
        return this.f75479n;
    }

    public z<Integer> w2() {
        return this.mNetworkDataStoreDAO.V();
    }

    public int x0() {
        return this.f75477l;
    }

    public a x2(String str, DpiAppLimitBean dpiAppLimitBean) {
        OwnerBean ownerBean = new OwnerBean();
        ownerBean.setOwnerId(str);
        ownerBean.setDpiAppLimit(dpiAppLimitBean);
        return postRequestForSet(r.F7, ownerBean, Boolean.class).Q(new r(this, str, dpiAppLimitBean)).t0();
    }

    public String y0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75487v.get(str);
        return profileBasicInfoBean == null ? "" : profileBasicInfoBean.getCustomPath();
    }

    public boolean y1() {
        return this.f75481p;
    }

    public a y2(OwnerBean ownerBean) {
        return postRequestForSet(r.f56471w3, ownerBean, Boolean.class).t0().R(new g0(this, ownerBean)).M(new i0(this, ownerBean)).O(new j0(this, c3(ownerBean, false)));
    }

    public LiveData<k<AppBlockResult>> z0() {
        return this.f75473h;
    }

    public z<Boolean> z1(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        return aVar.s(((c) this.networkContext).x() + str);
    }

    public a z2(OwnerBean ownerBean) {
        return y2(ownerBean).M(new t(this));
    }
}
