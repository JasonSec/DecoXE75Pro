package com.tplink.apps.feature.trafficusage.viewmodel;

import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientViewModel$checkShowParentControlGuide$2$1 extends Lambda implements l<Long, d1> {
    final /* synthetic */ TrafficUsageClientBean $clientBean;
    final /* synthetic */ TrafficUsageClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientViewModel$checkShowParentControlGuide$2$1(TrafficUsageClientViewModel trafficUsageClientViewModel, TrafficUsageClientBean trafficUsageClientBean) {
        super(1);
        this.this$0 = trafficUsageClientViewModel;
        this.$clientBean = trafficUsageClientBean;
    }

    public final void a(Long l10) {
        this.this$0.f43374n.n(this.$clientBean.getClientMac());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Long) obj);
        return d1.f92397a;
    }
}
