package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.ParentalControlEvent;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.DefaultFilterLevelBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.DefaultFilterLevelDetailBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.FilterLevelDetailBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerAddClientParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerAddNewParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerBlockInternetParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerBlockWebsiteParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerDefaultWebsiteParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerModifyFilterLevelParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerModifyNameParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerModifyTimeParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerObtainParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerRemoveClientParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerRemoveInsightsParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params.OwnerRemoveParams;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerAddNewResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerDefaultFilterLevelResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerDefaultWebsiteResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerListObtainResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainInsightHistoryResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainInsightResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainResult;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.w;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Callable;
import ol.o;
import xd.b;

public class u0 extends d {
    public static final int A = 4390;
    public static final int B = 1176;

    /* renamed from: p  reason: collision with root package name */
    private static final String f75854p = "parentControlModel";

    /* renamed from: q  reason: collision with root package name */
    private static final String f75855q = "defaultWebsiteApp";

    /* renamed from: r  reason: collision with root package name */
    private static final String f75856r = "websiteAppVersion";

    /* renamed from: s  reason: collision with root package name */
    private static final String f75857s = "websiteAppList";

    /* renamed from: t  reason: collision with root package name */
    private static final String f75858t = "tmOwnerList";

    /* renamed from: u  reason: collision with root package name */
    public static final int f75859u = 16;

    /* renamed from: v  reason: collision with root package name */
    public static final int f75860v = 16;

    /* renamed from: w  reason: collision with root package name */
    private static final int f75861w = 32;

    /* renamed from: x  reason: collision with root package name */
    public static final int f75862x = 0;

    /* renamed from: y  reason: collision with root package name */
    public static final int f75863y = 1;

    /* renamed from: z  reason: collision with root package name */
    public static final int f75864z = 2;

    /* renamed from: a  reason: collision with root package name */
    private final Map<EnumTMPParentalControlFilterLevel, DefaultFilterLevelDetailBean> f75865a = new EnumMap(EnumTMPParentalControlFilterLevel.class);

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f75866b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private List<OwnerBean> f75867c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private int f75868d = 32;

    /* renamed from: e  reason: collision with root package name */
    private final OwnerDefaultWebsiteResult f75869e = new OwnerDefaultWebsiteResult();

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, n<List<String>, Boolean>> f75870f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private final f0<k<OwnerDefaultFilterLevelResult>> f75871g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<k<OwnerDefaultWebsiteResult>> f75872h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<k<OwnerObtainInsightResult>> f75873i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<k<OwnerObtainInsightHistoryResult>> f75874j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<k<OwnerBean>> f75875k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<k<OwnerListObtainResult>> f75876l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f75877m = new SingleLiveEvent<>();

    /* renamed from: n  reason: collision with root package name */
    private final d0<ParentalControlEvent> f75878n = new d0<>();

    /* renamed from: o  reason: collision with root package name */
    private final Map<String, ProfileBasicInfoBean> f75879o = new HashMap();

    protected u0(c cVar) {
        super(cVar);
        loadListFromDatabase(f75858t, OwnerBean.class).e0(new g0(this)).J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean A1(OwnerBean ownerBean, Throwable th2) throws Exception {
        if (ownerBean != null) {
            ListIterator<OwnerBean> listIterator = this.f75867c.listIterator();
            while (true) {
                if (listIterator.hasNext()) {
                    if (ownerBean.getOwnerId().equals(listIterator.next().getOwnerId())) {
                        listIterator.set(ownerBean);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.f75877m.n(Boolean.FALSE);
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean B1(String str, TimeLimitBean timeLimitBean, BedTimeBean bedTimeBean, Integer num, Integer num2, Boolean bool) throws Exception {
        OwnerBean U1 = U1(str, timeLimitBean, bedTimeBean, num, num2);
        if (U1 != null) {
            return (OwnerBean) a.a(U1);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f75867c.clear();
            this.f75867c.addAll(list);
            OwnerListObtainResult ownerListObtainResult = new OwnerListObtainResult();
            ownerListObtainResult.setBlockWebsiteMaxCount(Integer.valueOf(this.f75868d));
            ownerListObtainResult.setOwnerBeanList(this.f75867c);
            return;
        }
        this.f75867c = new ArrayList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g D1(List list) throws Exception {
        return C0(list).M(new f0(this, list));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerListObtainResult E1(String str) throws Exception {
        Z1(str);
        OwnerListObtainResult ownerListObtainResult = new OwnerListObtainResult();
        ownerListObtainResult.setBlockWebsiteMaxCount(Integer.valueOf(this.f75868d));
        ownerListObtainResult.setOwnerBeanList(g0());
        return ownerListObtainResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerListObtainResult F1(String str, Boolean bool) throws Exception {
        h2(str, "");
        e2(str, "");
        f2(str, -1);
        OwnerListObtainResult ownerListObtainResult = new OwnerListObtainResult();
        ownerListObtainResult.setBlockWebsiteMaxCount(Integer.valueOf(this.f75868d));
        ownerListObtainResult.setOwnerBeanList(this.f75867c);
        saveToDatabase(f75858t, this.f75867c);
        return ownerListObtainResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerListObtainResult G1(List list, Throwable th2) throws Exception {
        this.f75867c = list;
        OwnerListObtainResult ownerListObtainResult = new OwnerListObtainResult();
        ownerListObtainResult.setBlockWebsiteMaxCount(Integer.valueOf(this.f75868d));
        ownerListObtainResult.setOwnerBeanList(g0());
        return ownerListObtainResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean H1(OwnerBean ownerBean) throws Exception {
        if (ownerBean != null) {
            return (OwnerBean) a.a(ownerBean);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean I1(OwnerBean ownerBean, Boolean bool) throws Exception {
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean J1(OwnerBean ownerBean, Throwable th2) throws Exception {
        if (ownerBean != null) {
            ListIterator<OwnerBean> listIterator = this.f75867c.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.next().getOwnerId().equals(ownerBean.getOwnerId())) {
                    listIterator.set(ownerBean);
                }
            }
        }
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean K1(OwnerBean ownerBean) throws Exception {
        if (ownerBean != null) {
            return (OwnerBean) a.a(ownerBean);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean L1(OwnerBean ownerBean, Boolean bool) throws Exception {
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean M1(OwnerBean ownerBean, Throwable th2) throws Exception {
        if (ownerBean != null) {
            ListIterator<OwnerBean> listIterator = this.f75867c.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.next().getOwnerId().equals(ownerBean.getOwnerId())) {
                    listIterator.set(ownerBean);
                }
            }
        }
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(OwnerDefaultWebsiteResult ownerDefaultWebsiteResult) throws Exception {
        saveToDatabase(f75855q, ownerDefaultWebsiteResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ w O1(Context context, boolean z10, OwnerDefaultWebsiteResult ownerDefaultWebsiteResult) throws Exception {
        if (!ownerDefaultWebsiteResult.getWebsiteAppList().isEmpty() && this.f75869e.getWebsiteAppList().isEmpty()) {
            this.f75869e.merge(ownerDefaultWebsiteResult);
        }
        if (this.f75869e.getWebsiteAppList().isEmpty()) {
            Q0(context);
            deleteFromDatabase(f75856r);
            deleteFromDatabase(f75857s);
        }
        return z10 ? u0(context, this.f75869e.getVersion()).n(q.v0(this.f75869e)).V(new t0(this)) : q.v0(this.f75869e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(OwnerDefaultWebsiteResult ownerDefaultWebsiteResult) throws Exception {
        this.f75872h.n(k.m(ownerDefaultWebsiteResult));
    }

    private void Q0(Context context) {
        this.f75869e.getWebsiteAppList().clear();
        S0(context, "app_cat_name.id.json");
        this.f75869e.setVersion(A);
    }

    private OwnerBean Q1(String str, String str2) {
        for (OwnerBean next : this.f75867c) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                next.getFilterLevelDetailBean().getWebsiteList().add(str2);
                return next;
            }
        }
        return null;
    }

    private void R0(Context context) {
        this.f75869e.getWebsiteAppList().clear();
        S0(context, "app_cat_name_tm.id.json");
        this.f75869e.setVersion(B);
    }

    private OwnerBean R1(String str, String str2) {
        for (OwnerBean next : this.f75867c) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                next.getFilterLevelDetailBean().getWebsiteList().remove(str2);
                return next;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0084 A[SYNTHETIC, Splitter:B:44:0x0084] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x008e A[SYNTHETIC, Splitter:B:49:0x008e] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x009a A[SYNTHETIC, Splitter:B:55:0x009a] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00a4 A[SYNTHETIC, Splitter:B:60:0x00a4] */
    /* JADX WARNING: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void S0(android.content.Context r6, java.lang.String r7) {
        /*
            r5 = this;
            android.content.res.AssetManager r6 = r6.getAssets()
            r0 = 0
            java.io.InputStream r6 = r6.open(r7)     // Catch:{ IOException -> 0x007b, JSONException -> 0x0079, all -> 0x0074 }
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ IOException -> 0x006f, JSONException -> 0x006d, all -> 0x0068 }
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x006f, JSONException -> 0x006d, all -> 0x0068 }
            r1.<init>(r6)     // Catch:{ IOException -> 0x006f, JSONException -> 0x006d, all -> 0x0068 }
            r7.<init>(r1)     // Catch:{ IOException -> 0x006f, JSONException -> 0x006d, all -> 0x0068 }
            java.lang.String r0 = r7.readLine()     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            if (r0 != 0) goto L_0x002c
            if (r6 == 0) goto L_0x0023
            r6.close()     // Catch:{ IOException -> 0x001f }
            goto L_0x0023
        L_0x001f:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0023:
            r7.close()     // Catch:{ IOException -> 0x0027 }
            goto L_0x002b
        L_0x0027:
            r6 = move-exception
            r6.printStackTrace()
        L_0x002b:
            return
        L_0x002c:
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            r1.<init>(r0)     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            r0 = 0
        L_0x0032:
            int r2 = r1.length()     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            if (r0 >= r2) goto L_0x0056
            java.lang.Object r2 = r1.get(r0)     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            org.json.JSONObject r2 = (org.json.JSONObject) r2     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            java.lang.String r3 = "name"
            java.lang.String r2 = r2.optString(r3)     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            boolean r3 = xd.b.i(r2)     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            if (r3 != 0) goto L_0x0053
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerDefaultWebsiteResult r3 = r5.f75869e     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            java.util.List r3 = r3.getWebsiteAppList()     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
            r3.add(r2)     // Catch:{ IOException -> 0x0066, JSONException -> 0x0064 }
        L_0x0053:
            int r0 = r0 + 1
            goto L_0x0032
        L_0x0056:
            if (r6 == 0) goto L_0x0060
            r6.close()     // Catch:{ IOException -> 0x005c }
            goto L_0x0060
        L_0x005c:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0060:
            r7.close()     // Catch:{ IOException -> 0x0092 }
            goto L_0x0096
        L_0x0064:
            r0 = move-exception
            goto L_0x007f
        L_0x0066:
            r0 = move-exception
            goto L_0x007f
        L_0x0068:
            r7 = move-exception
            r4 = r0
            r0 = r7
            r7 = r4
            goto L_0x0098
        L_0x006d:
            r7 = move-exception
            goto L_0x0070
        L_0x006f:
            r7 = move-exception
        L_0x0070:
            r4 = r0
            r0 = r7
            r7 = r4
            goto L_0x007f
        L_0x0074:
            r6 = move-exception
            r7 = r0
            r0 = r6
            r6 = r7
            goto L_0x0098
        L_0x0079:
            r6 = move-exception
            goto L_0x007c
        L_0x007b:
            r6 = move-exception
        L_0x007c:
            r7 = r0
            r0 = r6
            r6 = r7
        L_0x007f:
            r0.printStackTrace()     // Catch:{ all -> 0x0097 }
            if (r6 == 0) goto L_0x008c
            r6.close()     // Catch:{ IOException -> 0x0088 }
            goto L_0x008c
        L_0x0088:
            r6 = move-exception
            r6.printStackTrace()
        L_0x008c:
            if (r7 == 0) goto L_0x0096
            r7.close()     // Catch:{ IOException -> 0x0092 }
            goto L_0x0096
        L_0x0092:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0096:
            return
        L_0x0097:
            r0 = move-exception
        L_0x0098:
            if (r6 == 0) goto L_0x00a2
            r6.close()     // Catch:{ IOException -> 0x009e }
            goto L_0x00a2
        L_0x009e:
            r6 = move-exception
            r6.printStackTrace()
        L_0x00a2:
            if (r7 == 0) goto L_0x00ac
            r7.close()     // Catch:{ IOException -> 0x00a8 }
            goto L_0x00ac
        L_0x00a8:
            r6 = move-exception
            r6.printStackTrace()
        L_0x00ac:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.repository.u0.S0(android.content.Context, java.lang.String):void");
    }

    private OwnerBean S1(String str, EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, List<String> list, List<String> list2) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        for (OwnerBean next : this.f75867c) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                next.setFilterLevel(enumTMPParentalControlFilterLevel);
                FilterLevelDetailBean filterLevelDetailBean = new FilterLevelDetailBean();
                filterLevelDetailBean.setCategoryList(list);
                filterLevelDetailBean.setWebsiteList(list2);
                next.setFilterLevelDetailBean(filterLevelDetailBean);
                return next;
            }
        }
        return null;
    }

    private OwnerBean T1(String str, String str2) {
        for (OwnerBean next : this.f75867c) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                next.setName(str2);
                return next;
            }
        }
        return null;
    }

    private OwnerBean U1(String str, TimeLimitBean timeLimitBean, BedTimeBean bedTimeBean, Integer num, Integer num2) {
        for (OwnerBean next : this.f75867c) {
            if (!b.i(str) && str.equals(next.getOwnerId())) {
                next.merge(timeLimitBean);
                next.merge(bedTimeBean);
                if (num != null) {
                    next.setWorkday(num);
                }
                if (num2 == null) {
                    return next;
                }
                next.setWeekend(num2);
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerListObtainResult W0(OwnerBean ownerBean, OwnerAddNewResult ownerAddNewResult) throws Exception {
        String str = (ownerAddNewResult.getOwnerIdList() == null || ownerAddNewResult.getOwnerIdList().isEmpty()) ? "" : ownerAddNewResult.getOwnerIdList().get(0);
        if (!TextUtils.isEmpty(str)) {
            ownerBean.setOwnerId(str);
            this.f75867c.add(ownerBean);
        }
        OwnerListObtainResult ownerListObtainResult = new OwnerListObtainResult();
        ownerListObtainResult.setBlockWebsiteMaxCount(Integer.valueOf(this.f75868d));
        ownerListObtainResult.setOwnerBeanList(this.f75867c);
        saveToDatabase(f75858t, this.f75867c);
        return ownerListObtainResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean X0(OwnerBean ownerBean, OwnerAddNewResult ownerAddNewResult) throws Exception {
        return ownerBean;
    }

    private OwnerBean Y(String str, List<OwnerClientBean> list) {
        for (OwnerBean next : this.f75867c) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                next.getClientBean().addAll(list);
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(OwnerBean ownerBean) throws Exception {
        ((k0) t.a((c) this.networkContext, k0.class)).l0().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean Z0(String str, List list, Boolean bool) throws Exception {
        return Y(str, list);
    }

    private void Z1(String str) {
        ListIterator<OwnerBean> listIterator = this.f75867c.listIterator();
        while (listIterator.hasNext()) {
            OwnerBean next = listIterator.next();
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                listIterator.remove();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean a1(OwnerBean ownerBean) throws Exception {
        if (ownerBean != null) {
            return (OwnerBean) a.a(ownerBean);
        }
        return null;
    }

    private OwnerBean a2(String str, List<String> list) {
        OwnerBean ownerBean;
        List<OwnerClientBean> list2;
        Iterator<OwnerBean> it2 = this.f75867c.iterator();
        while (true) {
            if (!it2.hasNext()) {
                ownerBean = null;
                list2 = null;
                break;
            }
            ownerBean = it2.next();
            if (!b.i(str) && str.equals(ownerBean.getOwnerId())) {
                list2 = ownerBean.getClientBean();
                break;
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            for (String next : list) {
                Iterator<OwnerClientBean> it3 = list2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (it3.next().getMacAddress().equals(next)) {
                            it3.remove();
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        return ownerBean;
    }

    private OwnerBean b0(String str, boolean z10) {
        for (OwnerBean next : this.f75867c) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                next.setInternetBlock(z10);
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean b1(OwnerBean ownerBean, Boolean bool) throws Exception {
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean c1(OwnerBean ownerBean, Throwable th2) throws Exception {
        if (ownerBean != null) {
            ListIterator<OwnerBean> listIterator = this.f75867c.listIterator();
            while (true) {
                if (listIterator.hasNext()) {
                    if (ownerBean.getOwnerId().equals(listIterator.next().getOwnerId())) {
                        listIterator.set(ownerBean);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.f75877m.n(Boolean.FALSE);
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean d1(OwnerBean ownerBean) throws Exception {
        if (ownerBean != null) {
            return (OwnerBean) a.a(ownerBean);
        }
        return null;
    }

    private OwnerModifyFilterLevelParams e0(String str, EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, List<String> list, List<String> list2) {
        OwnerModifyFilterLevelParams ownerModifyFilterLevelParams = new OwnerModifyFilterLevelParams();
        ownerModifyFilterLevelParams.setOwnerId(str);
        ownerModifyFilterLevelParams.setFilterLevel(enumTMPParentalControlFilterLevel);
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        FilterLevelDetailBean filterLevelDetailBean = new FilterLevelDetailBean();
        filterLevelDetailBean.setCategoryList(list);
        filterLevelDetailBean.setWebsiteList(list2);
        ownerModifyFilterLevelParams.setFilterLevelDetailBean(filterLevelDetailBean);
        return ownerModifyFilterLevelParams;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean e1(OwnerBean ownerBean, Boolean bool) throws Exception {
        return ownerBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean f1(OwnerBean ownerBean, Throwable th2) throws Exception {
        if (ownerBean != null) {
            ListIterator<OwnerBean> listIterator = this.f75867c.listIterator();
            while (listIterator.hasNext()) {
                if (listIterator.next().getOwnerId().equals(ownerBean.getOwnerId())) {
                    listIterator.set(ownerBean);
                }
            }
        }
        return ownerBean;
    }

    private List<OwnerBean> g0() {
        ArrayList arrayList = new ArrayList();
        for (OwnerBean a10 : this.f75867c) {
            arrayList.add((OwnerBean) a.a(a10));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerObtainInsightHistoryResult g1(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (OwnerObtainInsightHistoryResult) kVar.c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean h1(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (OwnerBean) kVar.c();
    }

    private OwnerListObtainResult i0(OwnerListObtainResult ownerListObtainResult) {
        List<OwnerBean> ownerBeanList = ownerListObtainResult.getOwnerBeanList();
        if (ownerBeanList != null && !ownerBeanList.isEmpty()) {
            ArrayList<OwnerBean> arrayList = new ArrayList<>(ownerBeanList);
            List<ClientBean> d02 = ((k0) t.a((c) this.networkContext, k0.class)).d0();
            for (OwnerBean ownerBean : arrayList) {
                ownerBean.setClientBean(new ArrayList());
                ArrayList arrayList2 = new ArrayList();
                for (ClientBean next : d02) {
                    if (ownerBean.getOwnerId().equals(next.getOwnerId())) {
                        OwnerClientBean ownerClientBean = new OwnerClientBean();
                        ownerClientBean.setName(next.getName());
                        ownerClientBean.setClientType(EnumTMPClientType.value(next.getClientType()));
                        ownerClientBean.setMacAddress(next.getMac());
                        ownerBean.getClientBean().add(ownerClientBean);
                    } else if (!next.isDefaultName()) {
                        arrayList2.add(next.getName());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (OwnerClientBean next2 : ownerBean.getClientBean()) {
                    if (arrayList2.contains(next2.getName())) {
                        arrayList3.add(next2.getName());
                    }
                }
                n nVar = this.f75870f.get(ownerBean.getOwnerId());
                if (nVar == null) {
                    this.f75870f.put(ownerBean.getOwnerId(), n.a(arrayList3, Boolean.TRUE));
                } else {
                    this.f75870f.put(ownerBean.getOwnerId(), n.a(arrayList3, (Boolean) nVar.f9453b));
                }
            }
            ownerListObtainResult.setOwnerBeanList(arrayList);
        }
        return ownerListObtainResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerDefaultFilterLevelResult i1(OwnerDefaultFilterLevelResult ownerDefaultFilterLevelResult) throws Exception {
        this.f75865a.clear();
        for (DefaultFilterLevelBean next : ownerDefaultFilterLevelResult.getFilterLevelBeanList()) {
            this.f75865a.put(next.getFilterLevel(), next.getFilterLevelDetailBean());
        }
        return ownerDefaultFilterLevelResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Map j1(k kVar) {
        return this.f75865a;
    }

    private void k2(OwnerBean ownerBean) {
        List<OwnerBean> g02 = g0();
        String ownerId = ownerBean.getOwnerId();
        int i10 = 0;
        while (true) {
            if (i10 < g02.size()) {
                if (ownerId != null && !ownerId.isEmpty() && ownerId.equals(g02.get(i10).getOwnerId())) {
                    ownerBean.setClientBean(g02.get(i10).getClientBean());
                    g02.add(i10, ownerBean);
                    g02.remove(i10 + 1);
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        this.f75867c.clear();
        this.f75867c.addAll(g02);
        OwnerListObtainResult ownerListObtainResult = new OwnerListObtainResult();
        ownerListObtainResult.setBlockWebsiteMaxCount(Integer.valueOf(this.f75868d));
        ownerListObtainResult.setOwnerBeanList(g02);
        this.f75876l.n(k.m(ownerListObtainResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l1(Throwable th2) throws Exception {
        this.f75866b.clear();
    }

    /* access modifiers changed from: private */
    /* renamed from: l2 */
    public void k1(Context context, OwnerDefaultWebsiteParams ownerDefaultWebsiteParams, OwnerDefaultWebsiteResult ownerDefaultWebsiteResult) {
        int version = ownerDefaultWebsiteResult.getVersion();
        if (!ownerDefaultWebsiteResult.isNeedToUpdate()) {
            if (this.f75869e.getVersion() != version) {
                if (4390 == version) {
                    Q0(context);
                } else if (1176 == version) {
                    R0(context);
                }
            }
            n2(this.f75869e.getVersion(), (List<String>) null, ownerDefaultWebsiteResult.isHasAppFilter());
        } else if (ownerDefaultWebsiteResult.getAllReturn() == null) {
            n2(version, ownerDefaultWebsiteResult.getWebsiteAppList(), ownerDefaultWebsiteResult.isHasAppFilter());
        } else if (Boolean.TRUE.equals(ownerDefaultWebsiteResult.getAllReturn())) {
            n2(version, this.f75866b, ownerDefaultWebsiteResult.isHasAppFilter());
            ownerDefaultWebsiteParams.setStartIndex(-1);
            this.f75866b.clear();
            return;
        } else {
            this.f75866b.addAll(ownerDefaultWebsiteResult.getWebsiteAppList());
            ownerDefaultWebsiteParams.setStartIndex(ownerDefaultWebsiteParams.getStartIndex() + ownerDefaultWebsiteResult.getAmount());
            return;
        }
        ownerDefaultWebsiteParams.setStartIndex(-1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean m1(OwnerDefaultWebsiteParams ownerDefaultWebsiteParams) throws Exception {
        return ownerDefaultWebsiteParams.getStartIndex() == -1;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List n1(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((OwnerDefaultWebsiteResult) kVar.c()).getWebsiteAppList();
    }

    private void n2(int i10, List<String> list, boolean z10) {
        if (list != null) {
            this.f75869e.setVersion(i10);
            this.f75869e.getWebsiteAppList().clear();
            this.f75869e.getWebsiteAppList().addAll(list);
        }
        this.f75869e.setHasAppFilter(z10);
    }

    private int o0(String str, String str2) {
        List<String> list;
        Iterator<OwnerBean> it2 = this.f75867c.iterator();
        while (true) {
            if (!it2.hasNext()) {
                list = null;
                break;
            }
            OwnerBean next = it2.next();
            if (!TextUtils.isEmpty(str) && str.equals(next.getOwnerId())) {
                list = next.getFilterLevelDetailBean().getWebsiteList();
                break;
            }
        }
        if (list == null) {
            return 0;
        }
        if (!list.contains(str2)) {
            return list.size() >= 32 ? 1 : 0;
        }
        return 2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean o1(k kVar) {
        return (kVar == null || kVar.c() == null) ? Boolean.FALSE : Boolean.valueOf(((OwnerDefaultWebsiteResult) kVar.c()).isHasAppFilter());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String p1(String str, String str2, String str3) throws Exception {
        if (!TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str2;
        }
        e2(str, str3);
        return str3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer q1(String str, Integer num, Integer num2) throws Exception {
        if (num.intValue() != -1 || num2.intValue() == -1) {
            return num;
        }
        f2(str, num.intValue());
        return num2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean r1(OwnerBean ownerBean, String str, Integer num, String str2) throws Exception {
        ProfileBasicInfoBean profileBasicInfoBean = new ProfileBasicInfoBean(str, num);
        if (!TextUtils.isEmpty(str2)) {
            profileBasicInfoBean.setCustomPath(str2);
        }
        this.f75879o.put(ownerBean.getOwnerId(), profileBasicInfoBean);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 s1(OwnerBean ownerBean) throws Exception {
        return z.zip(A0(ownerBean.getOwnerId()), B0(ownerBean.getOwnerId()), D0(ownerBean.getOwnerId()), new p(this, ownerBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String t1(String str, String str2, String str3) throws Exception {
        if (!TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str2;
        }
        h2(str, str3);
        return str3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean u1(OwnerObtainResult ownerObtainResult) throws Exception {
        OwnerBean ownerBean = ownerObtainResult.toOwnerBean();
        k2(ownerBean);
        return (OwnerBean) a.a(ownerBean);
    }

    private io.reactivex.a v0(Context context, OwnerDefaultWebsiteParams ownerDefaultWebsiteParams) {
        return postRequestForGet(r.f56336k0, ownerDefaultWebsiteParams, OwnerDefaultWebsiteResult.class).V(new k0(this, context, ownerDefaultWebsiteParams)).S(new l0(this)).c1(new m0(ownerDefaultWebsiteParams)).n3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerListObtainResult v1(OwnerListObtainResult ownerListObtainResult) throws Exception {
        if (ownerListObtainResult.getBlockWebsiteMaxCount() != null && ownerListObtainResult.getBlockWebsiteMaxCount().intValue() > 0) {
            this.f75868d = ownerListObtainResult.getBlockWebsiteMaxCount().intValue();
        }
        this.f75867c.clear();
        this.f75867c.addAll(ownerListObtainResult.getOwnerBeanList());
        saveToDatabase(f75858t, this.f75867c);
        return i0(ownerListObtainResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List w1(k kVar) {
        return (kVar == null || kVar.c() == null) ? this.f75867c : ((OwnerListObtainResult) kVar.c()).getOwnerBeanList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OwnerBean x1(String str, EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, List list, List list2, Boolean bool) throws Exception {
        OwnerBean S1 = S1(str, enumTMPParentalControlFilterLevel, list, list2);
        if (S1 != null) {
            return (OwnerBean) a.a(S1);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean y1(OwnerBean ownerBean) throws Exception {
        if (ownerBean != null) {
            return (OwnerBean) a.a(ownerBean);
        }
        return null;
    }

    private OwnerBean z0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (OwnerBean next : this.f75867c) {
            if (str.equals(next.getOwnerId())) {
                return (OwnerBean) a.a(next);
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ OwnerBean z1(OwnerBean ownerBean, Boolean bool) throws Exception {
        return ownerBean;
    }

    public z<String> A0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<String> N = appDataStoreDAO.N(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(N, appDataStoreDAO2.N(((c) this.networkContext).z() + str), new n0(this, str));
    }

    public z<Integer> B0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<Integer> O = appDataStoreDAO.O(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(O, appDataStoreDAO2.O(((c) this.networkContext).z() + str), new s0(this, str));
    }

    public io.reactivex.a C0(List<OwnerBean> list) {
        return z.fromIterable(list).flatMap(new j(this)).ignoreElements();
    }

    public z<String> D0(String str) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        z<String> P = appDataStoreDAO.P(((c) this.networkContext).x() + str);
        AppDataStoreDAO appDataStoreDAO2 = this.mAppDataStoreDAO;
        return z.combineLatest(P, appDataStoreDAO2.P(((c) this.networkContext).z() + str), new q(this, str));
    }

    public OwnerBean E0(String str) {
        return z0(str);
    }

    public List<OwnerBean> F0() {
        return this.f75867c;
    }

    public z<OwnerBean> G0(String str) {
        return postRequestForGet(r.W, new OwnerObtainParams(str), OwnerObtainResult.class, OwnerBean.class, new i(this), (ol.g<Throwable>) null, (String) null, this.f75875k).N1();
    }

    public z<OwnerObtainInsightResult> H0(String str) {
        return postRequestForGet((short) r.Y, new OwnerObtainParams(str), OwnerObtainInsightResult.class, this.f75873i).N1();
    }

    public z<OwnerObtainInsightHistoryResult> I0(String str) {
        return postRequestForGet((short) r.f56216a0, new OwnerObtainParams(str), OwnerObtainInsightHistoryResult.class, this.f75874j).N1();
    }

    public z<OwnerListObtainResult> J0() {
        return postRequestForGet(r.S, null, OwnerListObtainResult.class, new a(this), (ol.g<Throwable>) null, (String) null, this.f75876l).N1();
    }

    public LiveData<List<OwnerBean>> K0() {
        return r0.b(this.f75876l, new k(this));
    }

    public Map<String, String> L0() {
        HashMap hashMap = new HashMap();
        Iterator it2 = new ArrayList(this.f75867c).iterator();
        while (it2.hasNext()) {
            OwnerBean ownerBean = (OwnerBean) it2.next();
            hashMap.put(ownerBean.getOwnerId(), ownerBean.getName());
        }
        return hashMap;
    }

    public LiveData<ParentalControlEvent> M0() {
        return this.f75878n;
    }

    public List<String> N0(OwnerBean ownerBean) {
        n nVar = this.f75870f.get(ownerBean.getOwnerId());
        return nVar == null ? Collections.emptyList() : (List) nVar.f9452a;
    }

    public List<String> O0() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f75870f.entrySet()) {
            n nVar = (n) next.getValue();
            F f10 = nVar.f9452a;
            if (f10 != null && !((List) f10).isEmpty() && Boolean.TRUE.equals(nVar.f9453b)) {
                arrayList.add((String) next.getKey());
            }
        }
        return arrayList;
    }

    public void P0(OwnerBean ownerBean) {
        n nVar = this.f75870f.get(ownerBean.getOwnerId());
        if (nVar != null && Boolean.TRUE.equals(nVar.f9453b)) {
            this.f75870f.put(ownerBean.getOwnerId(), n.a((List) nVar.f9452a, Boolean.FALSE));
            f0<k<OwnerListObtainResult>> f0Var = this.f75876l;
            f0Var.n(f0Var.f());
        }
    }

    public boolean T0(String str, String str2) {
        return 2 == o0(str, str2);
    }

    public boolean U0() {
        return this.mAppDataStoreDAO.h0();
    }

    public boolean V0() {
        return false;
    }

    public io.reactivex.a V1(String str, EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, List<String> list, List<String> list2) {
        return postRequestForSet(r.V, e0(str, enumTMPParentalControlFilterLevel, list, list2), Boolean.class, OwnerBean.class, Boolean.TRUE, (Callable) null, new f(this, str, enumTMPParentalControlFilterLevel, list, list2), (o) null, (String) null, this.f75875k).t0();
    }

    public io.reactivex.a W1(String str, String str2) {
        OwnerBean z02 = z0(str);
        OwnerBean T1 = T1(str, str2);
        return postRequestForSet(r.V, new OwnerModifyNameParams(str, str2), Boolean.class, OwnerBean.class, Boolean.TRUE, new y(T1), new z(T1), new a0(this, z02), (String) null, this.f75875k).t0();
    }

    public io.reactivex.a X1(String str, TimeLimitBean timeLimitBean, BedTimeBean bedTimeBean, Integer num, Integer num2) {
        return postRequestForSet(r.V, new OwnerModifyTimeParams(str, timeLimitBean, bedTimeBean, num, num2), Boolean.class, OwnerBean.class, Boolean.TRUE, (Callable) null, new e0(this, str, timeLimitBean, bedTimeBean, num, num2), (o) null, (String) null, this.f75875k).t0();
    }

    public io.reactivex.a Y1(String str) {
        return postRequestForGet(r.f56266e2, new OwnerRemoveInsightsParams(Collections.singletonList(str)), Boolean.class).t0();
    }

    public z<OwnerBean> Z(OwnerBean ownerBean) {
        return postRequestForSet(r.T, new OwnerAddNewParams(Collections.singletonList(ownerBean)), OwnerAddNewResult.class, OwnerListObtainResult.class, null, (Callable) null, new p0(this, ownerBean), (o) null, (String) null, this.f75876l).x0(new q0(ownerBean)).N(new r0(this)).N1();
    }

    public io.reactivex.a a0(String str, List<OwnerClientBean> list) {
        return postRequestForSet(r.f56240c0, new OwnerAddClientParams(str, list), Boolean.class, OwnerBean.class, Boolean.TRUE, (Callable) null, new o0(this, str, list), (o) null, (String) null, this.f75875k).t0();
    }

    public io.reactivex.a b2(String str) {
        return postRequestForSet(r.U, new OwnerRemoveParams(Collections.singletonList(str)), Boolean.class, OwnerListObtainResult.class, Boolean.TRUE, new l(this, str), new w(this, str), new h0(this, g0()), (String) null, this.f75876l).t0();
    }

    public io.reactivex.a c0(String str, boolean z10) {
        OwnerBean z02 = z0(str);
        OwnerBean b02 = b0(str, z10);
        return postRequestForSet(r.X, new OwnerBlockInternetParams(str, z10), Boolean.class, OwnerBean.class, Boolean.TRUE, new u(b02), new v(b02), new x(this, z02), (String) null, this.f75875k).t0();
    }

    public io.reactivex.a c2(String str, List<String> list) {
        OwnerBean z02 = z0(str);
        OwnerBean a22 = a2(str, list);
        return postRequestForSet(r.f56252d0, new OwnerRemoveClientParams(str, list), Boolean.class, OwnerBean.class, Boolean.TRUE, new b(a22), new c(a22), new d(this, z02), (String) null, this.f75875k).t0();
    }

    public io.reactivex.a d0(String str, String str2) {
        int o02 = o0(str, str2);
        if (o02 == 1) {
            return io.reactivex.a.T(new TMPException(16432, s.a.f56588t0, ""));
        }
        if (o02 == 2) {
            return io.reactivex.a.T(new TMPException(16432, s.a.f56596v0, ""));
        }
        OwnerBean z02 = z0(str);
        OwnerBean Q1 = Q1(str, str2);
        return postRequestForSet(r.Z, new OwnerBlockWebsiteParams(str, str2), Boolean.class, OwnerBean.class, Boolean.TRUE, new r(Q1), new s(Q1), new t(this, z02), (String) null, this.f75875k).t0();
    }

    public void d2() {
        this.f75878n.q(null);
    }

    public void e2(String str, String str2) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.K0(((c) this.networkContext).x() + str, str2);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75879o.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAvatarType(str2);
        this.f75879o.put(str, profileBasicInfoBean);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        r3 = r2.f75870f.get(r3.getOwnerId());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean f0(com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean r3) {
        /*
            r2 = this;
            java.util.List r0 = r2.N0(r3)
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            return r1
        L_0x000c:
            java.util.Map<java.lang.String, androidx.core.util.n<java.util.List<java.lang.String>, java.lang.Boolean>> r0 = r2.f75870f
            java.lang.String r3 = r3.getOwnerId()
            java.lang.Object r3 = r0.get(r3)
            androidx.core.util.n r3 = (androidx.core.util.n) r3
            if (r3 == 0) goto L_0x0025
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            S r3 = r3.f9453b
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0025
            r1 = 1
        L_0x0025:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.repository.u0.f0(com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean):boolean");
    }

    public void f2(String str, int i10) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.L0(((c) this.networkContext).x() + str, i10);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75879o.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setAgeWheelPosition(Integer.valueOf(i10));
        this.f75879o.put(str, profileBasicInfoBean);
    }

    public void g2() {
        this.mAppDataStoreDAO.Q0();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f75854p;
    }

    public void h0(OwnerBean ownerBean, String str) {
        if (ownerBean != null) {
            ArrayList arrayList = new ArrayList();
            for (String next : N0(ownerBean)) {
                if (!str.equals(next)) {
                    arrayList.add(next);
                }
            }
            i2(ownerBean, arrayList);
        }
    }

    public void h2(String str, String str2) {
        AppDataStoreDAO appDataStoreDAO = this.mAppDataStoreDAO;
        appDataStoreDAO.V0(((c) this.networkContext).x() + str, str2);
        ProfileBasicInfoBean profileBasicInfoBean = this.f75879o.get(str);
        if (profileBasicInfoBean == null) {
            profileBasicInfoBean = new ProfileBasicInfoBean();
        }
        profileBasicInfoBean.setCustomPath(str2);
        this.f75879o.put(str, profileBasicInfoBean);
    }

    public void i2(OwnerBean ownerBean, List<String> list) {
        n nVar = this.f75870f.get(ownerBean.getOwnerId());
        if (nVar != null) {
            this.f75870f.put(ownerBean.getOwnerId(), n.a(list, (Boolean) nVar.f9453b));
        }
    }

    public String j0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75879o.get(str);
        return profileBasicInfoBean == null ? "default" : profileBasicInfoBean.getAvatarType();
    }

    public io.reactivex.a j2(String str, String str2) {
        if (2 != o0(str, str2)) {
            return io.reactivex.a.w();
        }
        OwnerBean z02 = z0(str);
        OwnerBean R1 = R1(str, str2);
        return postRequestForSet(r.E2, new OwnerBlockWebsiteParams(str, str2), Boolean.class, OwnerBean.class, Boolean.TRUE, new b0(R1), new c0(R1), new d0(this, z02), (String) null, this.f75875k).t0();
    }

    public Map<String, Integer> k0() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f75879o.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) next.getKey()) && next.getValue() != null) {
                hashMap.put((String) next.getKey(), ((ProfileBasicInfoBean) next.getValue()).getAgeWheelPosition());
            }
        }
        return hashMap;
    }

    public int l0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75879o.get(str);
        if (profileBasicInfoBean == null || profileBasicInfoBean.getAgeWheelPosition() == null) {
            return -1;
        }
        return profileBasicInfoBean.getAgeWheelPosition().intValue();
    }

    public Map<String, String> m0() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f75879o.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) next.getKey()) && next.getValue() != null) {
                hashMap.put((String) next.getKey(), ((ProfileBasicInfoBean) next.getValue()).getAvatarType());
            }
        }
        return hashMap;
    }

    public io.reactivex.a m2(Context context, boolean z10) {
        return loadFromDatabase(f75855q, OwnerDefaultWebsiteResult.class).F(this.f75869e).b0(new i0(this, context, z10)).V(new j0(this)).t0().N0(io.reactivex.schedulers.b.d());
    }

    public int n0() {
        return this.f75868d;
    }

    public LiveData<OwnerObtainInsightHistoryResult> p0() {
        return r0.b(this.f75874j, new n());
    }

    public LiveData<OwnerBean> q0() {
        return r0.b(this.f75875k, new g());
    }

    public String r0(String str) {
        ProfileBasicInfoBean profileBasicInfoBean = this.f75879o.get(str);
        return profileBasicInfoBean == null ? "" : profileBasicInfoBean.getCustomPath();
    }

    public io.reactivex.a s0() {
        if (!this.f75865a.isEmpty()) {
            return io.reactivex.a.w();
        }
        return postRequestForGet(r.f56264e0, null, OwnerDefaultFilterLevelResult.class, new o(this), (ol.g<Throwable>) null, (String) null, this.f75871g).t0();
    }

    public LiveData<Map<EnumTMPParentalControlFilterLevel, DefaultFilterLevelDetailBean>> t0() {
        return r0.b(this.f75871g, new m(this));
    }

    public io.reactivex.a u0(Context context, int i10) {
        return v0(context, new OwnerDefaultWebsiteParams(i10, 0, new ArrayList(Arrays.asList(new Integer[]{Integer.valueOf(A), Integer.valueOf(B)}))));
    }

    public LiveData<List<String>> w0() {
        return r0.b(this.f75872h, new h());
    }

    public LiveData<Boolean> x0() {
        return r0.b(this.f75872h, new e());
    }

    public List<OwnerBean> y0() {
        return this.f75867c;
    }
}
