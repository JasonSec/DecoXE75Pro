package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.InterferResult;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class HistoryListShareFragment$initList$1$onItemLongClick$1 extends Lambda implements a<d1> {
    final /* synthetic */ InterferResult $item;
    final /* synthetic */ HistoryListShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HistoryListShareFragment$initList$1$onItemLongClick$1(HistoryListShareFragment historyListShareFragment, InterferResult interferResult) {
        super(0);
        this.this$0 = historyListShareFragment;
        this.$item = interferResult;
    }

    public final void invoke() {
        this.this$0.O0().deleteOneHistory(this.$item);
    }
}
