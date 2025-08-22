package com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer;

import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer.DirtyLevelListAdapter;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.DirtyLevelItem;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DirtyLevelListAdapter$onBindViewHolder$1 extends Lambda implements a<String> {
    final /* synthetic */ DirtyLevelListAdapter.a $holder;
    final /* synthetic */ DirtyLevelItem $item;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DirtyLevelListAdapter$onBindViewHolder$1(DirtyLevelListAdapter.a aVar, DirtyLevelItem dirtyLevelItem) {
        super(0);
        this.$holder = aVar;
        this.$item = dirtyLevelItem;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return this.$holder.S().getRoot().getContext().getString(c.r.tools_wifi_interfer_ada_channel_interference_level, new Object[]{String.valueOf(this.$item.getIndex()), this.$item.getLevel()});
    }
}
