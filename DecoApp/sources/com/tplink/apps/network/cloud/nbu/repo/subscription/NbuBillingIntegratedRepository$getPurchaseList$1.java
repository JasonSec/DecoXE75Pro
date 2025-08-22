package com.tplink.apps.network.cloud.nbu.repo.subscription;

import com.tplink.nbu.bean.billing.ReceiptParams;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00010\u0001 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/nbu/bean/billing/ReceiptParams;", "source", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuBillingIntegratedRepository$getPurchaseList$1 extends Lambda implements l<List<? extends ReceiptParams>, e0<? extends ReceiptParams>> {

    /* renamed from: a  reason: collision with root package name */
    public static final NbuBillingIntegratedRepository$getPurchaseList$1 f44069a = new NbuBillingIntegratedRepository$getPurchaseList$1();

    NbuBillingIntegratedRepository$getPurchaseList$1() {
        super(1);
    }

    /* renamed from: a */
    public final e0<? extends ReceiptParams> invoke(@Nullable List<? extends ReceiptParams> list) {
        return z.fromIterable(list);
    }
}
