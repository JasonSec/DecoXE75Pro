package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneModifyAdapter;
import gm.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneModifyAdapter$onBindViewHolder$2 extends Lambda implements a<d1> {
    final /* synthetic */ int $position;
    final /* synthetic */ DpiQosSceneModifyAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneModifyAdapter$onBindViewHolder$2(int i10, DpiQosSceneModifyAdapter dpiQosSceneModifyAdapter) {
        super(0);
        this.$position = i10;
        this.this$0 = dpiQosSceneModifyAdapter;
    }

    public final void invoke() {
        if (this.$position < this.this$0.f38312b.size() - 1) {
            ArrayList h10 = this.this$0.f38312b;
            int i10 = this.$position;
            Collections.swap(h10, i10, i10 + 1);
            DpiQosSceneModifyAdapter dpiQosSceneModifyAdapter = this.this$0;
            int i11 = this.$position;
            dpiQosSceneModifyAdapter.notifyItemMoved(i11, i11 + 1);
            this.this$0.notifyItemChanged(this.$position);
            this.this$0.notifyItemChanged(this.$position + 1);
        }
        DpiQosSceneModifyAdapter.a g10 = this.this$0.f38313c;
        if (g10 != null) {
            g10.b();
        }
    }
}
