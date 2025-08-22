package com.tplink.apps.feature.trafficusage.view;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$doSubscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$doSubscribeViewModel$2(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(1);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    public final void a(Boolean bool) {
        ConstraintLayout constraintLayout;
        int i10;
        TrafficUsageClientInfoFragment trafficUsageClientInfoFragment;
        TPLoadingIndicator tPLoadingIndicator;
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            if (!TrafficUsageClientInfoFragment.k2(this.this$0).K.g0()) {
                if (this.this$0.f43256s) {
                    TrafficUsageClientInfoFragment.k2(this.this$0).f51991y.setVisibility(0);
                    tPLoadingIndicator = TrafficUsageClientInfoFragment.k2(this.this$0).E;
                } else {
                    TrafficUsageClientInfoFragment.k2(this.this$0).G.setVisibility(0);
                    tPLoadingIndicator = TrafficUsageClientInfoFragment.k2(this.this$0).F;
                }
                tPLoadingIndicator.setVisibility(0);
            }
            if (this.this$0.A) {
                constraintLayout = TrafficUsageClientInfoFragment.k2(this.this$0).getRoot();
                trafficUsageClientInfoFragment = this.this$0;
                i10 = c.f.mp_gc_traffic_usage_announce_refreshing_data;
            } else {
                constraintLayout = TrafficUsageClientInfoFragment.k2(this.this$0).getRoot();
                trafficUsageClientInfoFragment = this.this$0;
                i10 = c.f.mp_gc_traffic_usage_announce_loading_data;
            }
        } else {
            TrafficUsageClientInfoFragment.k2(this.this$0).G.setVisibility(8);
            TrafficUsageClientInfoFragment.k2(this.this$0).F.setVisibility(8);
            TrafficUsageClientInfoFragment.k2(this.this$0).f51991y.setVisibility(8);
            TrafficUsageClientInfoFragment.k2(this.this$0).E.setVisibility(8);
            TrafficUsageClientInfoFragment.k2(this.this$0).K.i0(1000);
            if (this.this$0.A) {
                constraintLayout = TrafficUsageClientInfoFragment.k2(this.this$0).getRoot();
                trafficUsageClientInfoFragment = this.this$0;
                i10 = c.f.mp_gc_traffic_usage_announce_data_refreshed;
            } else {
                TrafficUsageClientInfoFragment.k2(this.this$0).getRoot().announceForAccessibility(this.this$0.getString(c.f.mp_gc_traffic_usage_announce_loading_complete));
                this.this$0.A = true;
                return;
            }
        }
        constraintLayout.announceForAccessibility(trafficUsageClientInfoFragment.getString(i10));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
