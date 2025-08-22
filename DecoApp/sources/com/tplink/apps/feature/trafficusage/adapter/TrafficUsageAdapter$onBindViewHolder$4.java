package com.tplink.apps.feature.trafficusage.adapter;

import com.tplink.apps.feature.trafficusage.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ TrafficUsageAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageAdapter$onBindViewHolder$4(TrafficUsageAdapter trafficUsageAdapter) {
        super(0);
        this.this$0 = trafficUsageAdapter;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.f43194c.getString(c.f.mp_gc_traffic_activate_to_view_details);
        f0.o(string, "mContext.getString(R.str…activate_to_view_details)");
        return string;
    }
}
