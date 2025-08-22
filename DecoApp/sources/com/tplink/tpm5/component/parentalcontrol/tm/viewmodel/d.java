package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.b;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPBlockStatus;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.DefaultFilterLevelDetailBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

public class d extends h {

    /* renamed from: g  reason: collision with root package name */
    public static final String f76207g = "BlockMap";

    /* renamed from: h  reason: collision with root package name */
    public static final String f76208h = "UnBlockMap";

    /* renamed from: i  reason: collision with root package name */
    public static final String f76209i = "WebsiteMap";

    /* renamed from: j  reason: collision with root package name */
    public static final String f76210j = "DefaultBlockMap";

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76211e = new SingleLiveEvent2<>();

    /* renamed from: f  reason: collision with root package name */
    private final u0 f76212f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f76213a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel[] r0 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f76213a = r0
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TYKE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f76213a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.PRE_TEEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f76213a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TEEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f76213a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.ADULT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.d.a.<clinit>():void");
        }
    }

    public d(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        u0 u0Var = (u0) t.a(this.f60585c, u0.class);
        this.f76212f = u0Var;
        u0Var.d2();
    }

    private void e(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, Map<EnumTMPParentalControlFilterLevel, List<b>> map, List<b> list, List<b> list2) {
        boolean z10;
        if (list != null && list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (b next : list2) {
                Iterator<b> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().c().equals(next.c())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    b bVar = new b(next.c(), true);
                    bVar.q(true);
                    arrayList.add(bVar);
                }
            }
            if (arrayList.size() > 0) {
                map.put(enumTMPParentalControlFilterLevel, arrayList);
            }
        }
    }

    private String f(int i10, int i11) {
        return getApplication().getString(R.string.homecare_report_date_with_dash, new Object[]{Integer.toString(i10), Integer.toString(i11)});
    }

    private List<b> g(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, Map<EnumTMPParentalControlFilterLevel, List<b>> map, Map<EnumTMPParentalControlFilterLevel, List<b>> map2) {
        ArrayList arrayList = new ArrayList();
        if (map.get(enumTMPParentalControlFilterLevel) != null) {
            arrayList.addAll(map.get(enumTMPParentalControlFilterLevel));
        }
        if (map2.get(enumTMPParentalControlFilterLevel) != null) {
            arrayList.addAll(map2.get(enumTMPParentalControlFilterLevel));
        }
        return arrayList;
    }

    private String k(int i10, int i11) {
        return getApplication().getString(R.string.parent_control_tm_filter_level, new Object[]{f(i10, i11)});
    }

    private void q(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, Map<EnumTMPParentalControlFilterLevel, List<b>> map, Map<EnumTMPParentalControlFilterLevel, List<b>> map2, Map<EnumTMPParentalControlFilterLevel, List<b>> map3) {
        e(enumTMPParentalControlFilterLevel, map3, g(enumTMPParentalControlFilterLevel, map, map2), g(EnumTMPParentalControlFilterLevel.ADULT, map, map2));
    }

    private boolean s(List<String> list, List<String> list2) {
        if (list.size() != list2.size() || list.size() <= 0) {
            return list.size() > 0 || list2.size() > 0;
        }
        Collections.sort(list);
        Collections.sort(list2);
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!list.get(i10).equals(list2.get(i10))) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(OwnerBean ownerBean) throws Exception {
        this.f76211e.n(Boolean.TRUE);
        y(ownerBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(OwnerBean ownerBean, Throwable th2) throws Exception {
        this.f76211e.n(Boolean.FALSE);
        y(ownerBean, false);
    }

    private void w(List<b> list, String str) {
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            int i10 = 0;
            while (true) {
                if (i10 >= list.size()) {
                    i10 = -1;
                    break;
                } else if (str.equals(list.get(i10).c())) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0 && i10 < list.size()) {
                list.remove(i10);
            }
        }
    }

    private void y(OwnerBean ownerBean, boolean z10) {
        p.t().k3(ownerBean, this.f60585c.n4(), this.f76212f.j0(ownerBean.getOwnerId()), Integer.valueOf(this.f76212f.l0(ownerBean.getOwnerId())), z10);
    }

    public String h(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        StringBuilder sb2;
        int i10;
        String k10;
        int i11 = a.f76213a[enumTMPParentalControlFilterLevel.ordinal()];
        int i12 = 0;
        if (i11 != 1) {
            if (i11 == 2) {
                sb2 = new StringBuilder();
                sb2.append("(");
                i12 = 8;
                i10 = 12;
            } else if (i11 != 3) {
                sb2 = new StringBuilder();
                sb2.append("(");
                k10 = getApplication().getString(R.string.parent_control_tm_filter_level, new Object[]{"18+"});
            } else {
                sb2 = new StringBuilder();
                sb2.append("(");
                i12 = 13;
                i10 = 17;
            }
            k10 = k(i12, i10);
        } else {
            sb2 = new StringBuilder();
            sb2.append("(");
            i10 = 7;
            k10 = k(i12, i10);
        }
        sb2.append(k10);
        sb2.append(")");
        return sb2.toString();
    }

    public LiveData<List<String>> i() {
        return this.f76212f.w0();
    }

    public LiveData<Boolean> j() {
        return this.f76212f.x0();
    }

    public LiveData<Map<String, Map<EnumTMPParentalControlFilterLevel, List<b>>>> l() {
        return r0.b(this.f76212f.t0(), new a(this));
    }

    public LiveData<Boolean> m() {
        return this.f76211e;
    }

    public int n(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        int i10 = a.f76213a[enumTMPParentalControlFilterLevel.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? R.string.parent_control_filter_item_adult : R.string.parent_control_filter_item_teen : R.string.parent_control_tm_filter_level_pre_teen_title : R.string.parent_control_filter_item_tyke;
    }

    public int o() {
        return this.f76212f.n0();
    }

    public void p(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, Map<EnumTMPParentalControlFilterLevel, List<b>> map, Map<EnumTMPParentalControlFilterLevel, List<b>> map2, List<String> list) {
        if (enumTMPParentalControlFilterLevel != null && map != null && map2 != null) {
            List<b> list2 = map.get(enumTMPParentalControlFilterLevel);
            List list3 = map2.get(enumTMPParentalControlFilterLevel);
            ArrayList arrayList = new ArrayList();
            if (list2 != null) {
                for (b c10 : list2) {
                    arrayList.add(new b(c10.c(), false));
                }
                list2.clear();
                for (String next : list) {
                    list2.add(new b(next, true));
                    w(arrayList, next);
                }
            }
            if (list3 != null) {
                for (String w10 : list) {
                    w(list3, w10);
                }
                list3.addAll(arrayList);
            }
        }
    }

    public Map<String, Map<EnumTMPParentalControlFilterLevel, List<b>>> r(Map<EnumTMPParentalControlFilterLevel, DefaultFilterLevelDetailBean> map) {
        Map<EnumTMPParentalControlFilterLevel, DefaultFilterLevelDetailBean> map2 = map;
        HashMap hashMap = new HashMap(4);
        if (map2 != null && !map.isEmpty()) {
            EnumMap enumMap = new EnumMap(map2);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
            ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
            for (EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel : enumMap.keySet()) {
                DefaultFilterLevelDetailBean defaultFilterLevelDetailBean = (DefaultFilterLevelDetailBean) enumMap.get(enumTMPParentalControlFilterLevel);
                if (defaultFilterLevelDetailBean != null) {
                    Map<String, EnumTMPBlockStatus> categoriesStatusMap = defaultFilterLevelDetailBean.getCategoriesStatusMap();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry next : categoriesStatusMap.entrySet()) {
                        String str = (String) next.getKey();
                        if (EnumTMPBlockStatus.BLOCKED == ((EnumTMPBlockStatus) next.getValue())) {
                            arrayList.add(new b(str, true));
                        } else {
                            arrayList2.add(new b(str, false));
                        }
                    }
                    concurrentHashMap.put(enumTMPParentalControlFilterLevel, arrayList);
                    concurrentHashMap2.put(enumTMPParentalControlFilterLevel, arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    for (String bVar : defaultFilterLevelDetailBean.getWebsiteList()) {
                        arrayList3.add(new b(bVar, true, true));
                    }
                    concurrentHashMap3.put(enumTMPParentalControlFilterLevel, arrayList3);
                }
            }
            q(EnumTMPParentalControlFilterLevel.TYKE, concurrentHashMap, concurrentHashMap2, concurrentHashMap4);
            q(EnumTMPParentalControlFilterLevel.PRE_TEEN, concurrentHashMap, concurrentHashMap2, concurrentHashMap4);
            q(EnumTMPParentalControlFilterLevel.TEEN, concurrentHashMap, concurrentHashMap2, concurrentHashMap4);
            hashMap.put(f76207g, concurrentHashMap);
            hashMap.put(f76208h, concurrentHashMap2);
            hashMap.put(f76209i, concurrentHashMap3);
            hashMap.put(f76210j, concurrentHashMap4);
        }
        return hashMap;
    }

    public boolean t(String str, EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, List<String> list) {
        OwnerBean ownerBean;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Iterator<OwnerBean> it2 = this.f76212f.y0().iterator();
        while (true) {
            if (!it2.hasNext()) {
                ownerBean = null;
                break;
            }
            ownerBean = it2.next();
            if (str.equals(ownerBean.getOwnerId())) {
                break;
            }
        }
        if (ownerBean == null || ownerBean.getFilterLevel() != enumTMPParentalControlFilterLevel) {
            return true;
        }
        if (ownerBean.getFilterLevelDetailBean() != null) {
            return s(ownerBean.getFilterLevelDetailBean().getCategoryList(), list);
        }
        return false;
    }

    public void x(OwnerBean ownerBean) {
        this.f76212f.V1(ownerBean.getOwnerId(), ownerBean.getFilterLevel(), ownerBean.getFilterLevelDetailBean().getCategoryList(), ownerBean.getFilterLevelDetailBean().getWebsiteList()).M(new b(this, ownerBean)).O(new c(this, ownerBean)).N0(io.reactivex.schedulers.b.d()).J0();
    }
}
