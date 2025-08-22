package com.tplink.apps.data.security.homeshield.repository;

import com.tplink.nbu.bean.homecare.PurchaseQualificationParams;
import com.tplink.nbu.bean.homecare.PurchaseQualificationResult;
import com.tplink.nbu.bean.homecare.ReportCommonResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003 \u0005*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/homecare/ReportCommonResult;", "Lcom/tplink/nbu/bean/homecare/PurchaseQualificationResult;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$getFSecurePurchaseQualifications$2 extends Lambda implements l<Boolean, e0<? extends ReportCommonResult<PurchaseQualificationResult>>> {
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$getFSecurePurchaseQualifications$2(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final e0<? extends ReportCommonResult<PurchaseQualificationResult>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        return bool.booleanValue() ? this.this$0.f29101c.x(this.this$0.V1(), new PurchaseQualificationParams()) : z.empty();
    }
}
