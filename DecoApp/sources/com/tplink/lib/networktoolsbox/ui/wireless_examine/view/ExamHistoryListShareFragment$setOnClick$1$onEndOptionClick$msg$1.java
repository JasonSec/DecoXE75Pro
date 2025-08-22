package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import ec.a;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import sk.c;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ExamHistoryListShareFragment$setOnClick$1$onEndOptionClick$msg$1 extends Lambda implements a<d1> {
    final /* synthetic */ ExamHistoryListShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExamHistoryListShareFragment$setOnClick$1$onEndOptionClick$msg$1(ExamHistoryListShareFragment examHistoryListShareFragment) {
        super(0);
        this.this$0 = examHistoryListShareFragment;
    }

    public final void invoke() {
        c.k().v(a.b.f66000f, "ActionHistoryClear", "HistoryClear");
        this.this$0.P0().clearHistory();
    }
}
