package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneModifyAdapter$onBindViewHolder$5 extends Lambda implements a<String> {
    final /* synthetic */ DpiQosSceneModifyAdapter.ViewHolder $holder;
    final /* synthetic */ SceneModeAdapterInfo $scene;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneModifyAdapter$onBindViewHolder$5(DpiQosSceneModifyAdapter.ViewHolder viewHolder, SceneModeAdapterInfo sceneModeAdapterInfo) {
        super(0);
        this.$holder = viewHolder;
        this.$scene = sceneModeAdapterInfo;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$holder.f13134a.getContext().getString(c.g.mp_qos_dpi_reorder);
        f0.o(string, "holder.itemView.context.…tring.mp_qos_dpi_reorder)");
        return g.t(new String[]{string, this.$scene.getSceneName()}, Boolean.TRUE);
    }
}
