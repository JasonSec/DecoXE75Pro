package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class SceneSortAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ c $viewHolder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SceneSortAdapter$onBindViewHolder$4(c cVar) {
        super(0);
        this.$viewHolder = cVar;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        String string = this.$viewHolder.T().getContext().getString(c.g.mp_qos_dpi_allows_direct_interaction);
        f0.o(string, "viewHolder.lineItem.cont…llows_direct_interaction)");
        return string;
    }
}
