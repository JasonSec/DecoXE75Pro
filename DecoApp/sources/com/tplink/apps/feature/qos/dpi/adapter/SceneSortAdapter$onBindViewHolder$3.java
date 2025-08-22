package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class SceneSortAdapter$onBindViewHolder$3 extends Lambda implements a<String> {
    final /* synthetic */ c $viewHolder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SceneSortAdapter$onBindViewHolder$3(c cVar) {
        super(0);
        this.$viewHolder = cVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$viewHolder.T().getContext().getString(c.g.mp_qos_dpi_reorder);
        f0.o(string, "viewHolder.lineItem.cont…tring.mp_qos_dpi_reorder)");
        return g.t(new String[]{string, this.$viewHolder.T().getTitle().getText().toString()}, Boolean.TRUE);
    }
}
