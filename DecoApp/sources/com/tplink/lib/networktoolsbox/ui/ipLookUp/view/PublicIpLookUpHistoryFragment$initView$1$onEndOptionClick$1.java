package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpHistoryFragment$initView$1$onEndOptionClick$1 extends Lambda implements a<d1> {
    final /* synthetic */ PublicIpLookUpHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpHistoryFragment$initView$1$onEndOptionClick$1(PublicIpLookUpHistoryFragment publicIpLookUpHistoryFragment) {
        super(0);
        this.this$0 = publicIpLookUpHistoryFragment;
    }

    public final void invoke() {
        this.this$0.A3().clearLookupHistory();
    }
}
