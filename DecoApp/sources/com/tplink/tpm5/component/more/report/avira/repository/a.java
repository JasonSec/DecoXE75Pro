package com.tplink.tpm5.component.more.report.avira.repository;

import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import com.tplink.apps.data.report.model.MonthlyReportResult;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import io.reactivex.q;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0018\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0006\u001a\u00020\u0002J\u0018\u0010\f\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0002J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0006\u001a\u00020\u0002¨\u0006\u0013"}, d2 = {"Lcom/tplink/tpm5/component/more/report/avira/repository/a;", "Lcom/tplink/libtpnetwork/mesh/context/base/d;", "", "getModuleTag", "Lcom/tplink/apps/data/report/model/MonthlyReportResult;", "monthlyReportResult", "cacheKey", "Lkotlin/d1;", "h", "Lio/reactivex/q;", "f", "Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "g", "e", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0483a f64455a = new C0483a((u) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f64456b = "nbuHomeCareCloud";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f64457c = "monthlyReportResult";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f64458d = "dpiMonthlyReportResult";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/tpm5/component/more/report/avira/repository/a$a;", "", "", "EXTRA_TAG_DPI_MONTHLY_REPORT", "Ljava/lang/String;", "EXTRA_TAG_MONTHLY_REPORT", "MODULE_TAG", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.tpm5.component.more.report.avira.repository.a$a  reason: collision with other inner class name */
    public static final class C0483a {
        private C0483a() {
        }

        public /* synthetic */ C0483a(u uVar) {
            this();
        }
    }

    public a(@Nullable c cVar) {
        super(cVar);
    }

    @NotNull
    public final q<DpiMonthlyReportResult> e(@NotNull String str) {
        f0.p(str, "cacheKey");
        return loadFromDatabase(str + "_dpiMonthlyReportResult", DpiMonthlyReportResult.class);
    }

    @NotNull
    public final q<MonthlyReportResult> f(@NotNull String str) {
        f0.p(str, "cacheKey");
        return loadFromDatabase(str + "_monthlyReportResult", MonthlyReportResult.class);
    }

    public final void g(@Nullable DpiMonthlyReportResult dpiMonthlyReportResult, @NotNull String str) {
        f0.p(str, "cacheKey");
        if (dpiMonthlyReportResult != null) {
            saveToDatabase(str + "_dpiMonthlyReportResult", dpiMonthlyReportResult);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String getModuleTag() {
        return "nbuHomeCareCloud";
    }

    public final void h(@Nullable MonthlyReportResult monthlyReportResult, @NotNull String str) {
        f0.p(str, "cacheKey");
        if (monthlyReportResult != null) {
            saveToDatabase(str + "_monthlyReportResult", monthlyReportResult);
        }
    }
}
