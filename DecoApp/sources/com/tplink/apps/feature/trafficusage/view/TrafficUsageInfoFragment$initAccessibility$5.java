package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageInfoFragment$initAccessibility$5 extends Lambda implements a<String> {
    final /* synthetic */ TrafficUsageInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageInfoFragment$initAccessibility$5(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        super(0);
        this.this$0 = trafficUsageInfoFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String V1 = this.this$0.f43280s;
        if (f0.g(V1, "download")) {
            TrafficUsageInfoFragment trafficUsageInfoFragment = this.this$0;
            return trafficUsageInfoFragment.getString(c.f.mp_gc_traffic_download_traffic_text, TrafficUsageInfoFragment.d2(trafficUsageInfoFragment).f52019h.getText().toString());
        } else if (f0.g(V1, "upload")) {
            TrafficUsageInfoFragment trafficUsageInfoFragment2 = this.this$0;
            return trafficUsageInfoFragment2.getString(c.f.mp_gc_traffic_upload_traffic_text, TrafficUsageInfoFragment.d2(trafficUsageInfoFragment2).f52021j.getText().toString());
        } else {
            TrafficUsageInfoFragment trafficUsageInfoFragment3 = this.this$0;
            String string = trafficUsageInfoFragment3.getString(c.f.mp_gc_traffic_download_traffic_text, TrafficUsageInfoFragment.d2(trafficUsageInfoFragment3).f52019h.getText().toString());
            f0.o(string, "getString(\n             …                        )");
            TrafficUsageInfoFragment trafficUsageInfoFragment4 = this.this$0;
            String string2 = trafficUsageInfoFragment4.getString(c.f.mp_gc_traffic_upload_traffic_text, TrafficUsageInfoFragment.d2(trafficUsageInfoFragment4).f52021j.getText().toString());
            f0.o(string2, "getString(\n             …                        )");
            return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
        }
    }
}
