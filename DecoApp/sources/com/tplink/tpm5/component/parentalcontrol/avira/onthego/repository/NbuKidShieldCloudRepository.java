package com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository;

import ae.l;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.data.parentalcontrols.onthego.model.a;
import com.tplink.libtpnetwork.cloud.nbu.repository.AbstractStoreNbuCloudRepository;
import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.ParentApprovalParams;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.List;
import mb.d;

public class NbuKidShieldCloudRepository extends AbstractStoreNbuCloudRepository {

    /* renamed from: l  reason: collision with root package name */
    private static final String f75662l = "nbuHomeCareCloud";

    /* renamed from: m  reason: collision with root package name */
    private static final String f75663m = "kidProfileList";

    /* renamed from: n  reason: collision with root package name */
    private static final String f75664n = "kidServiceVersion";

    /* renamed from: o  reason: collision with root package name */
    private static final String f75665o = "kidTerminalLocation";

    /* renamed from: h  reason: collision with root package name */
    private final l f75666h = ((l) this.f57358a.m(l.class));

    /* renamed from: i  reason: collision with root package name */
    private final f0<a> f75667i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f75668j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private Boolean f75669k = null;

    public NbuKidShieldCloudRepository(d dVar) {
        super(dVar);
        T2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(Long l10) throws Exception {
        this.f75667i.n(new a(ok.a.f87262g, l10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(Throwable th2) throws Exception {
        this.f75667i.n(new a(ok.a.f87262g, -1L));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 S2(KidShieldResult kidShieldResult) throws Exception {
        int code = kidShieldResult.getCode();
        return (code == -16017 || code == -16022 || code == 0) ? z.just(kidShieldResult) : z.error((Throwable) new Exception());
    }

    private q<List<ProfileSummaryBean>> U2(String str) {
        return F2(str, "nbuHomeCareCloud", f75663m, ProfileSummaryBean.class);
    }

    private q<ServiceVersionInfo> V2(String str) {
        return E2(str, "nbuHomeCareCloud", f75664n, ServiceVersionInfo.class);
    }

    private void Z2(String str, List<ProfileSummaryBean> list) {
        String simpleName = getClass().getSimpleName();
        td.a.g(simpleName, "saveKidProfileListResult: " + str);
        G2(str, "nbuHomeCareCloud", f75663m, list);
    }

    private void a3(String str, ServiceVersionInfo serviceVersionInfo) {
        if (serviceVersionInfo != null) {
            String simpleName = getClass().getSimpleName();
            td.a.g(simpleName, "saveKidServiceVersion: " + str);
            G2(str, "nbuHomeCareCloud", f75664n, serviceVersionInfo);
        }
    }

    public LiveData<Boolean> K2() {
        return this.f75668j;
    }

    public LiveData<a> L2() {
        return this.f75667i;
    }

    public z<Long> M2(String str) {
        return this.f56088e.m(this.mAccountContext.d().getAccountId()).doOnNext(new d(this)).doOnError(new e(this));
    }

    public l N2() {
        return this.f75666h;
    }

    public z<KidShieldResult<Void>> O2(ParentApprovalParams parentApprovalParams) {
        return this.f75666h.i(id.a.f67020q, parentApprovalParams).subscribeOn(b.d()).flatMap(new c());
    }

    public Boolean P2() {
        return Boolean.TRUE;
    }

    public void T2() {
        this.f56088e.h(this.mAccountContext.d().getAccountId()).flatMap(new b(this)).subscribe();
    }

    public q<n<ServiceVersionInfo, List<ProfileSummaryBean>>> W2(String str) {
        return V2(str).f2(U2(str), new a());
    }

    public q<TerminalLocationBean> X2(String str) {
        return E2(str, "nbuHomeCareCloud", f75665o, TerminalLocationBean.class).t1(b.d());
    }

    public z<Long> Y2(String str) {
        return this.f56088e.r(str).subscribeOn(b.d());
    }

    public void b3(String str, ServiceVersionInfo serviceVersionInfo, List<ProfileSummaryBean> list) {
        a3(str, serviceVersionInfo);
        Z2(str, list);
    }

    public void c3(String str, TerminalLocationBean terminalLocationBean) {
        G2(str, "nbuHomeCareCloud", f75665o, terminalLocationBean);
    }

    public void d3(String str, long j10) {
        this.f56088e.T(str, j10);
    }

    public void e3(Boolean bool) {
        this.f75668j.n(Boolean.TRUE);
    }
}
