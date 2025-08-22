package com.tplink.libtpnetwork.cloud;

import com.tplink.nbu.bean.billing.PurchaseData;
import com.tplink.nbu.bean.billing.ReceiptParams;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import md.a;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "", "Lmd/a;", "billingEntities", "Lcom/tplink/nbu/bean/billing/ReceiptParams;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class CloudDataStore$loadListFromDatabase$1 extends Lambda implements l<List<? extends a>, List<? extends ReceiptParams>> {

    /* renamed from: a  reason: collision with root package name */
    public static final CloudDataStore$loadListFromDatabase$1 f55985a = new CloudDataStore$loadListFromDatabase$1();

    CloudDataStore$loadListFromDatabase$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<ReceiptParams> invoke(@NotNull List<? extends a> list) {
        f0.p(list, "billingEntities");
        ArrayList arrayList = new ArrayList(list.size());
        for (a aVar : list) {
            arrayList.add(new ReceiptParams(aVar.a(), new PurchaseData(aVar.c(), aVar.e(), aVar.d())));
        }
        return arrayList;
    }
}
