package com.tplink.apps.feature.trafficusage.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageDetailAdapter;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageDetailAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ RecyclerView.a0 $holder;
    final /* synthetic */ Ref.IntRef $trafficPercent;
    final /* synthetic */ TrafficUsageDetailAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageDetailAdapter$onBindViewHolder$4(RecyclerView.a0 a0Var, TrafficUsageDetailAdapter trafficUsageDetailAdapter, Context context, Ref.IntRef intRef) {
        super(0);
        this.$holder = a0Var;
        this.this$0 = trafficUsageDetailAdapter;
        this.$context = context;
        this.$trafficPercent = intRef;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String obj = ((TrafficUsageDetailAdapter.ItemViewHolder) this.$holder).S().f52059e.getText().toString();
        String k10 = this.this$0.f43210f;
        if (f0.g(k10, "download")) {
            String string = this.$context.getString(c.f.mp_gc_traffic_download_traffic_text, new Object[]{((TrafficUsageDetailAdapter.ItemViewHolder) this.$holder).S().f52056b.getText()});
            f0.o(string, "context.getString(\n     …                        )");
            str = g.u(new String[]{obj, string}, (Boolean) null, 2, (Object) null);
        } else if (f0.g(k10, "upload")) {
            String string2 = this.$context.getString(c.f.mp_gc_traffic_upload_traffic_text, new Object[]{((TrafficUsageDetailAdapter.ItemViewHolder) this.$holder).S().f52060f.getText()});
            f0.o(string2, "context.getString(\n     …                        )");
            str = g.u(new String[]{obj, string2}, (Boolean) null, 2, (Object) null);
        } else {
            String string3 = this.$context.getString(c.f.mp_gc_traffic_download_traffic_text, new Object[]{((TrafficUsageDetailAdapter.ItemViewHolder) this.$holder).S().f52056b.getText()});
            f0.o(string3, "context.getString(\n     …                        )");
            String string4 = this.$context.getString(c.f.mp_gc_traffic_upload_traffic_text, new Object[]{((TrafficUsageDetailAdapter.ItemViewHolder) this.$holder).S().f52060f.getText()});
            f0.o(string4, "context.getString(\n     …                        )");
            str = g.u(new String[]{obj, string3, string4}, (Boolean) null, 2, (Object) null);
        }
        String string5 = this.$context.getString(c.f.mp_gc_accessibility_percent_of_total_traffic, new Object[]{Integer.valueOf(this.$trafficPercent.element)});
        f0.o(string5, "context.getString(\n     …                        )");
        return g.u(new String[]{str, string5}, (Boolean) null, 2, (Object) null);
    }
}
