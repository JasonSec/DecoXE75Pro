package com.tplink.libtpnetwork.cloud;

import com.tplink.nbu.bean.billing.ReceiptParams;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00028\u0000 \u0004*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"R", "", "Lcom/tplink/nbu/bean/billing/ReceiptParams;", "it", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class CloudDataStore$loadListFromDatabase$2 extends Lambda implements l<List<? extends ReceiptParams>, List<? extends R>> {

    /* renamed from: a  reason: collision with root package name */
    public static final CloudDataStore$loadListFromDatabase$2 f55986a = new CloudDataStore$loadListFromDatabase$2();

    CloudDataStore$loadListFromDatabase$2() {
        super(1);
    }

    /* renamed from: a */
    public final List<R> invoke(@NotNull List<? extends ReceiptParams> list) {
        f0.p(list, "it");
        Iterable<ReceiptParams> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (ReceiptParams add : iterable) {
            arrayList.add(add);
        }
        return arrayList;
    }
}
