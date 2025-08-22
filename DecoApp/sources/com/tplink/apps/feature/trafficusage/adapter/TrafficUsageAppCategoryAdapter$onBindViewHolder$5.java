package com.tplink.apps.feature.trafficusage.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAppCategoryAdapter;
import com.tplink.apps.feature.trafficusage.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageAppCategoryAdapter$onBindViewHolder$5 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ RecyclerView.a0 $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageAppCategoryAdapter$onBindViewHolder$5(Context context, RecyclerView.a0 a0Var) {
        super(0);
        this.$context = context;
        this.$holder = a0Var;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$context.getString(c.f.mp_gc_accessibility_activate_to_view_traffic, new Object[]{((TrafficUsageAppCategoryAdapter.ItemViewHolder) this.$holder).S().f52059e.getText()});
        f0.o(string, "context.getString(\n     …                        )");
        return string;
    }
}
