package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneModifyAdapter$onBindViewHolder$4 extends Lambda implements a<d1> {
    final /* synthetic */ DpiQosSceneModifyAdapter.ViewHolder $holder;
    final /* synthetic */ int $position;
    final /* synthetic */ SceneModeAdapterInfo $scene;
    final /* synthetic */ DpiQosSceneModifyAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneModifyAdapter$onBindViewHolder$4(DpiQosSceneModifyAdapter dpiQosSceneModifyAdapter, SceneModeAdapterInfo sceneModeAdapterInfo, DpiQosSceneModifyAdapter.ViewHolder viewHolder, int i10) {
        super(0);
        this.this$0 = dpiQosSceneModifyAdapter;
        this.$scene = sceneModeAdapterInfo;
        this.$holder = viewHolder;
        this.$position = i10;
    }

    public final void invoke() {
        this.this$0.f38312b.remove(this.$scene);
        DpiQosSceneModifyAdapter.a g10 = this.this$0.f38313c;
        boolean z10 = false;
        if (g10 != null && g10.a(this.$scene)) {
            z10 = true;
        }
        if (z10) {
            this.this$0.notifyItemRemoved(this.$holder.j());
        } else if (this.$position > this.this$0.f38312b.size()) {
            this.this$0.f38312b.add(this.$scene);
        } else {
            this.this$0.f38312b.add(this.$position, this.$scene);
        }
    }
}
