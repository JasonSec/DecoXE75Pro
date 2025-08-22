package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.PurchaseQualificationResult;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ReportCommonResult;", "Lcom/tplink/nbu/bean/homecare/PurchaseQualificationResult;", "kotlin.jvm.PlatformType", "it", "", "a", "(Lcom/tplink/nbu/bean/homecare/ReportCommonResult;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getFSecurePurchaseQualifications$3 extends Lambda implements l<ReportCommonResult<PurchaseQualificationResult>, Boolean> {
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getFSecurePurchaseQualifications$3(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull ReportCommonResult<PurchaseQualificationResult> reportCommonResult) {
        f0.p(reportCommonResult, "it");
        AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository = this.this$0;
        antivirusIntegratedCloudRepository.f29115q = Boolean.valueOf(antivirusIntegratedCloudRepository.G2(reportCommonResult.getData()));
        Boolean l12 = this.this$0.f29115q;
        f0.m(l12);
        return l12;
    }
}
