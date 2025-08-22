package com.tplink.apps.feature.lan.ip.dhcp.view;

import com.tplink.design.list.TPTwoLineItemView;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DHCPServerConfigFragment$subscribeViewModel$4 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DHCPServerConfigFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DHCPServerConfigFragment$subscribeViewModel$4(DHCPServerConfigFragment dHCPServerConfigFragment) {
        super(1);
        this.this$0 = dHCPServerConfigFragment;
    }

    public final void a(Boolean bool) {
        TPTwoLineItemView tPTwoLineItemView;
        if (!this.this$0.M1().L()) {
            int i10 = 8;
            if (!bool.booleanValue()) {
                tPTwoLineItemView = DHCPServerConfigFragment.B1(this.this$0).f34820b;
                f0.o(tPTwoLineItemView, "viewBinding.addressReservationItem");
                if (this.this$0.M1().R()) {
                    i10 = 0;
                }
            } else {
                tPTwoLineItemView = DHCPServerConfigFragment.B1(this.this$0).f34820b;
            }
            tPTwoLineItemView.setVisibility(i10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
