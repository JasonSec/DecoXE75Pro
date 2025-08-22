package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.cloud.repository.f;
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
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppBlockBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppLimitBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareAppLimitItemBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareBedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOffTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareTimeLimitsBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareAppBlockParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareAppLimitRemoveParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareHistoryParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareIgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareInsightHistoryRemoveParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareInsightLocalDataParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareOwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareOwnerRemoveParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareWhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareAppBlockResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareAppLimitAddResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareInsightHistoryResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareInsightLocalDataResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerAddResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.w;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kk.a;

public class n0 extends d {

    /* renamed from: r  reason: collision with root package name */
    private static final String f75594r = "HomeCareParentControlModel";

    /* renamed from: s  reason: collision with root package name */
    private static final String f75595s = "defaultDpiAppBlock";

    /* renamed from: t  reason: collision with root package name */
    private static final String f75596t = "homecareOwnerList";

    /* renamed from: u  reason: collision with root package name */
    private static final String f75597u = "homecareOwnerInfo";

    /* renamed from: v  reason: collision with root package name */
    private static final List<Integer> f75598v;

    /* renamed from: w  reason: collision with root package name */
    private static final int f75599w = 1;

    /* renamed from: a  reason: collision with root package name */
    private final List<HomeCareOwnerBean> f75600a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<HomeCareAppBlockBean> f75601b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final HomeCareAppBlockResult f75602c = new HomeCareAppBlockResult();

    /* renamed from: d  reason: collision with root package name */
    private final f0<List<HomeCareOwnerBean>> f75603d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<HomeCareAppBlockResult>> f75604e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<HomeCareInsightHistoryResult> f75605f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, n<List<String>, Boolean>> f75606g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private int f75607h = 16;

    /* renamed from: i  reason: collision with root package name */
    private int f75608i = 16;

    /* renamed from: j  reason: collision with root package name */
    private int f75609j = 32;

    /* renamed from: k  reason: collision with root package name */
    private int f75610k = 32;

    /* renamed from: l  reason: collision with root package name */
    private int f75611l = 16;

    /* renamed from: m  reason: collision with root package name */
    private int f75612m;

    /* renamed from: n  reason: collision with root package name */
    private final List<HomeCareAppBlockBean> f75613n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    private final Map<Integer, String> f75614o = new HashMap();

    /* renamed from: p  reason: collision with root package name */
    private final Map<Integer, Map<String, String>> f75615p = new HashMap();

    /* renamed from: q  reason: collision with root package name */
    private final Map<String, ProfileBasicInfoBean> f75616q = new HashMap();

    static {
        ArrayList arrayList = new ArrayList();
        f75598v = arrayList;
        arrayList.add(0);
        arrayList.add(1);
    }

    protected n0(c cVar) {
        super(cVar);
        loadFromDatabase(f75597u, HomeCareOwnerListResult.class).p1(new e(this));
        loadListFromDatabase(f75596t, HomeCareOwnerBean.class).e0(new f(this)).J0();
    }

    private z<ProfileBasicInfoBean> A0(String str) {
        return B0(str).flatMap(new l(this, str)).doOnNext(new w(this, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(HomeCareOwnerListResult homeCareOwnerListResult) throws Exception {
        if (homeCareOwnerListResult != null) {
            this.f75607h = homeCareOwnerListResult.getOwnerMaxCount();
            this.f75608i = homeCareOwnerListResult.getClientOwnerMaxCount();
            this.f75609j = homeCareOwnerListResult.getWhiteListMaxCount();
            this.f75610k = homeCareOwnerListResult.getBlackListMaxCount();
            this.f75611l = homeCareOwnerListResult.getDpiAppLimitListMaxCount();
            this.f75612m = homeCareOwnerListResult.getTimezone();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(List list) throws Exception {
        if (!list.isEmpty()) {
            Q(list);
            this.f75603d.n(this.f75600a);
            return;
        }
        this.f75603d.n(new ArrayList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g C1(List list) throws Exception {
        return y0(list).M(new a(this, list));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(String str, List list) throws Exception {
        for (HomeCareOwnerBean next : this.f75600a) {
            if (str.equals(next.getOwnerId())) {
                T0(next.getDpiAppLimit().getLimitList(), list);
            }
        }
        this.f75603d.n(this.f75600a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(HomeCareOwnerBean homeCareOwnerBean, b bVar) throws Exception {
        U1(homeCareOwnerBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(HomeCareOwnerBean homeCareOwnerBean, Boolean bool) throws Exception {
        d2(homeCareOwnerBean.getOwnerId(), "");
        a2(homeCareOwnerBean.getOwnerId(), "");
        f2(homeCareOwnerBean.getOwnerId(), -1);
        k2(homeCareOwnerBean.getOwnerId(), "");
        saveToDatabase(f75596t, this.f75600a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(HomeCareOwnerBean homeCareOwnerBean, Throwable th2) throws Exception {
        Y1(homeCareOwnerBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(HomeCareWhiteListParams homeCareWhiteListParams) throws Exception {
        v2(homeCareWhiteListParams, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(HomeCareOwnerBonusParams homeCareOwnerBonusParams) throws Exception {
        t2(homeCareOwnerBonusParams.getOwnerId(), homeCareOwnerBonusParams.getTime());
    }

    private int J0(Integer num, int i10) {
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
    public /* synthetic */ void J1(HomeCareAppBlockResult homeCareAppBlockResult) throws Exception {
        saveToDatabase(f75595s, homeCareAppBlockResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ w K1(Context context, boolean z10, HomeCareAppBlockResult homeCareAppBlockResult) throws Exception {
        if (!homeCareAppBlockResult.getAppBlockList().isEmpty() && this.f75602c.getAppBlockList().isEmpty()) {
            this.f75602c.merge(homeCareAppBlockResult);
        }
        if (this.f75602c.getAppBlockList().isEmpty()) {
            W0(context);
            deleteFromDatabase(f75595s);
        }
        this.f75613n.clear();
        this.f75613n.addAll(this.f75602c.getAppBlockList());
        if (!z10) {
            return q.v0(this.f75602c);
        }
        this.f75604e.n(k.m(this.f75602c));
        return d0(context, this.f75602c.getVersion()).n(q.v0(this.f75602c)).X0(this.f75602c).V(new m0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(HomeCareAppBlockResult homeCareAppBlockResult) throws Exception {
        this.f75613n.clear();
        this.f75613n.addAll(homeCareAppBlockResult.getAppBlockList());
        this.f75604e.n(k.m(homeCareAppBlockResult));
    }

    private void P0(String str) {
        C0(str).filterBlock(o0());
    }

    private void Q(List<HomeCareOwnerBean> list) {
        ArrayList arrayList = new ArrayList();
        for (HomeCareOwnerBean next : list) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        this.f75600a.clear();
        this.f75600a.addAll(arrayList);
    }

    private void Q0(String str, List<Integer> list, List<Integer> list2) {
        HomeCareOwnerBean C0 = C0(str);
        if (C0 != null && C0.getDpiAppLimit() != null && C0.getDpiAppLimit().getLimitList() != null) {
            C0.filterLimit(o0(), list, list2);
        }
    }

    private void R0(List<HomeCareAppLimitItemBean> list, HomeCareOwnerBean homeCareOwnerBean) {
        if (list != null && !list.isEmpty() && homeCareOwnerBean.getDpiAppLimit() != null && homeCareOwnerBean.getDpiAppLimit().getLimitList() != null) {
            for (HomeCareAppLimitItemBean next : list) {
                for (int i10 = 0; i10 < homeCareOwnerBean.getDpiAppLimit().getLimitList().size(); i10++) {
                    HomeCareAppLimitItemBean homeCareAppLimitItemBean = homeCareOwnerBean.getDpiAppLimit().getLimitList().get(i10);
                    if (next.getId() != null && next.getId().equals(homeCareOwnerBean.getDpiAppLimit().getLimitList().get(i10).getId())) {
                        homeCareAppLimitItemBean.merge(next);
                        homeCareOwnerBean.getDpiAppLimit().getLimitList().set(i10, homeCareAppLimitItemBean);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void S0(HomeCareOwnerListResult homeCareOwnerListResult) {
        this.f75607h = homeCareOwnerListResult.getOwnerMaxCount();
        this.f75608i = homeCareOwnerListResult.getClientOwnerMaxCount();
        this.f75609j = homeCareOwnerListResult.getWhiteListMaxCount();
        this.f75610k = homeCareOwnerListResult.getBlackListMaxCount();
        this.f75611l = homeCareOwnerListResult.getDpiAppLimitListMaxCount();
        this.f75612m = homeCareOwnerListResult.getTimezone();
        Q(homeCareOwnerListResult.getOwnerList());
        x2(homeCareOwnerListResult.getOwnerList());
        Collections.sort(this.f75600a);
        this.f75603d.n(this.f75600a);
        saveToDatabase(f75596t, this.f75600a);
        saveToDatabase(f75597u, homeCareOwnerListResult);
    }

    /* access modifiers changed from: private */
    /* renamed from: T */
    public void c1(HomeCareOwnerAddResult homeCareOwnerAddResult, HomeCareOwnerBean homeCareOwnerBean) {
        if (homeCareOwnerAddResult != null) {
            homeCareOwnerBean.setOwnerId(homeCareOwnerAddResult.getOwnerId());
            homeCareOwnerBean.setInternetBlocked(Boolean.FALSE);
            homeCareOwnerBean.setTodayOnlineTime(0);
            this.f75600a.add(homeCareOwnerBean);
            Collections.sort(this.f75600a);
            this.f75603d.n(this.f75600a);
            saveToDatabase(f75596t, new ArrayList(this.f75600a));
        }
    }

    private void T0(List<HomeCareAppLimitItemBean> list, List<Integer> list2) {
        if (list != null && list2 != null) {
            for (Integer next : list2) {
                Iterator<HomeCareAppLimitItemBean> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    HomeCareAppLimitItemBean next2 = it2.next();
                    if (next != null && next2.getId() != null && next.equals(next2.getId())) {
                        list.remove(next2);
                        break;
                    }
                }
            }
        }
    }

    private void U1(HomeCareOwnerBean homeCareOwnerBean) {
        Iterator<HomeCareOwnerBean> it2 = this.f75600a.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().getOwnerId().equals(homeCareOwnerBean.getOwnerId())) {
                    it2.remove();
                    break;
                }
            } else {
                break;
            }
        }
        this.f75603d.n(this.f75600a);
    }

    private HomeCareOwnerRemoveParams V(String str) {
        return new HomeCareOwnerRemoveParams(Collections.singletonList(str));
    }

    private void V1(HomeCareOwnerBean homeCareOwnerBean) {
        if (homeCareOwnerBean.getClientList() != null) {
            for (int size = homeCareOwnerBean.getClientList().size() - 1; size >= 0; size--) {
                String str = homeCareOwnerBean.getClientList().get(size);
                for (HomeCareOwnerBean next : this.f75600a) {
                    if (!Objects.equals(next.getOwnerId(), homeCareOwnerBean.getOwnerId())) {
                        next.getClientList().remove(str);
                    }
                }
            }
        }
    }

    private void W0(Context context) {
        this.f75602c.getAppBlockList().clear();
        X0(context);
        this.f75602c.setVersion(1);
    }

    private void X0(Context context) {
        HomeCareAppBlockResult homeCareAppBlockResult = (HomeCareAppBlockResult) a.a(context, "mesh/parentalcontrol/dpi_app_block_list.json", HomeCareAppBlockResult.class);
        if (homeCareAppBlockResult != null && homeCareAppBlockResult.getAppBlockList() != null) {
            this.f75602c.getAppBlockList().addAll(homeCareAppBlockResult.getAppBlockList());
        }
    }

    private void Y0(Context context) {
        if (this.f75614o.isEmpty()) {
            ((NbuHomeCareCloudRepository) f.a(((c) this.networkContext).g(), NbuHomeCareCloudRepository.class)).I1(context).subscribe(new h(this));
        }
    }

    private void Y1(HomeCareOwnerBean homeCareOwnerBean) {
        this.f75600a.add(homeCareOwnerBean);
        Collections.sort(this.f75600a);
        this.f75603d.n(this.f75600a);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b1(String str, HomeCareAppLimitAddResult homeCareAppLimitAddResult) throws Exception {
        HomeCareOwnerBean C0 = C0(str);
        if (C0 != null) {
            if (C0.getDpiAppLimit() == null) {
                C0.setDpiAppLimit(new HomeCareAppLimitBean());
            }
            C0.getDpiAppLimit().setEnable(true);
            if (C0.getDpiAppLimit().getLimitList() == null) {
                C0.getDpiAppLimit().setLimitList(new ArrayList());
            }
            C0.getDpiAppLimit().getLimitList().addAll(homeCareAppLimitAddResult.getDpiAppLimitBean().getLimitList());
        }
        P0(str);
        this.f75603d.n(this.f75600a);
    }

    private io.reactivex.a d0(Context context, int i10) {
        return e0(context, new HomeCareAppBlockParams(i10, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d1(HomeCareWhiteListParams homeCareWhiteListParams) throws Exception {
        v2(homeCareWhiteListParams, true);
    }

    private io.reactivex.a e0(Context context, HomeCareAppBlockParams homeCareAppBlockParams) {
        return postRequestForGet((short) r.J9, homeCareAppBlockParams, HomeCareAppBlockResult.class, 30).V(new x(this, context, homeCareAppBlockParams)).S(new y(this, context, homeCareAppBlockParams)).c1(new z(homeCareAppBlockParams)).n3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f1(Context context, HomeCareAppBlockParams homeCareAppBlockParams, Throwable th2) throws Exception {
        this.f75601b.clear();
        W0(context);
        homeCareAppBlockParams.setStartIndex(-1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean g1(HomeCareAppBlockParams homeCareAppBlockParams) throws Exception {
        return homeCareAppBlockParams.getStartIndex() == -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 h1(Long l10) throws Exception {
        return l10.longValue() == 0 ? this.mNetworkDataStoreDAO.T() : z.just(l10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i1(boolean z10, HomeCareInsightLocalDataParams homeCareInsightLocalDataParams, HomeCareInsightLocalDataResult homeCareInsightLocalDataResult) throws Exception {
        if (homeCareInsightLocalDataResult != null && z10) {
            for (HomeCareOwnerBean next : this.f75600a) {
                if (homeCareInsightLocalDataParams.getOwnerId().equals(next.getOwnerId())) {
                    next.setTodayOnlineTime(Integer.valueOf(homeCareInsightLocalDataResult.getOnlineTime()));
                    this.f75603d.n(this.f75600a);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j1(String str, String str2, String str3) throws Exception {
        if (!TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str2;
        }
        a2(str, str3);
        return str3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer k1(String str, Integer num, Integer num2) throws Exception {
        if (num.intValue() != -1 || num2.intValue() == -1) {
            return num;
        }
        f2(str, num.intValue());
        return num2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean l1(HomeCareOwnerBean homeCareOwnerBean) throws Exception {
        return (homeCareOwnerBean == null || homeCareOwnerBean.getOwnerId() == null) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 m1(HomeCareOwnerBean homeCareOwnerBean) throws Exception {
        return A0(homeCareOwnerBean.getOwnerId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String n1(String str, String str2, String str3) throws Exception {
        if (!TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str2;
        }
        d2(str, str3);
        return str3;
    }

    /* access modifiers changed from: private */
    /* renamed from: n2 */
    public void e1(Context context, HomeCareAppBlockParams homeCareAppBlockParams, HomeCareAppBlockResult homeCareAppBlockResult) {
        int version = homeCareAppBlockResult.getVersion();
        if (!homeCareAppBlockResult.isNeedToUpdate()) {
            if (this.f75602c.getVersion() != version && 1 == version) {
                W0(context);
            }
            o2(this.f75602c.getVersion(), (List<HomeCareAppBlockBean>) null);
        } else if (homeCareAppBlockResult.getAllReturn() == null) {
            o2(version, homeCareAppBlockResult.getAppBlockList());
        } else if (homeCareAppBlockResult.getAllReturn().booleanValue()) {
            this.f75601b.addAll(homeCareAppBlockResult.getAppBlockList());
            o2(version, this.f75601b);
            homeCareAppBlockParams.setStartIndex(-1);
            this.f75601b.clear();
            return;
        } else {
            this.f75601b.addAll(homeCareAppBlockResult.getAppBlockList());
            homeCareAppBlockParams.setStartIndex(homeCareAppBlockParams.getStartIndex() + homeCareAppBlockResult.getAmount());
            return;
        }
        homeCareAppBlockParams.setStartIndex(-1);
    }

    private Map<Integer, List<Integer>> o0() {
        HomeCareAppBlockResult homeCareAppBlockResult;
        HashMap hashMap = new HashMap();
        if (!(this.f75604e.f() == null || (homeCareAppBlockResult = (HomeCareAppBlockResult) this.f75604e.f().c()) == null || homeCareAppBlockResult.getAppBlockList() == null || homeCareAppBlockResult.getAppBlockList().isEmpty())) {
            for (HomeCareAppBlockBean homeCareAppBlockBean : new ArrayList(homeCareAppBlockResult.getAppBlockList())) {
                if (!f75598v.contains(Integer.valueOf(homeCareAppBlockBean.getCategoryId()))) {
                    List list = (List) hashMap.get(Integer.valueOf(homeCareAppBlockBean.getCategoryId()));
                    if (list == null) {
                        list = new ArrayList();
                    }
                    list.add(Integer.valueOf(homeCareAppBlockBean.getAppId()));
                    hashMap.put(Integer.valueOf(homeCareAppBlockBean.getCategoryId()), list);
                }
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ProfileBasicInfoBean o1(String str, String str2, Integer num, String str3) throws Exception {
        ProfileBasicInfoBean profileBasicInfoBean = new ProfileBasicInfoBean(str2, Integer.valueOf(num.intValue() == 3 ? 17 : -1));
        if (!TextUtils.isEmpty(str3)) {
            profileBasicInfoBean.setCustomPath(str3);
        }
        k2(str, rd.b.a().z(profileBasicInfoBean));
        return profileBasicInfoBean;
    }

    private void o2(int i10, List<HomeCareAppBlockBean> list) {
        if (list != null) {
            this.f75602c.setVersion(i10);
            this.f75602c.getAppBlockList().clear();
            this.f75602c.getAppBlockList().addAll(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 p1(String str, String str2) throws Exception {
        return !TextUtils.isEmpty(str2) ? z.just((ProfileBasicInfoBean) rd.b.a().n(str2, ProfileBasicInfoBean.class)) : z.zip(w0(str), x0(str), z0(str), new a0(this, str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q1(String str, ProfileBasicInfoBean profileBasicInfoBean) throws Exception {
        this.f75616q.put(str, profileBasicInfoBean);
    }

    private HomeCareOwnerBean q2(HomeCareOwnerBean homeCareOwnerBean, boolean z10) {
        HomeCareOwnerBean homeCareOwnerBean2 = new HomeCareOwnerBean(homeCareOwnerBean.getOwnerId());
        Iterator<HomeCareOwnerBean> it2 = this.f75600a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            HomeCareOwnerBean next = it2.next();
            if (next.getOwnerId().equals(homeCareOwnerBean.getOwnerId())) {
                if (homeCareOwnerBean.getName() != null) {
                    homeCareOwnerBean2.setName(next.getName());
                    next.setName(homeCareOwnerBean.getName());
                    Collections.sort(this.f75600a);
                }
                if (homeCareOwnerBean.getTodayOnlineTime() != null) {
                    homeCareOwnerBean2.setTodayOnlineTime(next.getTodayOnlineTime());
                    next.setTodayOnlineTime(homeCareOwnerBean.getTodayOnlineTime());
                }
                if (homeCareOwnerBean.getTodayAllowMaxTime() != null) {
                    homeCareOwnerBean2.setTodayAllowMaxTime(next.getTodayAllowMaxTime());
                    next.setTodayAllowMaxTime(homeCareOwnerBean.getTodayAllowMaxTime());
                }
                if (homeCareOwnerBean.getInternetBlocked() != null) {
                    homeCareOwnerBean2.setInternetBlocked(next.getInternetBlocked());
                    next.setInternetBlocked(homeCareOwnerBean.getInternetBlocked());
                }
                if (homeCareOwnerBean.getWorkday() != null) {
                    homeCareOwnerBean2.setWorkday(next.getWorkday());
                    next.setWorkday(homeCareOwnerBean.getWorkday());
                }
                if (homeCareOwnerBean.getWeekend() != null) {
                    homeCareOwnerBean2.setWeekend(next.getWeekend());
                    next.setWeekend(homeCareOwnerBean.getWeekend());
                }
                if (homeCareOwnerBean.getTimeLimitsBean() != null) {
                    homeCareOwnerBean2.setTimeLimitsBean(new HomeCareTimeLimitsBean());
                    u2(homeCareOwnerBean2, next.getTimeLimitsBean());
                    u2(next, homeCareOwnerBean.getTimeLimitsBean());
                }
                if (homeCareOwnerBean.getBedTimeBean() != null) {
                    homeCareOwnerBean2.setBedTimeBean(new HomeCareBedTimeBean());
                    r2(homeCareOwnerBean2, next.getBedTimeBean());
                    r2(next, homeCareOwnerBean.getBedTimeBean());
                }
                if (homeCareOwnerBean.getOffTimeBean() != null) {
                    homeCareOwnerBean2.setOffTimeBean(new HomeCareOffTimeBean());
                    s2(homeCareOwnerBean2, next.getOffTimeBean());
                    s2(next, homeCareOwnerBean.getOffTimeBean());
                }
                if (homeCareOwnerBean.getCategoriesList() != null) {
                    homeCareOwnerBean2.setCategoriesList(next.getCategoriesList());
                    next.setCategoriesList(homeCareOwnerBean.getCategoriesList());
                }
                if (homeCareOwnerBean.getWebsiteList() != null) {
                    homeCareOwnerBean2.setWebsiteList(next.getWebsiteList());
                    next.setWebsiteList(homeCareOwnerBean.getWebsiteList());
                }
                if (homeCareOwnerBean.getWhiteList() != null) {
                    homeCareOwnerBean2.setWhiteList(next.getWhiteList());
                    next.setWhiteList(homeCareOwnerBean.getWhiteList());
                }
                if (homeCareOwnerBean.getClientList() != null) {
                    homeCareOwnerBean2.setClientList(next.getClientList());
                    next.setClientList(homeCareOwnerBean.getClientList());
                }
                if (homeCareOwnerBean.getSafeSearchBean() != null) {
                    homeCareOwnerBean2.setSafeSearchBean(next.getSafeSearchBean());
                    next.setSafeSearchBean(homeCareOwnerBean.getSafeSearchBean());
                }
                if (homeCareOwnerBean.getYoutubeRestrictedBean() != null) {
                    homeCareOwnerBean2.setYoutubeRestrictedBean(next.getYoutubeRestrictedBean());
                    next.setYoutubeRestrictedBean(homeCareOwnerBean.getYoutubeRestrictedBean());
                }
                if (homeCareOwnerBean.getDpiFilterCategory() != null) {
                    homeCareOwnerBean2.setDpiFilterCategory(next.getDpiFilterCategory());
                    next.setDpiFilterCategory(homeCareOwnerBean.getDpiFilterCategory());
                }
                if (homeCareOwnerBean.getDpiAppAllow() != null) {
                    homeCareOwnerBean2.setDpiAppAllow(next.getDpiAppAllow());
                    next.setDpiAppAllow(homeCareOwnerBean.getDpiAppAllow());
                }
                if (homeCareOwnerBean.getDpiAppLimit() != null) {
                    homeCareOwnerBean2.setDpiAppLimit(next.getDpiAppLimit());
                    next.setDpiAppLimit(homeCareOwnerBean.getDpiAppLimit());
                }
                if (z10) {
                    this.f75603d.n(this.f75600a);
                }
            }
        }
        return homeCareOwnerBean2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r1(String str, String str2) throws Exception {
        return TextUtils.isEmpty(str2) ? this.mNetworkDataStoreDAO.S(str) : z.just(str2);
    }

    private void r2(HomeCareOwnerBean homeCareOwnerBean, HomeCareBedTimeBean homeCareBedTimeBean) {
        if (homeCareBedTimeBean.getEnable() != null) {
            homeCareOwnerBean.getBedTimeBean().setEnable(homeCareBedTimeBean.getEnable());
        }
        if (homeCareBedTimeBean.getMode() != null) {
            homeCareOwnerBean.getBedTimeBean().setMode(homeCareBedTimeBean.getMode());
        }
        if (homeCareBedTimeBean.getDailyBedTime() != null) {
            homeCareOwnerBean.getBedTimeBean().setDailyBedTime(homeCareBedTimeBean.getDailyBedTime());
        }
        if (homeCareBedTimeBean.getWorkdayBedTime() != null) {
            homeCareOwnerBean.getBedTimeBean().setWorkdayBedTime(homeCareBedTimeBean.getWorkdayBedTime());
        }
        if (homeCareBedTimeBean.getWeekendBedTime() != null) {
            homeCareOwnerBean.getBedTimeBean().setWeekendBedTime(homeCareBedTimeBean.getWeekendBedTime());
        }
        if (homeCareBedTimeBean.getCustomBedTime() != null) {
            homeCareOwnerBean.getBedTimeBean().setCustomBedTime(homeCareBedTimeBean.getCustomBedTime());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(Throwable th2) throws Exception {
        this.f75603d.n(this.f75600a);
    }

    private void s2(HomeCareOwnerBean homeCareOwnerBean, HomeCareOffTimeBean homeCareOffTimeBean) {
        if (homeCareOffTimeBean.getEnable() != null) {
            homeCareOwnerBean.getOffTimeBean().setEnable(homeCareOffTimeBean.getEnable());
        }
        if (homeCareOffTimeBean.getMode() != null) {
            homeCareOwnerBean.getOffTimeBean().setMode(homeCareOffTimeBean.getMode());
        }
        if (homeCareOffTimeBean.getDailyOffTime() != null) {
            homeCareOwnerBean.getOffTimeBean().setDailyOffTime(homeCareOffTimeBean.getDailyOffTime());
        }
        if (homeCareOffTimeBean.getEnableWorkday() != null) {
            homeCareOwnerBean.getOffTimeBean().setEnableWorkday(homeCareOffTimeBean.getEnableWorkday());
        }
        if (homeCareOffTimeBean.getWorkdayOffTime() != null) {
            homeCareOwnerBean.getOffTimeBean().setWorkdayOffTime(homeCareOffTimeBean.getWorkdayOffTime());
        }
        if (homeCareOffTimeBean.getEnableWeekend() != null) {
            homeCareOwnerBean.getOffTimeBean().setEnableWeekend(homeCareOffTimeBean.getEnableWeekend());
        }
        if (homeCareOffTimeBean.getWeekendOffTime() != null) {
            homeCareOwnerBean.getOffTimeBean().setWeekendOffTime(homeCareOffTimeBean.getWeekendOffTime());
        }
        if (homeCareOffTimeBean.getEnableCustomDay() != null) {
            homeCareOwnerBean.getOffTimeBean().setEnableCustomDay(homeCareOffTimeBean.getEnableCustomDay());
        }
        if (homeCareOffTimeBean.getCustomOffTime() != null) {
            homeCareOwnerBean.getOffTimeBean().setCustomOffTime(homeCareOffTimeBean.getCustomOffTime());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(HomeCareOwnerBean homeCareOwnerBean) throws Exception {
        q2(homeCareOwnerBean, true);
    }

    private void t2(String str, int i10) {
        if (str != null) {
            for (HomeCareOwnerBean next : this.f75600a) {
                if (next.getOwnerId().equals(str)) {
                    next.setTodayAllowMaxTime(Integer.valueOf(J0(next.getTodayAllowMaxTime(), i10)));
                    this.f75603d.n(this.f75600a);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(Map map) throws Exception {
        for (AppInfoBean appInfoBean : map.values()) {
            this.f75614o.put(Integer.valueOf(appInfoBean.getAppId()), appInfoBean.getAppIconUrl());
            if (appInfoBean.getLocalAppNames() != null) {
                HashMap hashMap = new HashMap();
                for (AppNameBean next : appInfoBean.getLocalAppNames()) {
                    hashMap.put(next.getLocale(), next.getLocalAppName());
                }
                this.f75615p.put(Integer.valueOf(appInfoBean.getAppId()), hashMap);
            }
        }
    }

    private void u2(HomeCareOwnerBean homeCareOwnerBean, HomeCareTimeLimitsBean homeCareTimeLimitsBean) {
        if (homeCareTimeLimitsBean.getEnable() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setEnable(homeCareTimeLimitsBean.getEnable());
        }
        if (homeCareTimeLimitsBean.getMode() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setMode(homeCareTimeLimitsBean.getMode());
        }
        if (homeCareTimeLimitsBean.getDailyTime() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setDailyTime(homeCareTimeLimitsBean.getDailyTime());
        }
        if (homeCareTimeLimitsBean.getWorkdayTimeLimit() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setWorkdayTimeLimit(homeCareTimeLimitsBean.getWorkdayTimeLimit());
        }
        if (homeCareTimeLimitsBean.getWorkdayTime() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setWorkdayTime(homeCareTimeLimitsBean.getWorkdayTime());
        }
        if (homeCareTimeLimitsBean.getWeekendTimeLimit() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setWeekendTimeLimit(homeCareTimeLimitsBean.getWeekendTimeLimit());
        }
        if (homeCareTimeLimitsBean.getWeekendTime() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setWeekendTime(homeCareTimeLimitsBean.getWeekendTime());
        }
        if (homeCareTimeLimitsBean.getEnableCustomDay() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setEnableCustomDay(homeCareTimeLimitsBean.getEnableCustomDay());
        }
        if (homeCareTimeLimitsBean.getCustomTime() != null) {
            homeCareOwnerBean.getTimeLimitsBean().setCustomTime(homeCareTimeLimitsBean.getCustomTime());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(String str, HomeCareAppLimitBean homeCareAppLimitBean) throws Exception {
        for (HomeCareOwnerBean next : this.f75600a) {
            if (str.equals(next.getOwnerId())) {
                if (homeCareAppLimitBean.getLimitList() != null) {
                    R0(homeCareAppLimitBean.getLimitList(), next);
                }
                next.getDpiAppLimit().setEnable(homeCareAppLimitBean.getEnable().booleanValue());
            }
        }
        P0(str);
        this.f75603d.n(this.f75600a);
    }

    private void v2(HomeCareWhiteListParams homeCareWhiteListParams, boolean z10) {
        for (HomeCareOwnerBean next : this.f75600a) {
            if (next.getOwnerId().equals(homeCareWhiteListParams.getOwnerId())) {
                for (String next2 : homeCareWhiteListParams.getWebsites()) {
                    List<String> whiteList = next.getWhiteList();
                    if (z10) {
                        whiteList.add(next2);
                    } else {
                        whiteList.remove(next2);
                    }
                }
                this.f75603d.n(this.f75600a);
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(HomeCareOwnerBean homeCareOwnerBean, b bVar) throws Exception {
        if (homeCareOwnerBean.getInternetBlocked() == null) {
            this.f75603d.n(this.f75600a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(HomeCareOwnerBean homeCareOwnerBean) throws Exception {
        if (homeCareOwnerBean.getInternetBlocked() != null) {
            this.f75603d.n(this.f75600a);
        }
        if (homeCareOwnerBean.getDpiFilterCategory() != null) {
            Q0(homeCareOwnerBean.getOwnerId(), homeCareOwnerBean.getDpiFilterCategory().getCategoryList(), homeCareOwnerBean.getDpiFilterCategory().getAppList());
        }
        V1(homeCareOwnerBean);
    }

    private void x2(List<HomeCareOwnerBean> list) {
        List<ClientBean> d02 = ((k0) t.a((c) this.networkContext, k0.class)).d0();
        for (HomeCareOwnerBean next : list) {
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
                n nVar = this.f75606g.get(next.getOwnerId());
                if (nVar == null) {
                    this.f75606g.put(next.getOwnerId(), n.a(arrayList3, Boolean.TRUE));
                } else {
                    this.f75606g.put(next.getOwnerId(), n.a(arrayList3, (Boolean) nVar.f9453b));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(HomeCareOwnerBean homeCareOwnerBean, Throwable th2) throws Exception {
        q2(homeCareOwnerBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(HomeCareOwnerBean homeCareOwnerBean) throws Exception {
        K0(homeCareOwnerBean.getOwnerId()).subscribe();
    }

    public z<String> B0(String str) {
        return this.mAccountDataStoreDAO.p(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), str).flatMap(new k0(this, str));
    }

    public HomeCareOwnerBean C0(String str) {
        for (HomeCareOwnerBean next : this.f75600a) {
            if (next.getOwnerId().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public z<String> D0(int i10) {
        return this.mNetworkDataStoreDAO.U(i10);
    }

    public List<HomeCareOwnerBean> E0() {
        return this.f75600a;
    }

    public LiveData<List<HomeCareOwnerBean>> F0() {
        return this.f75603d;
    }

    public z<HomeCareOwnerListResult> G0() {
        return postRequestForGet(r.B9, null, HomeCareOwnerListResult.class).S(new e0(this)).V(new f0(this)).N1();
    }

    public Map<String, String> H0() {
        HashMap hashMap = new HashMap();
        for (HomeCareOwnerBean next : this.f75600a) {
            hashMap.put(next.getOwnerId(), next.getName());
        }
        return hashMap;
    }

    public int I0() {
        return this.f75607h;
    }

    public z<HomeCareOwnerBean> K0(String str) {
        return postRequestForGet(r.F9, new HomeCareHistoryParams(str), HomeCareOwnerBean.class).V(new b(this)).N1();
    }

    public String L0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        if (profileBasicInfoBean == null) {
            return null;
        }
        return rd.b.a().z(profileBasicInfoBean);
    }

    public List<String> M0(String str) {
        n nVar = this.f75606g.get(str);
        return nVar == null ? Collections.emptyList() : (List) nVar.f9452a;
    }

    public z<Integer> M1() {
        return this.mNetworkDataStoreDAO.V();
    }

    public List<String> N0() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f75606g.entrySet()) {
            n nVar = (n) next.getValue();
            F f10 = nVar.f9452a;
            if (f10 != null && !((List) f10).isEmpty() && Boolean.TRUE.equals(nVar.f9453b)) {
                arrayList.add((String) next.getKey());
            }
        }
        return arrayList;
    }

    public io.reactivex.a N1(String str, HomeCareAppLimitBean homeCareAppLimitBean) {
        HomeCareOwnerBean homeCareOwnerBean = new HomeCareOwnerBean();
        homeCareOwnerBean.setOwnerId(str);
        homeCareOwnerBean.setDpiAppLimit(homeCareAppLimitBean);
        return postRequestForSet(r.L9, homeCareOwnerBean, Boolean.class).Q(new g(this, str, homeCareAppLimitBean)).t0();
    }

    public int O0() {
        return this.f75609j;
    }

    public io.reactivex.a O1(HomeCareOwnerBean homeCareOwnerBean) {
        return postRequestForSet(r.E9, homeCareOwnerBean, Boolean.class).t0().R(new i(this, homeCareOwnerBean)).M(new j(this, homeCareOwnerBean)).O(new k(this, q2(homeCareOwnerBean, false)));
    }

    public io.reactivex.a P1(HomeCareOwnerBean homeCareOwnerBean) {
        return O1(homeCareOwnerBean).M(new d(this, homeCareOwnerBean));
    }

    public io.reactivex.a Q1(String str, String str2, boolean z10) {
        HomeCareOwnerBean C0 = C0(str);
        List websiteList = C0 != null ? C0.getWebsiteList() : null;
        if (websiteList == null) {
            websiteList = new ArrayList();
        }
        if (z10) {
            websiteList.add(str2);
        } else {
            websiteList.remove(str2);
        }
        HomeCareOwnerBean homeCareOwnerBean = new HomeCareOwnerBean(str);
        homeCareOwnerBean.setWebsiteList(websiteList);
        return O1(homeCareOwnerBean);
    }

    public io.reactivex.a R(String str, HomeCareAppLimitBean homeCareAppLimitBean) {
        HomeCareOwnerBean homeCareOwnerBean = new HomeCareOwnerBean();
        homeCareOwnerBean.setOwnerId(str);
        homeCareOwnerBean.setDpiAppLimit(homeCareAppLimitBean);
        return postRequestForSet(r.K9, homeCareOwnerBean, HomeCareAppLimitAddResult.class).V(new l0(this, str)).t0();
    }

    public void R1() {
        this.f75603d.n(this.f75600a);
    }

    public z<HomeCareOwnerAddResult> S(HomeCareOwnerBean homeCareOwnerBean) {
        return postRequestForSet(r.C9, homeCareOwnerBean, HomeCareOwnerAddResult.class).V(new i0(this, homeCareOwnerBean)).N1();
    }

    public io.reactivex.a S1(String str) {
        return postRequestForSet(r.O9, new HomeCareInsightHistoryRemoveParams(Collections.singletonList(str)), Boolean.class).t0();
    }

    public io.reactivex.a T1(String str, List<Integer> list) {
        HomeCareAppLimitRemoveParams homeCareAppLimitRemoveParams = new HomeCareAppLimitRemoveParams();
        homeCareAppLimitRemoveParams.setOwnerId(str);
        homeCareAppLimitRemoveParams.setDpiAppLimitIdList(list);
        return postRequestForSet(r.M9, homeCareAppLimitRemoveParams, Boolean.class).Q(new b0(this, str, list)).t0();
    }

    public io.reactivex.a U(HomeCareWhiteListParams homeCareWhiteListParams) {
        return postRequestForSet(r.I9, homeCareWhiteListParams, Boolean.class).t0().M(new t(this, homeCareWhiteListParams));
    }

    public io.reactivex.a U0(HomeCareIgnoreRequestParams homeCareIgnoreRequestParams) {
        return postRequestForSet(r.Q9, homeCareIgnoreRequestParams, Boolean.class).t0();
    }

    public void V0(String str) {
        n nVar = this.f75606g.get(str);
        if (nVar != null && Boolean.TRUE.equals(nVar.f9453b)) {
            this.f75606g.put(str, n.a((List) nVar.f9452a, Boolean.FALSE));
            this.f75603d.n(this.f75600a);
        }
    }

    public z<Boolean> W() {
        return this.mAccountDataStoreDAO.k();
    }

    public io.reactivex.a W1(HomeCareOwnerBean homeCareOwnerBean) {
        return postRequestForSet(r.D9, V(homeCareOwnerBean.getOwnerId()), Boolean.class).U(new q(this, homeCareOwnerBean)).V(new r(this, homeCareOwnerBean)).S(new s(this, homeCareOwnerBean)).t0();
    }

    public z<Integer> X() {
        return this.mAppDataStoreDAO.z();
    }

    public io.reactivex.a X1(HomeCareWhiteListParams homeCareWhiteListParams) {
        return postRequestForSet(r.H9, homeCareWhiteListParams, Boolean.class).t0().M(new p(this, homeCareWhiteListParams));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r3 = r2.f75606g.get(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Y(java.lang.String r3) {
        /*
            r2 = this;
            java.util.List r0 = r2.M0(r3)
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            return r1
        L_0x000c:
            java.util.Map<java.lang.String, androidx.core.util.n<java.util.List<java.lang.String>, java.lang.Boolean>> r0 = r2.f75606g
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0.Y(java.lang.String):boolean");
    }

    public void Z(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (String next : M0(str)) {
            if (!str2.equalsIgnoreCase(next)) {
                arrayList.add(next);
            }
        }
        l2(str, arrayList);
    }

    public boolean Z0() {
        return this.mAppDataStoreDAO.h0();
    }

    public void Z1(int i10) {
        this.mNetworkDataStoreDAO.n1(i10);
    }

    public z<HomeCareInsightHistoryResult> a0(String str) {
        q<R> postRequestForGet = postRequestForGet(r.N9, new HomeCareHistoryParams(str), HomeCareInsightHistoryResult.class);
        f0<HomeCareInsightHistoryResult> f0Var = this.f75605f;
        Objects.requireNonNull(f0Var);
        return postRequestForGet.V(new d0(f0Var)).N1();
    }

    public z<Boolean> a1(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        return aVar.u(((c) this.networkContext).x() + str);
    }

    public void a2(String str, String str2) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.K0(((c) this.networkContext).x() + str, str2);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAvatarType(str2);
        this.f75616q.put(str, profileBasicInfoBean);
    }

    public String b0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        return profileBasicInfoBean == null ? "default" : profileBasicInfoBean.getAvatarType();
    }

    public void b2(long j10) {
        this.mAccountDataStoreDAO.R(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), j10);
    }

    public Map<String, Integer> c0() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f75616q.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) next.getKey()) && next.getValue() != null) {
                hashMap.put((String) next.getKey(), ((ProfileBasicInfoBean) next.getValue()).getAgeWheelPosition());
            }
        }
        return hashMap;
    }

    public void c2() {
        this.mAppDataStoreDAO.Q0();
    }

    public void d2(String str, String str2) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.V0(((c) this.networkContext).x() + str, str2);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setCustomPath(str2);
        this.f75616q.put(str, profileBasicInfoBean);
    }

    public void e2() {
        this.mAccountDataStoreDAO.I();
    }

    public z<Long> f0() {
        return this.mAccountDataStoreDAO.q(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x()).flatMap(new j0(this));
    }

    public void f2(String str, int i10) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.L0(((c) this.networkContext).x() + str, i10);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAgeWheelPosition(Integer.valueOf(i10));
        this.f75616q.put(str, profileBasicInfoBean);
    }

    public Map<String, String> g0() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f75616q.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) next.getKey()) && next.getValue() != null) {
                hashMap.put((String) next.getKey(), ((ProfileBasicInfoBean) next.getValue()).getAvatarType());
            }
        }
        return hashMap;
    }

    public void g2(int i10) {
        this.mAppDataStoreDAO.m1(i10);
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f75594r;
    }

    public int h0() {
        return this.f75610k;
    }

    public void h2(String str) {
        com.tplink.libtpnetwork.persistence.datastore.a aVar = this.mAccountDataStoreDAO;
        aVar.K(((c) this.networkContext).x() + str);
    }

    public int i0() {
        return this.f75608i;
    }

    public io.reactivex.a i2(HomeCareOwnerBonusParams homeCareOwnerBonusParams) {
        return postRequestForSet(r.P9, homeCareOwnerBonusParams, Boolean.class).t0().M(new c(this, homeCareOwnerBonusParams));
    }

    public String j0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        return profileBasicInfoBean == null ? "" : profileBasicInfoBean.getCustomPath();
    }

    public void j2(int i10, String str) {
        this.mNetworkDataStoreDAO.m1(i10, str);
    }

    public LiveData<k<HomeCareAppBlockResult>> k0() {
        return this.f75604e;
    }

    public void k2(String str, String str2) {
        this.mAccountDataStoreDAO.Q(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), str, str2);
        this.f75616q.put(str, (ProfileBasicInfoBean) rd.b.a().n(str2, ProfileBasicInfoBean.class));
    }

    public int l0() {
        return this.f75612m;
    }

    public void l2(String str, List<String> list) {
        n nVar = this.f75606g.get(str);
        if (nVar != null) {
            this.f75606g.put(str, n.a(list, (Boolean) nVar.f9453b));
        }
    }

    public Map<Integer, String> m0() {
        return this.f75614o;
    }

    public void m2(int i10, boolean z10) {
        this.mNetworkDataStoreDAO.X0(i10, Boolean.valueOf(z10));
    }

    public int n0() {
        return this.f75611l;
    }

    public Map<Integer, Map<String, String>> p0() {
        return this.f75615p;
    }

    public io.reactivex.a p2(Context context, boolean z10) {
        Y0(context);
        return loadFromDatabase(f75595s, HomeCareAppBlockResult.class).F(this.f75602c).b0(new u(this, context, z10)).V(new v(this)).t0().N0(io.reactivex.schedulers.b.d());
    }

    public int q0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        if (profileBasicInfoBean == null || profileBasicInfoBean.getAgeWheelPosition() == null) {
            return -1;
        }
        return profileBasicInfoBean.getAgeWheelPosition().intValue();
    }

    public String r0(String str) {
        if (str == null || this.f75600a.isEmpty()) {
            return "";
        }
        for (HomeCareOwnerBean homeCareOwnerBean : new ArrayList(this.f75600a)) {
            if (str.equals(homeCareOwnerBean.getOwnerId())) {
                return homeCareOwnerBean.getName();
            }
        }
        return "";
    }

    public LiveData<HomeCareInsightHistoryResult> s0() {
        return this.f75605f;
    }

    public z<Boolean> t0(int i10) {
        return this.mNetworkDataStoreDAO.F(i10);
    }

    public z<String> u0() {
        return this.mAppDataStoreDAO.G();
    }

    public z<HomeCareInsightLocalDataResult> v0(HomeCareInsightLocalDataParams homeCareInsightLocalDataParams, boolean z10) {
        return postRequestForGet(r.G9, homeCareInsightLocalDataParams, HomeCareInsightLocalDataResult.class).V(new c0(this, z10, homeCareInsightLocalDataParams)).N1();
    }

    public z<String> w0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<String> N = appDataStoreDAO.N(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(N, appDataStoreDAO2.N(((c) this.networkContext).z() + str), new h0(this, str));
    }

    public void w2(String str, String str2, String str3, String str4, long j10) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75616q.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAvatarType(str2);
        profileBasicInfoBean.setCustomPath(str4);
        profileBasicInfoBean.setCustomAvatarBase64(str3);
        profileBasicInfoBean.setAvatarTimestamp(j10);
        this.mAccountDataStoreDAO.Q(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x(), str, rd.b.a().z(profileBasicInfoBean));
        this.f75616q.put(str, profileBasicInfoBean);
    }

    public z<Integer> x0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<Integer> O = appDataStoreDAO.O(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(O, appDataStoreDAO2.O(((c) this.networkContext).z() + str), new g0(this, str));
    }

    public io.reactivex.a y0(List<HomeCareOwnerBean> list) {
        return z.fromIterable(list).filter(new m()).flatMap(new n(this)).ignoreElements();
    }

    public z<String> z0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<String> P = appDataStoreDAO.P(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(P, appDataStoreDAO2.P(((c) this.networkContext).z() + str), new o(this, str));
    }
}
