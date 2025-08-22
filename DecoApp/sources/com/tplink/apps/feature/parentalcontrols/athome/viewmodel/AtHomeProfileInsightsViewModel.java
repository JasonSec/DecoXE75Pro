package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientUsages;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedApp;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.athome.model.h;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.bean.f;
import com.tplink.apps.feature.parentalcontrols.athome.utils.e;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Pair;
import pd.a;
import q4.d;

@HiltViewModel
public class AtHomeProfileInsightsViewModel extends AtHomeProfileDetailViewModel {
    public static final Long X = -999L;
    protected final f0<ProfileInsights> I = new f0<>();
    protected final f0<ProfileInsights> J = new f0<>();
    protected final f0<ProfileInsights> K = new f0<>();
    private final SingleLiveEvent2<Float> L = new SingleLiveEvent2<>();
    private final f0<ProfileDpiAppUsages> M = new f0<>();
    private final f0<ProfileDpiClientUsages> P = new f0<>();
    private final SingleLiveEvent2<Boolean> Q = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<Boolean> S = new SingleLiveEvent2<>();
    private final com.tplink.apps.data.parentalcontrols.athome.repository.f0 W;

    @Inject
    public AtHomeProfileInsightsViewModel(@NonNull m0 m0Var, com.tplink.apps.data.parentalcontrols.athome.repository.f0 f0Var, d dVar) {
        super(m0Var, f0Var, dVar);
        this.W = f0Var;
        L2();
    }

    private List<f> A4(List<ProfileInsightDpiUsedApp> list) {
        ArrayList arrayList = new ArrayList();
        for (ProfileInsightDpiUsedApp next : list) {
            ProfileAppMetadata i22 = i2(next.getAppId());
            if (i22 != null && !Objects.equals(String.valueOf(1), i22.getCategoryId())) {
                if (TextUtils.isEmpty(next.getAppName())) {
                    next.setAppName(i22.getAppName());
                }
                arrayList.add(new f(next, i22.getAppIcon(), i22.getLocalizeAppNameMap()));
            }
        }
        Collections.sort(arrayList, new d1(this));
        return arrayList;
    }

    private ProfileInsightDpiUsedApp D5(List<ProfileInsightWebsite> list, Context context) {
        int i10 = 0;
        if (list != null) {
            for (ProfileInsightWebsite spendTime : list) {
                i10 += spendTime.getSpendTime();
            }
        }
        ProfileInsightDpiUsedApp profileInsightDpiUsedApp = new ProfileInsightDpiUsedApp();
        profileInsightDpiUsedApp.setAppId(DpiMostUsedFragment.M);
        profileInsightDpiUsedApp.setAppName(context.getString(c.k.parent_control_filter_website));
        profileInsightDpiUsedApp.setElapsedTime(i10);
        return profileInsightDpiUsedApp;
    }

    /* access modifiers changed from: private */
    public void E5(ProfileInsights profileInsights) {
        if (profileInsights.getClientElapsedTimeList() != null && !profileInsights.getClientElapsedTimeList().isEmpty()) {
            for (ProfileInsightDpiUsedClient next : profileInsights.getClientElapsedTimeList()) {
                String r10 = this.f37439d.r(next.getClientId());
                if (r10 != null) {
                    next.setClientName(r10);
                }
            }
        }
    }

    private void L4(String str) {
        z<ProfileInsights> b12 = this.W.b1(str);
        f0<ProfileInsights> f0Var = this.I;
        Objects.requireNonNull(f0Var);
        b12.doOnNext(new l1(f0Var)).doOnError(new o1(this)).subscribe();
    }

    private void M4(String str, Date date) {
        z<ProfileInsights> t10 = this.W.t(str, date);
        f0<ProfileInsights> f0Var = this.I;
        Objects.requireNonNull(f0Var);
        t10.doOnNext(new l1(f0Var)).doOnError(new m1(this)).subscribe();
    }

    private boolean c5(String str) {
        if (str == null) {
            return false;
        }
        return String.valueOf(0).equals(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int i5(ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory, ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory2) {
        if (c5(profileInsightDpiUsedAppCategory.getCategoryId()) || c5(profileInsightDpiUsedAppCategory2.getCategoryId())) {
            if (!c5(profileInsightDpiUsedAppCategory.getCategoryId())) {
                return -1;
            }
            if (!c5(profileInsightDpiUsedAppCategory2.getCategoryId())) {
                return 1;
            }
        }
        return Integer.compare(profileInsightDpiUsedAppCategory2.getElapsedTime(), profileInsightDpiUsedAppCategory.getElapsedTime());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int j5(f fVar, f fVar2) {
        String l22 = l2(fVar.g().getAppId());
        String l23 = l2(fVar2.g().getAppId());
        if (c5(l22) || c5(l23)) {
            if (!c5(l22)) {
                return -1;
            }
            if (!c5(l23)) {
                return 1;
            }
        }
        return Integer.compare(fVar2.g().getElapsedTime(), fVar.g().getElapsedTime());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k5(Throwable th2) throws Exception {
        this.P.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l5(Throwable th2) throws Exception {
        this.M.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m5(Throwable th2) throws Exception {
        this.I.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n5(Throwable th2) throws Exception {
        this.I.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o5(Throwable th2) throws Exception {
        this.I.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p5(Throwable th2) throws Exception {
        this.K.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q5(Throwable th2) throws Exception {
        this.P.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r5(Throwable th2) throws Exception {
        this.M.n(null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Long s5(Pair pair) {
        if (pair == null) {
            return null;
        }
        return Boolean.FALSE.equals(pair.getFirst()) ? X : (Long) pair.getSecond();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t5(Throwable th2) throws Exception {
        this.J.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u5(Throwable th2) throws Exception {
        this.J.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v5(Throwable th2) throws Exception {
        this.P.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w5(Throwable th2) throws Exception {
        this.M.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y5() throws Exception {
        this.Q.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z5(Throwable th2) throws Exception {
        this.Q.n(Boolean.FALSE);
    }

    public void A5(String str) {
        this.W.a1(str).N0(b.d()).L0(new j1(this), new k1(this));
    }

    public void B4(String str) {
        this.W.s(str).subscribe();
    }

    public void B5(String str, Long l10) {
        this.W.u0(str, l10);
    }

    public LiveData<h> C4() {
        return this.W.R0();
    }

    public void C5(Float f10) {
        this.L.n(f10);
    }

    public void D4(String str, Date date) {
        date.setTime(b7.b.t0(date.getTime()));
        z<ProfileDpiClientUsages> r10 = this.W.r(str, date);
        f0<ProfileDpiClientUsages> f0Var = this.P;
        Objects.requireNonNull(f0Var);
        r10.subscribe(new b1(f0Var), new f1(this));
    }

    public void E4(String str, Integer num, Integer num2, Date date) {
        date.setTime(b7.b.t0(date.getTime()));
        z<ProfileDpiAppUsages> a02 = this.W.a0(str, num, num2, date);
        f0<ProfileDpiAppUsages> f0Var = this.M;
        Objects.requireNonNull(f0Var);
        a02.subscribe(new q1(f0Var), new r1(this));
    }

    public void F4(String str, Date date, boolean z10) {
        date.setTime(b7.b.t0(date.getTime()));
        if (z10) {
            z<ProfileInsights> doOnNext = this.W.u(str, date).doOnNext(new u1(this));
            f0<ProfileInsights> f0Var = this.I;
            Objects.requireNonNull(f0Var);
            doOnNext.subscribe(new l1(f0Var), new e1(this));
        } else if (!e5() || a.b(date, new Date()) > 6) {
            L4(str);
        } else {
            M4(str, date);
        }
    }

    public LiveData<ProfileInsights> G4() {
        return this.I;
    }

    public LiveData<ProfileDpiClientUsages> H4() {
        return this.P;
    }

    public LiveData<ProfileDpiAppUsages> I4() {
        return this.M;
    }

    public LiveData<Boolean> J4() {
        return this.S;
    }

    public ProfileInsights K4(String str) {
        f0<ProfileInsights> f0Var;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -829265807:
                if (str.equals(AtHomeInsightsModeFragment.X)) {
                    c10 = 0;
                    break;
                }
                break;
            case 63133119:
                if (str.equals(AtHomeInsightsModeFragment.Y)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1948198421:
                if (str.equals(AtHomeInsightsModeFragment.Z)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                f0Var = this.I;
                break;
            case 1:
                f0Var = this.J;
                break;
            case 2:
                f0Var = this.K;
                break;
            default:
                return null;
        }
        return f0Var.f();
    }

    public void N4(String str) {
        this.W.m(str).subscribe();
    }

    public void O4(String str, Date date, Date date2) {
        z<ProfileInsights> doOnNext = this.W.m1(str, date, date2).doOnNext(new u1(this));
        f0<ProfileInsights> f0Var = this.K;
        Objects.requireNonNull(f0Var);
        doOnNext.subscribe(new l1(f0Var), new h1(this));
    }

    public LiveData<ProfileInsights> P4() {
        return this.K;
    }

    public void Q4(String str, Date date, Date date2) {
        z<ProfileDpiClientUsages> Y0 = this.W.Y0(str, date, date2);
        f0<ProfileDpiClientUsages> f0Var = this.P;
        Objects.requireNonNull(f0Var);
        Y0.subscribe(new b1(f0Var), new c1(this));
    }

    public void R4(String str, Integer num, Integer num2, Date date, Date date2) {
        z<ProfileDpiAppUsages> V0 = this.W.V0(str, num, num2, date, date2);
        f0<ProfileDpiAppUsages> f0Var = this.M;
        Objects.requireNonNull(f0Var);
        V0.subscribe(new q1(f0Var), new t1(this));
    }

    public LiveData<Boolean> S4() {
        return this.Q;
    }

    public LiveData<Long> T4() {
        return r0.b(this.W.M(), new i1());
    }

    public void U4(String str) {
        this.W.l(str);
    }

    public LiveData<Float> V4() {
        return this.L;
    }

    public void W4(String str, Date date, Date date2) {
        date.setTime(b7.b.t0(date.getTime()));
        date2.setTime(b7.b.t0(date2.getTime()));
        z<ProfileInsights> doOnNext = this.W.o(str, date, date2).doOnNext(new u1(this));
        f0<ProfileInsights> f0Var = this.J;
        Objects.requireNonNull(f0Var);
        doOnNext.subscribe(new l1(f0Var), new n1(this));
    }

    public void X4(String str) {
        z<ProfileInsights> doOnNext = this.W.h1(str).doOnNext(new u1(this));
        f0<ProfileInsights> f0Var = this.J;
        Objects.requireNonNull(f0Var);
        doOnNext.subscribe(new l1(f0Var), new v1(this));
    }

    public LiveData<ProfileInsights> Y4() {
        return this.J;
    }

    public void Z4(String str, Date date, Date date2) {
        date.setTime(b7.b.t0(date.getTime()));
        date2.setTime(b7.b.t0(date2.getTime()));
        z<ProfileDpiClientUsages> E = this.W.E(str, date, date2);
        f0<ProfileDpiClientUsages> f0Var = this.P;
        Objects.requireNonNull(f0Var);
        E.subscribe(new b1(f0Var), new g1(this));
    }

    public void a5(String str, Integer num, Integer num2, Date date, Date date2) {
        date.setTime(b7.b.t0(date.getTime()));
        date2.setTime(b7.b.t0(date2.getTime()));
        z<ProfileDpiAppUsages> v12 = this.W.v1(str, num, num2, date, date2);
        f0<ProfileDpiAppUsages> f0Var = this.M;
        Objects.requireNonNull(f0Var);
        v12.subscribe(new q1(f0Var), new s1(this));
    }

    public void b5(Context context) {
        io.reactivex.a.V(new a1(context)).N0(b.d()).J0();
    }

    public boolean d5() {
        return this.W.z1();
    }

    public boolean e5() {
        return this.W.N0();
    }

    public boolean f5() {
        return this.W.n();
    }

    public boolean g5(Long l10, int i10) {
        if (X.equals(l10)) {
            return false;
        }
        if (l10 == null || l10.longValue() <= -1) {
            return true;
        }
        Date date = new Date(l10.longValue());
        Date date2 = new Date(System.currentTimeMillis());
        Calendar instance = Calendar.getInstance();
        instance.set(2, i10 - 2);
        instance.set(5, 1);
        return a.b(date, date2) >= ((long) instance.getActualMaximum(5));
    }

    public boolean h5() {
        return !this.f37438c.o0();
    }

    public List<com.tplink.apps.feature.parentalcontrols.athome.bean.b> u4(String str, List<ProfileInsightDpiUsedClient> list) {
        ArrayList arrayList = new ArrayList();
        List<ClientSampleModel> d10 = this.f37439d.d(str);
        HashMap hashMap = new HashMap();
        for (ClientSampleModel next : d10) {
            hashMap.put(next.T(), next);
        }
        for (ProfileInsightDpiUsedClient next2 : list) {
            arrayList.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.b(next2, (ClientSampleModel) hashMap.get(next2.getClientId())));
        }
        return arrayList;
    }

    public List<com.tplink.apps.feature.parentalcontrols.athome.bean.b> v4(List<ProfileInsightDpiUsedClient> list) {
        ArrayList arrayList = new ArrayList();
        List<ClientSampleModel> e22 = e2();
        HashMap hashMap = new HashMap();
        for (ClientSampleModel next : e22) {
            hashMap.put(next.T(), next);
        }
        for (ProfileInsightDpiUsedClient next2 : list) {
            arrayList.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.b(next2, (ClientSampleModel) hashMap.get(next2.getClientId())));
        }
        return arrayList;
    }

    public List<ProfileInsightDpiUsedAppCategory> w4(ProfileInsights profileInsights, Context context) {
        if (profileInsights == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        if (profileInsights.getMostUsedCategoryList() != null) {
            for (ProfileInsightDpiUsedAppCategory next : profileInsights.getMostUsedCategoryList()) {
                if (TextUtils.isEmpty(next.getCategoryName())) {
                    next.setCategoryName(context.getString(e.d(next.getCategoryId())));
                }
                if (!Objects.equals(String.valueOf(1), next.getCategoryId())) {
                    arrayList.add(next);
                }
            }
        }
        Collections.sort(arrayList, new p1(this));
        return arrayList;
    }

    public List<f> x4(ProfileInsights profileInsights) {
        ArrayList arrayList = new ArrayList();
        if (!(profileInsights == null || profileInsights.getMostUsedAppList() == null)) {
            arrayList.addAll(A4(profileInsights.getMostUsedAppList()));
        }
        return arrayList;
    }

    public void y4(String str) {
        z<Boolean> o12 = this.W.o1(str);
        SingleLiveEvent2<Boolean> singleLiveEvent2 = this.S;
        Objects.requireNonNull(singleLiveEvent2);
        o12.doOnNext(new x(singleLiveEvent2)).subscribe();
    }

    public void z4(String str) {
        this.W.g1(str);
    }
}
