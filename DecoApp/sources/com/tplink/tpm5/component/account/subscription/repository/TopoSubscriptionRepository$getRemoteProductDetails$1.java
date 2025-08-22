package com.tplink.tpm5.component.account.subscription.repository;

import com.tplink.apps.data.subscription.model.ProductDetails;
import gm.l;
import ha.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00000\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lha/a;", "it", "Lcom/tplink/apps/data/subscription/model/ProductDetails;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
final class TopoSubscriptionRepository$getRemoteProductDetails$1 extends Lambda implements l<List<? extends a>, List<? extends ProductDetails>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoSubscriptionRepository$getRemoteProductDetails$1 f59038a = new TopoSubscriptionRepository$getRemoteProductDetails$1();

    TopoSubscriptionRepository$getRemoteProductDetails$1() {
        super(1);
    }

    /* renamed from: a */
    public final List<ProductDetails> invoke(@NotNull List<a> list) {
        f0.p(list, "it");
        Iterable<a> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (a b10 : iterable) {
            arrayList.add(e.b(b10));
        }
        return arrayList;
    }
}
