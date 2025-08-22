package com.tplink.apps.feature.trafficusage.viewmodel;

import com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientViewModel$getClientTrafficUsageDetailInfo$2 extends Lambda implements l<DetailTrafficUsageBean, d1> {
    final /* synthetic */ TrafficUsageClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientViewModel$getClientTrafficUsageDetailInfo$2(TrafficUsageClientViewModel trafficUsageClientViewModel) {
        super(1);
        this.this$0 = trafficUsageClientViewModel;
    }

    public final void a(DetailTrafficUsageBean detailTrafficUsageBean) {
        this.this$0.w0(detailTrafficUsageBean);
        this.this$0.f43367g.n(Boolean.TRUE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((DetailTrafficUsageBean) obj);
        return d1.f92397a;
    }
}
