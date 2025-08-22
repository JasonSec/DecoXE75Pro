package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsights;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.nbu.bean.kidshield.MessagePushBean;
import com.tplink.nbu.bean.kidshield.PairTokenCheckResult;
import com.tplink.nbu.bean.kidshield.ParentApprovalParams;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.ProfilePairResult;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import com.tplink.nbu.exception.NbuCloudException;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

@HiltViewModel
public class OnTheGoProfileViewModel extends a {

    /* renamed from: n  reason: collision with root package name */
    private static final int f38117n = 3600000;

    /* renamed from: f  reason: collision with root package name */
    private final f0<List<ProfileInsights>> f38118f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<ProfilePairResult> f38119g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f38120h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<ProfileDetailBean> f38121i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f38122j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private b f38123k = null;

    /* renamed from: l  reason: collision with root package name */
    private b f38124l = null;

    /* renamed from: m  reason: collision with root package name */
    private ProfilePairResult f38125m;

    @Inject
    public OnTheGoProfileViewModel(@NonNull m0 m0Var, v0 v0Var) {
        super(m0Var, v0Var);
    }

    private void S(Date date, List<String> list) {
        z<List<ProfileInsights>> l10 = this.f38128c.l(list, date);
        f0<List<ProfileInsights>> f0Var = this.f38118f;
        Objects.requireNonNull(f0Var);
        l10.subscribe(new g0(f0Var), new n0(this));
    }

    private long T() {
        ProfilePairResult profilePairResult = this.f38125m;
        if (profilePairResult == null) {
            return 3600000;
        }
        return (long) profilePairResult.getExpireTime();
    }

    private void a0() {
        u0();
        this.f38123k = Y().repeatWhen(new r0()).subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(PairTokenCheckResult pairTokenCheckResult) throws Exception {
        this.f38120h.n(Boolean.TRUE);
        X(pairTokenCheckResult.getProfileId(), pairTokenCheckResult.getTerminalId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        this.f38120h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0() throws Exception {
        this.f38120h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 i0(z zVar) throws Exception {
        return zVar.delay(T(), TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(ProfilePairResult profilePairResult) throws Exception {
        this.f38125m = profilePairResult;
        this.f38119g.n(profilePairResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(Throwable th2) throws Exception {
        this.f38119g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        this.f38118f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(String str, String str2, ProfileDetailBean profileDetailBean) throws Exception {
        profileDetailBean.getProfileInfo().setProfileId(str);
        profileDetailBean.getTerminalInfo().setTerminalId(str2);
        this.f38121i.n(profileDetailBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(Throwable th2) throws Exception {
        this.f38121i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ProfileSummaryBean profileSummaryBean = (ProfileSummaryBean) it2.next();
            if (!"UNDONE".equals(profileSummaryBean.getTerminalStatus()) && !TerminalInfoBean.TerminalStatus.EXPIRED.equals(profileSummaryBean.getTerminalStatus())) {
                arrayList.add(profileSummaryBean.getProfileId());
            }
        }
        S(new Date(), arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0() throws Exception {
        this.f38122j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(Throwable th2) throws Exception {
        this.f38122j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean s0(Throwable th2) throws Exception {
        if (th2 instanceof NbuCloudException) {
            NbuCloudException nbuCloudException = (NbuCloudException) th2;
            if (nbuCloudException.getErrorCode() == -16017 || nbuCloudException.getErrorCode() == -16022) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(b bVar) throws Exception {
        this.f38122j.n(null);
    }

    public void M(String str, String str2) {
        if (str != null) {
            X(str, str2);
            return;
        }
        ProfilePairResult profilePairResult = this.f38125m;
        (profilePairResult != null ? this.f38128c.C(profilePairResult.getPairingToken()).doOnNext(new v0(this)).doOnError(new h0(this)) : z.timer(2, TimeUnit.SECONDS).doOnComplete(new i0(this))).subscribe();
    }

    public void N() {
        if (this.f38125m != null) {
            this.f38125m = null;
        }
    }

    public void O(String str) {
        v0();
        this.f38124l = this.f38128c.r(str).repeatWhen(new o0(this)).doOnNext(new p0(this)).doOnError(new q0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<Boolean> P() {
        return this.f38120h;
    }

    public LiveData<ProfileDetailBean> Q() {
        return this.f38121i;
    }

    public int R() {
        return this.f38128c.D();
    }

    public LiveData<List<ProfileInsights>> U() {
        return this.f38118f;
    }

    public LiveData<ProfilePairResult> V() {
        return this.f38119g;
    }

    public LiveData<Boolean> W() {
        return this.f38122j;
    }

    public void X(String str, String str2) {
        this.f38128c.B(str, str2).subscribe(new t0(this, str, str2), new u0(this));
    }

    public z<List<ProfileSummaryBean>> Y() {
        return this.f38128c.m().doOnNext(new s0(this));
    }

    public LiveData<List<ProfileSummaryBean>> Z() {
        return this.f38128c.K();
    }

    public LiveData<ServiceVersionInfo> b0() {
        return this.f38128c.d();
    }

    public void c0(MessagePushBean.TimeMessageData timeMessageData, boolean z10) {
        ParentApprovalParams parentApprovalParams = new ParentApprovalParams();
        parentApprovalParams.setApplicationId(timeMessageData.getApplicationId());
        parentApprovalParams.setApproved(Boolean.valueOf(z10));
        this.f38128c.b(parentApprovalParams).t0(new j0()).R(new k0(this)).M(new l0(this)).O(new m0(this)).J0();
    }

    public boolean d0() {
        return this.f38128c.f();
    }

    public boolean e0() {
        return this.f38128c.I();
    }

    public void q() {
        a0();
    }

    public void u0() {
        b bVar = this.f38123k;
        if (bVar != null) {
            bVar.dispose();
            this.f38123k = null;
        }
    }

    public void v0() {
        b bVar = this.f38124l;
        if (bVar != null) {
            bVar.dispose();
            this.f38124l = null;
        }
    }
}
