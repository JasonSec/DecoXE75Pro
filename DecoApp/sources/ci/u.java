package ci;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.github.mikephil.charting.charts.LineChart;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ClientInfoBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.MonthlyReportMgrBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.NewMonthlyReportBean;
import com.tplink.tpm5.component.more.report.tm.repository.bo.OwnerInfoBean;
import com.tplink.tpm5.component.more.report.tm.repository.d;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.p;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import com.tplink.tpm5.component.smart.client.repository.r;
import io.reactivex.g;
import io.reactivex.z;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import q4.a;

public class u extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f53799e;

    /* renamed from: f  reason: collision with root package name */
    private final k0 f53800f;

    /* renamed from: g  reason: collision with root package name */
    private final p f53801g;

    /* renamed from: h  reason: collision with root package name */
    private final r f53802h;

    /* renamed from: i  reason: collision with root package name */
    private final a f53803i;

    /* renamed from: j  reason: collision with root package name */
    private final u0 f53804j;

    /* renamed from: k  reason: collision with root package name */
    private final n0 f53805k;

    /* renamed from: l  reason: collision with root package name */
    private final d0<List<NewMonthlyReportBean>> f53806l;

    /* renamed from: m  reason: collision with root package name */
    private final f0<Integer> f53807m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f53808n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f53809o = new f0<>();

    public u(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<NewMonthlyReportBean>> d0Var = new d0<>();
        this.f53806l = d0Var;
        d dVar = (d) t.a(this.f60585c, d.class);
        this.f53799e = dVar;
        this.f53800f = (k0) t.a(this.f60585c, k0.class);
        this.f53801g = (p) t.a(this.f60585c, p.class);
        this.f53802h = (r) t.a(this.f60585c, r.class);
        this.f53803i = ClientModule.f72455a.a(this.f60585c);
        this.f53804j = (u0) t.a(this.f60585c, u0.class);
        this.f53805k = (n0) t.a(this.f60585c, n0.class);
        d0Var.r(dVar.l(), new k(this));
    }

    private HomeCareOwnerBean D(String str) {
        for (HomeCareOwnerBean next : this.f53805k.E0()) {
            if (str.equals(next.getOwnerId())) {
                return next;
            }
        }
        return null;
    }

    private OwnerBean G(String str) {
        for (OwnerBean next : this.f53804j.y0()) {
            if (str.equals(next.getOwnerId())) {
                return next;
            }
        }
        return null;
    }

    private boolean J(List<NewMonthlyReportBean> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        NewMonthlyReportBean newMonthlyReportBean = list.get(0);
        if (newMonthlyReportBean.getParentalControl() != null) {
            return newMonthlyReportBean.getParentalControl().isHasAppFilter();
        }
        return true;
    }

    private boolean M(HomeCareOwnerBean homeCareOwnerBean, String str) {
        return homeCareOwnerBean != null && homeCareOwnerBean.getWebsiteList().contains(str);
    }

    private boolean N(OwnerBean ownerBean, String str) {
        return this.f60585c.O6(6) && ownerBean != null && this.f53804j.T0(ownerBean.getOwnerId(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g V(LiveData liveData) throws Exception {
        return (liveData.f() == null || ((k) liveData.f()).c() == null) ? this.f53799e.j() : io.reactivex.a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(List list) throws Exception {
        this.f53806l.n(list);
        this.f53809o.n(Boolean.valueOf(J(list)));
        com.tplink.tpm5.component.analysis.p.t().p(a.c.f59461v4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        this.f53806l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(List list) {
        if (list != null) {
            this.f53806l.q(list);
            this.f53799e.r();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g Z(String str, String str2, Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? this.f53805k.Q1(str, str2, true) : this.f53804j.d0(str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0() throws Exception {
        this.f53807m.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f53807m.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f53807m.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g c0(String str, String str2, Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? this.f53805k.Q1(str, str2, false) : this.f53804j.j2(str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0() throws Exception {
        this.f53808n.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        this.f53808n.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int f0(ClientSampleModel clientSampleModel, ClientSampleModel clientSampleModel2) {
        String V = clientSampleModel.V();
        Boolean bool = Boolean.TRUE;
        boolean equals = bool.equals(Boolean.valueOf(clientSampleModel.X()));
        return q7.g(V, equals, clientSampleModel.T(), clientSampleModel2.V(), bool.equals(Boolean.valueOf(clientSampleModel2.X())), clientSampleModel2.T());
    }

    private Date g0(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str);
        } catch (ParseException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private void j0(BarChart barChart, List<Integer> list) {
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

    private void k0(LineChart lineChart, List<Long> list) {
        int i10 = -1;
        long j10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).longValue() > j10) {
                j10 = list.get(i11).longValue();
                i10 = i11;
            }
        }
        if (i10 < 0 || list.get(i10).longValue() <= 0) {
            lineChart.C(-1.0f, -1);
        } else {
            lineChart.C((float) i10, 0);
        }
    }

    private void n0(List<ClientSampleModel> list) {
        Collections.sort(list, new j());
    }

    private String w(String str) {
        Date g02 = g0(str);
        return g02 == null ? "" : new SimpleDateFormat("MMM dd", Locale.getDefault()).format(g02);
    }

    public LiveData<List<NewMonthlyReportBean>> A() {
        return this.f53806l;
    }

    public TMPMessageBean B(String str) {
        return this.f53801g.K(str);
    }

    public List<ClientSampleModel> C(List<ClientInfoBean> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (ClientInfoBean mac : list) {
            ClientSampleModel m10 = this.f53803i.m(mac.getMac());
            if (m10 != null) {
                arrayList.add(m10);
            }
        }
        n0(arrayList);
        return arrayList;
    }

    public String E(String str) {
        if (str != null) {
            for (IotClientBean next : this.f53802h.K()) {
                if (str.equals(next.getIot_client_id())) {
                    return next.getName();
                }
            }
        }
        return "";
    }

    public String F(String str) {
        if (str != null) {
            for (ClientBean next : this.f53800f.d0()) {
                if (str.equals(next.getMac())) {
                    return xd.a.a(next.getName());
                }
            }
        }
        return "";
    }

    public LiveData<Boolean> H() {
        return this.f53808n;
    }

    public int I() {
        return O() ? this.f53805k.h0() : this.f53804j.n0();
    }

    public void K(List<ClientInfoBean> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list);
            for (int i10 = 0; i10 < list.size(); i10++) {
                ClientInfoBean clientInfoBean = list.get(i10);
                String w10 = w(clientInfoBean.getDate());
                if (!w10.isEmpty()) {
                    clientInfoBean.setDate(w10);
                }
                String F = clientInfoBean.getModule() == null ? F(clientInfoBean.getMac()) : E(clientInfoBean.getId());
                if (TextUtils.isEmpty(F)) {
                    F = clientInfoBean.getName();
                }
                clientInfoBean.setName(F);
            }
        }
    }

    public boolean L(OwnerInfoBean ownerInfoBean, String str) {
        return O() ? M(this.f53805k.C0(ownerInfoBean.getOwnerId()), str) : N(G(ownerInfoBean.getOwnerId()), str);
    }

    public boolean O() {
        return this.f60585c.e4() || this.f60585c.d4();
    }

    public boolean P() {
        return this.f60585c.m4();
    }

    public boolean Q() {
        return this.f60585c.m6();
    }

    public boolean R() {
        return this.f60585c.N6() || O();
    }

    public boolean S() {
        LiveData<k<MonthlyReportMgrBean>> k10 = this.f53799e.k();
        if (k10 == null || k10.f() == null || k10.f().c() == null) {
            return false;
        }
        return ((MonthlyReportMgrBean) k10.f().c()).isEnable();
    }

    public boolean T() {
        return this.f60585c.E7();
    }

    public boolean U() {
        return this.f60585c.q5() || this.f60585c.f5();
    }

    public void h0(String str) {
        (O() ? this.f53805k.K0(str) : this.f53804j.G0(str)).subscribe();
    }

    public void i0() {
        (O() ? this.f53805k.G0() : this.f53804j.J0()).subscribe();
    }

    public void l0(String str, String str2) {
        z.fromCallable(new o(this)).flatMapCompletable(new p(this, str, str2)).M(new q(this)).O(new r(this)).J0();
    }

    public void m0(String str, String str2) {
        z.fromCallable(new o(this)).flatMapCompletable(new s(this, str, str2)).M(new t(this)).O(new i(this)).J0();
    }

    public void n(List<Long> list, LineChart lineChart) {
        if (list != null && !list.isEmpty()) {
            long longValue = ((Long) Collections.max(list)).longValue();
            lineChart.Z((float) list.indexOf(Long.valueOf(longValue)), (float) longValue, lineChart.getAxisLeft().v0());
            k0(lineChart, list);
        }
    }

    public void o(List<Integer> list, BarChart barChart) {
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
            j0(barChart, list);
        }
    }

    public Bitmap p(String str) {
        String b02 = O() ? this.f53805k.b0(str) : this.f53804j.j0(str);
        if ("custom".equals(b02) || "default".equals(b02)) {
            String j02 = O() ? this.f53805k.j0(str) : this.f53804j.r0(str);
            if (j02 != null) {
                return f7.a.c(getApplication(), new File(j02));
            }
        }
        if (b02 != null) {
            return BitmapFactory.decodeResource(getApplication().getResources(), com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(b02));
        }
        return null;
    }

    public int q() {
        return s.a.f56596v0;
    }

    public int r() {
        return s.a.f56588t0;
    }

    public LiveData<Integer> s() {
        return this.f53807m;
    }

    public int t() {
        return 0;
    }

    public List<ClientBean> u() {
        return this.f53800f.d0();
    }

    public LiveData<Boolean> v() {
        return this.f53804j.x0();
    }

    public LiveData<Boolean> x() {
        return this.f53809o;
    }

    public void y() {
        d dVar = this.f53799e;
        Objects.requireNonNull(dVar);
        z.fromCallable(new h(dVar)).flatMapCompletable(new l(this)).o(this.f53799e.h()).doOnNext(new m(this)).doOnError(new n(this)).subscribe();
    }

    public NewMonthlyReportBean z(int i10, int i11) {
        return this.f53799e.i(i10, i11);
    }
}
