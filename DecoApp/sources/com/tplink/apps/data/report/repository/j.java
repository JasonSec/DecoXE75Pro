package com.tplink.apps.data.report.repository;

import com.tplink.nbu.bean.homecare.PurchaseQualificationBean;
import com.tplink.nbu.bean.homecare.PurchaseQualificationResult;
import com.tplink.nbu.define.HomeShieldProviders;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/nbu/bean/homecare/PurchaseQualificationResult;", "", "a", "report_release"}, k = 2, mv = {1, 7, 1})
public final class j {
    public static final boolean a(@Nullable PurchaseQualificationResult purchaseQualificationResult) {
        if (!(purchaseQualificationResult == null || purchaseQualificationResult.getProviderQualifications() == null || purchaseQualificationResult.getProviderQualifications().isEmpty())) {
            for (PurchaseQualificationBean next : purchaseQualificationResult.getProviderQualifications()) {
                if (f0.g(HomeShieldProviders.F_SECURE, next.getProvider())) {
                    return next.isHasQualification();
                }
            }
        }
        return false;
    }
}
