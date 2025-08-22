package com.tplink.apps.feature.iptv.multiwan.view;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class IPTVMultiWanConnectionFragment$handleEnableIPTV$2 extends Lambda implements a<d1> {
    final /* synthetic */ IPTVMultiWanConnectionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IPTVMultiWanConnectionFragment$handleEnableIPTV$2(IPTVMultiWanConnectionFragment iPTVMultiWanConnectionFragment) {
        super(0);
        this.this$0 = iPTVMultiWanConnectionFragment;
    }

    public final void invoke() {
        IPTVMultiWanConnectionFragment.x1(this.this$0).f35029e.setActionChecked(false);
        IPTVMultiWanConnectionFragment.x1(this.this$0).f35029e.getActionSwitch().setStateLoading(false);
    }
}
