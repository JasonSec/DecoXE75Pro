package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import android.app.Application;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firmware.viewmodel.a0;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.CategoryEnum;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.FilterLevelDetailBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ol.g;
import org.jetbrains.annotations.NotNull;

public class f0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d0<List<ClientBean>> f76220e;

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76221f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f76222g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<OwnerBean> f76223h = new SingleLiveEvent2<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76224i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f76225j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f76226k = new SingleLiveEvent2<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76227l = new SingleLiveEvent2<>();

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76228m = new SingleLiveEvent2<>();

    /* renamed from: n  reason: collision with root package name */
    private final u0 f76229n;

    /* renamed from: o  reason: collision with root package name */
    private final k0 f76230o;

    /* renamed from: p  reason: collision with root package name */
    private final q4.a f76231p;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f76232a;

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
                f76232a = r0
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TYKE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f76232a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.PRE_TEEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f76232a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TEEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f76232a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.ADULT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0.a.<clinit>():void");
        }
    }

    public f0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<ClientBean>> d0Var = new d0<>();
        this.f76220e = d0Var;
        u0 u0Var = (u0) t.a(this.f60585c, u0.class);
        this.f76229n = u0Var;
        u0Var.d2();
        k0 k0Var = (k0) t.a(this.f60585c, k0.class);
        this.f76230o = k0Var;
        this.f76231p = ClientModule.f72455a.a(this.f60585c);
        d0Var.r(k0Var.m0(), new c0(this));
    }

    private List<String> A(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        CategoryEnum categoryEnum;
        ArrayList arrayList = new ArrayList();
        int i10 = a.f76232a[enumTMPParentalControlFilterLevel.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                categoryEnum = CategoryEnum.SOCIAL_NETWORK;
            }
            return arrayList;
        }
        arrayList.add(CategoryEnum.ONLINE_COMMUNICATIONS.getName());
        arrayList.add(CategoryEnum.DOWNLOAD.getName());
        arrayList.add(CategoryEnum.PAY_TO_SURF.getName());
        arrayList.add(CategoryEnum.GAMES.getName());
        arrayList.add(CategoryEnum.SOCIAL_NETWORK.getName());
        categoryEnum = CategoryEnum.MEDIA;
        arrayList.add(categoryEnum.getName());
        return arrayList;
    }

    private void A0(OwnerBean ownerBean, String str, Integer num, boolean z10) {
        p.t().j3(ownerBean, this.f60585c.n4(), str, num, z10);
    }

    private ClientBean F(List<String> list, List<ClientBean> list2, List<ClientBean> list3) {
        List list4;
        HashMap hashMap = new HashMap();
        for (ClientBean next : list2) {
            List list5 = (List) hashMap.get(next.getName());
            if (list5 == null) {
                list5 = new ArrayList();
            }
            list5.add(next);
            hashMap.put(next.getName(), list5);
        }
        HashMap hashMap2 = new HashMap();
        for (ClientBean next2 : list3) {
            hashMap2.put(next2.getMac(), next2);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            ClientBean clientBean = (ClientBean) hashMap2.get(list.get(size));
            if (clientBean != null && (list4 = (List) hashMap.get(clientBean.getName())) != null && !list4.isEmpty()) {
                return clientBean;
            }
        }
        return null;
    }

    private BedTimeBean K() {
        BedTimeBean bedTimeBean = new BedTimeBean();
        bedTimeBean.setSetupSchoolNightBedTime(false);
        bedTimeBean.setSetupWeekendNightBedTime(false);
        bedTimeBean.setSchoolNightTimeToSleep(1320);
        bedTimeBean.setSchoolNightTimeToWeekUp(420);
        bedTimeBean.setWeekendNightTimeToSleep(1320);
        bedTimeBean.setWeekendNightTimeToWeekUp(420);
        return bedTimeBean;
    }

    private TimeLimitBean V() {
        TimeLimitBean timeLimitBean = new TimeLimitBean();
        timeLimitBean.setWeekendLimitTime(false);
        timeLimitBean.setWorkdayLimitTime(false);
        timeLimitBean.setWeekendDailyTime(120);
        timeLimitBean.setWorkdayDailyTime(120);
        return timeLimitBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(OwnerBean ownerBean, String str, Integer num, OwnerBean ownerBean2) throws Exception {
        this.f76222g.n(0);
        if (!(ownerBean2 == null || ownerBean2.getOwnerId() == null)) {
            this.f76223h.n(ownerBean2);
            this.f76230o.B2(ownerBean2.getOwnerId(), ownerBean2.getClientBean());
        }
        A0(ownerBean, str, num, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(OwnerBean ownerBean, String str, Integer num, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f76222g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f76222g.n(1);
        }
        A0(ownerBean, str, num, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(ClientListResult clientListResult) throws Exception {
        this.f76225j.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0() throws Exception {
        this.f76230o.l0().doOnNext(new b0(this)).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f76225j.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f76225j.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(b bVar) throws Exception {
        this.f76221f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0() throws Exception {
        this.f76221f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Throwable th2) throws Exception {
        this.f76221f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f76220e.n(this.f76230o.e0(this.f76229n.V0()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0() throws Exception {
        this.f76224i.n(Boolean.TRUE);
        p.t().i3(true, N());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        this.f76224i.n(Boolean.FALSE);
        p.t().i3(false, N());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(Uri uri, File file) throws Exception {
        f7.a.b(file, f7.a.a(getApplication(), uri, (Matrix) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0() throws Exception {
        this.f76226k.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(File file) throws Exception {
        f7.a.b(file, f7.a.c(getApplication(), file));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        this.f76226k.n(null);
    }

    public ClientSampleModel B(String str) {
        return this.f76231p.m(str);
    }

    public void B0(Uri uri, File file) {
        io.reactivex.a.V(new p(this, uri, file)).M(new w(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public String C(String str) {
        return this.f76229n.r0(str);
    }

    public void C0(File file) {
        io.reactivex.a.V(new z(this, file)).N0(io.reactivex.schedulers.b.d()).M(new a0(this)).J0();
    }

    public void D() {
        z<Boolean> A0 = this.f76230o.A0();
        SingleLiveEvent2<Boolean> singleLiveEvent2 = this.f76228m;
        Objects.requireNonNull(singleLiveEvent2);
        A0.subscribe((g<? super Boolean>) new a0(singleLiveEvent2));
    }

    public List<ClientBean> E() {
        return this.f76230o.e0(this.f76229n.V0());
    }

    public List<OwnerBean> G() {
        return this.f76229n.y0();
    }

    public LiveData<Integer> H() {
        return this.f76225j;
    }

    public LiveData<Boolean> I() {
        return this.f76221f;
    }

    public OwnerBean J(ProfileBasicInfoBean profileBasicInfoBean) {
        EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel;
        OwnerBean ownerBean = new OwnerBean();
        ownerBean.setOwnerId((String) null);
        ownerBean.setName(profileBasicInfoBean.getProfileName());
        ownerBean.setInternetBlock(false);
        ownerBean.setInsightTimes(0);
        ownerBean.setWorkday(31);
        ownerBean.setWeekend(96);
        ownerBean.setEnableWorkday(true);
        ownerBean.setEnableWeekend(true);
        ownerBean.setBedTimeBean(K());
        ownerBean.setTimeLimitBean(V());
        FilterLevelDetailBean filterLevelDetailBean = new FilterLevelDetailBean();
        int intValue = profileBasicInfoBean.getAgeWheelPosition().intValue();
        if (intValue == 0) {
            enumTMPParentalControlFilterLevel = EnumTMPParentalControlFilterLevel.TYKE;
        } else if (intValue == 1) {
            enumTMPParentalControlFilterLevel = EnumTMPParentalControlFilterLevel.PRE_TEEN;
        } else if (intValue != 2) {
            ownerBean.setFilterLevel(EnumTMPParentalControlFilterLevel.ADULT);
            filterLevelDetailBean.setWebsiteList(new ArrayList());
            ownerBean.setFilterLevelDetailBean(filterLevelDetailBean);
            return ownerBean;
        } else {
            enumTMPParentalControlFilterLevel = EnumTMPParentalControlFilterLevel.TEEN;
        }
        ownerBean.setFilterLevel(enumTMPParentalControlFilterLevel);
        filterLevelDetailBean.setCategoryList(A(enumTMPParentalControlFilterLevel));
        filterLevelDetailBean.setWebsiteList(new ArrayList());
        ownerBean.setFilterLevelDetailBean(filterLevelDetailBean);
        return ownerBean;
    }

    public int L() {
        return 16;
    }

    public LiveData<OwnerBean> M() {
        return this.f76229n.q0();
    }

    public String N() {
        return (this.f60585c.e4() || this.f60585c.d4()) ? "homecare_advanced" : this.f60585c.m4() ? "homecare" : "tm";
    }

    public List<ClientBean> O(String str, List<ClientBean> list) {
        ArrayList arrayList = new ArrayList();
        ClientBean clientBean = null;
        for (ClientBean next : list) {
            if (next.getMac().equals(str)) {
                clientBean = next;
            } else {
                arrayList.add(next);
            }
        }
        if (clientBean != null) {
            arrayList.add(0, clientBean);
        }
        return arrayList;
    }

    public LiveData<Boolean> P() {
        return this.f76227l;
    }

    public LiveData<Boolean> Q() {
        return this.f76228m;
    }

    public void R() {
        z<Boolean> subscribeOn = this.f76230o.i1().subscribeOn(io.reactivex.schedulers.b.d());
        SingleLiveEvent2<Boolean> singleLiveEvent2 = this.f76227l;
        Objects.requireNonNull(singleLiveEvent2);
        subscribeOn.doOnNext(new a0(singleLiveEvent2)).subscribe();
    }

    public LiveData<Boolean> S() {
        return this.f76224i;
    }

    public List<String> T(OwnerBean ownerBean) {
        return this.f76229n.N0(ownerBean);
    }

    public ClientBean U(List<String> list, List<ClientBean> list2, ClientBean clientBean, List<ClientBean> list3) {
        ClientBean clientBean2;
        Iterator<ClientBean> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                clientBean2 = null;
                break;
            }
            clientBean2 = it2.next();
            if (Objects.equals(clientBean2.getName(), clientBean.getName())) {
                break;
            }
        }
        if (clientBean2 == null) {
            clientBean2 = F(list, list2, list3);
        }
        return clientBean2 == null ? list2.get(0) : clientBean2;
    }

    public LiveData<Void> W() {
        return this.f76226k;
    }

    public boolean X(ProfileBasicInfoBean profileBasicInfoBean, ProfileBasicInfoBean profileBasicInfoBean2) {
        if (profileBasicInfoBean.getProfileName() != null && profileBasicInfoBean2.getProfileName() != null && !profileBasicInfoBean.getProfileName().equals(profileBasicInfoBean2.getProfileName())) {
            return true;
        }
        if (profileBasicInfoBean.getAgeWheelPosition() == null || profileBasicInfoBean2.getAgeWheelPosition() == null || profileBasicInfoBean.getAgeWheelPosition().equals(profileBasicInfoBean2.getAgeWheelPosition())) {
            return (profileBasicInfoBean.getAvatarType() == null || profileBasicInfoBean2.getAvatarType() == null || profileBasicInfoBean.getAvatarType().equals(profileBasicInfoBean2.getAvatarType())) ? false : true;
        }
        return true;
    }

    public boolean Y() {
        return this.f60585c.O6(2);
    }

    public boolean Z(OwnerBean ownerBean) {
        this.f76229n.h0(ownerBean, getApplication().getApplicationContext().getString(R.string.unknown_client_name));
        return this.f76229n.f0(ownerBean);
    }

    public boolean isFirstTimeApplyCameraPermission() {
        return this.f76229n.U0();
    }

    public void q0(String str, List<OwnerClientBean> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.add(this.f76229n.a0(str, list));
        }
        if (!list2.isEmpty()) {
            arrayList.add(this.f76229n.c2(str, list2));
        }
        io.reactivex.a.m0(arrayList).M(new x(this)).O(new y(this)).J0();
    }

    public void r0(String str, String str2) {
        this.f76229n.W1(str, str2).R(new r(this)).M(new s(this)).O(new t(this)).J0();
    }

    public void s(OwnerBean ownerBean, String str, Integer num) {
        this.f76229n.Z(ownerBean).doOnNext(new d0(this, ownerBean, str, num)).doOnComplete(new e0()).doOnError(new q(this, ownerBean, str, num)).subscribe();
    }

    public void s0(String str) {
        this.f76229n.G0(str).subscribe();
    }

    public void setCameraPermissionApply() {
        this.f76229n.g2();
    }

    public LiveData<Integer> t() {
        return this.f76222g;
    }

    public void t0(String str) {
        this.f76229n.b2(str).M(new u(this)).O(new v(this)).J0();
    }

    public List<ClientBean> u(List<OwnerClientBean> list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList<ClientBean> arrayList = new ArrayList<>(E());
        ArrayList arrayList2 = new ArrayList();
        for (ClientBean clientBean : arrayList) {
            for (OwnerClientBean next : list) {
                if (clientBean.getMac() != null && clientBean.getMac().equalsIgnoreCase(next.getMacAddress())) {
                    arrayList2.add(clientBean);
                }
            }
        }
        return arrayList2;
    }

    public void u0(String str, String str2) {
        this.f76229n.e2(str, str2);
    }

    public List<ClientBean> v(List<ClientBean> list, ClientBean clientBean) {
        if (com.tplink.tpm5.util.extensions.b.M(clientBean, getApplication().getApplicationContext())) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : list) {
            if (clientBean.getName().equals(next.getName())) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() <= 1) {
            return new ArrayList();
        }
        q7.w(arrayList);
        return arrayList;
    }

    public void v0(String str, int i10) {
        this.f76229n.f2(str, i10);
    }

    public List<ClientBean> w(List<String> list, List<ClientBean> list2) {
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : list2) {
            if (!com.tplink.tpm5.util.extensions.b.M(next, getApplication().getApplicationContext()) && list.contains(next.getMac()) && !arrayList.contains(next.getName())) {
                arrayList.add(next.getName());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ClientBean next2 : list2) {
            if (arrayList.contains(next2.getName()) && !list.contains(next2.getMac())) {
                arrayList2.add(next2);
            }
        }
        return arrayList2;
    }

    public void w0(String str, String str2) {
        this.f76229n.h2(str, str2);
    }

    public String x(String str) {
        return this.f76229n.j0(str);
    }

    public void x0() {
        this.f76230o.p2();
    }

    public LiveData<OwnerBean> y() {
        return this.f76223h;
    }

    public void y0(OwnerBean ownerBean) {
        this.f76229n.P0(ownerBean);
    }

    public int z(String str) {
        return this.f76229n.l0(str);
    }

    public void z0() {
        this.f76230o.v2();
    }
}
