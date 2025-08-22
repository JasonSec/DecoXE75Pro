package com.tplink.apps.feature.qos.dpi.adapter;

import gm.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SceneSortAdapter$onBindViewHolder$5 extends Lambda implements a<d1> {
    final /* synthetic */ int $position;
    final /* synthetic */ SceneSortAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SceneSortAdapter$onBindViewHolder$5(int i10, SceneSortAdapter sceneSortAdapter) {
        super(0);
        this.$position = i10;
        this.this$0 = sceneSortAdapter;
    }

    public final void invoke() {
        if (this.$position < this.this$0.f38322a.size() - 1) {
            ArrayList f10 = this.this$0.f38322a;
            int i10 = this.$position;
            Collections.swap(f10, i10, i10 + 1);
            SceneSortAdapter sceneSortAdapter = this.this$0;
            int i11 = this.$position;
            sceneSortAdapter.notifyItemMoved(i11, i11 + 1);
            this.this$0.notifyItemChanged(this.$position);
            this.this$0.notifyItemChanged(this.$position + 1);
        }
    }
}
