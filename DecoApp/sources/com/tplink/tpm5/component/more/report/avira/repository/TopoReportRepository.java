package com.tplink.tpm5.component.more.report.avira.repository;

import ae.g;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.report.model.DpiAppBlockBean;
import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import com.tplink.apps.data.report.model.MonthlyReportResult;
import com.tplink.apps.data.report.repository.ReportIntegratedCloudRepository;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.report.tm.repository.bo.MonthlyReportMgrBean;
import com.tplink.tpm5.component.more.report.tm.repository.d;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.IgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.WhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.r;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.q;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010G\u001a\u00020E\u0012\u0006\u0010K\u001a\u00020H\u0012\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u001a\u0010\u0016\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u0002H\u0016J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0016J\b\u0010!\u001a\u00020\u001bH\u0016J\b\u0010\"\u001a\u00020\u001bH\u0016J\b\u0010#\u001a\u00020\u001bH\u0016J\n\u0010$\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010&\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010'\u001a\u00020\u001bH\u0016J\b\u0010(\u001a\u00020\u001bH\u0016J\u0010\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016J\u001c\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020,2\u0006\u0010*\u001a\u00020)H\u0016J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016J\u0012\u00101\u001a\u0004\u0018\u00010\u00022\u0006\u0010*\u001a\u00020\u0002H\u0016J\u0012\u00102\u001a\u0004\u0018\u00010\u00022\u0006\u0010*\u001a\u00020\u0002H\u0016J\u0010\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u001bH\u0016J\b\u00106\u001a\u000204H\u0016J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020\u001b07H\u0016J\b\u00109\u001a\u00020\u001bH\u0016J\u0018\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010.2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010.2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010<\u001a\u00020)H\u0016J\b\u0010=\u001a\u00020)H\u0016J\u0018\u0010?\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u0002H\u0016J\u0018\u0010@\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u0002H\u0016J\b\u0010A\u001a\u000204H\u0016J\u0018\u0010B\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u0002H\u0016J\u0018\u0010C\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u0002H\u0016J\u0010\u0010D\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010G\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR#\u0010Q\u001a\n M*\u0004\u0018\u00010L0L8BX\u0002¢\u0006\f\n\u0004\b'\u0010N\u001a\u0004\bO\u0010PR#\u0010V\u001a\n M*\u0004\u0018\u00010R0R8BX\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010UR#\u0010Z\u001a\n M*\u0004\u0018\u00010W0W8BX\u0002¢\u0006\f\n\u0004\b(\u0010N\u001a\u0004\bX\u0010YR#\u0010_\u001a\n M*\u0004\u0018\u00010[0[8BX\u0002¢\u0006\f\n\u0004\b\\\u0010N\u001a\u0004\b]\u0010^R#\u0010c\u001a\n M*\u0004\u0018\u00010`0`8BX\u0002¢\u0006\f\n\u0004\b#\u0010N\u001a\u0004\ba\u0010b¨\u0006h"}, d2 = {"Lcom/tplink/tpm5/component/more/report/avira/repository/TopoReportRepository;", "Lcom/tplink/apps/data/report/repository/ReportIntegratedCloudRepository;", "", "ownerId", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/bo/OwnerBean;", "D0", "rangeOfDate", "Lio/reactivex/z;", "Lcom/tplink/apps/data/report/model/MonthlyReportResult;", "u", "startDate", "endDate", "periodType", "Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "G", "monthlyReportResult", "cacheKey", "Lkotlin/d1;", "n0", "Lio/reactivex/q;", "l0", "m0", "o0", "d0", "i0", "k0", "j0", "", "remoteUpdate", "p0", "x", "M", "b", "q", "L", "i", "c", "k", "l", "e", "g", "", "id", "p", "", "m", "", "Lcom/tplink/apps/data/report/model/DpiAppBlockBean;", "o", "r", "K", "enable", "Lio/reactivex/a;", "s", "E", "Landroidx/lifecycle/LiveData;", "H", "n", "C", "t", "z", "J", "website", "B", "A", "I", "y", "w", "v", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "d", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/report/tm/repository/d;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "A0", "()Lcom/tplink/tpm5/component/more/report/tm/repository/d;", "meshReportRepository", "Lcom/tplink/tpm5/component/more/report/avira/repository/a;", "f", "z0", "()Lcom/tplink/tpm5/component/more/report/avira/repository/a;", "meshHomeShieldReportRepository", "Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "y0", "()Lcom/tplink/tpm5/component/parentalcontrol/avira/athome/repository/u0;", "meshFamilyCareRepository", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/q;", "h", "B0", "()Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/q;", "meshShortcutRepository", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/r;", "x0", "()Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/r;", "meshAutomationRepository", "Lae/g;", "homeCareApi", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;Lae/g;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoReportRepository extends ReportIntegratedCloudRepository {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f64447c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final c f64448d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f64449e = r.a(new TopoReportRepository$meshReportRepository$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f64450f = r.a(new TopoReportRepository$meshHomeShieldReportRepository$2(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f64451g = r.a(new TopoReportRepository$meshFamilyCareRepository$2(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f64452h = r.a(new TopoReportRepository$meshShortcutRepository$2(this));
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f64453i = r.a(new TopoReportRepository$meshAutomationRepository$2(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TopoReportRepository(@ApplicationContext @NotNull Context context, @NotNull c cVar, @NotNull g gVar) {
        super(gVar);
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        f0.p(gVar, "homeCareApi");
        this.f64447c = context;
        this.f64448d = cVar;
    }

    private final d A0() {
        return (d) this.f64449e.getValue();
    }

    private final q B0() {
        return (q) this.f64452h.getValue();
    }

    /* access modifiers changed from: private */
    public static final Boolean C0(k kVar) {
        MonthlyReportMgrBean monthlyReportMgrBean = (MonthlyReportMgrBean) kVar.c();
        if (monthlyReportMgrBean != null) {
            return Boolean.valueOf(monthlyReportMgrBean.isEnable());
        }
        return null;
    }

    private final OwnerBean D0(String str) {
        OwnerBean V0 = y0().V0(str);
        f0.o(V0, "meshFamilyCareRepository.getOwnerFromId(ownerId)");
        return V0;
    }

    /* access modifiers changed from: private */
    public static final void E0() {
        com.tplink.tpm5.component.analysis.p.t().p(a.c.f59467w4);
    }

    /* access modifiers changed from: private */
    public static final void v0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void w0() {
        com.tplink.tpm5.component.analysis.p.t().p(a.c.f59473x4);
    }

    private final r x0() {
        return (r) this.f64453i.getValue();
    }

    private final u0 y0() {
        return (u0) this.f64451g.getValue();
    }

    private final a z0() {
        return (a) this.f64450f.getValue();
    }

    @NotNull
    public io.reactivex.a A(@NotNull String str, @NotNull String str2) {
        f0.p(str, "ownerId");
        f0.p(str2, IgnoreRequestParams.RequestType.WEBSITE);
        OwnerBean ownerBean = new OwnerBean();
        OwnerBean D0 = D0(str);
        ownerBean.setOwnerId(str);
        ownerBean.setWebsiteList(D0.getWebsiteList());
        List<String> websiteList = ownerBean.getWebsiteList();
        f0.n(websiteList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        ArrayList arrayList = (ArrayList) websiteList;
        if (arrayList.contains(str2)) {
            arrayList.remove(str2);
        }
        ownerBean.setWebsiteList(arrayList);
        io.reactivex.a y22 = y0().y2(ownerBean);
        f0.o(y22, "meshFamilyCareRepository.modifyOwner(owner)");
        return y22;
    }

    @NotNull
    public io.reactivex.a B(@NotNull String str, @NotNull String str2) {
        ArrayList arrayList;
        f0.p(str, "ownerId");
        f0.p(str2, IgnoreRequestParams.RequestType.WEBSITE);
        OwnerBean ownerBean = new OwnerBean();
        OwnerBean D0 = D0(str);
        ownerBean.setOwnerId(str);
        ownerBean.setWebsiteList(D0.getWebsiteList());
        ownerBean.setWhiteList(D0.getWhiteList());
        List<String> whiteList = ownerBean.getWhiteList();
        f0.o(whiteList, "owner.whiteList");
        if (whiteList.contains(str2)) {
            whiteList.remove(str2);
        }
        ownerBean.setWhiteList(whiteList);
        if (ownerBean.getWebsiteList() == null) {
            arrayList = u.l(str2);
        } else {
            List<String> websiteList = ownerBean.getWebsiteList();
            f0.n(websiteList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            ArrayList arrayList2 = (ArrayList) websiteList;
            arrayList2.add(str2);
            arrayList = arrayList2;
        }
        ownerBean.setWebsiteList(arrayList);
        io.reactivex.a y22 = y0().y2(ownerBean);
        f0.o(y22, "meshFamilyCareRepository.modifyOwner(owner)");
        return y22;
    }

    @Nullable
    public List<String> C(@NotNull String str) {
        f0.p(str, "ownerId");
        OwnerBean V0 = y0().V0(str);
        if (V0 != null) {
            return V0.getWhiteList();
        }
        return null;
    }

    @NotNull
    public io.reactivex.a E() {
        io.reactivex.a j10 = A0().j();
        f0.o(j10, "meshReportRepository.monthlyReportMgrStatus");
        return j10;
    }

    @NotNull
    public z<DpiMonthlyReportResult> G(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "startDate");
        f0.p(str2, "endDate");
        f0.p(str3, "periodType");
        z<DpiMonthlyReportResult> doOnComplete = super.G(str, str2, str3).doOnComplete(new c());
        f0.o(doOnComplete, "super.getDpiPeriodReport…T\n            )\n        }");
        return doOnComplete;
    }

    @NotNull
    public LiveData<Boolean> H() {
        LiveData<Boolean> b10 = r0.b(A0().k(), new d());
        f0.o(b10, "map(meshReportRepository….data?.isEnable\n        }");
        return b10;
    }

    @NotNull
    public io.reactivex.a I() {
        String str;
        io.reactivex.a aVar;
        List<OwnerBean> X0 = y0().X0();
        f0.o(X0, "meshFamilyCareRepository.ownerList");
        if (!X0.isEmpty()) {
            aVar = io.reactivex.a.w();
            str = "{\n            Completable.complete()\n        }";
        } else {
            aVar = y0().Z0().doOnNext(new e(TopoReportRepository$fetchParentControlOwnerList$1.f64454a)).ignoreElements();
            str = "{\n            meshFamily…gnoreElements()\n        }";
        }
        f0.o(aVar, str);
        return aVar;
    }

    public int J() {
        return y0().k1();
    }

    @Nullable
    public String K(@NotNull String str) {
        f0.p(str, "id");
        for (AutomationTaskBean next : x0().D()) {
            if (f0.g(next.getTask_id(), str)) {
                return next.getTask_name();
            }
        }
        return null;
    }

    public boolean L() {
        return this.f64448d.h4() || this.f64448d.i4();
    }

    public boolean M() {
        return this.f64448d.m7();
    }

    public boolean b() {
        return this.f64448d.A6();
    }

    @Nullable
    public String c() {
        if (this.f64448d.m7()) {
            return "rise";
        }
        if (this.f64448d.W3()) {
            return y0().s0();
        }
        return null;
    }

    @NotNull
    public String d0() {
        return id.a.f67020q;
    }

    public boolean e() {
        return this.f64448d.D7();
    }

    public boolean g() {
        return this.f64448d.M6();
    }

    public boolean i() {
        return this.f64448d.G3();
    }

    @NotNull
    public String i0() {
        return this.f64448d.x();
    }

    @NotNull
    public String j0() {
        return this.f64448d.z();
    }

    @Nullable
    public String k(@NotNull String str) {
        f0.p(str, "ownerId");
        return y0().i0(str);
    }

    @NotNull
    public String k0() {
        return this.f64448d.B();
    }

    @Nullable
    public String l(@NotNull String str) {
        f0.p(str, "ownerId");
        return y0().y0(str);
    }

    @NotNull
    public io.reactivex.q<MonthlyReportResult> l0(@NotNull String str) {
        f0.p(str, "cacheKey");
        return z0().f(str);
    }

    @NotNull
    public Map<String, String> m(int i10) {
        Map<String, String> map = y0().G0().get(Integer.valueOf(i10));
        return map == null ? u0.z() : map;
    }

    @NotNull
    public io.reactivex.q<DpiMonthlyReportResult> m0(@NotNull String str) {
        f0.p(str, "cacheKey");
        return z0().e(str);
    }

    public boolean n() {
        if (g()) {
            List<OwnerBean> X0 = y0().X0();
            f0.o(X0, "meshFamilyCareRepository.ownerList");
            if (!X0.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public void n0(@Nullable MonthlyReportResult monthlyReportResult, @NotNull String str) {
        f0.p(str, "cacheKey");
        z0().h(monthlyReportResult, str);
    }

    @NotNull
    public List<DpiAppBlockBean> o() {
        ArrayList arrayList = new ArrayList();
        List<com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean> E0 = y0().E0();
        f0.o(E0, "meshFamilyCareRepository.dpiAppList");
        for (com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.DpiAppBlockBean dpiAppBlockBean : E0) {
            arrayList.add(new DpiAppBlockBean(dpiAppBlockBean.getCategoryId(), dpiAppBlockBean.getCategoryName(), dpiAppBlockBean.getAppId(), dpiAppBlockBean.getAppName()));
        }
        return arrayList;
    }

    public void o0(@Nullable DpiMonthlyReportResult dpiMonthlyReportResult, @NotNull String str) {
        f0.p(str, "cacheKey");
        z0().g(dpiMonthlyReportResult, str);
    }

    @NotNull
    public String p(int i10) {
        String str = y0().C0().get(Integer.valueOf(i10));
        return str == null ? "" : str;
    }

    public void p0(boolean z10) {
        y0().b3(this.f64447c, z10).J0();
    }

    public boolean q() {
        return this.f64448d.m1();
    }

    @Nullable
    public String r(@NotNull String str) {
        f0.p(str, "id");
        for (OneClickSceneBean next : B0().w()) {
            if (f0.g(next.getScene_id(), str)) {
                return next.getScene_name();
            }
        }
        return null;
    }

    @NotNull
    public io.reactivex.a s(boolean z10) {
        io.reactivex.a s10 = A0().s(z10);
        f0.o(s10, "meshReportRepository.set…lyReportMgrStatus(enable)");
        return s10;
    }

    @Nullable
    public List<String> t(@NotNull String str) {
        f0.p(str, "ownerId");
        OwnerBean V0 = y0().V0(str);
        if (V0 != null) {
            return V0.getWebsiteList();
        }
        return null;
    }

    @NotNull
    public z<MonthlyReportResult> u(@NotNull String str) {
        f0.p(str, "rangeOfDate");
        z<MonthlyReportResult> doOnComplete = super.u(str).doOnComplete(new b());
        f0.o(doOnComplete, "super.getPeriodReport(ra…T\n            )\n        }");
        return doOnComplete;
    }

    public boolean v(@NotNull String str) {
        f0.p(str, "ownerId");
        return y0().V0(str) == null;
    }

    @NotNull
    public io.reactivex.a w(@NotNull String str, @NotNull String str2) {
        f0.p(str, "ownerId");
        f0.p(str2, IgnoreRequestParams.RequestType.WEBSITE);
        io.reactivex.a F2 = y0().F2(new WhiteListParams(str, u.l(str2)));
        f0.o(F2, "meshFamilyCareRepository…)\n            )\n        )");
        return F2;
    }

    public boolean x() {
        return true;
    }

    @NotNull
    public io.reactivex.a y(@NotNull String str, @NotNull String str2) {
        f0.p(str, "ownerId");
        f0.p(str2, IgnoreRequestParams.RequestType.WEBSITE);
        io.reactivex.a c02 = y0().c0(new WhiteListParams(str, u.l(str2)));
        f0.o(c02, "meshFamilyCareRepository…)\n            )\n        )");
        return c02;
    }

    public int z() {
        return y0().w0();
    }
}
