package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.tplink.nbu.bean.billing.MatchReceiptResult;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/nbu/bean/billing/MatchReceiptResult;", "obj", "", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/nbu/bean/billing/MatchReceiptResult;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$judgeReceipt$1 extends Lambda implements l<MatchReceiptResult, Integer> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuBillingIntegratedRepository$judgeReceipt$1 f44070a = new NbuBillingIntegratedRepository$judgeReceipt$1();

    NbuBillingIntegratedRepository$judgeReceipt$1() {
        super(1);
    }

    /* renamed from: a */
    public final Integer invoke(@NotNull MatchReceiptResult matchReceiptResult) {
        f0.p(matchReceiptResult, "obj");
        return Integer.valueOf(matchReceiptResult.getStatus());
    }
}
