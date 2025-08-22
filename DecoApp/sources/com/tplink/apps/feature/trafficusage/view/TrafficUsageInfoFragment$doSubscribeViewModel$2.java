package com.tplink.apps.feature.trafficusage.view;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.trafficusage.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageInfoFragment$doSubscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ TrafficUsageInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageInfoFragment$doSubscribeViewModel$2(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        super(1);
        this.this$0 = trafficUsageInfoFragment;
    }

    public final void a(Boolean bool) {
        ConstraintLayout constraintLayout;
        int i10;
        TrafficUsageInfoFragment trafficUsageInfoFragment;
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            if (!TrafficUsageInfoFragment.d2(this.this$0).f52034w.g0()) {
                TrafficUsageInfoFragment.d2(this.this$0).f52028q.setVisibility(0);
                TrafficUsageInfoFragment.d2(this.this$0).f52031t.setVisibility(0);
            }
            if (this.this$0.A) {
                constraintLayout = TrafficUsageInfoFragment.d2(this.this$0).getRoot();
                trafficUsageInfoFragment = this.this$0;
                i10 = c.f.mp_gc_traffic_usage_announce_refreshing_data;
            } else {
                constraintLayout = TrafficUsageInfoFragment.d2(this.this$0).getRoot();
                trafficUsageInfoFragment = this.this$0;
                i10 = c.f.mp_gc_traffic_usage_announce_loading_data;
            }
        } else {
            TrafficUsageInfoFragment.d2(this.this$0).f52028q.setVisibility(8);
            TrafficUsageInfoFragment.d2(this.this$0).f52031t.setVisibility(8);
            TrafficUsageInfoFragment.d2(this.this$0).f52034w.i0(1000);
            if (this.this$0.A) {
                constraintLayout = TrafficUsageInfoFragment.d2(this.this$0).getRoot();
                trafficUsageInfoFragment = this.this$0;
                i10 = c.f.mp_gc_traffic_usage_announce_data_refreshed;
            } else {
                TrafficUsageInfoFragment.d2(this.this$0).getRoot().announceForAccessibility(this.this$0.getString(c.f.mp_gc_traffic_usage_announce_loading_complete));
                this.this$0.A = true;
                return;
            }
        }
        constraintLayout.announceForAccessibility(trafficUsageInfoFragment.getString(i10));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
