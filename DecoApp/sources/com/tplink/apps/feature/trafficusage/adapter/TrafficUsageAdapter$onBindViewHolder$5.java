package com.tplink.apps.feature.trafficusage.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.trafficusage.adapter.TrafficUsageAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageAdapter$onBindViewHolder$5 extends Lambda implements a<String> {
    final /* synthetic */ RecyclerView.a0 $holder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageAdapter$onBindViewHolder$5(RecyclerView.a0 a0Var) {
        super(0);
        this.$holder = a0Var;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return ((TrafficUsageAdapter.TipViewHolder) this.$holder).S().f52062b.getText().toString();
    }
}
