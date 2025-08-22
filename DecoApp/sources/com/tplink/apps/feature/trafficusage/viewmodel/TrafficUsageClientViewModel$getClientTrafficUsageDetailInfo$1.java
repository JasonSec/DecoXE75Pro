package com.tplink.apps.feature.trafficusage.viewmodel;

import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientViewModel$getClientTrafficUsageDetailInfo$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ String $clientMac;
    final /* synthetic */ String $periodMode;
    final /* synthetic */ long $startDate;
    final /* synthetic */ TrafficUsageClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientViewModel$getClientTrafficUsageDetailInfo$1(TrafficUsageClientViewModel trafficUsageClientViewModel, String str, long j10, String str2) {
        super(1);
        this.this$0 = trafficUsageClientViewModel;
        this.$periodMode = str;
        this.$startDate = j10;
        this.$clientMac = str2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        TrafficUsageClientViewModel trafficUsageClientViewModel = this.this$0;
        String str = this.$periodMode;
        long j10 = this.$startDate;
        String str2 = this.$clientMac;
        if (str2 == null) {
            str2 = "";
        }
        if (trafficUsageClientViewModel.l0(str, j10, str2)) {
            this.this$0.f43369i.n(Boolean.TRUE);
        }
    }
}
