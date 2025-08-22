package com.tplink.apps.feature.trafficusage.view;

import com.tplink.design.card.TPConstraintCardView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$doSubscribeViewModel$5 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$doSubscribeViewModel$5(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(1);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    public final void a(Boolean bool) {
        TPConstraintCardView tPConstraintCardView = TrafficUsageClientInfoFragment.k2(this.this$0).f51986t;
        f0.o(tPConstraintCardView, "viewBinding.enableDetialTipCv");
        tPConstraintCardView.setVisibility(this.this$0.L2().k0() ? 0 : 8);
        if (!f0.g(bool, Boolean.valueOf(this.this$0.f43256s))) {
            TrafficUsageClientInfoFragment trafficUsageClientInfoFragment = this.this$0;
            f0.o(bool, "it");
            trafficUsageClientInfoFragment.f43256s = bool.booleanValue();
            this.this$0.L2().E();
            this.this$0.v3();
            this.this$0.M2();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
