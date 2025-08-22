package com.tplink.apps.data.report.repository;

import com.tplink.apps.data.report.model.a;
import com.tplink.nbu.bean.homecare.DpiMonthlyReportResult;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ReportCommonResult;", "Lcom/tplink/nbu/bean/homecare/DpiMonthlyReportResult;", "kotlin.jvm.PlatformType", "it", "Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;", "a", "(Lcom/tplink/nbu/bean/homecare/ReportCommonResult;)Lcom/tplink/apps/data/report/model/DpiMonthlyReportResult;"}, k = 3, mv = {1, 7, 1})
final class ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$1 extends Lambda implements l<ReportCommonResult<DpiMonthlyReportResult>, com.tplink.apps.data.report.model.DpiMonthlyReportResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$1 f28983a = new ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$1();

    ReportIntegratedCloudRepository$getDpiMonthlyReportByNetworkId$1() {
        super(1);
    }

    /* renamed from: a */
    public final com.tplink.apps.data.report.model.DpiMonthlyReportResult invoke(@NotNull ReportCommonResult<DpiMonthlyReportResult> reportCommonResult) {
        f0.p(reportCommonResult, "it");
        return a.h(reportCommonResult.getData());
    }
}
