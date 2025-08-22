package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.tplink.nbu.bean.billing.ReceiptParams;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/billing/ReceiptParams;", "receiptParams", "Lio/reactivex/e0;", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "kotlin.jvm.PlatformType", "b", "(Lcom/tplink/nbu/bean/billing/ReceiptParams;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$getPurchaseList$2 extends Lambda implements l<ReceiptParams, e0<? extends VerifyReceiptResult>> {
    final /* synthetic */ NbuBillingIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuBillingIntegratedRepository$getPurchaseList$2(NbuBillingIntegratedRepository nbuBillingIntegratedRepository) {
        super(1);
        this.this$0 = nbuBillingIntegratedRepository;
    }

    /* access modifiers changed from: private */
    public static final void c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends VerifyReceiptResult> invoke(@NotNull final ReceiptParams receiptParams) {
        f0.p(receiptParams, "receiptParams");
        z i32 = this.this$0.H3(receiptParams);
        final NbuBillingIntegratedRepository nbuBillingIntegratedRepository = this.this$0;
        return i32.doOnNext(new m(new l<VerifyReceiptResult, d1>() {
            public final void a(@Nullable VerifyReceiptResult verifyReceiptResult) {
                nbuBillingIntegratedRepository.Y0(receiptParams.getPurchaseData().getPurchaseToken());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((VerifyReceiptResult) obj);
                return d1.f92397a;
            }
        }));
    }
}
