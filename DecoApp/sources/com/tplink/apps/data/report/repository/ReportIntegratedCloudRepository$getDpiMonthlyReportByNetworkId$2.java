package com.tplink.apps.data.report.repository;

import com.tplink.apps.data.report.model.DpiMonthlyReportResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "monthlyReportResult", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;)V"}, k = 3, mv = {1, 7, 1})
final class ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$2 extends Lambda implements l<DpiMonthlyReportResult, d1> {
    final /* synthetic */ String $groupId;
    final /* synthetic */ String $rangeOfDate;
    final /* synthetic */ ReportIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$2(ReportIntegratedCloudRepository reportIntegratedCloudRepository, String str, String str2) {
        super(1);
        this.this$0 = reportIntegratedCloudRepository;
        this.$groupId = str;
        this.$rangeOfDate = str2;
    }

    public final void a(@NotNull DpiMonthlyReportResult dpiMonthlyReportResult) {
        f0.p(dpiMonthlyReportResult, "monthlyReportResult");
        ReportIntegratedCloudRepository reportIntegratedCloudRepository = this.this$0;
        reportIntegratedCloudRepository.o0(dpiMonthlyReportResult, this.$groupId + '_' + this.$rangeOfDate);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DpiMonthlyReportResult) obj);
        return d1.f92397a;
    }
}
