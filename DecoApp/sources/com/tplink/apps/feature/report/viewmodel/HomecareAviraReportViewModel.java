package com.tplink.apps.feature.report.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.report.model.AntivirusReportBean;
import com.tplink.apps.data.report.model.DpiAppBlockBean;
import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import com.tplink.apps.data.report.model.DpiProfileReportBean;
import com.tplink.apps.data.report.model.DpiReportAppInfo;
import com.tplink.apps.data.report.model.MonthlyReportResult;
import com.tplink.apps.data.report.model.NewConnectClient;
import com.tplink.apps.data.report.model.ParentControlReportBean;
import com.tplink.apps.data.report.model.SmartReportBean;
import com.tplink.apps.data.report.repository.k;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.report.bean.PeriodType;
import com.tplink.apps.feature.report.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import q4.a;

@HiltViewModel
public class HomecareAviraReportViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final f0<Boolean> f38995c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<Boolean> f38996d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final f0<Boolean> f38997e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final d0<Boolean> f38998f = new d0<>();

    /* renamed from: g  reason: collision with root package name */
    private final k f38999g;

    /* renamed from: h  reason: collision with root package name */
    private final a f39000h;

    /* renamed from: i  reason: collision with root package name */
    private MonthlyReportResult f39001i;

    /* renamed from: j  reason: collision with root package name */
    private DpiMonthlyReportResult f39002j;

    /* renamed from: k  reason: collision with root package name */
    protected Calendar f39003k;

    /* renamed from: l  reason: collision with root package name */
    protected Calendar f39004l;

    /* renamed from: m  reason: collision with root package name */
    protected String f39005m = "weekly";

    @Inject
    public HomecareAviraReportViewModel(@NonNull m0 m0Var, k kVar, a aVar) {
        super(m0Var);
        this.f38999g = kVar;
        this.f39000h = aVar;
        i0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0() throws Exception {
        this.f38997e.n(Boolean.TRUE);
    }

    private String G(int i10) {
        return this.f38999g.p(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(Throwable th2) throws Exception {
        this.f38997e.n(Boolean.FALSE);
    }

    private Map<Integer, String> H(List<Integer> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (Integer next : list) {
            hashMap.put(next, G(next.intValue()));
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0() throws Exception {
        this.f38997e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0(Throwable th2) throws Exception {
        this.f38997e.n(Boolean.FALSE);
    }

    private List<Integer> J(List<DpiReportAppInfo> list) {
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (DpiReportAppInfo appId : list) {
            arrayList.add(Integer.valueOf(appId.getAppId()));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int J0(boolean z10, List list, DpiReportAppInfo dpiReportAppInfo, DpiReportAppInfo dpiReportAppInfo2) {
        int elapsedTime = z10 ? dpiReportAppInfo.getElapsedTime() : dpiReportAppInfo.getTraffic();
        int elapsedTime2 = z10 ? dpiReportAppInfo2.getElapsedTime() : dpiReportAppInfo2.getTraffic();
        if (!list.contains(Integer.valueOf(dpiReportAppInfo.getAppId())) && !list.contains(Integer.valueOf(dpiReportAppInfo2.getAppId()))) {
            return Integer.compare(elapsedTime2, elapsedTime);
        }
        if (!list.contains(Integer.valueOf(dpiReportAppInfo.getAppId()))) {
            return -1;
        }
        if (!list.contains(Integer.valueOf(dpiReportAppInfo2.getAppId()))) {
            return 1;
        }
        return Integer.compare(elapsedTime2, elapsedTime);
    }

    private Map<Integer, Map<String, String>> K(List<Integer> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (Integer next : list) {
            hashMap.put(next, this.f38999g.m(next.intValue()));
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int K0(boolean z10, DpiReportAppInfo dpiReportAppInfo, DpiReportAppInfo dpiReportAppInfo2) {
        return Integer.compare(z10 ? dpiReportAppInfo2.getElapsedTime() : dpiReportAppInfo2.getTraffic(), z10 ? dpiReportAppInfo.getElapsedTime() : dpiReportAppInfo.getTraffic());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(b bVar) throws Exception {
        this.f39001i = null;
        this.f38995c.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0(MonthlyReportResult monthlyReportResult) throws Exception {
        this.f39001i = monthlyReportResult;
        this.f38995c.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(Throwable th2) throws Exception {
        this.f39001i = null;
        this.f38995c.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(b bVar) throws Exception {
        this.f39002j = null;
        this.f38996d.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(DpiMonthlyReportResult dpiMonthlyReportResult) throws Exception {
        this.f39002j = dpiMonthlyReportResult;
        this.f38996d.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(Throwable th2) throws Exception {
        this.f39002j = null;
        this.f38996d.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0() throws Exception {
        this.f38998f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(Throwable th2) throws Exception {
        this.f38998f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 T0(Boolean bool) throws Exception {
        return bool.booleanValue() ? this.f38999g.j().d1() : z.just(Boolean.FALSE);
    }

    private z<DpiMonthlyReportResult> V(String str, String str2, @PeriodType String str3) {
        return this.f38999g.G(str, str2, str3).doOnSubscribe(new l(this)).doOnNext(new m(this)).doOnError(new n(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V0() throws Exception {
        this.f38997e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W0(Throwable th2) throws Exception {
        this.f38997e.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0() throws Exception {
        this.f38997e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(Throwable th2) throws Exception {
        this.f38997e.n(Boolean.FALSE);
    }

    private String c0(long j10) {
        return new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(b7.b.t0(j10)));
    }

    private void c1(BarChart barChart, List<Integer> list) {
        int i10 = -1;
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (list.get(i12).intValue() > i11) {
                i11 = list.get(i12).intValue();
                i10 = i12;
            }
        }
        if (i10 < 0 || list.get(i10).intValue() <= 0) {
            barChart.C(-1.0f, -1);
        } else {
            barChart.C((float) i10, 0);
        }
    }

    private void i0() {
        this.f38999g.I().M(new g(this)).O(new h(this)).J0();
    }

    private boolean v0(Integer num) {
        return num != null && num.intValue() == 0;
    }

    public void A(String str, String str2) {
        this.f38999g.B(str, str2).M(new v(this)).O(new w(this)).J0();
    }

    public boolean A0() {
        return this.f38999g.g();
    }

    public void B(String str, String str2) {
        this.f38999g.y(str, str2).M(new i(this)).O(new j(this)).J0();
    }

    public boolean B0(String str) {
        return this.f38999g.v(str);
    }

    public void C(List<Integer> list, BarChart barChart) {
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10) == null) {
                    list.set(i10, 0);
                }
            }
            Point point = new Point();
            int intValue = ((Integer) Collections.max(list)).intValue();
            point.y = intValue;
            int indexOf = list.indexOf(Integer.valueOf(intValue));
            point.x = indexOf;
            barChart.a0((float) indexOf, (float) point.y, barChart.getAxisLeft().v0());
            c1(barChart, list);
        }
    }

    public boolean C0() {
        return this.f38999g.e();
    }

    public List<DpiReportAppInfo> D(List<DpiReportAppInfo> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            for (DpiReportAppInfo next : list) {
                Integer R = R(next.getAppId());
                if (!(R == null || 1 == R.intValue())) {
                    arrayList.add(next);
                }
                if (v0(R)) {
                    arrayList2.add(Integer.valueOf(next.getAppId()));
                }
            }
        }
        Collections.sort(arrayList, new u(z10, arrayList2));
        return arrayList;
    }

    public boolean D0() {
        return this.f38999g.x();
    }

    public List<DpiReportAppInfo> E(List<DpiReportAppInfo> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (DpiReportAppInfo next : list) {
            if (1 != next.getCategoryId() && !v0(Integer.valueOf(next.getCategoryId()))) {
                arrayList.add(next);
            }
        }
        Collections.sort(arrayList, new k(z10));
        return arrayList;
    }

    public boolean E0() {
        return this.f38999g.n();
    }

    public AntivirusReportBean F() {
        if (t0()) {
            DpiMonthlyReportResult dpiMonthlyReportResult = this.f39002j;
            if (dpiMonthlyReportResult == null) {
                return null;
            }
            return dpiMonthlyReportResult.getAntivirusAnalysis();
        }
        MonthlyReportResult monthlyReportResult = this.f39001i;
        if (monthlyReportResult == null) {
            return null;
        }
        return monthlyReportResult.getAntivirusAnalysis();
    }

    public Map<Integer, String> I(List<DpiReportAppInfo> list) {
        return H(J(list));
    }

    public String L(String str) {
        return this.f38999g.K(str);
    }

    public Bitmap M(Context context, String str) {
        String l10;
        String k10 = this.f38999g.k(str);
        if (("custom".equals(k10) || "default".equals(k10)) && (l10 = this.f38999g.l(str)) != null) {
            return f7.a.c(context, new File(l10));
        }
        if (k10 != null) {
            return BitmapFactory.decodeResource(context.getResources(), N(k10));
        }
        return null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int N(java.lang.String r7) {
        /*
            r6 = this;
            int r0 = r7.hashCode()
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r0) {
                case -1838436441: goto L_0x0049;
                case -1156811743: goto L_0x003f;
                case 97740: goto L_0x0035;
                case 107866: goto L_0x002b;
                case 3173020: goto L_0x0021;
                case 113313666: goto L_0x0017;
                case 1544803905: goto L_0x000d;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0053
        L_0x000d:
            java.lang.String r0 = "default"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x0053
            r7 = 6
            goto L_0x0054
        L_0x0017:
            java.lang.String r0 = "woman"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x0053
            r7 = r1
            goto L_0x0054
        L_0x0021:
            java.lang.String r0 = "girl"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x0053
            r7 = r5
            goto L_0x0054
        L_0x002b:
            java.lang.String r0 = "man"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x0053
            r7 = r2
            goto L_0x0054
        L_0x0035:
            java.lang.String r0 = "boy"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x0053
            r7 = 0
            goto L_0x0054
        L_0x003f:
            java.lang.String r0 = "teenageGirl"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x0053
            r7 = r3
            goto L_0x0054
        L_0x0049:
            java.lang.String r0 = "teenageBoy"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x0053
            r7 = r4
            goto L_0x0054
        L_0x0053:
            r7 = -1
        L_0x0054:
            if (r7 == 0) goto L_0x0072
            if (r7 == r5) goto L_0x006f
            if (r7 == r4) goto L_0x006c
            if (r7 == r3) goto L_0x0069
            if (r7 == r2) goto L_0x0066
            if (r7 == r1) goto L_0x0063
            int r7 = com.tplink.apps.feature.report.c.g.ic_avatar_default
            return r7
        L_0x0063:
            int r7 = com.tplink.apps.feature.report.c.g.ic_avatar_woman
            return r7
        L_0x0066:
            int r7 = com.tplink.apps.feature.report.c.g.ic_avatar_man
            return r7
        L_0x0069:
            int r7 = com.tplink.apps.feature.report.c.g.ic_avatar_teenage_girl
            return r7
        L_0x006c:
            int r7 = com.tplink.apps.feature.report.c.g.ic_avatar_teenage_boy
            return r7
        L_0x006f:
            int r7 = com.tplink.apps.feature.report.c.g.ic_avatar_girl
            return r7
        L_0x0072:
            int r7 = com.tplink.apps.feature.report.c.g.ic_avatar_boy
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.report.viewmodel.HomecareAviraReportViewModel.N(java.lang.String):int");
    }

    public void O(String str) {
        this.f38999g.u(str).doOnSubscribe(new d(this)).doOnNext(new o(this)).doOnError(new p(this)).subscribe();
    }

    public List<String> P(String str) {
        return this.f38999g.t(str);
    }

    public int Q() {
        return this.f38999g.z();
    }

    public Integer R(int i10) {
        for (DpiAppBlockBean next : this.f38999g.o()) {
            if (next.getAppId() == i10) {
                return Integer.valueOf(next.getCategoryId());
            }
        }
        return null;
    }

    public String S() {
        return this.f39005m;
    }

    public Map<Integer, Map<String, String>> T(List<DpiReportAppInfo> list) {
        return K(J(list));
    }

    public void U(String str, String str2, @PeriodType String str3) {
        z.concat(k0(), (z<Boolean>) V(str, str2, str3)).subscribe();
    }

    public DpiMonthlyReportResult W() {
        return this.f39002j;
    }

    public List<DpiProfileReportBean> X() {
        DpiMonthlyReportResult dpiMonthlyReportResult = this.f39002j;
        return dpiMonthlyReportResult == null ? new ArrayList() : dpiMonthlyReportResult.getProfileReportList();
    }

    public LiveData<Boolean> Y() {
        return this.f38996d;
    }

    public Calendar Z() {
        return this.f39004l;
    }

    public void Z0(String str, String str2) {
        this.f38999g.A(str, str2).M(new s(this)).O(new t(this)).J0();
    }

    public String a0() {
        return c0(this.f39004l.getTimeInMillis());
    }

    public void a1(String str, String str2) {
        this.f38999g.w(str, str2).M(new q(this)).O(new r(this)).J0();
    }

    public ParentControlReportBean b0() {
        MonthlyReportResult monthlyReportResult = this.f39001i;
        if (monthlyReportResult == null) {
            return null;
        }
        return monthlyReportResult.getFamilyCareAnalysis();
    }

    public void b1(AntivirusReportBean antivirusReportBean) {
        if (t0()) {
            DpiMonthlyReportResult dpiMonthlyReportResult = this.f39002j;
            if (dpiMonthlyReportResult != null) {
                dpiMonthlyReportResult.setAntivirusAnalysis(antivirusReportBean);
                return;
            }
            return;
        }
        MonthlyReportResult monthlyReportResult = this.f39001i;
        if (monthlyReportResult != null) {
            monthlyReportResult.setAntivirusAnalysis(antivirusReportBean);
        }
    }

    public String d0() {
        return this.f38999g.c();
    }

    public void d1(String str) {
        this.f39005m = str;
    }

    public MonthlyReportResult e0() {
        return this.f39001i;
    }

    public void e1(Calendar calendar) {
        this.f39004l = calendar;
    }

    public List<NewConnectClient> f0() {
        return (F() == null || F().getClient() == null || F().getClient().getNewConnectList() == null) ? new ArrayList() : g0(F().getClient().getNewConnectList());
    }

    public void f1(Calendar calendar) {
        this.f39003k = calendar;
    }

    public List<NewConnectClient> g0(List<NewConnectClient> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        for (NewConnectClient next : list) {
            ClientSampleModel m10 = this.f39000h.m(next.getMac());
            if (m10 != null) {
                next.setHost(m10.H());
                next.setOnline(Boolean.valueOf(m10.X()));
                if (m10.V() != null) {
                    next.setName(m10.V());
                }
                if (m10.c0() != null) {
                    next.setType(m10.c0());
                }
                if (m10.J() != null) {
                    next.setIconMarkRes(m10.J());
                }
            }
        }
        Collections.sort(list);
        return list;
    }

    public LiveData<Boolean> h0() {
        return this.f38998f;
    }

    public LiveData<Boolean> j0() {
        return this.f38997e;
    }

    public z<Boolean> k0() {
        return z.just(Boolean.valueOf(u0())).flatMap(new e(this)).onErrorReturn(new f());
    }

    public LiveData<Boolean> l0() {
        return this.f38995c;
    }

    public String m0(String str) {
        return this.f38999g.r(str);
    }

    public SmartReportBean n0() {
        if (t0()) {
            DpiMonthlyReportResult dpiMonthlyReportResult = this.f39002j;
            if (dpiMonthlyReportResult == null) {
                return null;
            }
            return dpiMonthlyReportResult.getSmart();
        }
        MonthlyReportResult monthlyReportResult = this.f39001i;
        if (monthlyReportResult == null) {
            return null;
        }
        return monthlyReportResult.getSmart();
    }

    public Calendar o0() {
        return this.f39003k;
    }

    public String p0() {
        return c0(this.f39003k.getTimeInMillis());
    }

    public int q0() {
        return z0() ? c.h.homecare_report_describe_tips : c.h.homecare_report_describe_tips_new;
    }

    public int r0() {
        return this.f38999g.J();
    }

    public List<String> s0(String str) {
        return this.f38999g.C(str);
    }

    public boolean t0() {
        return this.f38999g.q();
    }

    public boolean u0() {
        return this.f38999g.i();
    }

    public boolean w0() {
        return !C0() && u0() && !this.f38999g.h();
    }

    public boolean x0() {
        return this.f38999g.L();
    }

    public boolean y0() {
        return this.f38999g.M();
    }

    public boolean z0() {
        return this.f38999g.b();
    }
}
