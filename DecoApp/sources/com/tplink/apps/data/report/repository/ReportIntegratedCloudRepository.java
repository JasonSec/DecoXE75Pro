package com.tplink.apps.data.report.repository;

import ae.g;
import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import com.tplink.apps.data.report.model.MonthlyReportResult;
import com.tplink.nbu.bean.homecare.DpiReportParams;
import gm.l;
import io.reactivex.a;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b,\u0010-J0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J2\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0002H&J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u0018\u001a\u00020\u0002H&J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\u0006\u0010\u0018\u001a\u00020\u0002H&J\u001a\u0010\u001e\u001a\u00020\u00192\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0002H&J\b\u0010\u001f\u001a\u00020\u0002H&J\b\u0010 \u001a\u00020\u0002H&J\b\u0010!\u001a\u00020\u0002H&J\b\u0010\"\u001a\u00020\u0002H&J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\nH&R\u0014\u0010(\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/tplink/apps/data/report/repository/ReportIntegratedCloudRepository;", "Lcom/tplink/apps/data/report/repository/k;", "", "groupId", "deviceId", "rangeOfDate", "networkId", "Lio/reactivex/z;", "Lcom/tplink/apps/data/report/model/MonthlyReportResult;", "e0", "", "h", "u", "startDate", "endDate", "periodType", "Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "G", "Lio/reactivex/a;", "j", "Lcom/tplink/nbu/bean/homecare/DpiReportParams;", "params", "a0", "monthlyReportResult", "cacheKey", "Lkotlin/d1;", "n0", "Lio/reactivex/q;", "l0", "m0", "o0", "d0", "i0", "k0", "j0", "remoteUpdate", "p0", "Lae/g;", "a", "Lae/g;", "homeCareApi", "b", "Ljava/lang/Boolean;", "cacheFSecurePurchaseSupport", "<init>", "(Lae/g;)V", "report_release"}, k = 1, mv = {1, 7, 1})
public abstract class ReportIntegratedCloudRepository implements k {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final g f28981a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public Boolean f28982b;

    public ReportIntegratedCloudRepository(@NotNull g gVar) {
        f0.p(gVar, "homeCareApi");
        this.f28981a = gVar;
    }

    /* access modifiers changed from: private */
    public static final Boolean W(ReportIntegratedCloudRepository reportIntegratedCloudRepository) {
        f0.p(reportIntegratedCloudRepository, "this$0");
        return Boolean.valueOf(reportIntegratedCloudRepository.f28982b == null && !reportIntegratedCloudRepository.e() && reportIntegratedCloudRepository.i());
    }

    /* access modifiers changed from: private */
    public static final e0 X(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean Y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final DpiMonthlyReportResult b0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (DpiMonthlyReportResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<MonthlyReportResult> e0(String str, String str2, String str3, String str4) {
        z<MonthlyReportResult> subscribeOn = l0(str4 + '_' + str3).N1().switchIfEmpty(this.f28981a.y(d0(), str2, str3).map(new c(ReportIntegratedCloudRepository$getMonthlyReportByNetworkId$1.f28984a)).doOnNext(new d(new ReportIntegratedCloudRepository$getMonthlyReportByNetworkId$2(this, str, str3)))).doOnNext(new e(new ReportIntegratedCloudRepository$getMonthlyReportByNetworkId$3(this, str, str3))).subscribeOn(b.d());
        f0.o(subscribeOn, "private fun getMonthlyRe…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final MonthlyReportResult f0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (MonthlyReportResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public z<DpiMonthlyReportResult> G(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "startDate");
        f0.p(str2, "endDate");
        f0.p(str3, "periodType");
        if (o().isEmpty()) {
            p0(true);
        }
        DpiReportParams dpiReportParams = new DpiReportParams();
        dpiReportParams.setDeviceId(k0());
        DpiReportParams.DpiReportPeriod dpiReportPeriod = new DpiReportParams.DpiReportPeriod();
        dpiReportPeriod.setPeriodType(str3);
        dpiReportPeriod.setStartDate(str);
        dpiReportPeriod.setEndDate(str2);
        dpiReportParams.setPeriod(dpiReportPeriod);
        String str4 = dpiReportParams.getPeriod().getStartDate() + '_' + dpiReportParams.getPeriod().getEndDate();
        z<DpiMonthlyReportResult> subscribeOn = m0(i0() + '_' + str4).N1().switchIfEmpty(a0(i0(), dpiReportParams, j0(), str4)).subscribeOn(b.d());
        f0.o(subscribeOn, "loadHomeCareDpiReportCac…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public z<DpiMonthlyReportResult> a0(@NotNull String str, @Nullable DpiReportParams dpiReportParams, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "groupId");
        f0.p(str2, "networkId");
        f0.p(str3, "rangeOfDate");
        z<DpiMonthlyReportResult> subscribeOn = m0(str2 + '_' + str3).N1().switchIfEmpty(this.f28981a.g(d0(), dpiReportParams).map(new a(ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$1.f28983a)).doOnNext(new b(new ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$2(this, str, str3)))).subscribeOn(b.d());
        f0.o(subscribeOn, "open fun getDpiMonthlyRe…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public abstract String d0();

    public boolean h() {
        Boolean bool = this.f28982b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @NotNull
    public abstract String i0();

    @NotNull
    public a j() {
        a N0 = z.fromCallable(new f(this)).flatMap(new g(new ReportIntegratedCloudRepository$checkFSecureSupport$2(this))).map(new h(new ReportIntegratedCloudRepository$checkFSecureSupport$3(this))).doOnError(new i(new ReportIntegratedCloudRepository$checkFSecureSupport$4(this))).ignoreElements().N0(b.d());
        f0.o(N0, "override fun checkFSecur…On(Schedulers.io())\n    }");
        return N0;
    }

    @NotNull
    public abstract String j0();

    @NotNull
    public abstract String k0();

    @NotNull
    public abstract q<MonthlyReportResult> l0(@NotNull String str);

    @NotNull
    public abstract q<DpiMonthlyReportResult> m0(@NotNull String str);

    public abstract void n0(@Nullable MonthlyReportResult monthlyReportResult, @NotNull String str);

    public abstract void o0(@Nullable DpiMonthlyReportResult dpiMonthlyReportResult, @NotNull String str);

    public abstract void p0(boolean z10);

    @NotNull
    public z<MonthlyReportResult> u(@NotNull String str) {
        f0.p(str, "rangeOfDate");
        z<MonthlyReportResult> subscribeOn = l0(i0() + '_' + str).N1().switchIfEmpty(e0(i0(), k0(), str, j0())).subscribeOn(b.d());
        f0.o(subscribeOn, "loadHomeCareAviraReportC…scribeOn(Schedulers.io())");
        return subscribeOn;
    }
}
