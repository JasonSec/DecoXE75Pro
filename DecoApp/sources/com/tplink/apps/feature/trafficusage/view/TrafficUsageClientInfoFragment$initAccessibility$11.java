package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.design.c;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$initAccessibility$11 extends Lambda implements a<String> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$initAccessibility$11(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(0);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (TrafficUsageClientInfoFragment.k2(this.this$0).K.g0()) {
            String string = this.this$0.getString(c.f.mp_gc_traffic_usage_announce_refreshing_data);
            f0.o(string, "getString(R.string.mp_gc…announce_refreshing_data)");
            return g.u(new String[]{TrafficUsageClientInfoFragment.k2(this.this$0).f51970d.getText().toString(), string}, (Boolean) null, 2, (Object) null);
        }
        TPLoadingIndicator tPLoadingIndicator = TrafficUsageClientInfoFragment.k2(this.this$0).F;
        f0.o(tPLoadingIndicator, "viewBinding.titleLoadingDownload");
        if (!(tPLoadingIndicator.getVisibility() == 0)) {
            return TrafficUsageClientInfoFragment.k2(this.this$0).f51970d.getText().toString();
        }
        String string2 = this.this$0.getString(c.k.common_loading);
        f0.o(string2, "getString(com.tplink.app….R.string.common_loading)");
        return g.u(new String[]{TrafficUsageClientInfoFragment.k2(this.this$0).f51970d.getText().toString(), string2}, (Boolean) null, 2, (Object) null);
    }
}
