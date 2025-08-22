package com.tplink.apps.feature.trafficusage.view;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$doSubscribeViewModel$4 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$doSubscribeViewModel$4(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(1);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            if (this.this$0.f43256s) {
                TrafficUsageClientInfoFragment trafficUsageClientInfoFragment = this.this$0;
                trafficUsageClientInfoFragment.J3(trafficUsageClientInfoFragment.f43263z);
                TrafficUsageClientInfoFragment trafficUsageClientInfoFragment2 = this.this$0;
                trafficUsageClientInfoFragment2.M3(trafficUsageClientInfoFragment2.f43254q, this.this$0.f43252o.m());
                this.this$0.f43263z = true;
                return;
            }
            this.this$0.Q3();
        } else if (TrafficUsageClientInfoFragment.k2(this.this$0).getRoot() != null) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            ConstraintLayout b10 = TrafficUsageClientInfoFragment.k2(this.this$0).getRoot();
            f0.o(b10, "viewBinding.root");
            String string = this.this$0.getString(c.f.mp_gc_traffic_usage_load_data_fail);
            f0.o(string, "getString(R.string.mp_gc…fic_usage_load_data_fail)");
            companion.b(b10, string, AnonymousClass1.f43270a);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
