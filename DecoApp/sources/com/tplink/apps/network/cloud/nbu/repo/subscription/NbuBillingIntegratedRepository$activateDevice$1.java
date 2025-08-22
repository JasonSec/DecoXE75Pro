package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.SubscriptionResult;
import com.tplink.nbu.exception.NbuCloudException;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/billing/BillingResult;", "Lcom/tplink/nbu/bean/billing/SubscriptionResult;", "result", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/billing/BillingResult;)Lcom/tplink/nbu/bean/billing/SubscriptionResult;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$activateDevice$1 extends Lambda implements l<BillingResult<SubscriptionResult>, SubscriptionResult> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuBillingIntegratedRepository$activateDevice$1 f44065a = new NbuBillingIntegratedRepository$activateDevice$1();

    NbuBillingIntegratedRepository$activateDevice$1() {
        super(1);
    }

    /* renamed from: a */
    public final SubscriptionResult invoke(@NotNull BillingResult<SubscriptionResult> billingResult) {
        f0.p(billingResult, "result");
        if (billingResult.getCode() == 0) {
            return billingResult.getData();
        }
        throw new NbuCloudException(billingResult.getCode(), billingResult.getMessage());
    }
}
