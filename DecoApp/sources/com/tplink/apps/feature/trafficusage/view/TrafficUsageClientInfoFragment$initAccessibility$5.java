package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.feature.trafficusage.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$initAccessibility$5 extends Lambda implements a<String> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$initAccessibility$5(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(0);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.f.mp_gc_traffic_activate_to_switch_statistic_indicators);
        f0.o(string, "getString(R.string.mp_gc…tch_statistic_indicators)");
        return string;
    }
}
