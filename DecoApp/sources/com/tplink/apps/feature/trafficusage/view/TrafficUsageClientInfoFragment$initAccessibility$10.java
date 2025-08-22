package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.feature.trafficusage.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageClientInfoFragment$initAccessibility$10 extends Lambda implements a<String> {
    final /* synthetic */ TrafficUsageClientInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageClientInfoFragment$initAccessibility$10(TrafficUsageClientInfoFragment trafficUsageClientInfoFragment) {
        super(0);
        this.this$0 = trafficUsageClientInfoFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        int i10;
        TrafficUsageClientInfoFragment trafficUsageClientInfoFragment;
        if (this.this$0.f43262y) {
            trafficUsageClientInfoFragment = this.this$0;
            i10 = c.f.mp_gc_accessibility_switch_to_ranking_by_category;
        } else {
            trafficUsageClientInfoFragment = this.this$0;
            i10 = c.f.mp_gc_accessibility_switch_to_ranking_by_app;
        }
        return trafficUsageClientInfoFragment.getString(i10);
    }
}
