package com.tplink.apps.feature.trafficusage.adapter;

import android.content.Context;
import com.tplink.apps.feature.trafficusage.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageDetailAdapter$onBindViewHolder$5 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageDetailAdapter$onBindViewHolder$5(Context context) {
        super(0);
        this.$context = context;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$context.getString(c.f.mp_gc_traffic_activate_to_view_details);
        f0.o(string, "context.getString(R.stri…activate_to_view_details)");
        return string;
    }
}
