package com.tplink.apps.feature.trafficusage.view;

import com.tplink.apps.design.c;
import com.tplink.design.list.TPTwoLineItemView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class TrafficUsageSettingsActivity$doSubscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ TrafficUsageSettingsActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrafficUsageSettingsActivity$doSubscribeViewModel$1(TrafficUsageSettingsActivity trafficUsageSettingsActivity) {
        super(1);
        this.this$0 = trafficUsageSettingsActivity;
    }

    public final void a(Boolean bool) {
        if (this.this$0.t2().S()) {
            TPTwoLineItemView tPTwoLineItemView = TrafficUsageSettingsActivity.o2(this.this$0).f51966e;
            f0.o(bool, "it");
            tPTwoLineItemView.setContentText(bool.booleanValue() ? c.k.common_enabled : c.k.common_disabled);
            return;
        }
        TPTwoLineItemView tPTwoLineItemView2 = TrafficUsageSettingsActivity.o2(this.this$0).f51966e;
        f0.o(bool, "it");
        tPTwoLineItemView2.setActionChecked(bool.booleanValue());
        TrafficUsageSettingsActivity.o2(this.this$0).f51966e.getActionSwitch().setEnabled(true);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
