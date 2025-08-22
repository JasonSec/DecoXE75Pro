package com.tplink.apps.feature.trafficusage.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageAppCategoryAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ RecyclerView.a0 $holder;
    final /* synthetic */ TrafficUsageAppCategoryAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageAppCategoryAdapter$onBindViewHolder$4(RecyclerView.a0 a0Var, TrafficUsageAppCategoryAdapter trafficUsageAppCategoryAdapter, Context context) {
        super(0);
        this.$holder = a0Var;
        this.this$0 = trafficUsageAppCategoryAdapter;
        this.$context = context;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String obj = ((TrafficUsageAppCategoryAdapter.ItemViewHolder) this.$holder).S().f52059e.getText().toString();
        String k10 = this.this$0.f43203e;
        if (f0.g(k10, "download")) {
            String string = this.$context.getString(c.f.mp_gc_traffic_download_traffic_text, new Object[]{((TrafficUsageAppCategoryAdapter.ItemViewHolder) this.$holder).S().f52056b.getText()});
            f0.o(string, "context.getString(\n     …                        )");
            return g.u(new String[]{obj, string}, (Boolean) null, 2, (Object) null);
        } else if (f0.g(k10, "upload")) {
            String string2 = this.$context.getString(c.f.mp_gc_traffic_upload_traffic_text, new Object[]{((TrafficUsageAppCategoryAdapter.ItemViewHolder) this.$holder).S().f52060f.getText()});
            f0.o(string2, "context.getString(\n     …                        )");
            return g.u(new String[]{obj, string2}, (Boolean) null, 2, (Object) null);
        } else {
            String string3 = this.$context.getString(c.f.mp_gc_traffic_download_traffic_text, new Object[]{((TrafficUsageAppCategoryAdapter.ItemViewHolder) this.$holder).S().f52056b.getText()});
            f0.o(string3, "context.getString(\n     …                        )");
            String string4 = this.$context.getString(c.f.mp_gc_traffic_upload_traffic_text, new Object[]{((TrafficUsageAppCategoryAdapter.ItemViewHolder) this.$holder).S().f52060f.getText()});
            f0.o(string4, "context.getString(\n     …                        )");
            return g.u(new String[]{obj, string3, string4}, (Boolean) null, 2, (Object) null);
        }
    }
}
