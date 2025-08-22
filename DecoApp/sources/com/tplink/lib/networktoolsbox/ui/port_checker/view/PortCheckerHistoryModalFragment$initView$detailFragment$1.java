package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PortCheckerHistoryModalFragment$initView$detailFragment$1 extends Lambda implements a<d1> {
    final /* synthetic */ PortCheckerHistoryListFragment $listFragment;
    final /* synthetic */ PortCheckerHistoryModalFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortCheckerHistoryModalFragment$initView$detailFragment$1(PortCheckerHistoryModalFragment portCheckerHistoryModalFragment, PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
        super(0);
        this.this$0 = portCheckerHistoryModalFragment;
        this.$listFragment = portCheckerHistoryListFragment;
    }

    public final void invoke() {
        this.this$0.getChildFragmentManager().u().D(c.i.fragment_ly, this.$listFragment, "historyList").r();
    }
}
