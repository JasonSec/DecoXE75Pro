package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$initAccessibility$6 extends Lambda implements a<String> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$initAccessibility$6(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(0);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String f22 = this.this$0.f43254q;
        if (f0.g(f22, "download")) {
            TrafficUsageClientInfoFragment trafficUsageClientInfoFragment = this.this$0;
            return trafficUsageClientInfoFragment.getString(c.f.mp_gc_traffic_download_traffic_text, TrafficUsageClientInfoFragment.k2(trafficUsageClientInfoFragment).f51977k.getText().toString());
        } else if (f0.g(f22, "upload")) {
            TrafficUsageClientInfoFragment trafficUsageClientInfoFragment2 = this.this$0;
            return trafficUsageClientInfoFragment2.getString(c.f.mp_gc_traffic_upload_traffic_text, TrafficUsageClientInfoFragment.k2(trafficUsageClientInfoFragment2).f51981o.getText().toString());
        } else {
            TrafficUsageClientInfoFragment trafficUsageClientInfoFragment3 = this.this$0;
            String string = trafficUsageClientInfoFragment3.getString(c.f.mp_gc_traffic_download_traffic_text, TrafficUsageClientInfoFragment.k2(trafficUsageClientInfoFragment3).f51977k.getText().toString());
            f0.o(string, "getString(\n             …                        )");
            TrafficUsageClientInfoFragment trafficUsageClientInfoFragment4 = this.this$0;
            String string2 = trafficUsageClientInfoFragment4.getString(c.f.mp_gc_traffic_upload_traffic_text, TrafficUsageClientInfoFragment.k2(trafficUsageClientInfoFragment4).f51981o.getText().toString());
            f0.o(string2, "getString(\n             …                        )");
            return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
        }
    }
}
