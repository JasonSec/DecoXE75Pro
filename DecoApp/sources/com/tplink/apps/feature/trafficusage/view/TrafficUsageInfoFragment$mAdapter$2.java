package com.tplink.apps.feature.trafficusage.view;

import android.content.Context;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter;", "a", "()Lcom/tplink/apps/feature/trafficusage/adapter/TrafficUsageAdapter;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageInfoFragment$mAdapter$2 extends Lambda implements a<TrafficUsageAdapter> {
    final /* synthetic */ TrafficUsageInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageInfoFragment$mAdapter$2(TrafficUsageInfoFragment trafficUsageInfoFragment) {
        super(0);
        this.this$0 = trafficUsageInfoFragment;
    }

    @NotNull
    /* renamed from: a */
    public final TrafficUsageAdapter invoke() {
        Context requireContext = this.this$0.requireContext();
        f0.o(requireContext, "requireContext()");
        return new TrafficUsageAdapter(requireContext, Integer.MAX_VALUE);
    }
}
