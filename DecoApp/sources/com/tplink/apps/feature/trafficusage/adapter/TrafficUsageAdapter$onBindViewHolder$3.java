package com.tplink.apps.feature.trafficusage.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAdapter;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageAdapter$onBindViewHolder$3 extends Lambda implements a<String> {
    final /* synthetic */ RecyclerView.a0 $holder;
    final /* synthetic */ TrafficUsageAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageAdapter$onBindViewHolder$3(RecyclerView.a0 a0Var, TrafficUsageAdapter trafficUsageAdapter) {
        super(0);
        this.$holder = a0Var;
        this.this$0 = trafficUsageAdapter;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.f43194c.getString(c.f.mp_gc_traffic_download_traffic_text, new Object[]{((TrafficUsageAdapter.ItemViewHolder) this.$holder).S().f52056b.getText().toString()});
        f0.o(string, "mContext.getString(\n    …                        )");
        String string2 = this.this$0.f43194c.getString(c.f.mp_gc_traffic_upload_traffic_text, new Object[]{((TrafficUsageAdapter.ItemViewHolder) this.$holder).S().f52060f.getText().toString()});
        f0.o(string2, "mContext.getString(\n    …                        )");
        return g.u(new String[]{((TrafficUsageAdapter.ItemViewHolder) this.$holder).S().f52059e.getText().toString(), string, string2}, (Boolean) null, 2, (Object) null);
    }
}
