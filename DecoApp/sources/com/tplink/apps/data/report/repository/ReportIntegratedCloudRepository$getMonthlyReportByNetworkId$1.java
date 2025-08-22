package com.tplink.apps.data.report.repository;

import com.tplink.apps.data.report.model.a;
import com.tplink.nbu.bean.homecare.MonthlyReportResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/homecare/MonthlyReportResult;", "it", "Lcom/tplink/apps/data/report/model/MonthlyReportResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/homecare/MonthlyReportResult;)Lcom/tplink/apps/data/report/model/MonthlyReportResult;"}, k = 3, mv = {1, 7, 1})
final class ReportIntegratedCloudRepository$getMonthlyReportByNetworkId$1 extends Lambda implements l<MonthlyReportResult, com.tplink.apps.data.report.model.MonthlyReportResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final ReportIntegratedCloudRepository$getMonthlyReportByNetworkId$1 f28984a = new ReportIntegratedCloudRepository$getMonthlyReportByNetworkId$1();

    ReportIntegratedCloudRepository$getMonthlyReportByNetworkId$1() {
        super(1);
    }

    /* renamed from: a */
    public final com.tplink.apps.data.report.model.MonthlyReportResult invoke(@NotNull MonthlyReportResult monthlyReportResult) {
        f0.p(monthlyReportResult, "it");
        return a.n(monthlyReportResult);
    }
}
